package com.tnk.adiscope_flutter_plugin

import android.app.Activity
import com.nps.adiscope.AdiscopeError
import com.nps.adiscope.AdiscopeSdk
import com.nps.adiscope.core.Adiscope
import com.nps.adiscope.interstitial.InterstitialAd
import com.nps.adiscope.interstitial.InterstitialAdListener
import com.nps.adiscope.listener.AdiscopeInitializeListener
import com.nps.adiscope.model.UnitStatus
import com.nps.adiscope.model.AdiscopeUserType
import com.nps.adiscope.offerwall.OfferwallAd
import com.nps.adiscope.offerwall.OfferwallAdListener
import com.nps.adiscope.reward.RewardItem
import com.nps.adiscope.reward.RewardedVideoAd
import com.nps.adiscope.reward.RewardedVideoAdListener
import com.nps.adiscope.rewardedinterstitial.RewardedInterstitialAd
import com.nps.adiscope.rewardedinterstitial.RewardedInterstitialAdShowListener
import com.adiscope.luckyevent.tnk.TnkEventActivity
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.embedding.engine.plugins.activity.ActivityAware
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler
import io.flutter.plugin.common.MethodChannel.Result

/** AdiscopeFlutterPlugin */
class AdiscopeFlutterPlugin: FlutterPlugin, MethodCallHandler, ActivityAware, AdiscopeInitializeListener, OfferwallAdListener,
  RewardedVideoAdListener, InterstitialAdListener, RewardedInterstitialAdShowListener {

  private lateinit var channel : MethodChannel
  private lateinit var flutterPlugin: FlutterPlugin.FlutterPluginBinding
  private lateinit var mActivity: Activity
  private lateinit var callResult : Result
  private var mOfferwallAd: OfferwallAd? = null
  private var mRewardedVideoAd: RewardedVideoAd? = null
  private var mInterstitialAd: InterstitialAd? = null
  private var mRewardedInterstitialAd: RewardedInterstitialAd? = null
  private var mUserId: String = ""
  private var mChild = 0
  private var mChildYN: String = ""
  private var mLuckyEventId: String = ""
  private var mLuckyTnkAppId: String = ""
  private var mLuckyEventUseSafeArea = false
  private var mLuckyEventHashMark = ""
  private var mLuckyEventBaseUrl = ""
  private var mLuckyEventExtraParams = hashMapOf<String, String>()

  override fun onAttachedToEngine(flutterPluginBinding: FlutterPlugin.FlutterPluginBinding) {
    channel = MethodChannel(flutterPluginBinding.binaryMessenger, "adiscope_flutter_plugin")
    channel.setMethodCallHandler(this)
    flutterPlugin = flutterPluginBinding
  }

  override fun onMethodCall(call: MethodCall, result: Result) {
    callResult = result;
    if (call.method == "initialize") {
      var mediaId = call.argument("mediaId") as? String ?: ""
      var mediaSecret = call.argument("mediaSecret") as? String ?: ""
      var callbackTag = call.argument("callbackTag") as? String ?: ""
      var childYN = call.argument("childYN") as? String ?: ""
      if (childYN.isNotEmpty()) mChildYN = childYN
      if (mediaId.length > 0 && mediaSecret.length > 0 && callbackTag.length > 0 && childYN.length > 0) {
        AdiscopeSdk.initialize(mActivity, mediaId, mediaSecret, callbackTag, childYN, this)
      } else if (mediaId.length > 0 && mediaSecret.length > 0 && callbackTag.length > 0) {
        AdiscopeSdk.initialize(mActivity, mediaId, mediaSecret, callbackTag, this)
      } else if (mediaId.length > 0 && mediaSecret.length > 0) {
        AdiscopeSdk.initialize(mActivity, mediaId, mediaSecret, this)
      } else if (callbackTag.length > 0 && childYN.length > 0) {
        AdiscopeSdk.initialize(mActivity, this, callbackTag, childYN)
      } else if (callbackTag.length > 0) {
        AdiscopeSdk.initialize(mActivity, this, callbackTag)
      } else {
        AdiscopeSdk.initialize(mActivity, this)
      }
    } else if (call.method == "setUserId") {
      var userId = call.argument("userId") as? String ?: ""
      mUserId = userId
      AdiscopeSdk.setUserId(userId);
      result.success(true)
    } else if (call.method == "setUserIdChild") {
      var userId = call.argument("userId") as? String ?: ""
      var child = call.argument("child") as? Int ?: 0
      mUserId = userId
      mChild = child
      var userType = AdiscopeUserType.fromInt(child)
      mChildYN = userType.childYN
      AdiscopeSdk.setUserIdChild(userId, userType);
      result.success(true)
    } else if (call.method == "setRewardedCheckParam") {
      var param = call.argument("param") as? String ?: ""
      AdiscopeSdk.setRewardedCheckParam(param);
      result.success(true)
    } else if (call.method == "setMetadata") {
      var data = call.argument("data") as? String ?: ""
      AdiscopeSdk.setMetadata(data)
      result.success(true)
    } else if (call.method == "isInitialized") {
      var returnResult = AdiscopeSdk.isInitialize()
      result.success(returnResult)
    } else if (call.method == "getSDKVersion") {
      var returnResult = AdiscopeSdk.getSDKVersion()
      result.success(returnResult)
    } else if (call.method == "getNetworkVersions") {
      var returnResult = AdiscopeSdk.getNetworksVersions()
      result.success(returnResult)
    } else if (call.method == "getUnitStatus") {
      var unitId = call.argument("unitId") as? String ?: ""
      AdiscopeSdk.getUnitStatus(unitId) { adiscopeError: AdiscopeError?, unitStatus: UnitStatus? ->
        var result = mapOf("live" to unitStatus?.isLive, "active" to unitStatus?.isActive)
        callResult.success(result)
      }
    } else if (call.method == "showMaxMediationDebugger") {
      var resultValue = false
      try {
        val clazz = Class.forName("com.nps.adiscope.adapter.max.MaxAdapter")
        val instanceMethod = clazz.getDeclaredMethod("showDebug", Activity::class.java)
        instanceMethod.invoke(null, mActivity)
        resultValue = true
      } catch (e: Exception) {
        resultValue = false
      }
      result.success(resultValue)
    } else if (call.method == "showAdmobMediationDebugger") {
      var resultValue = false
      try {
        val clazz = Class.forName("com.nps.adiscope.adapter.admob.AdMobAdapter")
        val instanceMethod = clazz.getDeclaredMethod("showDebug", Activity::class.java)
        instanceMethod.invoke(null, mActivity)
        resultValue = true
      } catch (e: Exception) {
        resultValue = false
      }
      result.success(resultValue)
    } else if (call.method == "setVolumeOff") {
      var isOn = call.argument("isOn") as? Boolean
      AdiscopeSdk.getOptionSetterInstance(mActivity).setVolumeOff(isOn!!)
      result.success(true)
    } else if (call.method == "setShowWithLoad2BackgroundColor") {
      result.success(false)
    } else if (call.method == "setShowWithLoad2IndicatorStyle") {
      result.success(false)
    } else if (call.method == "setShowWithLoad2ErrorAlert") {
      result.success(false)
    } else if (call.method == "showOfferwall") {
      setAdiscopeAdListener()
      if (mOfferwallAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        var offerwallFilterTabs = call.argument<List<String>>("offerwallFilterTabs")
        var resultValue = false;
        if (offerwallFilterTabs != null) {
          resultValue = mOfferwallAd?.show(mActivity, unitId, offerwallFilterTabs.toTypedArray()) ?: false
        } else {
          resultValue = mOfferwallAd?.show(mActivity, unitId, arrayOf()) ?: false
        }
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "showOfferwallDetail") {
      setAdiscopeAdListener()
      if (mOfferwallAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        var itemId = call.argument("itemId") as? String ?: "0"
        var offerwallFilterTabs = call.argument<List<String>>("offerwallFilterTabs")
        var resultValue = false;
        if (offerwallFilterTabs != null) {
          resultValue = mOfferwallAd?.showDetail( mActivity, unitId, offerwallFilterTabs.toTypedArray(), itemId.toInt()) ?: false
        } else {
          resultValue = mOfferwallAd?.showDetail( mActivity, unitId, arrayOf(), itemId.toInt()) ?: false
        }
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "showOfferwallDetailFromUrl") {
      setAdiscopeAdListener()
      if (mOfferwallAd != null) {
        var url = call.argument("url") as? String ?: ""
        var resultValue = mOfferwallAd?.showDetail(mActivity, url)
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "showOfferwallWithPlacement") {
      setAdiscopeAdListener()
      if (mOfferwallAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        var placement = call.argument("placement") as? String ?: ""
        var offerwallFilterTabs = call.argument<List<String>>("offerwallFilterTabs")
        var resultValue = mOfferwallAd?.show(mActivity, unitId, offerwallFilterTabs?.toTypedArray() ?: arrayOf(), placement) ?: false
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "showOfferwallDetailWithPlacement") {
      setAdiscopeAdListener()
      if (mOfferwallAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        var itemId = call.argument("itemId") as? String ?: "0"
        var placement = call.argument("placement") as? String ?: ""
        var offerwallFilterTabs = call.argument<List<String>>("offerwallFilterTabs")
        var resultValue = mOfferwallAd?.showDetail(mActivity, unitId, offerwallFilterTabs?.toTypedArray() ?: arrayOf(), itemId.toInt(), placement) ?: false
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "showOfferwallDetailFromUrlWithPlacement") {
      setAdiscopeAdListener()
      if (mOfferwallAd != null) {
        var url = call.argument("url") as? String ?: ""
        var placement = call.argument("placement") as? String ?: ""
        var resultValue = mOfferwallAd?.showDetail(mActivity, url, placement)
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "rewardedVideoShowWithLoad") {
      result.success(false)
    } else if (call.method == "rewardedVideoLoad") {
      setAdiscopeAdListener()
      if (mRewardedVideoAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        mRewardedVideoAd?.load(unitId)
        result.success(true)
      } else {
        result.success(false)
      }
    } else if (call.method == "rewardedVideoIsLoad") {
      setAdiscopeAdListener()
      if (mRewardedVideoAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        var resultValue = mRewardedVideoAd?.isLoaded(unitId)
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "rewardedVideoShow") {
      setAdiscopeAdListener()
      if (mRewardedVideoAd != null) {
        var resultValue = mRewardedVideoAd?.show(mActivity)
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "interstitialShowWithLoad") {
      result.success(false)
    } else if (call.method == "interstitialLoad") {
      setAdiscopeAdListener()
      if (mInterstitialAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        mInterstitialAd?.load(unitId)
        result.success(true)
      } else {
        result.success(false)
      }
    } else if (call.method == "interstitialIsLoad") {
      setAdiscopeAdListener()
      if (mInterstitialAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        var resultValue = mInterstitialAd?.isLoaded(unitId)
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "interstitialShow") {
      setAdiscopeAdListener()
      if (mInterstitialAd != null) {
        var resultValue = mInterstitialAd?.show(mActivity)
        result.success(resultValue)
      } else {
        result.success(false)
      }
    } else if (call.method == "getUnitStatusRewardedInterstitial") {
      setAdiscopeAdListener()
      if (mRewardedInterstitialAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        mRewardedInterstitialAd?.getUnitStatus(unitId) { error, unitStatus ->
          var result = mapOf("live" to unitStatus?.isLive, "active" to unitStatus?.isActive)
          callResult.success(result)
        }
      } else {
        result.success(false)
      }
    } else if (call.method == "preLoadAllRewardedInterstitial") {
      setAdiscopeAdListener()
      if (mRewardedInterstitialAd != null) {
        mRewardedInterstitialAd?.preloadAll()
        result.success(true)
      } else {
        result.success(false)
      }
    } else if (call.method == "preLoadRewardedInterstitial") {
      setAdiscopeAdListener()
      if (mRewardedInterstitialAd != null) {
        val unitIds = call.argument<List<String>>("unitIds")
        if (unitIds != null) {
          mRewardedInterstitialAd?.preloadUnit(unitIds.toTypedArray())
          result.success(true)
        } else {
          result.success(false)
        }
      } else {
        result.success(false)
      }
    } else if (call.method == "loadRewardedInterstitial") {
        setAdiscopeAdListener()
        if (mRewardedInterstitialAd != null) {
            var unitId = call.argument("unitId") as? String ?: ""
            mRewardedInterstitialAd?.load(unitId)
            result.success(true)
        } else {
            result.success(false)
        }
    } else if (call.method == "rewardedInterstitialIsLoad") {
        setAdiscopeAdListener()
        if (mRewardedInterstitialAd != null) {
            var unitId = call.argument("unitId") as? String ?: ""
            var resultValue = mRewardedInterstitialAd?.isLoaded(unitId)
            result.success(resultValue)
        } else {
            result.success(false)
        }
    } else if (call.method == "showRewardedInterstitial") {
      setAdiscopeAdListener()
      if (mRewardedInterstitialAd != null) {
        var unitId = call.argument("unitId") as? String ?: ""
        mRewardedInterstitialAd?.show(unitId)
        result.success(true)
      } else {
        result.success(false)
      }
    } else if (call.method == "showWithPopupRewardedInterstitial") {
        setAdiscopeAdListener()
        if (mRewardedInterstitialAd != null) {
            var unitId = call.argument("unitId") as? String ?: ""
            mRewardedInterstitialAd?.showWithPopup(unitId)
            result.success(true)
        } else {
            result.success(false)
        }
    } else if (call.method == "setLuckyEventAppId") {
        mLuckyEventId = call.argument("appId") as? String ?: ""
        mLuckyTnkAppId = call.argument("pubId") as? String ?: ""
        result.success(true)
    } else if (call.method == "showLuckyEvent") {
      var builder = TnkEventActivity.TnkEventBuilder()
        .setUserName(mUserId)
        .setEventIdTnkAppId(mLuckyEventId, mLuckyTnkAppId)
        .setHookerClass(mActivity, LuckyEventHooker::class.java)
      if (mChildYN.isNotEmpty()) {
        builder = builder.setChildYn(mChildYN)
      }
      builder.show(mActivity)
      result.success(true)
    } else if (call.method == "setLuckyEventUseSafeAreaWebView") {
      mLuckyEventUseSafeArea = call.argument("useSafeArea") as? Boolean ?: false
      result.success(true)
    } else if (call.method == "setLuckyEventHashMark") {
      mLuckyEventHashMark = call.argument("hashMark") as? String ?: ""
      result.success(true)
    } else if (call.method == "setLuckyEventBaseUrl") {
      mLuckyEventHashMark = call.argument("baseUrl") as? String ?: ""
      result.success(true)
    } else if (call.method == "setLuckyEventExtraParam") {
      val k = call.argument("key") as? String ?: ""
      val v = call.argument("value") as? String ?: ""
      mLuckyEventExtraParams.put(k, v)
      result.success(true)
    } else {
      result.notImplemented()
    }
  }

  fun setAdiscopeAdListener() {
    mOfferwallAd = Adiscope.getOfferwallAdInstance(mActivity).apply {
      this.setOfferwallAdListener(this@AdiscopeFlutterPlugin)
    }
    mRewardedVideoAd = Adiscope.getRewardedVideoAdInstance(mActivity).apply {
      this.setRewardedVideoAdListener(this@AdiscopeFlutterPlugin)
    }
    mInterstitialAd = Adiscope.getInterstitialAdInstance(mActivity).apply {
      this.setInterstitialAdListener(this@AdiscopeFlutterPlugin)
    }
    mRewardedInterstitialAd = Adiscope.getRewardedInterstitialAdInstance(mActivity).apply {
      this.setRewardedInterstitialAdListener(this@AdiscopeFlutterPlugin)
    }
  }

  override fun onInitialized(isSuccess: Boolean) {
    try {
      callResult.success(isSuccess)
    } catch (e: IllegalStateException) {
    }
    setAdiscopeAdListener()
  }

  override fun onOfferwallAdOpened(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeOfferwallListener").invokeMethod("onOfferwallAdOpened", unitId)
  }

  override fun onOfferwallAdFailedToShow(unitId: String?, error: AdiscopeError?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(error?.code ?: -1)
    args.add(error?.description ?: "")
    args.add(error?.xb3TraceId ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeOfferwallListener").invokeMethod("onOfferwallAdFailedToShow", args)
  }

  override fun onOfferwallAdClosed(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeOfferwallListener").invokeMethod("onOfferwallAdClosed", unitId)
  }

  fun adEventWebViewNavigated(ac: Activity, url: String) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeLuckyEventListener").invokeMethod("luckyEventWebViewNavigated", url)
  }

  override fun onRewardedVideoAdLoaded(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedVideoListener").invokeMethod("onRewardedVideoAdLoaded", unitId)
  }

  override fun onRewardedVideoAdFailedToLoad(unitId: String?, error: AdiscopeError?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(error?.code ?: -1)
    args.add(error?.description ?: "")
    args.add(error?.xb3TraceId ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedVideoListener").invokeMethod("onRewardedVideoAdFailedToLoad", args)
  }

  override fun onRewardedVideoAdOpened(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedVideoListener").invokeMethod("onRewardedVideoAdOpened", unitId)
  }

  override fun onRewardedVideoAdClosed(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedVideoListener").invokeMethod("onRewardedVideoAdClosed", unitId)
  }

  override fun onRewarded(unitId: String?, item: RewardItem?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(item?.getType() ?: "")
    args.add(item?.getAmount() ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedVideoListener").invokeMethod("onRewarded", args)
  }

  override fun onRewardedVideoAdFailedToShow(unitId: String?, error: AdiscopeError?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(error?.code ?: -1)
    args.add(error?.description ?: "")
    args.add(error?.xb3TraceId ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedVideoListener").invokeMethod("onRewardedVideoAdFailedToShow", args)
  }

  override fun onInterstitialAdLoaded() {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeInterstitialListener").invokeMethod("onInterstitialAdLoaded", "")
  }

  override fun onInterstitialAdFailedToLoad(error: AdiscopeError?) {
    val args: MutableList<Any> = ArrayList()
    args.add("")
    args.add(error?.code ?: -1)
    args.add(error?.description ?: "")
    args.add(error?.xb3TraceId ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeInterstitialListener").invokeMethod("onInterstitialAdFailedToLoad", args)
  }

  override fun onInterstitialAdOpened(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeInterstitialListener").invokeMethod("onInterstitialAdOpened", unitId)
  }

  override fun onInterstitialAdClosed(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeInterstitialListener").invokeMethod("onInterstitialAdClosed", unitId)
  }

  override fun onInterstitialAdFailedToShow(unitId: String?, error: AdiscopeError?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(error?.code ?: -1)
    args.add(error?.description ?: "")
    args.add(error?.xb3TraceId ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeInterstitialListener").invokeMethod("onInterstitialAdFailedToShow", args)
  }

  override fun onRewardedInterstitialAdLoaded(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedInterstitialListener").invokeMethod("onRewardedInterstitialAdLoaded", unitId)
  }

  override fun onRewardedInterstitialAdFailedToLoad(unitId: String?, error: AdiscopeError?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(error?.code ?: -1)
    args.add(error?.description ?: "")
    args.add(error?.xb3TraceId ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedInterstitialListener").invokeMethod("onRewardedInterstitialAdFailedToLoad", args)
  }

  override fun onRewardedInterstitialAdSkipped(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedInterstitialListener").invokeMethod("onRewardedInterstitialAdSkip", unitId)
  }

  override fun onRewardedInterstitialAdOpened(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedInterstitialListener").invokeMethod("onRewardedInterstitialAdOpened", unitId)
  }

  override fun onRewardedInterstitialAdClosed(unitId: String?) {
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedInterstitialListener").invokeMethod("onRewardedInterstitialAdClosed", unitId)
  }

  override fun onRewardedInterstitialAdRewarded(unitId: String?, item: RewardItem?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(item?.getType() ?: "")
    args.add(item?.getAmount() ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedInterstitialListener").invokeMethod("onRewardedInterstitialRewarded", args)
  }

  override fun onRewardedInterstitialAdFailedToShow(unitId: String?, error: AdiscopeError?) {
    val args: MutableList<Any> = ArrayList()
    args.add(unitId ?: "")
    args.add(error?.code ?: -1)
    args.add(error?.description ?: "")
    args.add(error?.xb3TraceId ?: "")
    MethodChannel(flutterPlugin.binaryMessenger, "adiscopeRewardedInterstitialListener").invokeMethod("onRewardedInterstitialAdFailedToShow", args)
  }

  override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
    channel.setMethodCallHandler(null)
  }

  override fun onAttachedToActivity(binding: ActivityPluginBinding) {
    mActivity = binding.activity
    LuckyEventHooker.schemeEvent = ::adEventWebViewNavigated
  }

  override fun onDetachedFromActivityForConfigChanges() {}

  override fun onReattachedToActivityForConfigChanges(binding: ActivityPluginBinding) {}

  override fun onDetachedFromActivity() {}
}
