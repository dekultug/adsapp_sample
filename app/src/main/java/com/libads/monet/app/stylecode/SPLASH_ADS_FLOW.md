# Luồng ads Splash — Native splash, Inter/AOA, Native full, show bù

Bảng kịch bản test từng trường hợp: [FIRST_FLOW_ADS_SCENARIOS.md](FIRST_FLOW_ADS_SCENARIOS.md).

## 1. Key Remote Config (đọc qua `AppPreference`)

| Key | Ý nghĩa |
|-----|---------|
| `canLoadAndShowNativeSplash()` | Có native splash (banner native dưới màn Splash) hay không |
| `switchLoadNativeSplashSequential` | `true` = TUẦN TỰ, `false` = SONG SONG (chỉ có tác dụng khi có native splash) |
| `switchInterSplashAoaSplash` | `true` = dùng Inter splash, `false` = dùng AOA splash |
| `canLoadAndShowInterSplash()` / `canLoadAndShowAoaSplash()` | Có load + show Inter / AOA splash không |
| `canLoadAndShowNativeFullSplash()` | Sau khi đóng Inter/AOA (kể cả ad show bù) có hiện Native full không |
| `timeCloseNativeFull` | Native full đếm ngược N giây (hiện số trong nút tròn) rồi mới hiện ✕; Back cũng chờ hết đếm |
| `timeOutAdsSplash` | Timeout (giây) chờ native splash, tính từ lúc init ad network xong |
| `timeDelayNativeSplashToShowFullScreen` | Native splash hiện xong chờ thêm N giây rồi mới tới Inter/AOA |
| `isAlwaysShowWelcome` | Luồng đầu: `true` = luôn qua Welcome, `false` = chỉ qua Welcome khi có nợ show bù |

## 2. Kịch bản ở Splash (`presentation/splash/SplashScreen.kt`)

```
Không có native splash:
  consent → Inter/AOA (load + show) ─────────────────────────────┐
                                                                  │
TUẦN TỰ (switchLoadNativeSplashSequential = true):                │
  consent → native splash (hiện + delay | timeout)                │
          → Inter/AOA (load + show) ──────────────────────────────┤
                                                                  │
SONG SONG (switchLoadNativeSplashSequential = false):             │
  consent → Inter/AOA load nhưng GIỮ show (holdShow)              │
          ‖ native splash (hiện + delay | timeout)                │
          → nhả show Inter/AOA (releaseShow) ─────────────────────┤
                                                                  ▼
  Inter/AOA xong ──(đã hiện + user đóng && canLoadAndShowNativeFullSplash)──► Native full ──► đi tiếp
                 └─(không hiện / fail / timeout)─────────────────────────────────────────────► đi tiếp
```

- "Native splash xong" = `NativeSplashSection.onReady` (đã hiện + delay, hoặc fail, hoặc timeout). Luôn chờ app ở
  foreground (user bấm native ra ngoài thì quay lại mới chạy tiếp).
- Song song: Inter/AOA có thể xong trước native splash → Splash chờ CẢ 2 (`nativeSplashDone` + `splashAdShown`) rồi mới đi tiếp.
- Native full splash được preload ngay khi Inter/AOA bắt đầu load (`NativeFullSplashState.preload`).

## 3. Show bù (nợ ad splash)

**Khi nào có nợ:** Inter/AOA splash đã load nhưng show FAIL — thường do user bấm native splash nên app đang ở
background lúc ad định show. `InterSplashAdManager` / `OpenSplashAdManager` gọi
`SplashPendingAdController.markShowFailed()` và đã cache sẵn instance ad (`putAd`) để show lại đúng ad đó.

**Đi tiếp sau Splash** (`routeAfterSplash`):

| Trường hợp | Màn tiếp theo | Chỗ trả nợ |
|------------|---------------|-----------|
| Shortcut "Gỡ cài đặt" (`openUninstallAfterSplash`) | Uninstall | Không bù |
| `openMainAfterSplash` (mở từ tài liệu / thông báo) | Main | Không bù |
| Lần đầu (`isFirstApp`) + (`isAlwaysShowWelcome` hoặc có nợ) | Welcome → Language1 | Bấm "Next" ở Welcome |
| Lần đầu + không Welcome | Language1 | — |
| Lần sau, chưa IAP | Paywall (`PAYWALL_SOURCE.SPLASH`) → Main | Đóng Paywall |
| Lần sau, đã IAP | Main | — (không có ads) |

**Trả nợ** = `SplashFallbackAdManager.showIfPending(activity) { shown -> nativeFull.showOrNext(shown, next) }`:
lấy nợ (chỉ bù 1 lần) → show lại instance Inter/AOA đã cache → đóng ad → Native full (nếu được) → `next`.
Không có nợ / tắt ads / đã mua → gọi `next` luôn.

## 4. File nào làm gì

| File | Việc |
|------|------|
| `presentation/splash/SplashScreen.kt` | Điều phối 3 kịch bản ở mục 2 + chọn màn tiếp theo (`routeAfterSplash`) |
| `presentation/splash/NativeSplashSection.kt` | Xin consent + init ad network, hiện native splash, báo `onAdNetworkReady` / `onReady` (có timeout) |
| `common/ads/common/InterSplashAdManager.kt`, `OpenSplashAdManager.kt` | Load + show Inter/AOA splash, `holdShow`/`releaseShow`, báo `onFinished(shown)`, ghi nợ khi show fail |
| `common/ads/common/SplashPendingAdController.kt` | Giữ nợ + instance ad đã load |
| `common/ads/common/SplashFallbackAdManager.kt` | `showIfPending`: trả nợ bằng instance đã cache |
| `presentation/a_config/component/NativeFullSplashState.kt` | Quy tắc "ad đã hiện + key bật → Native full, ngược lại đi tiếp" + preload |
| `presentation/a_config/component/NativeFullSplashDialogCompose.kt` | Dialog toàn màn Native full (đếm ngược `timeCloseNativeFull` rồi hiện ✕, load fail tự đóng) |
| `presentation/welcome/WelcomeScreen.kt` | Màn Welcome của luồng đầu: "Welcome to <tên app>" + ảnh động `WelcomeOrbitArt` (4 icon xoay quanh điện thoại, lớp vector `img_welcome_*` sinh bởi `docs/welcome_assets/gen_welcome_hero.py`); góc trên phải loading 2 s rồi hiện "Next"; bấm Next mới trả nợ |
| `presentation/paywall/PaywallViewModel.kt` + `PaywallScreen.kt` | Nguồn `SPLASH`: đóng → `OpenMainAfterSplashAd` → trả nợ → Main |

## 5. Lưu ý khi sửa

- `onFinished(shown)` của Inter splash chỉ đúng khi `BaseAds.setOpenActivityAfterShowInterstitialAd(false)`
  (Splash bật trong `DisposableEffect`; `SplashFallbackAdManager` tự bật/tắt khi show bù). Nếu để `true`, lib bắn
  onNextAction NGAY trước khi show → Native full sẽ hiện đè dưới Inter.
- Lib bắn `onAdFailedToShow` (ghi nợ) SAU `onNextAction` → route sau Splash phải chọn bên trong `withResumed`,
  không được tính trước.
- Thêm chỗ trả nợ mới: chỉ cần `rememberNativeFullSplashState()` + `SplashFallbackAdManager.showIfPending(...)`
  + `NativeFullSplashDialog(state)` ở cuối `Box` gốc của màn; chặn bấm 2 lần trong lúc đang show bù.
