## 5.6.1
### Android
- 네트워크 SDK 업데이트
  - mobvista: 17.1.51 → `17.2.31`
  - unityads: 4.16.6 → `4.22.0`
  - tnkpub: 7.25.05 → `7.25.19`
- MAX ironsource 비더 제거
  - 프로젝트 `build.gradle`에서 `https://android-sdk.is.com` maven 주소 삭제 가능

## 5.6.0
### Android
- 오퍼월 V2 가로모드 지원
  - 어드민 화면 방향 설정에 따라 가로/세로모드 적용
- 오퍼월 V2 > placement 함수 추가 (`showOfferwallWithPlacement`, `showOfferwallDetailWithPlacement`, `showOfferwallDetailFromUrlWithPlacement`)
  - placement에 영문 대소문자·숫자 외 문자가 있으면 `INVALID_REQUEST`(4)로 show 실패
- 오퍼월 V2 마이너 버그 수정
- 네트워크 SDK 업데이트
  - vungle: 7.7.3 → `7.7.8`
  - inmobi: 11.2.0 → `11.5.0`
  - ironsource: 9.4.0 → `9.6.0`
  - dt exchange: 8.4.4 → `8.4.7`
  - pubmatic: 4.11.0 → `5.4.1`
### iOS
- 오퍼월 V2 > placement 함수 추가 (`showOfferwallWithPlacement`, `showOfferwallDetailWithPlacement`, `showOfferwallDetailFromUrlWithPlacement`)
  - placement에 영문 대소문자·숫자 외 문자가 있으면 `INVALID_REQUEST`(4)로 show 실패 
- 네트워크 SDK 업데이트
  - admob: 13.2.0 → `13.11.0`
  - inmobi: 11.2.0 → `11.5.0`
  - tnkpub: 1.24 → `1.25`

