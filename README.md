# AdsApp Sample — app mẫu dùng MonetAds

App tham khảo cho cả team: tích hợp đầy đủ library **MonetAds** (`com.libads.monet:monet-flow`) đúng như một app thật — lấy library từ GitHub Packages, không chứa source library.

- Library + hướng dẫn: repo **[dekultug/adsmonet](https://github.com/dekultug/adsmonet)** → `docs/APP_INTEGRATION_GUIDE.md` (dev app), `docs/OWNER_GUIDE.md` (chủ library).
- Package: `com.libads.monet.app`. License của package này đã có sẵn trong `adsconfig.properties`.

---

## Chạy app

1. **Token GitHub** (`read:packages`) trong `C:\Users\<bạn>\.gradle\gradle.properties`:

   ```properties
   gpr.user=<github username>
   gpr.key=<token>
   ```

   Tài khoản phải được thêm làm collaborator của repo `dekultug/adsmonet`.

2. **Firebase**: `app/src/develop/google-services.json` và `app/src/product/google-services.json` phải có client `com.libads.monet.app`.
3. Mở project bằng Android Studio → Sync → chọn build variant **`developDebug`** (id quảng cáo test của Google) → Run.
4. Logcat lọc `MonetAds` → thấy `license OK for com.libads.monet.app`.

Đổi version library: `monet.version` trong [gradle.properties](gradle.properties).

Thử bản library chưa phát hành (chủ library): trong repo `adsmonet` publish vào Maven local, rồi ở đây đặt `monet.useMavenLocal=true` trong `gradle.properties` (hoặc chạy `./gradlew -Pmonet.useMavenLocal=true …`).

Build release cần `keystore.properties` (mẫu [keystore.properties.example](keystore.properties.example)) và file `.jks` trong `keystores/` — cả 2 không commit.

---

## App minh hoạ gì

| Thành phần | File | Minh hoạ |
|-----------|------|---------|
| Ad unit / placement | `app/.../ads/AppAdUnits.kt`, `ads/AppAdPlacements.kt` | 22 unit (inter, app open, native, native full, banner, reward), `FlowAds` cho luồng |
| Cấu hình đầy đủ | `app/.../ads/AppMonetConfig.kt` | `MonetAdsConfig` + `MonetFlowConfig` điền đủ mọi tham số |
| Init | `app/.../presentation/a_config/apprun/AppApplication.kt` | `MonetFlow.init` + Firebase Analytics listener + callback quảng cáo |
| Activity | `app/.../presentation/a_config/apprun/MainActivity.kt` | Kế thừa `MonetFlowActivity`, đủ 9 slot UI, theme app, `appGraph` (Home + Detail) |
| UI luồng | `app/.../presentation/{splash,welcome,language,intro,paywall,uninstall}/` | Mỗi màn chỉ nhận `state` + `actions` |
| Route của app | `app/.../presentation/a_config/route/AppRoutes.kt` | `sealed class AppScreen : Screen` |
| Home demo | `app/.../presentation/home/` | Mỗi nút ads hiện ON/OFF + lý do (`AdsStatus.whyDisabled`); inter, inter → native full, reward, Detail, paywall, đổi ngôn ngữ, gỡ cài đặt, privacy options, restart; native + banner; nút **Ads status** (chỉ bản debug) |
| Detail | `app/.../presentation/detail/DetailScreen.kt` | Màn feature có native + banner |
| Tracking quảng cáo | `app/.../ads/AppAdsCallbacks.kt` | `AdEventListener` |
| Id, token, license | [adsconfig.properties](adsconfig.properties) | Ad unit id debug/live, `adjust_token`, `appsflyer_dev_key`, `test_device_ids`, `monet_license_key` |
| Facebook | `app/src/main/res/values/strings.xml` | `facebook_app_id`, `facebook_client_token` |

Thử từng phần trên máy:
- **Luồng đầu**: cài mới → Splash → Welcome → Language 1–4 → Intro → Paywall → Home.
- **Gỡ cài đặt**: nhấn giữ icon app → **Uninstall** → Confirm → "Vẫn gỡ" (inter) → Reason.
- **Shortcut thêm**: nhấn giữ icon → **Tarot** → Home hiện "Opened from shortcut: tarot".
- **Premium**: Home → Open paywall → mua (tài khoản test) → ad biến mất, Home hiện Premium = Yes.
- **Trạng thái ads**: Home → **Ads status (debug)** → xem từng bước luồng, từng unit, lý do tắt; **Copy** để gửi team.

---

## Remote Config

Nguồn duy nhất: [ads_config.json](ads_config.json). Sửa xong chạy:

```powershell
node tools/build_remote_config.js
```

| File sinh ra | Dùng để |
|--------------|--------|
| `app/src/main/res/xml/remote_config_defaults.xml` | Mặc định trong app |
| `tools/firebase_remote_config_template.json` | Firebase Console → Remote Config → ⋮ → **Publish from a file** |
| `ads_config_editor.html` | Sửa JSON trực quan |

Key Firebase ngoài JSON (vd `force_update`): [tools/remote_config_extra.json](tools/remote_config_extra.json).

---

## Cấu trúc

```
app/                     app Android (com.libads.monet.app)
  src/develop|product/   google-services.json theo flavor
  src/main/.../ads/      ad unit, placement, cấu hình MonetAds / MonetFlow
  src/main/.../presentation/   UI luồng (slot) + Home + Detail
adsconfig.properties     id quảng cáo, token, license
ads_config.json          Remote Config mẫu
tools/                   build_remote_config.js
gradle.properties        monet.version, monet.useMavenLocal
```
