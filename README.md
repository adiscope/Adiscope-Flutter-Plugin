# Adiscope Flutter Plugin
[![GitHub package.json version](https://img.shields.io/badge/Flutter-5.6.1-blue)](./CHANGELOG.md)
[![GitHub package.json version](https://img.shields.io/badge/Android-5.6.1-blue)](https://github.com/adiscope/Adiscope-Android-Sample)
[![GitHub package.json version](https://img.shields.io/badge/iOS-5.6.0-blue)](https://github.com/adiscope/Adiscope-iOS-Sample)
[![GitHub package.json version](https://img.shields.io/badge/Unity-5.6.1-blue)](https://github.com/adiscope/Adiscope-Unity-UPM)
[![GitHub package.json version](https://img.shields.io/badge/ReactNative-5.3.0-blue)](https://www.npmjs.com/package/@adiscope.ad/adiscope-react-native)

- Android Target API Level : 31+
- Android Minimum API Level : 23
- iOS Minimum Version : 13.0
- Xcode Minimum Version : Xcode 16.0
<details>
<summary>Networks Version</summary>
<div markdown="1">  

| Ad Network          | Android Version | iOS Version  |
|---------------------|-----------------|--------------|
| AdMob               | 25.2.0          | 13.11.0      |
| AppLovin            | 13.6.2          | 13.6.2       |
| BidMachine          | 3.6.1           | 3.6.1        |
| Bigo                | 5.8.2           | 5.1.2        |
| Chartboost          | 9.14.0          | 9.11.0       |
| DT Exchange         | 8.4.7           | 8.4.6        |
| InMobi              | 11.5.0          | 11.5.0       |
| Ironsource          | -               | 9.4.0.0      |
| Liftoff(Vungle)     | 7.7.8           | 7.7.2        |
| Line                | 3000.0.1        | 3.0.1        |
| Meta(Fan)           | 6.21.0          | 6.21.1       |
| Mintegral(Mobvista) | 17.2.31         | 8.1.3        |
| Moloco              | 4.8.0           | 4.5.1        |
| Ogury               | 6.2.2           | 5.2.1        |
| Pangle              | 8.1.0.5         | 8.2.1.0      |
| Pubmatic            | 5.4.1           | 5.1.0        |
| TNKPub              | 7.25.19         | 1.25         |
| Unity Ads           | 4.22.0          | 4.16.5       |
| Verve               | 3.8.1           | -            |

> 기존 gms SDK 사용중인 퍼블리셔는 admob 혹은 max 어댑터 사용 시 25버전으로 마이그레이션 필요 [(관련 문서)](https://developers.google.com/admob/android/migration?hl=en)
> - gms 23 버전: 애디스콥 `4.1.0`~`4.3.2`
> - gms 24 버전: 애디스콥 `4.4.0`~`5.3.1`
> - gms 25 버전: 애디스콥 `5.4.0` 이상

</div>
</details>
<br/>

## Contents
#### [Add the Adiscope package to Your Project](#add-the-adiscope-package-to-your-project-1)
- [Installation](#1-installation)
- [Setup Android](#2-setup-android)
- [Setup iOS](#3-setup-ios)
#### [Adiscope Overview](#adiscope-overview-1)
- [Import](#1-import)
- [AdiscopeFlutterPlugin 생성](#2-adiscopeflutterplugin-생성)
- [Initialize](#3-initialize)
- [사용자 정보 설정](#4-사용자-정보-설정)
- [Offerwall](#5-offerwall)
- [RewardedVideo](#6-rewardedvideo)
- [Interstitial](#7-interstitial)
- [RewardedInterstitial](#8-rewardedinterstitial)
- [Lucky Event](#9-lucky-event)
- [Etc](#10-etc)
#### [웹사이트 필수 등록](#웹사이트-필수-등록-android-전용)
#### [Adiscope Server 연동하기](./docs/reward_callback_info.md)
#### [Privacy Manifest 정책 적용](#privacy-manifest-정책-적용-ios-전용)
#### [iOS 16+ Offerwall 세로 모드 전환 적용 방법(가로모드 전용일 경우)](./docs/apple_orientations.md)
#### [Adiscope Error Information](./docs/error_info.md)
#### etc
- [Sample App 폴더 이동](./example)
- [Releases](./CHANGELOG.md)
- [LICENSE](./LICENSE)
<br/>


## Add the Adiscope package to Your Project
### 1. Installation
#### A. Latest version Installation
```ruby
flutter pub add adiscope_flutter_plugin
```
- 프로젝트의 IDE루트 경로에서 터미널을 열고 위과 같이 실행하여 플러그인을 설치
<br/>

#### B. Specific version Installation
```ruby
flutter pub add adiscope_flutter_plugin:5.6.1
```
- 프로젝트의 IDE루트 경로에서 터미널을 열고 위과 같이 특정 버전을 추가로 실행하여 플러그인을 설치    
<br/><br/><br/>

### 2. Setup Android
#### A. Setup AndroidManifest
```xml
<application>
    <meta-data android:name="adiscope_media_id" android:value="${adiscope_media_id}"/>
    <meta-data android:name="adiscope_media_secret" android:value="${adiscope_media_secret}"/>
    <meta-data android:name="com.google.android.gms.ads.APPLICATION_ID" android:value="${adiscope_admob_id}"/>
</application>
```
- Android 프로젝트의 `AndroidManifest.xml`파일에 다음과 같은 설정
- meta-data 복사해서 변경 없이 추가 (아래 B - 나의 Module Gradle의 변수 값을 참조 함)
<br/>

#### B. Setup Gradle
##### 가. Setup Project Gradle
```gradle
allprojects {
    repositories {
        maven { url 'https://repository.adiscope.com/repository/adiscope/' }
		maven { url "https://artifactory.bidmachine.io/bidmachine" }                                  // max 연동 시 추가
		maven { url "https://maven.ogury.co" }                                                        // max 연동 시 추가
        maven { url "https://dl-maven-android.mintegral.com/repository/mbridge_android_sdk_oversea" } // max 연동 시 추가
        maven { url "https://repo.pubmatic.com/artifactory/public-repos" }                            // max 연동 시 추가
        maven { url "https://verve.jfrog.io/artifactory/verve-gradle-release" }                       // max 연동 시 추가
        maven { url "https://artifact.bytedance.com/repository/pangle" }                              // max 혹은 pangle 연동 시 추가
        maven { url 'https://cboost.jfrog.io/artifactory/chartboost-ads/' }                           // chartboost 연동 시 추가
        maven { url "https://repository.tnkad.net:8443/repository/public/" }                          // tnkpub 연동 시 추가
    }
}
```
- Adiscope SDK는 Maven Central에 배포
- 프로젝트 파일 내에 {projectroot}/android/build.gradle 파일에 `maven` 추가
- max를 연동 시 5개를 추가하고, chartboost를 연동 시 1개를 추가
<br/>

##### 나. Setup Module Gradle
```gradle
android {
    defaultConfig {
        manifestPlaceholders = [
                adiscope_media_id    : "media id 기입 필요",
                adiscope_media_secret: "media secret 기입 필요",
                adiscope_sub_domain  : "sub domain 기입 필요",		// 옵션값 (오퍼월 상세페이지 이동 기능, 필요시 담당자 전달 예정)
                adiscope_admob_id    : "admob_app_id 기입 필요"           // Admob 사용 시 필요
        ]
    }
}
dependencies {
    implementation platform("com.nps.adiscope:adiscope-bom:5.6.1")
    implementation 'com.nps.adiscope:adiscopeCore'
    implementation 'com.nps.adiscope:adiscopeAndroid'
    implementation 'com.nps.adiscope:adiscopeLuckyEvent'
    implementation 'com.nps.adiscope:adapter.admob'             // admob
    implementation 'com.nps.adiscope:adapter.max'               // max
    implementation 'com.nps.adiscope:adapter.chartboost'        // chartboost
    implementation "com.nps.adiscope:adapter.pangle"            // pangle
    implementation 'com.nps.adiscope:adapter.vungle'            // vungle
    implementation "com.nps.adiscope:adapter.tnkpub"            // tnkpub
}
```
- 애디스콥 측에 media_id 와 media_secret, sub_domain 문의!
- adiscope_media_id: 매체 아이디
- adiscope_media_secret: 매체 시크릿키
- adiscope_sub_domain: 옵션값 (오퍼월 상세페이지 이동 기능, 필요시 담당자 전달 예정)
- adiscope_admob_id: admob을 접속 하기 위한 키
- 프로젝트 파일 내에 {projectroot}/android/app/build.gradle 파일에 `manifestPlaceholders`, `implementation` 추가
- Third Party 네트워크사들을 확인 후 필요한 네트워크사들만 추가
- 특정 버전의 adapter들 버전을 확인 방법
  - `Releases`에서 `Source Code` 파일 다운로드 후 `README.md` 파일 확인
- Adapter Version이 상이할 경우 Initialize시 Log를 통해 확인 가능<br/>
![adapter version checker log](https://github.com/user-attachments/assets/286e83f0-8b63-4e3f-bb09-ad86e15df83c)<br/>    
<br/><br/><br/>

### 3. Setup iOS
#### A. Setup Podfile
```ruby
target 'Runner' do
  use_frameworks!
  use_modular_headers!
  pod 'AdiscopeLuckyEvent', '5.4.0'
  pod 'AdiscopeMediaAdManager', '5.6.0'
  pod 'AdiscopeMediaAdMob', '5.6.0'
  pod 'AdiscopeMediaChartBoost', '5.4.0'
  pod 'AdiscopeMediaPangle', '5.5.0'
  pod 'AdiscopeMediaTnkPub', '5.6.0'
  pod 'AdiscopeMediaVungle', '5.4.0'
  pod 'AdiscopeMediaMax', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterAdManager', '5.6.0'
  pod 'AdiscopeMediaMaxAdapterAdMob', '5.6.0'
  pod 'AdiscopeMediaMaxAdapterBidMachine', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterBigo', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterChartBoost', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterDTExchange', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterFan', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterInMobi', '5.6.0'
  pod 'AdiscopeMediaMaxAdapterIronSource', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterLine', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterMobVista', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterMoloco', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterOgury', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterPangle', '5.5.0'
  pod 'AdiscopeMediaMaxAdapterPubMatic', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterUnityAds', '5.4.0'
  pod 'AdiscopeMediaMaxAdapterVungle', '5.4.0'
end
```
- 프로젝트 파일 내에 {projectroot}/ios/Podfile 파일에 `pod` 추가
- Third Party 네트워크사들을 확인 후 필요한 네트워크사들만 추가
- Adapter Version이 상이할 경우 Initialize시 Xcode Log를 통해 확인 가능<br/>
![AdapterChecked](https://github.com/user-attachments/assets/c0c4e33f-d535-45fb-8115-115e57c70522)<br/>
<br/>

#### B. Setup Plist
- 프로젝트 파일 내에 {projectroot}/ios/Runner/Info.plist 파일에 추가

##### 가. [필수] AdiscopeMediaId, AdiscopeMediaSecret 추가
```xml
<key>AdiscopeMediaId</key>
<string>{media id 기입 필요}</string>
<key>AdiscopeMediaSecret</key>
<string>{media secret 기입 필요}</string>
```
<br/>

##### 나. [필수] App Tracking Permission 추가
```xml
<key>NSUserTrackingUsageDescription</key>
<string></string>
```
- ex : Some ad content may require access to the user tracking.
<br/>

##### 다. [필수] SKAdNetwork 추가 ([Download](https://github.com/adiscope/Adiscope-iOS-Sample/releases/download/3.8.0/AdiscopeSkAdNetworks.plist))
```xml
<dict>
    <key>SKAdNetworkItems</key>
    <array>
	<dict>
	    <key>SKAdNetworkIdentifier</key>
	    <string></string>
	</dict>
    </array>
</dict>
```
- SKAdNetwork Download File 내용 추가 ([Download](https://github.com/adiscope/Adiscope-iOS-Sample/releases/download/3.8.0/AdiscopeSkAdNetworks.plist))
- 2026년 3월 9일에 마지막으로 파일 내용 추가
<br/>

##### 라. (선택) liftoff 사용 시 AdNetworkIdentifiers 추가 ([Download](https://github.com/adiscope/Adiscope-iOS-Sample/releases/download/3.8.0/AdiscopeAdNetworks.plist))
```xml
<dict>
    <key>AdNetworkIdentifiers</key>
    <array>
	    <string></string>
    </array>
</dict>
```
- SKAdNetwork Download File 내용 추가 ([Download](https://github.com/adiscope/Adiscope-iOS-Sample/releases/download/3.8.0/AdiscopeAdNetworks.plist))
- 2026년 3월 9일에 마지막으로 파일 내용 추가
<br/>

##### 마. (선택) Admob, Max의 Admob 사용 시 추가
```xml
<key>GADIsAdManagerApp</key>
<true/>
<key>GADApplicationIdentifier</key>
<string>{admob_app_id 기입 필요}</string>
```
- "GADIsAdManagerApp" 설정 및 "GADApplicationIdentifier"의 Key 설정
<br/><br/><br/><br/>

## Adiscope Overview
### 1. Import
```dart
import 'package:adiscope_flutter_plugin/adiscope_flutter_plugin.dart';
```
- Adiscope을 사용하기 위해서 추가    
<br/><br/><br/>

### 2. AdiscopeFlutterPlugin 생성
```dart
final _adiscopeFlutterPlugin = AdiscopeFlutterPlugin();
```
- Adiscope을 사용하기 위해서 추가    
<br/><br/><br/>

### 3. Initialize
#### A. Code에서 Media 없이 Initialize 방법
```dart
Future<void> initialize() async {
    bool result = await _adiscopeFlutterPlugin.initialize() ?? false;
    if (result) {
        // Initialize Call Back
    } else {
        // Initialize Fail
    }
}
```
- Android는 [AndroidManifest](#a-setup-androidmanifest) 파일과 [Module Gradle](#나-setup-module-gradle) 파일 세팅 필요
- iOS는 [Plist](#가-adiscopemediaid-adiscopemediasecret-추가) 파일 세팅 필요
- App 실행 시 1회 설정 권장
- Initialize에 실패(`result = false`)한 경우 Initialize를 다시 호출하여 재시도할 수 있음
- Adiscope에서는 Google Play 가족 정책을 준수해야 함 (Android 전용 - [Adiscope Google Play 가족 정책 확인](./docs/familiespolicy.md))
  - ⚠️ 정책 미준수시 광고에 제한이 생김 (광고 물량 축소 및 오퍼월 진입 불가)
<br/>

#### B. Code에서 직접 Media 넣어서 Initialize 방법
```dart
Future<void> initialize() async {
    var mediaId = "";        // 관리자를 통해 발급
    var mediaSecret = "";    // 관리자를 통해 발급
    var callbackTag = "";    // 관리자를 통해 발급, 기본 ""
    var childYN = "";        // 어린이 여부를 설정 해주는 값(Google GMA에 세팅)
    bool result = await _adiscopeFlutterPlugin.initialize(mediaId, mediaSecret, callbackTag, childYN) ?? false;
    if (result) {
        // Initialize Call Back
    } else {
        // Initialize Fail
    }
}
```
- App 실행 시 1회 설정 권장
- Initialize에 실패(`result = false`)한 경우 Initialize를 다시 호출하여 재시도할 수 있음
- Adiscope에서는 Google Play 가족 정책을 준수해야 함 (Android 전용 - [Adiscope Google Play 가족 정책 확인](./docs/familiespolicy.md))
  - ⚠️ 정책 미준수시 광고에 제한이 생김 (광고 물량 축소 및 오퍼월 진입 불가)
<br/>

#### C. Initialize 호출 동작 (Android 전용)
- SDK 5.5.0 이상에서는 Initialize 여부와 관계없이 Callback 등록(`AdiscopeListener.setup...Listener`)을 Initialize 호출 전에 처리할 수 있음
  - 기존과 같이 Initialize 성공 후 Callback을 등록하는 방식도 그대로 사용 가능
- Initialize 전에 광고 Load/Show를 호출하면 각 광고의 FailedToLoad/FailedToShow callback으로 `NOT_INITIALIZED`(14)가 전달됨 ([AdiscopeError 참고](./docs/error_info.md))
- Initialize가 진행 중일 때 Initialize를 다시 호출하면 마지막으로 전달한 callback으로 교체되며, callback은 1회만 호출됨
- 이미 Initialize된 상태에서 Initialize를 호출하면 즉시 `true`가 전달됨
<br/><br/><br/>

### 4. 사용자 정보 설정
```dart
Future<void> setUserIdChild() async {
    int? userAge = null; // 매체에서 수집하고 있는 유저의 만 나이
    int userType; // none: 0, adult: 1, child: 2
    if (userAge == null) {
        userType = 0; // 나이를 알 수 없음
    } else if (userAge < 13) {
        userType = 2; // 만 13세 미만: 반드시 Child 설정 필요
    } else {
        userType = 1; // 만 13세 이상
    }
    var userId = ""; // set unique user id to identify the user in reward information
    bool result = await _adiscopeFlutterPlugin.setUserIdChild(userId, userType) ?? false;
}
```
- ⚠️ `Offerwall`, `RewardedVideo`, `Interstitial`, `RewardedInterstitial`를 사용하기 위해 유저 식별값과 유저 타입을 필수 설정
- SDK 초기화 이전 또는 광고 로드 전에 호출되어야 함 (Initialize 호출 전 설정 권장)
- userId: 64자까지 설정 가능
- userType: None(0), Adult(1), Child(2)
- (Android 전용) 만 13세 미만 유저는 Google Play 가족 정책 준수를 위해 **반드시 `Child(2)`로 설정**해야 함 ([Adiscope Google Play 가족 정책 확인](./docs/familiespolicy.md))
  - 만 13세 이상 매체는 모두 성인으로 판단하므로 `None(0)`으로 두어도 정책 및 광고 동작에 문제 없음
  - 어린이 대상 매체에서 `None(0)`으로 설정하면 값이 없으므로 보수적으로 어린이로 판단함
<br/><br/><br/>

### 5. Offerwall
#### A. Show
```dart
Future<void> showOfferwall() async {
    var unitId = "";        // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.showOfferwall(unitId) ?? false;
}
```
- 광고 유닛명은 반드시 대문자로 전달해야 함
- `Show`가 실행되면 (return값이 True일 경우) `onOfferwallAdOpened`와 `onOfferwallAdFailedToShow` 중 하나가 항상 호출되고, `onOfferwallAdOpened`가 호출되었다면 이후 `onOfferwallAdClosed`가 항상 호출
- (Android 전용) Initialize 전 호출 시 `false`를 반환하며 `onOfferwallAdFailedToShow`로 `NOT_INITIALIZED`(14) 전달
<br/>

#### B. Show With Placement
```dart
Future<void> showOfferwallWithPlacement() async {
    var unitId = "";        // 관리자를 통해 발급
    var placement = "";     // 오퍼월을 노출하는 위치 구분값 (영문 대소문자·숫자)
    bool result = await _adiscopeFlutterPlugin.showOfferwallWithPlacement(unitId, placement) ?? false;
}

Future<void> showOfferwallDetailWithPlacement() async {
    var unitId = "";        // 관리자를 통해 발급
    var itemId = "";        // 상세페이지로 이동할 아이템 ID
    var placement = "";     // 오퍼월을 노출하는 위치 구분값 (영문 대소문자·숫자)
    bool result = await _adiscopeFlutterPlugin.showOfferwallDetailWithPlacement(unitId, itemId, placement) ?? false;
}

Future<void> showOfferwallDetailFromUrlWithPlacement() async {
    var url = "";           // 오퍼월 상세페이지 URL
    var placement = "";     // 오퍼월을 노출하는 위치 구분값 (영문 대소문자·숫자)
    bool result = await _adiscopeFlutterPlugin.showOfferwallDetailFromUrlWithPlacement(url, placement) ?? false;
}
```
- 5.6.0 이상에서 사용 가능하며, 오퍼월 V2에서만 placement가 적용됨
- 오퍼월 V1 매체는 전달한 placement를 사용하지 않고 placement 없는 Show와 동일하게 동작
- placement는 영문 대소문자·숫자만 사용 가능하며, 그 외 문자가 있으면 `onOfferwallAdFailedToShow`로 `INVALID_REQUEST`(4) 전달 (Android는 `false` 반환)
- placement를 빈 값으로 전달하면 placement 미지정으로 처리
- Callback은 [Show](#a-show)와 동일
<br/>

#### C. Callbacks
```dart
AdiscopeListener.setupOfferwallListener(
    onOfferwallAdOpened: (unitId) {
    },
    onOfferwallAdClosed: (unitId) {
    },
    onOfferwallAdFailedToShow: (unitId, errorCode, errorDescription, errorXB3TraceID) {
    }
);
```
- [Initialize](#3-initialize)를 실행 해야 Callbacks 호출
  - (Android 전용) SDK 5.5.0 이상에서는 Initialize 전에 Callback 등록 가능하며, Initialize 전 Load/Show 호출 시 fail callback으로 `NOT_INITIALIZED`(14) 전달 ([Initialize 호출 동작](#c-initialize-호출-동작-android-전용))
- Show 성공 시 `onOfferwallAdOpened`, `onOfferwallAdClosed` callback이 순차적으로 호출
- `onOfferwallAdFailedToShow`시 [AdiscopeError 참고](./docs/error_info.md) 
<br/><br/><br/>

### 6. RewardedVideo
#### A. Load
```dart
Future<void> rewardedVideoLoad() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.rewardedVideoLoad(unitId) ?? false;
}
```
- 해당 유닛에 속한 ad 네크워크들의 광고를 Load
- 광고 유닛명은 반드시 대문자로 전달해야 함
- `onRewardedVideoAdLoaded` callback이 호출되면 Load가 완료
- `Load`가 실행되면 `onRewardedVideoAdLoaded` 와 `onRewardedVideoAdFailedToLoad` 중 하나의 callback은 항상 호출
- Rewarded Video Ad의 `Load`와 `Show`는 pair로 호출
- Load를 한 후 Show를 하고, 광고를 Show한 후에는 다시 Load를 하여 다음 번 Show를 준비
- Load & Show 후 다시 Load를 하려 할 때 Load 는 Show 이후 언제든 호출가능
  - 광고가 Show되는 동안 다음 광고를 Load를 할 수도 있지만 이는 사용하는 mediation ad network company의 종류에 따라 달라질 수 있으므로 항상 보장되는 동작은 아님
- Show의 callback 인 `onRewardedVideoAdClosed`에서 다시 Load를 하는 것을 권장 
  - Abusing 방지를 위해 Rewarded Video Ad를 연속으로 보여주는 것을 제한하여 한번 광고를 보고 나면 일정 시간이 지난 후에 다시 Show를 할 수 있도로록 Admin page에서 서비스 설정 가능
- Load 동작 수행 중에 Load를 여러 번 호출할 수 없음
- (**Optional**) Load의 시간이 필요해 ProgressBar 노출 추천
- (Android 전용) Initialize 전 호출 시 `onRewardedVideoAdFailedToLoad`로 `NOT_INITIALIZED`(14) 전달
<br/>

#### B. IsLoaded
```dart
Future<void> rewardedVideoIsLoad() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.rewardedVideoIsLoad(unitId) ?? false;
    if (result) {
        // show ad here
    } else {
        // do something else
    }
}
```
- 광고가 Load 되었는지 상태를 확인
- 광고 유닛명은 반드시 대문자로 전달해야 함
<br/>

#### C. Show
```dart
Future<void> rewardedVideoShow() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.rewardedVideoIsLoad(unitId) ?? false;
    if (result) {
        bool resultShow = await _adiscopeFlutterPlugin.rewardedVideoShow() ?? false;
        if (resultShow) {
            // Success
        } else {
            // This Show request is duplicated (Android: or not initialized)
        }
    } else {
        // ad is not loaded
    }
}
```
- 마지막으로 Load된 광고를 사용자에게 보여줌
- Show 호출 후에는 다시 Load를 호출 할 수 있음
- Show method는 중복하여 호출 할 수 없음
- `Show`가 실행되면 (return값이 True일 경우) `onRewardedVideoAdOpened`와 `onRewardedVideoAdFailedToShow` 중 하나가 항상 호출되고, `onRewardedVideoAdOpened`가 호출되었다면 이후 `onRewardedVideoAdClosed`가 항상 호출
- Rewarded Video Ad의 `Load`와 `Show`는 pair로 호출
    - Load를 한 후 Show를 하고, 광고를 Show한 후에는 다시 Load를 하여 다음번 Show를 준비
- (Android 전용) Initialize 전 호출 시 `false`를 반환하며 `onRewardedVideoAdFailedToShow`로 `NOT_INITIALIZED`(14) 전달
<br/>

#### D. Callback Reward
```dart
AdiscopeListener.setupRewardedVideoListener(
    onRewarded: (unitId, currencyUnit, amount) {
	// unitId - 해당 rewarded video ad의 unitId (rewardedVideoShow 시 입력한 값)
    	// currencyUnit - 보상 type
    	// amount - 보상의 양
    },
);
```
- [Initialize](#3-initialize)를 실행 해야 Callbacks 호출
  - (Android 전용) SDK 5.5.0 이상에서는 Initialize 전에 Callback 등록 가능하며, Initialize 전 Load/Show 호출 시 fail callback으로 `NOT_INITIALIZED`(14) 전달 ([Initialize 호출 동작](#c-initialize-호출-동작-android-전용))
- 보상이 주어져야 할 경우 `onRewarded`가 호출되며 그 parameter로 관련 정보가 전달
- 이 보상 정보를 바탕으로 게임 내에서 보상을 지급
- `onRewarded`는 보통 `onRewardedVideoAdOpened` 와 `onRewardedVideoAdClosed` 사이에 호출되는 경우가 많으나 광고 System의 상황에 따라 달라 질 수 있음
- `onRewarded`가 호출되지 않는 경우도 존재할 수 있음(Reward 설정을 Server-to-server로 하였다면, Video 시청 후에는 `OnRewarded`가 호출되지 않음)
- Reward 정보는 abusing 방지를 위해서 Server-to-server 방식으로 전달 받는 것을 권장
- Server-to-server 방식을 선택하더라도 보상이 전달 될 시에는 `onRewarded`가 호출
  - 이때는 Server를 통해 전달받은 정보를 기준으로 처리하고, `onRewarded`를 통해 전달받은 정보는 검증용으로 사용하거나 무시하도록 함
<br/>

#### D. Callback Others
```dart
AdiscopeListener.setupRewardedVideoListener(
    onRewardedVideoAdLoaded: (unitId) {
    },
    onRewardedVideoAdFailedToLoad: (unitId, errorCode, errorDescription, errorXB3TraceID) {
    },
    onRewardedVideoAdOpened: (unitId) {
    },
    onRewardedVideoAdClosed: (unitId) {
    },
    onRewardedVideoAdFailedToShow: (unitId, errorCode, errorDescription, errorXB3TraceID) {
    }
);
```
- [Initialize](#3-initialize)를 실행 해야 Callbacks 호출
  - (Android 전용) SDK 5.5.0 이상에서는 Initialize 전에 Callback 등록 가능하며, Initialize 전 Load/Show 호출 시 fail callback으로 `NOT_INITIALIZED`(14) 전달 ([Initialize 호출 동작](#c-initialize-호출-동작-android-전용))
- `Load` 성공 시 `onRewardedVideoAdLoaded`, 실패 시 `onRewardedVideoAdFailedToLoad`가 호출
- `Show` 성공 시 `onRewardedVideoAdOpened`, `onRewardedVideoAdClosed`가 순차적으로 호출되고, 실패시 `onRewardedVideoAdFailedToShow`가 호출
- `onRewardedVideoAdFailedToLoad`, `onRewardedVideoAdFailedToShow`시 [AdiscopeError 참고](./docs/error_info.md) 
<br/><br/><br/>

### 7. Interstitial
#### A. Load
```dart
Future<void> interstitialLoad() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.interstitialLoad(unitId) ?? false;
}
```
- 해당 유닛에 속한 ad 네크워크들의 광고를 Load
- 광고 유닛명은 반드시 대문자로 전달해야 함
- `onInterstitialAdLoaded` callback이 호출되면 Load가 완료
- Interstitial의 `Load`와 `Show`는 pair로 호출
- Load를 한 후 Show를 하고, 광고를 Show한 후에는 다시 Load를 하여 다음 번 Show를 준비
- 광고가 Show되는 동안 다음 광고를 load를 할 수도 있지만 이는 사용하는 mediation ad network company의 종류에 따라 달라질 수 있으므로 항상 보장되는 동작은 아님
- Load 동작 수행 중에 Load를 여러 번 호출할 수 없음
- (**Optional**) Load의 시간이 필요해 ProgressBar 노출 추천
- (Android 전용) Initialize 전 호출 시 `onInterstitialAdFailedToLoad`로 `NOT_INITIALIZED`(14) 전달
<br/>

#### B. IsLoaded
```dart
Future<void> interstitialIsLoad() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.interstitialIsLoad(unitId) ?? false;
    if (result) {
        // show ad here
    } else {
        // do something else
    }
}
```
- 광고가 Load 되었는지 상태를 확인
- 광고 유닛명은 반드시 대문자로 전달해야 함
<br/>

#### C. Show
```dart
Future<void> interstitialShow() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.interstitialIsLoad(unitId) ?? false;
    if (result) {
        bool resultShow = await _adiscopeFlutterPlugin.interstitialShow() ?? false;
        if (interstitialAd.Show()) {
            // Success
        } else {
            // This Show request is duplicated (Android: or not initialized)
        }
    } else {
        // ad is not loaded
    }
}
```
- 마지막으로 Load된 광고를 사용자에게 보여줌
- Show 호출 후에는 다시 Load를 호출 할 수 있음
- Show method는 중복하여 호출 할 수 없음
- `Show`가 실행되면 (return값이 True일 경우) `onInterstitialAdLoaded`와 `onInterstitialAdFailedToLoad` 중 하나가 항상 호출되고, `onInterstitialAdOpened`가 호출되었다면 이후 `onInterstitialAdClosed`가 항상 호출
- Rewarded Video Ad의 `Load`와 `Show`는 pair로 호출
    - Load를 한 후 Show를 하고, 광고를 Show한 후에는 다시 Load를 하여 다음번 Show를 준비
- (Android 전용) Initialize 전 호출 시 `false`를 반환하며 `onInterstitialAdFailedToShow`로 `NOT_INITIALIZED`(14) 전달
<br/>

#### D. Callback
```dart
AdiscopeListener.setupInterstitialListener(
    onInterstitialAdLoaded: (unitId) {
    },
    onInterstitialAdFailedToLoad: (unitId, errorCode, errorDescription, errorXB3TraceID) {
    },
    onInterstitialAdOpened: (unitId) {
    },
    onInterstitialAdClosed: (unitId) {
    },
    onInterstitialAdFailedToShow: (unitId, errorCode, errorDescription, errorXB3TraceID) {
    }
);
```
- [Initialize](#3-initialize)를 실행 해야 Callbacks 호출
  - (Android 전용) SDK 5.5.0 이상에서는 Initialize 전에 Callback 등록 가능하며, Initialize 전 Load/Show 호출 시 fail callback으로 `NOT_INITIALIZED`(14) 전달 ([Initialize 호출 동작](#c-initialize-호출-동작-android-전용))
- `Load` 성공 시 `onInterstitialAdLoaded`, 실패 시 `onInterstitialAdFailedToLoad`가 호출
- `Show` 성공 시 `onInterstitialAdOpened`, `onInterstitialAdClosed`가 순차적으로 호출되고, 실패 시 `onInterstitialAdFailedToShow`가 호출 
- `onInterstitialAdFailedToLoad`, `onInterstitialAdFailedToShow`시 [AdiscopeError 참고](./docs/error_info.md) 
<br/><br/><br/>

### 8. RewardedInterstitial
#### A. Load
```dart
Future<void> loadRewardedInterstitial() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.loadRewardedInterstitial(unitId) ?? false;
}
```
- 해당 유닛에 속한 ad 네트워크들의 광고를 Load
- 광고 유닛명은 반드시 대문자로 전달해야 함
- `Load`가 실행되면 `onRewardedInterstitialAdLoaded` 와 `onRewardedInterstitialAdFailedToLoad` 중 하나의 callback은 항상 호출
- (Android 전용) Initialize 전 호출 시 `onRewardedInterstitialAdFailedToLoad`로 `NOT_INITIALIZED`(14) 전달
<br/>

#### B. PreLoadAll
```dart
Future<void> preLoadAllRewardedInterstitial() async {
    bool result = await _adiscopeFlutterPlugin.preLoadAllRewardedInterstitial() ?? false;
}
```
- 관리자가 설정된 활성화된 모든 유닛들을 Load 진행
- `Load`가 실행되면 `onRewardedInterstitialAdLoaded` 와 `onRewardedInterstitialAdFailedToLoad` 중 하나의 callback은 항상 호출
<br/>

#### C. Unit 지정 PreLoad
```dart
Future<void> preLoadRewardedInterstitial() async {
    var unitIds = List<String>.empty(growable : true);
    unitIds.add(unitId1);
    unitIds.add(unitId2);
    bool result = await _adiscopeFlutterPlugin.preLoadRewardedInterstitial(unitIds) ?? false;
}
```
- 입력된 유닛들을 Load 진행
- 광고 유닛명은 반드시 대문자로 전달해야 함
- `Load`가 실행되면 `onRewardedInterstitialAdLoaded` 와 `onRewardedInterstitialAdFailedToLoad` 중 하나의 callback은 항상 호출
<br/>

#### D. IsLoaded
```dart
Future<void> rewardedInterstitialIsLoad() async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.rewardedInterstitialIsLoad(unitId) ?? false;
    if (result) {
        // show ad here
    } else {
        // do something else
    }
}
```
- 광고가 Load 되었는지 상태를 확인
- 광고 유닛명은 반드시 대문자로 전달해야 함
<br/>

#### E. Show
```dart
Future<void> showRewardedInterstitial(String unitId) async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.showRewardedInterstitial(unitId) ?? false;
}
```
- 해당 유닛이 Load되어 있으면 해당 광고를 사용자에게 바로 보여줌
- 광고 유닛명은 반드시 대문자로 전달해야 함
- show method는 중복하여 호출 할 수 없음
- `showRewardedInterstitial`가 실행되면 (return값이 True일 경우) `onRewardedInterstitialAdSkip`와 `onRewardedInterstitialAdOpened`와 `onRewardedInterstitialAdFailedToShow` 중 하나가 항상 호출되고, `onRewardedInterstitialAdOpened`가 호출되었다면 이후 `onRewardedInterstitialAdClosed`가 항상 호출
- (Android 전용) Initialize 전 호출 시 `onRewardedInterstitialAdFailedToShow`로 `NOT_INITIALIZED`(14) 전달
- `onRewardedInterstitialAdClosed`와 `onRewardedInterstitialAdFailedToShow`가 호출 되면 내부에서 해당 유닛을 자동 Load 시킴
<br/>

#### F. Show With Popup
```dart
Future<void> showWithPopupRewardedInterstitial(String unitId) async {
    var unitId = "";      // 관리자를 통해 발급
    bool result = await _adiscopeFlutterPlugin.showWithPopupRewardedInterstitial(unitId) ?? false;
}
```
- 해당 유닛이 Load되어 있으면 안내 팝업을 보여 준 뒤 해당 광고를 사용자에게 보여줌
- 광고 유닛명은 반드시 대문자로 전달해야 함
- show method는 중복하여 호출 할 수 없음
- `showWithPopupRewardedInterstitial`가 실행되면 (return값이 True일 경우) `onRewardedInterstitialAdSkip`와 `onRewardedInterstitialAdOpened`와 `onRewardedInterstitialAdFailedToShow` 중 하나가 항상 호출되고, `onRewardedInterstitialAdOpened`가 호출되었다면 이후 `onRewardedInterstitialAdClosed`가 항상 호출
- (Android 전용) Initialize 전 호출 시 `onRewardedInterstitialAdFailedToShow`로 `NOT_INITIALIZED`(14) 전달
- `onRewardedInterstitialAdClosed`와 `onRewardedInterstitialAdFailedToShow`가 호출 되면 내부에서 해당 유닛을 자동 Load 시킴
<br/>

#### G. Callbacks Reward
```dart
AdiscopeListener.setupRewardedInterstitialListener(
    onRewardedInterstitialRewarded: (unitId, currencyUnit, amount) {
	// unitId - 해당 rewarded video ad의 unitId (ShowRewardedInterstitial 시 입력한 값)
    	// currencyUnit - 보상 type
    	// amount - 보상의 양
    },
);
```
- [Initialize](#3-initialize)를 실행 해야 Callbacks 호출
  - (Android 전용) SDK 5.5.0 이상에서는 Initialize 전에 Callback 등록 가능하며, Initialize 전 Load/Show 호출 시 fail callback으로 `NOT_INITIALIZED`(14) 전달 ([Initialize 호출 동작](#c-initialize-호출-동작-android-전용))
- 보상이 주어져야 할 경우 `onRewardedInterstitialRewarded`가 호출되며 그 parameter로 관련 정보가 전달
- 이 보상 정보를 바탕으로 게임 내에서 보상을 지급
- `onRewardedInterstitialRewarded`는 보통 `onRewardedInterstitialAdOpened` 와 `onRewardedInterstitialAdClosed` 사이에 호출되는 경우가 많으나 광고 System의 상황에 따라 달라 질 수 있음
- `onRewardedInterstitialRewarded`가 호출되지 않는 경우도 존재할 수 있음(Reward 설정을 Server-to-server로 하였다면, Video 시청 후에는 `OnRewarded`가 호출되지 않음)
- Reward 정보는 abusing 방지를 위해서 Server-to-server 방식으로 전달 받는 것을 권장
- Server-to-server 방식을 선택하더라도 보상이 전달 될 시에는 `onRewardedInterstitialRewarded`가 호출
  - 이때는 Server를 통해 전달받은 정보를 기준으로 처리하고, `onRewardedInterstitialRewarded`를 통해 전달받은 정보는 검증용으로 사용하거나 무시하도록 함
<br/>

#### H. Callbacks Others
```dart
AdiscopeListener.setupRewardedInterstitialListener(
    onRewardedInterstitialAdLoaded: (unitId) {
    },
    onRewardedInterstitialAdFailedToLoad: (unitId, errorCode, errorDescription, errorXB3TraceID) {
    }
    onRewardedInterstitialAdSkip: (unitId) {
    },
    onRewardedInterstitialAdOpened: (unitId) {
    },
    onRewardedInterstitialAdClosed: (unitId) {
    },
    onRewardedInterstitialAdFailedToShow: (unitId, errorCode, errorDescription, errorXB3TraceID) {
    }
);
```
- [Initialize](#3-initialize)를 실행 해야 Callbacks 호출
  - (Android 전용) SDK 5.5.0 이상에서는 Initialize 전에 Callback 등록 가능하며, Initialize 전 Load/Show 호출 시 fail callback으로 `NOT_INITIALIZED`(14) 전달 ([Initialize 호출 동작](#c-initialize-호출-동작-android-전용))
- Show 성공 후 영상 시청 시 `onRewardedInterstitialAdOpened`, `onRewardedInterstitialAdClosed`가 순차적으로 호출되고, 실패 시 `onRewardedInterstitialAdFailedToShow`가 호출 
- ShowWithPopup 성공 후 Skip 시 `onRewardedInterstitialAdSkip`가 호출. 영상 시청 시 `onRewardedInterstitialAdOpened`, `onRewardedInterstitialAdClosed`가 순차적으로 호출되고, 실패 시 `onRewardedInterstitialAdFailedToShow`가 호출 
- `onRewardedInterstitialAdFailedToShow`시 [AdiscopeError 참고](./docs/error_info.md) 
<br/><br/><br/>

### 9. Lucky Event
#### A. Set Lucky Event
```dart
Future<void> setLuckyEventAppId(String eventId, String pid) async {
    bool result = await _adiscopeFlutterPlugin.setLuckyEventAppId(eventId, pid) ?? false;
}
```
- eventId, pid는 관리자에게 발급 요청
<br/>

#### B. Show Lucky Event
```dart
Future<void> showLuckyEvent() async {
    bool result = await _adiscopeFlutterPlugin.showLuckyEvent() ?? false;
}
```
<br/>

#### C. (선택) WebView interceptor callback
```dart
AdiscopeListener.setupLuckyEventListener(
	luckyEventWebViewNavigated: (url) {
	}
);
```
- Lucky Event WebView에서 발생하는 Scheme URL 정보를 수신, 전달된 URL에 대해 이벤트 처리 용도로 사용 권장
<br/><br/><br/>

### 10. Etc
#### A. Adiscope SDK Version
```dart
Future<void> getSDKVersion() async {
    String result = await _adiscopeFlutterPlugin.getSDKVersion() ?? "";
}
```
- Android와 iOS의 Core SDK Version 확인
<br/>

#### B. Adiscope Network Versions
```dart
Future<void> getNetworkVersions() async {
    String result = await _adiscopeFlutterPlugin.getNetworkVersions() ?? "";
}
```
- Android와 iOS의 Third Party SDK Versions 확인
<br/>

#### C. Set Rewarded Check Param
```dart
Future<void> setRewardedCheckParam(String param) async {
    await _adiscopeFlutterPlugin.setRewardedCheckParam(param);
}
```
- Rewarded callback 시 parameters을 추가
- 해당 정보는 Rewarded 지급 등에 있어 구분하는데 사용 할 수 있음
- 내부 설정 후 사용 가능 ( 담당자에게 요청 부탁 )
- param은 Base64 Encoded(UTF8)를 처리 후 1000자내로 설정
<br/>

#### D. Set Metadata (Android 전용)
```dart
Future<void> setMetadata(String data) async {
    await _adiscopeFlutterPlugin.setMetadata(data);
}
```
- 담당자와 협의된 매체만 사용 (5.6.1 이상)
<br/>

#### E. Volume
```dart
Future<void> setVolumeOff() async {
    bool isOff = true;  // Ad Sound Off
    bool isOff = false; // Ad Sound On (Default)
    await _adiscopeFlutterPlugin.setVolumeOff(isOff);
    if (isOff) {
      pushLog("Ad Sound Off");
    } else {
      pushLog("Ad Sound On");
    }
}
```
- `Admob`, `AppLovin`, `Mintegral`, `Verve` 만 적용 가능 
<br/><br/><br/>

## 웹사이트 필수 등록 (Android 전용)
- 관리자에게 전달받은 `app-ads.txt`를 웹사이트에 등록
> - [app-ads.txt 등록 방법 및 정보](https://github.com/adiscope/Adiscope-Android-Sample/docs/app-ads.txt.md)
<br/><br/>

## Adiscope Server 연동하기
> - [연동하기](./docs/reward_callback_info.md)
<br/><br/>

## Privacy Manifest 정책 적용 (iOS 전용)
- 2024년 5월 1일부터 출시/업데이트 되는 앱에 대해 3rd Party Framework의 개인정보 추가
> - [참고](https://developer.apple.com/videos/play/wwdc2023/10060)
<br/><br/>

## iOS 16+ Offerwall 세로 모드 전환 적용 방법(가로모드 전용일 경우)
> - [적용 방법 확인](./docs/apple_orientations.md)
<br/><br/>

## Adiscope Error Information
> - [Error 정보](./docs/error_info.md)
<br/><br/>

## Adiscope Sample App
> - [Sample App 폴더 이동](./example)
<br/><br/>

## Releases
> - [Releases](./CHANGELOG.md)
<br/><br/>

## LICENSE
> - [LICENSE](./LICENSE)