## 5.5.0
### Android
- 이니셜라이즈 동작 개선
  - 이니셜라이즈 전 getInstance() 호출 시 `null`을 반환하던 동작 개선
    - 광고 객체는 이니셜라이즈 여부와 관계없이 싱글톤으로 반환
    - 신규 에러코드 `NOT_INITIALIZED`(14) 추가 ([Link](https://github.com/adiscope/Adiscope-Unity-UPM/blob/main/docs/error_info.md))
    - 이니셜라이즈 전 load/show 호출 시 fail 콜백 전달 (RV/Inter/RI/Offerwall 공통 적용)
  - 이니셜라이즈 진행 중 중복 호출 시 마지막에 설정한 activity·listener로 교체 후 콜백 1회만 전달
- 오퍼월 V2 버그 수정 및 개선
  - configuration 변경(멀티윈도우·다크모드·언어·글꼴 크기 변경 등)에 의한 액티비티 재생성 케이스의 동작 개선
    - 메인화면에서 configuration 변경 발생하면 `onOfferwallAdClosed` 콜백이 잘못 전달되던 문제 수정
    - 상세화면 랜딩페이지 재이동·팝업 재노출 문제 수정
  - 탑캐러셀 확장형 타입 개선
    - 대형기기·멀티윈도우 환경에서 특정 케이스에 레이아웃 깨짐이 발생하는 현상 수정
    - 터치/스크롤 영역을 전체 영역으로 확대
- 네트워크 SDK 업데이트
  - pangle: 7.9.1.3 → `8.1.0.5`
  - chartboost: 9.11.0 → `9.14.0`
- 버그 수정
### iOS
- 네트워크 버전 Update
  - Pangle : 8.0.0.9 -> `8.2.1.0`

## 5.4.0
### Android
- RI 신규 인터페이스 추가 (`load`, `isLoaded`, `showWithPopup`)
  - 기존 `show()`에서 인트로스크린 제거, 팝업 노출 기능은 `showWithPopup()`으로 분리
  - show fail 혹은 광고 시청 후 내부적으로 같은 유닛을 재로드하는 기능 제거
- 신규 에러코드 `INSUFFICIENT_MEMORY`(13) 추가
- 빌드 환경 최신화
  - AGP: 8.6.1 → 8.11.1
  - Gradle: 8.7 → 8.13
  - Kotlin: 2.0.0 → 2.2.21
  - targetSdk: 35 → 36
  - JDK: 1.8 → 17
- 네트워크 SDK 업데이트
  - admob: 24.8.0 → `25.2.0`
  - applovin: 13.5.1 → `13.6.2`
  - pangle: 7.8.5.2 → `7.9.1.3`
  - vungle: 7.6.3 → `7.7.3`
  - tnkpub: 7.25.03 → `7.25.05`
  - mobvista: 17.0.61 → `17.1.51`
  - inmobi: 11.1.0 → `11.2.0`
  - verve: 3.7.1 → `3.8.1`
  - bidmachine: 3.5.1 → `3.6.1`
  - dt exchange: 8.4.2 → `8.4.4`
  - ogury: 6.2.1 → `6.2.2`
  - moloco: 4.5.0 → `4.8.0`
  - ironsource: 9.2.0 → `9.4.0.0`
  - bigo: 5.6.2 → `5.8.2`
  - line: 2.9.20251028 → `3000.0.1`
- MAX smaato, aps 비더 제거
- 마이너 버그 수정
### iOS
- 오퍼월 UI 개선
- 네트워크 제거
  - APS
- 네트워크 버전 Update
  - AppLovin : 13.5.1 -> `13.6.2`
  - BidMachine : 3.5.1 -> `3.6.1`
  - Bigo : 5.0.0 -> `5.1.2`
  - DT : 8.4.3 -> `8.4.6`
  - Google : 12.14.0 -> `13.2.0`
  - InMobi : 11.0.0 -> `11.2.0`
  - IronSource : 9.2.0.0 -> `9.4.0.0`
  - Liftoff Monetize : 7.6.3 -> `7.7.2`
  - Line : 2.9.20251119 -> `3.0.1`
  - Meta : 6.20.1 -> `6.21.1`
  - Mintegral : 8.0.4 -> `8.1.3`
  - Moloco : 4.2.0 -> `4.5.1`
  - Ogury : 4.2.0 -> `4.5.1`
  - Pangle : 7.8.5.5 -> `8.0.0.9`
  - PubMatic : 4.11.0 -> `5.1.0`
- 버그 수정
## 5.3.1
* 오퍼월 문의하기 팝업 문구 수정
* setUserIdChild() 신규 인터페이스 함수 추가
## 5.2.6
* Lucky Event scheme 처리 수정
## 5.2.5
* Lucky Event 버그 수정
## 5.2.3
* Lucky Event Webview Callback URL 기능 추가
## 5.2.0
#### Android
* RV 신규 네트워크 어댑터 추가 (tnkpub) 및 RV 인하우스 기능 지원
  * tnkpub: `7.25.03`
* MAX Creative Debugger 비활성화
* admob dynamic bid 제거
* MAX 비더 추가 (verve)
  * verve: `5.5.1`
* 네트워크 SDK 버전 업데이트
  * admob: 24.4.0 -> `24.8.0`
  * chartboost: 9.8.3 -> `9.11.0`
  * pangle: 7.7.0.2 -> `7.8.5.2`
  * vungle: 7.5.0 -> `7.6.3`
  * applovin: 13.3.1 -> `13.5.1`
  * facebook: 6.20.0 -> `6.21.0`
  * mintegral: 16.9.71 -> `17.0.61`
  * unityads: 4.15.0 -> `4.16.5`
  * inmobi: 10.8.3 -> `11.1.0`
  * aps: 11.0.1 -> `11.1.1`
  * bidmachine: 3.3.0 -> `3.5.1`
  * dt exchange: 8.3.7 -> `8.4.2`
  * ogury: 6.0.1 -> `6.2.1`
  * moloco: 3.10.0 -> `4.4.0`
  * ironsource: 8.9.1 -> `9.2.0`
  * bigo: 5.5.1 -> `5.6.2`
  * line: 2.9.20250110 -> `2.9.20251028`
  * pubmatic: 4.9.1 -> `4.11.0`
- 버그 수정
#### iOS
* MAX Creative Debugger 비활성화
* admob dynamic bid 제거
* 네트워크 추가
  * Bigo : `5.0.0`
  * Line : `2.9.20251119`
  * PubMatic : `4.11.0`
* 네트워크 버전 Update
  * AppLovin : 13.4.0 -> `13.5.1`
  * APS : 5.3.1 -> `5.3.3`
  * BidMachine : 3.4.0 -> `3.5.1`
  * Chartboost : 9.9.2 -> `9.11.0`
  * DT : 8.3.8 -> `8.4.3`
  * Google : 12.11.0 -> `12.14.0`
  * InMobi : 10.8.6 -> `11.0.0`
  * IronSource : 8.10.0.0 -> `9.2.0.0`
  * Liftoff Monetize : 7.5.2 -> `7.6.3`
  * Mintegral : 7.7.9 -> `8.0.4`
  * Moloco : 3.12.1 -> `4.2.0`
  * Pangle : 7.4.1.1 -> `7.8.5.5`
  * UnityAds : 4.16.1 -> `4.16.5`
* 버그 수정
## 5.0.3
#### Android
* MAX Creative Debugger 비활성화
* 버그 수정
#### iOS
* MAX Creative Debugger 비활성화
* 버그 수정
## 5.0.0
#### Android
* RV 로직 개선
* `adiscopeCore` 모듈에 JNI 기능 추가
* MAX 비더 추가
  * Bigo: `5.5.1`
  * Line: `2.9.20250110`
  * Pubmatic: `4.9.1`
* pangle SDK 업데이트
  - 7.2.0.4 -> `7.7.0.2`
* 버그 수정
#### iOS
* Rewarded Video 개선
* 네트워크 버전 Update
  * AppLovin : 13.1.0 -> `13.4.0`
  * APS : 5.1.0 -> `5.3.1`
  * BidMachine : 3.2.1 -> `3.4.0`
  * Chartboost : 9.8.1 -> `9.9.2`
  * DT : 8.3.5 -> `8.3.8`
  * Google : 12.2.0 -> `12.11.0`
  * InMobi : 10.8.2 -> `10.8.6`
  * IronSource : 8.8.0.0 -> `8.10.0.0`
  * Liftoff Monetize : 7.4.4 -> `7.5.2`
  * Meta : 6.17.1 -> `6.20.1`
  * Mintegral : 7.7.7 -> `7.7.9`
  * Moloco : 3.7.2 -> `3.12.1`
  * Ogury : 5.0.2 -> `5.1.1`
  * Pangle : 6.5.0.9 -> `7.4.1.1`
  * UnityAds : 4.14.0 -> `4.16.1`
* 새로운 팀 ID로 코드 서명이 변경
* 버그 수정
## 4.5.3
#### Android
* MAX 비더 제거 (yandex)
## 4.5.2
#### Android
* 오퍼월 마이너 버그 수정
## 4.5.0
#### Android
* Android 15 정책 대응 - 16KB 메모리 페이지 지원
* MAX 비더 제거 (verve)
* 마이너 이슈 수정
## 4.4.0
#### Android
* compileSdk 업데이트 34 -> `35`
* minSdk 업데이트
  * adiscopeCore: 21 -> `23`
  * adapter.admob: 21 -> `23`
  * adapter.pangle: 19 -> `23`
* 네트워크 SDK 업데이트
  * admob: 23.5.0 -> `24.4.0`
  * applovin: 13.0.1 -> `13.3.1`
  * chartboost: 9.8.2 -> `9.8.3`
  * vungle: 7.4.2 -> `7.5.0`
  * pangle: 6.5.0.4 -> `7.2.0.4`
  * mintegral: 16.9.41 -> `16.9.71`
  * meta: 6.18.0 -> `6.20.0`
  * unityads: 4.13.2 -> `4.15.0`
  * smaato: 22.7.1 -> `22.7.2`
  * verve: 3.3.0 -> `3.6.0`
  * inmobi: 10.7.8 -> `10.8.3`
  * aps: 9.10.4 -> `11.0.1`
  * bidmachine: 3.0.1 -> `3.3.0`
  * dt exchange: 8.3.5 -> `8.3.7`
  * ogury: 5.8.0 -> `6.0.1`
  * moloco: 3.6.1 -> `3.10.0`
  * ironsource: 8.7.0 -> `8.9.1`
  * yandex: 7.9.0 -> `7.13.0`
* 오퍼월 UI 개선
* 버그 수정
#### iOS
* 오퍼월 UI 개선
* 버그 수정
## 4.3.1
#### Android
* 버그 수정
## 4.3.0
#### Android
* 버그 수정 및 성능 개선
* 오퍼월 UI 수정 (edge-to-edge)
#### iOS
* iOS 13.0 이상 사용
* MAX 비더 추가
  * Chartboost : `9.8.1`
  * ironSource : `8.8.0.0`
* 버그 수정
## 4.2.0
#### Android
* 네트워크 SDK 업데이트
  * mobvista: 16.8.61 → `16.9.41`
  * pangle: 6.3.0.4 → `6.5.0.4`
  * verve: 3.1.0 → `3.3.0`
  * unityads: 4.12.4 → `4.13.2`
* MAX 3rd party bidder 추가
  * chartboost: `9.8.2.1`
  * ironsource: `8.7.0.0.0`
  * yandex: `7.9.0.1`
* 버그 수정
#### iOS
* Xcode 16.0 이상 사용 필수
* 네트워크 버전 Update
  * Chartboost : 9.6.0 -> `9.8.1`
  * APS : 4.9.6 -> `5.1.0`
  * AppLovin : 12.4.1 -> `13.1.0` (info.plist 에서 AppLovinSdkKey 제거)
  * BidMachine : 3.0.1 -> `3.2.1`
  * DT : 8.3.1 -> `8.3.5`
  * Meta : 6.15.0 -> `6.17.1`
  * Google : 11.2.0 -> `12.2.0`
  * InMobi : 10.7.5 -> `10.8.2`
  * Liftoff Monetize : 7.4.2 -> `7.4.4`
  * Mintegral : 7.6.1 -> `7.7.7`
  * Moloco : 3.1.1 -> `3.7.2`
  * Ogury : 4.4.2 -> `5.0.2`
  * Pangle : 6.2.0.6 -> `6.5.0.9`
  * UnityAds : 4.12.2 -> `4.14.0`
* 버그 수정
## 4.1.3
* Android
  * 네트워크 SDK 업데이트
    * moloco: 3.3.0.1 → `3.6.1.1`
## 4.1.0
* 공통
  * 오퍼월 개편
  * MAX 비더 추가
    * AdManager : `22.3.0.0(AOS)`, `11.2.0(iOS)`
* Android
  * 네트워크 SDK 업데이트
    * admob: 22.3.0.0 → `23.5.0.0`
    * chartboost: 9.7.0 → `9.8.2`
    * pangle: 6.1.0.9 → `6.3.0.4`
    * vungle: 7.3.2 → `7.4.2`
    * applovin(MAX): 12.3.1 → `13.0.1`
  * AdmobDF 3rd party bidder SDK 업데이트
    * fan: 6.16.0.0 → `6.18.0.0`
    * mobvista: 16.8.31.0 → `16.8.61.0`
    * pangle: 5.6.0.3.0 → `6.1.0.9.0`
    * vungle: 7.3.2.0 → `7.4.2.0`
  * MAX 3rd party bidder SDK 추가 및 업데이트
    * admob: 22.3.0.0 → `23.5.0.0`
    * fan: 6.16.0.2 → `6.18.0.1`
    * mobvista: 16.8.31.0 → `16.8.61.1`
    * pangle: 6.1.0.9.0 → `6.3.0.4.0`
    * vungle: 7.3.2.2 → `7.4.2.1`
    * unityads: 4.6.1.0 → `4.12.4.0`
    * inmobi: 10.7.5.0 → `10.7.8.1`
    * bidmachine: 3.0.0.0 → `3.0.1.2`
    * verve: 3.0.2.0 → `3.1.0.0`
    * smaato: 22.5.0.0 → `22.7.1.1`
    * ogury: 5.6.2.2 → `5.8.0.0`
    * moloco: 3.0.1.0 → `3.3.0.1`
    * aps: 9.10.1.1 -> `9.10.4.0`
    * fyber(DT Exchange): `8.3.5.0`
## 3.10.3
* 공통
  * 버그 수정
## 3.10.1
* Android
  * 버그 수정
## 3.10.0
* 공통
  * Rewarded Video의 초기 Loading 속도 개선 기능 추가
  * 이벤트 페이지 추가
  * 네트워크 제거
    * AppLovin, Fan, MobVista Adapter 제거
  * 버그 수정
* Android
  * compileSdk 업데이트 (33 -> `34`)
* iOS
  * 네트워크 버전 Update
    * Liftoff Monetize : 7.4.0 -> `7.4.2`
  * MAX 비더 추가
    * BidMachine : `3.0.1`
    * Ogury : `4.4.2`
  * Max Bidding 모듈화
## 3.9.2
* Android
  * max UnityAds Bidder SDK 버전 원복 (4.12.2 -> `4.6.1`)
## 3.9.1
* iOS
  * 네트워크 버전 원복
    * Fan : 6.15.2 -> `6.15.0`
## 3.9.0
* 공통
  * Adapter Version Check Log 추가
  * Rewarded Callback 시 지정한 값이 전달 되도록 추가
  * 네트워크 제거
    * UnityAds 제거
  * 버그 수정
* Android
  * 코어 minSdk 변경 (15 → 21)
  * chartboost SDK 업데이트
    * 9.3.1 -> `9.7.0`
  * pangle SDK 업데이트
    * 5.6.0.3 -> `6.1.0.9`
  * AdmobDF 3rd party bidder SDK 업데이트
    * mobvista: 16.5.91.0 -> `16.8.31.0`
    * pangle: 5.6.0.3.0 -> `6.1.0.9.0`
  * MAX 3rd party bidder SDK 업데이트
    * mobvista: 16.5.91.0 -> `16.8.31.0`
    * pangle: 5.6.0.3.0 -> `6.1.0.9.0`
    * unityads: 4.6.1.0 -> `4.12.2.0`
    * inmobi: 10.6.6.0 -> `10.7.5.0`
    * bidmachine: 2.7.0.0 -> `3.0.0.0`
    * verve: 2.20.0.0 -> `3.0.2.0`
* iOS
  * iOS 18 & Xcode 16 support
  * 네트워크 버전 Update
    * Inmobi : 10.7.1 -> `10.7.5`
    * Fan : 6.15.0 -> `6.15.2`
    * UnityAds : 4.10.0 -> `4.12.2`
  * 네트워크 제거
    * BidMachine
    * Ogury
## 3.8.3
* iOS
  * 네트워크 버전 Update
    * Pangle : 6.1.0.5 -> `6.2.0.6`
## 3.8.2
* iOS
  * 네트워크 버전 Update
    * Moloco : 3.0.0 -> `3.1.1`
## 3.8.1
* Android
  * RewardedVideo 버그 수정
* iOS
  * 네트워크 버전 Update
    * Pangle : 5.8.0.7 -> `6.1.0.5`
  * framework 구조에서 xcframework 구조로 변경
## 3.8.0
* 공통
  * 오퍼월 어뷰징 제어 기능 고도화
  * 오퍼월 내 RV 영역 고도화 및 버그 수정
    * 플로팅 버튼 UI/UX 개선
* Android
  * Vungle SDK 업데이트
    * Vungle Adapter: 7.1.0.0 → `7.3.2.0`
    * Admob Adapter: 22.3.0.3 → `22.3.0.4`
    * Admob Mediation Vungle Adapter: 7.1.0.0 -> `7.3.2.0`
    * Max Mediation Vungle Adapter: 7.1.0.0 -> `7.3.2.2`
  * Applovin SDK 업데이트
    * Applovin Adapter: 12.1.0.1 → `12.3.1.0`
    * Max Adapter: 12.1.0.4 → `12.3.1.0`
  * MAX 비더 추가
    * Amazon Publisher Services : `9.10.1.1`
    * BidMachine : `2.7.0.0`
    * DT Exchange : `8.2.7.1`
    * Ogury : `5.6.2.2`
    * Moloco : `3.0.1.0`
  * 버그 수정
* iOS
  * 네트워크 버전 Update
    * Liftoff Monetize : 7.2.2 -> `7.4.0`
  * MAX 비더 추가
    * Amazon Publisher Services : `4.9.6`
    * BidMachine : `2.7.0`
    * DT Exchange : `8.3.1`
    * Ogury : `4.4.0`
    * Moloco : `3.0.0`
## 3.7.0
* Android
  * 오퍼월 내 RewardedVideo 영역 추가
    * 우측 하단의 플로팅 버튼 클릭 시 RV 광고 시청 및 리워드 제공
    * 애디스콥 어드민 설정으로 플로팅 버튼 노출 제어
  * AdmobDF 3rd party bidder 추가 (Vungle, Mobvista)
    * Admob Adapter: 22.3.0.2 -> 22.3.0.3
  * Ironsource 어댑터 미지원
    * 기연동 되어있는 매체의 경우 해당 어댑터의 의존성 제거 필요
  * RV 버그 수정
    * getXb3TraceId()의 NullPointerException 이슈 수정
* iOS
  * 오퍼월에 RewardedVideo 추가
  * Admob Dynamic Floor에 Adapter 추가
    * Liftoff, Meta, Mintegral, Pangle
  * Ironsoure 제거
## 3.6.0
* Flutter officially released
## 0.0.9
* Flutter development testing
## 0.0.8
* Flutter development testing
## 0.0.7
* Flutter development testing
## 0.0.6
* Flutter development testing
## 0.0.5
* Flutter development testing
## 0.0.4
* Flutter development testing
## 0.0.3
* Flutter development testing
## 0.0.2
* Flutter development testing
## 0.0.1
* Flutter development testing
