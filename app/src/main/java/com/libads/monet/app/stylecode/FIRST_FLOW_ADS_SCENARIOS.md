# Kịch bản ads luồng đầu (Splash → Welcome → Language → … / Paywall)

Bảng kịch bản để test + đối chiếu khi sửa code. Cơ chế, key và file: xem [SPLASH_ADS_FLOW.md](SPLASH_ADS_FLOW.md).
Mỗi kịch bản: **Điều kiện** (key Remote Config + hành động user) → **Kết quả mong đợi**.
Mặc định nếu không ghi: chưa IAP, có mạng, Inter splash (`switchInterSplashAoaSplash = true`), Native full bật.

## A. Ở Splash

| # | Điều kiện | Kết quả mong đợi |
|---|-----------|------------------|
| KB01 | Native splash tắt | Consent → Inter load + show → đóng → Native full → màn tiếp |
| KB02 | Native splash bật, `switchLoadNativeSplashSequential = true` | Native splash hiện → chờ `timeDelayNativeSplashToShowFullScreen` s → mới bắt đầu load Inter → show → đóng → Native full → màn tiếp |
| KB03 | Như KB02, native splash load fail / quá `timeOutAdsSplash` s | Không chờ delay; Inter vẫn load + show bình thường |
| KB04 | Native splash bật, `switchLoadNativeSplashSequential = false` | Inter load cùng lúc với native splash nhưng CHƯA show; native hiện + delay xong → Inter show ngay → đóng → Native full → màn tiếp |
| KB05 | Như KB04, Inter load fail sớm | Không đi tiếp ngay: chờ native splash xong (hiện + delay / timeout) rồi mới sang màn tiếp, không Native full |
| KB06 | Như KB04, native splash fail | Hết `timeOutAdsSplash` → nhả Inter show (nếu đã load) |
| KB07 | `switchInterSplashAoaSplash = false` | Như KB01–KB06 nhưng dùng AOA splash thay Inter |
| KB08 | `canLoadAndShowNativeFullSplash() = false` | Đóng Inter/AOA → sang màn tiếp luôn |
| KB09 | Native full hiện | Nút tròn đếm `timeCloseNativeFull` → 0 mới thành ✕; Back bị chặn trong lúc đếm; native full load fail → tự đóng, đi tiếp |
| KB10 | Inter/AOA không load kịp timeout (30 s) | Đi tiếp, không Native full, KHÔNG ghi nợ |
| KB11 | Inter/AOA load về sau timeout | Không show đè màn sau, KHÔNG ghi nợ |
| KB12 | Inter/AOA tắt (`canLoadAndShowInter/AoaSplash() = false`) | Không ad full; vẫn chờ native splash (nếu bật) rồi đi tiếp |

## B. Ghi nợ show bù

| # | Điều kiện | Kết quả mong đợi |
|---|-----------|------------------|
| KB13 | User bấm native splash (rời app) đúng lúc Inter/AOA load xong và định show | Show fail do background → GHI NỢ + giữ instance ad; quay lại app → đi tiếp theo bảng C |
| KB14 | User bấm native splash ở chế độ song song lúc Inter đang bị giữ | KHÔNG nợ: quay lại app mới nhả show → Inter show bình thường |
| KB15 | Đã có nợ | Mỗi nợ chỉ bù đúng 1 lần (bù xong / bỏ qua đều xoá nợ) |

## C. Màn sau Splash + chỗ trả nợ

| # | Điều kiện | Kết quả mong đợi |
|---|-----------|------------------|
| KB16 | Lần đầu, `isAlwaysShowWelcome = true`, không nợ | Welcome → loading 2 s → Next → Language1 (không ad) |
| KB17 | Lần đầu, `isAlwaysShowWelcome = true`, có nợ | Welcome → Next → show bù Inter/AOA → đóng → Native full → Language1 |
| KB18 | Lần đầu, `isAlwaysShowWelcome = false`, có nợ | Như KB17 |
| KB19 | Lần đầu, `isAlwaysShowWelcome = false`, không nợ | Bỏ Welcome, vào thẳng Language1 |
| KB20 | Lần sau, chưa IAP, có nợ | Paywall → ✕ (hiện sau `timeShowClosePaywall` s) → show bù → đóng → Native full → Main |
| KB21 | Lần sau, chưa IAP, không nợ | Paywall → ✕ → Main |
| KB22 | Mua / khôi phục thành công ở Paywall (mở từ Splash) | Vào Main, không show bù (đã IAP → tắt ads) |
| KB23 | Đã IAP | Splash không ad → Main |
| KB24 | Mở từ tài liệu / thông báo (`openMainAfterSplash`) | Splash → Main, không bù |
| KB25 | Shortcut "Gỡ cài đặt" | Splash (có ads) → Uninstall, không bù |
| KB25b | Ở Uninstall (mở từ shortcut) bấm Back / Giữ lại app / gợi ý mở màn trong app | Chưa xong luồng đầu (`isFirstApp`) → đi lại từ Language rồi mới tới màn đích; đã xong → vào thẳng Main / màn đích |
| KB26 | Bấm Next (Welcome) / ✕ (Paywall) nhiều lần trong lúc đang show bù | Chỉ show bù + điều hướng 1 lần |
| KB27 | Show bù nhưng instance ad đã bị dùng / hết mạng | Không show, đi tiếp luôn, không Native full |

## D. Liên quan luồng đầu

| # | Điều kiện | Kết quả mong đợi |
|---|-----------|------------------|
| KB28 | Lần mở app đầu tiên, vào Paywall | Không hiện đồng hồ ưu đãi, chưa tính 3 ngày |
| KB29 | Từ lần mở app thứ 2 | Đồng hồ ưu đãi 3 ngày bắt đầu đếm từ lần mở này |

## E. Chưa nối ads (key đã có trong `AppPreference`)

- Language 1–4: `canLoadAndShowNativeLanguage1..4()`.
- Intro 1–4: `canLoadAndShowNativeIntro1..4()`, `canLoadAndShowNativeFullIntro1..4()`, `canShowInterIntro()`, `canShowNativeFullIntro()`.

Khi nối xong thì bổ sung kịch bản vào bảng này.
