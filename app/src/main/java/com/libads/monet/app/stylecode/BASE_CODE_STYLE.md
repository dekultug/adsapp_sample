# Base Code Style — AICleanerFileShare

Tài liệu chuẩn hoá cách viết code cho dự án. Mọi feature mới **phải** theo đúng các quy ước dưới đây
để codebase đồng nhất. Tham chiếu các feature mẫu đã làm đúng chuẩn:
- `presentation/main/swipe/` — MVI danh sách/quét.
- `presentation/main/compress/` — MVI nhiều màn (list → detail → result → done) + nén ảnh/video.
- `presentation/main/shareit/select/` — màn phức tạp: nhiều tab, UI model, mapper domain → UI, component dùng chung.

> Nguyên tắc rút gọn: **Clean Architecture + MVI**, **mỗi file 1 class / 1 composable public**,
> **model tách theo tầng + mapper chuyển đổi**, dùng lại helper sẵn có, **hạn chế comment** (chỉ comment khi thật sự cần, viết tiếng Việt).

---

## 1. Kiến trúc tổng thể

3 lớp Clean Architecture + các lớp hạ tầng:

```
presentation  ── UI (Compose) + ViewModel (MVI) + UI model. Chỉ phụ thuộc domain.
   │  depends on
   ▼
domain        ── Model + UseCase + Repository (interface). Thuần nghiệp vụ, KHÔNG import Compose/data/presentation.
   ▲  implemented by
   │
data          ── Data model (Entity/Dto) + Mapper + Repository impl + DataSource + helper.

common/       ── Extension (theo chủ đề), state (Resource), eventbus, tracking, update, time…
base/         ── Lớp nền tái dùng: BaseUseCase, BaseRepository, AppException, BillingManager, PURCHASE_RESULT_TYPE.
di/           ── Hilt module (@Binds / @Provides).
ui/theme/     ── Color.kt, Theme.kt, Type.kt.
```

Quy tắc phụ thuộc (bắt buộc):
- `domain` **không** biết tới `data` và `presentation`.
- `presentation` gọi `domain` qua **UseCase** (không inject thẳng Repository vào ViewModel), **không** import `data`.
- `data` implement interface của `domain`, bind qua Hilt; **DataSource không trả domain model** (xem §5).

Cây thư mục:

```
domain/
├── model/<feature>/        # media, clean, compress, document, zip, music, contact, file, secret, share, transfer
├── repository/             # XxxRepository (interface)
└── usecase/<feature>/      # XxxUseCase, nhóm cùng tên feature với model
data/
├── model/<feature>/        # model riêng tầng data: XxxEntity (Room), XxxDto (MediaStore/file), XxxMsg (gói tin mạng)
├── mapper/                 # XxxMapper.kt: toDomain() / toDto() / toEntity()
├── repository/             # XxxRepositoryImpl
└── source/
    ├── local/              # DataSource đọc MediaStore/ContentResolver/SharedPreferences/file
    │   └── database/       # AppDatabase + dao/
    └── network/transfer/   # P2P: protocol/ (frame, PeerLink), session/ (trạng thái nội bộ engine)
common/extension/
├── compose/     # Modifier + composable helper (safeClick, appCardStyle, ImageResource, HandleResource…)
├── context/     # Context/Activity: toast, share, open file, locale, clipboard…
├── navigation/  # NavController / NavGraph / nav arg
├── format/      # dung lượng, thời gian, chuỗi, mime
├── permission/  # xin/kiểm tra quyền
├── picker/      # composable chọn file/ảnh/audio
└── gson/
```

---

## 2. Model theo từng tầng (chia rõ model dùng cho việc gì)

| Tầng | Loại model | Hậu tố / vị trí | Ví dụ |
|------|-----------|-----------------|-------|
| data | Bảng Room | `XxxEntity` — `data/model/<feature>/` | `MediaHashEntity`, `TransferHistoryEntity` |
| data | Dòng dữ liệu thô (MediaStore, file, prefs) | `XxxDto` — `data/model/<feature>/` | `MediaDto`, `DocumentDto`, `SecretFileDto` |
| data | Gói tin mạng (JSON) | `XxxMsg`, `WirePeer` — `data/model/transfer/` | `OfferMsg`, `BeaconMsg` |
| data → domain | Chuyển đổi | `data/mapper/XxxMapper.kt` | `MediaDto.toDomain(type)`, `MediaItem.toDto()`, `TransferRecord.toEntity()` |
| domain | Model nghiệp vụ | không hậu tố — `domain/model/<feature>/` | `MediaItem`, `DuplicateGroup`, `TransferSession` |
| presentation | Hợp đồng MVI | `XxxState` / `XxxIntent` / `XxxEffect` — `<feature>/model/` | `CompressListState` |
| presentation | Model hiển thị | `XxxUi`, enum `XXX_TAB` / `XXX_TYPE` / `XXX_ACTION` — `<feature>/model/` | `SelectMediaUi`, `SELECT_FILE_TAB` |
| presentation | Resource UI cho domain type | `<DomainType>UiExt.kt` — `<feature>/model/` | `DocumentTypeUiExt.kt` (`DocumentType.getResIcon()`) |
| domain → presentation | Chuyển đổi | `<feature>/mapper/XxxMapper.kt` | `List<MediaItem>.toDateSections()` |

Luồng dữ liệu: `DataSource → Dto/Entity → (mapper) → domain model → UseCase → ViewModel → (mapper) → UI model → Composable`.

---

## 3. Mỗi file 1 thứ

- **1 file = 1 class / interface / object / enum** (kèm extension + hằng số `private` của chính nó).
  Sealed interface giữ các subclass lồng bên trong (`CompressProgress.Working/Done`) → vẫn là 1 file.
- **1 file = 1 composable public** (có thể nhiều overload cùng tên, vd 4 overload `ImageResource`).
  Composable con **chỉ dùng trong composable đó** → để `private` ngay trong file.
  Composable con **dùng chung ≥ 2 component** → tách file riêng, `internal` (vd `DialogButtonCompose.kt`).
- Hằng số dùng chung giữa 2 file: đưa vào class/object chủ quản (vd `EventBusManager.EVENT_DEBOUNCE_MS`),
  dp/alpha nhỏ thì cho phép lặp `private const` ở từng file.
- Component dùng ở **nhiều feature** → đưa lên package chung gần nhất:
  `presentation/a_config/component/` (toàn app, vd `PrimaryButton`, `PagerDotsIndicator`).

---

## 4. Cấu trúc package của 1 feature

Mỗi feature (1 luồng UI) là 1 package trong `presentation/…/<feature>/`:

```
<feature>/
├── <Feature>Screen.kt          # CHỈ 1 composable: lấy state, thu effect, layout gốc + gọi component
├── <Feature>ViewModel.kt       # @HiltViewModel, giữ state + xử lý intent
├── model/
│   ├── <Feature>State.kt       # State (MVI) + helper reduce của State
│   ├── <Feature>Intent.kt      # Intent (MVI)
│   ├── <Feature>Effect.kt      # Effect (MVI)
│   ├── <Something>Ui.kt        # UI model (mỗi class 1 file)
│   └── XXX_TAB.kt              # enum UI + getResLabel()/getResIcon() cùng file
├── mapper/                     # (nếu có) domain → UI model
├── util/                       # (nếu có) helper không phải UI (vd dựng Intent camera, QrDecoder)
└── component/
    ├── <Something>Compose.kt   # 1 composable public / file
    └── ...
```

Nếu feature có nhiều màn (như `compress`), mỗi màn là 1 sub-package con cùng cấu trúc:

```
compress/
├── CompressScreen.kt           # tab home
├── CompressHomeViewModel.kt
├── model/                      # CompressHomeState.kt, CompressHomeIntent.kt, CompressHomeEffect.kt, CompressSummary.kt
├── component/                  # component DÙNG CHUNG cho nhiều màn con
├── list/     { CompressListScreen.kt, CompressListViewModel.kt, model/, component/ }
├── detail/   { ... }
├── result/   { ... }
└── done/     { ... }
```

---

## 5. Quy tắc đặt tên

| Loại | Quy ước | Ví dụ |
|------|---------|-------|
| Màn hình | `XxxScreen.kt` → `fun XxxScreen(...)` | `CompressListScreen` |
| ViewModel | `XxxViewModel.kt` | `CompressDetailViewModel` |
| MVI | `XxxState.kt`, `XxxIntent.kt`, `XxxEffect.kt` (mỗi thứ 1 file) | `CompressListState.kt` |
| Composable con | file `XxxCompose.kt`, hàm `fun Xxx(...)` (không hậu tố `Compose` ở tên hàm) | file `TrashBarCompose.kt` → `fun TrashBar(...)` |
| Composable trả text/effect | tên theo việc làm, file cùng tên | `DeleteLabel.kt`, `KeyboardResizeEffect.kt` |
| UseCase | `XxxUseCase` trong `domain/usecase/<feature>/` | `CompressMediaUseCase` |
| Repository | interface `XxxRepository` (domain) + `XxxRepositoryImpl` (data) | `CompressRepository(Impl)` |
| DataSource | `XxxDataSource` / `XxxStore` / `XxxCompressor`… trong `data/source/` | `MediaStoreDataSource` |
| Data model | `XxxEntity` (Room), `XxxDto` (dữ liệu thô), `XxxMsg` (mạng) | `DocumentDto` |
| Mapper | file `XxxMapper.kt`, hàm `toDomain()` / `toDto()` / `toEntity()` | `SecretMediaMapper.kt` |
| Extension resource UI cho domain type | file `<DomainType>UiExt.kt` | `HotspotErrorUiExt.kt` |
| Enum "loại/danh mục" hiển thị UI | `SCREAMING_SNAKE_CASE`, hậu tố `_TYPE`/`_TAB`/`_ACTION`, kèm `fun XXX.getResIcon()` cùng file | `CLEAN_TYPE`, `BOTTOM_NAV_TYPE` |
| Enum "thuần domain" | `PascalCase` | `MediaType`, `MediaSort`, `CompressQuality` |
| Extension chung | `XxxExt.kt` theo chủ đề trong `common/extension/<chủ đề>/` | `ModifierExt.kt`, `ShareExt.kt` |
| Màu | `ColorAABBCC` (mã hex) trong `ui/theme/Color.kt` | `Color2C57C6`, `ColorF2F2F2` |

Quy ước khác:
- Comment: xem **§5.1** — mặc định không comment.
- Hằng số magic number đưa vào `companion object` (`private const val ...`) hoặc `private const` đầu file.

### 5.1. Comment — hạn chế tối đa

Mặc định **không comment**. Code phải tự giải thích bằng tên class/hàm/biến rõ nghĩa và hàm nhỏ.
Thấy cần comment để hiểu code "đang làm gì" → ưu tiên **đổi tên / tách hàm** thay vì viết comment.

**Chỉ comment khi thật sự cần:**
- Giải thích **tại sao** mà code không thể hiện được: lý do nghiệp vụ, workaround bug hệ thống/thư viện,
  khác biệt theo phiên bản Android / hãng máy.
- Hành vi không hiển nhiên, dễ bị sửa sai: thứ tự gọi bắt buộc, thread-safety, side effect ngầm,
  hằng số có nguồn gốc cụ thể (theo spec giao thức, giới hạn của API…).
- Nuốt lỗi có chủ đích (`catch { emit(fallback) }` — xem §13).
- `TODO` / `FIXME` kèm lý do.
- KDoc cho API dùng chung (`common/`, `base/`, interface Repository) **chỉ khi** tên + kiểu chưa đủ nói rõ hợp đồng
  (đơn vị, `null` nghĩa là gì, ném lỗi gì…).

**Không comment:**
- Mô tả lại điều code đã nói: `// cập nhật state`, `// gọi use case`, `// huỷ job cũ`.
- KDoc lặp lại tên: `/** Danh sách media */ val mediaList`.
- KDoc cho State / Intent / Effect / UI model / Composable / UseCase đã tự rõ nghĩa qua tên.
- Comment chia vùng (`// region`, `// ===== UI =====`), header file, lịch sử sửa / tên người / ngày (để commit message lo).
- Code bị comment-out → xoá hẳn (git đã lưu).

Khi có comment: tiếng Việt, ngắn (ưu tiên 1 dòng); sửa code thì sửa/xoá comment đi kèm, không để comment sai lệch.

> Comment trong các ví dụ code của tài liệu này chỉ để giải thích quy ước, **không** phải mẫu để chép vào code thật.

---

## 6. Domain layer

### 6.1. Model
Data class thuần, chỉ KDoc field có ý nghĩa không tự rõ qua tên/kiểu (§5.1), nhóm theo feature: `domain/model/media/MediaItem.kt`.
Model domain không chứa chi tiết lưu trữ (tên cột, JSON, Room annotation…) — những thứ đó ở data model.

### 6.2. Enum có helper
Enum "loại" gắn tài nguyên/hành vi ngay trong enum, phần mở rộng đặt cùng file:

```kotlin
enum class CompressQuality(
    @StringRes val labelRes: Int,
    val compressionPercent: Int
) {
    LOW(R.string.compress_low, 20),
    MEDIUM(R.string.compress_medium, 50),
    HIGH(R.string.compress_high, 80);

    val keepRatio: Float get() = (100 - compressionPercent) / 100f
    fun estimateTarget(bytes: Long): Long = (bytes * keepRatio).toLong()

    companion object { val DEFAULT = MEDIUM }
}
```

Enum `_TYPE` cho UI + extension helper (đặt CÙNG file enum):

```kotlin
enum class BOTTOM_NAV_TYPE { SWIPE, COMPRESS, SECRET }

fun BOTTOM_NAV_TYPE.getResIcon(): Int = when (this) {
    BOTTOM_NAV_TYPE.SWIPE    -> R.drawable.ic_swipe
    BOTTOM_NAV_TYPE.COMPRESS -> R.drawable.ic_compress
    BOTTOM_NAV_TYPE.SECRET   -> R.drawable.ic_secret
}
```

### 6.3. UseCase (1 file / use case, `domain/usecase/<feature>/`)

**Mọi UseCase bắt buộc kế thừa `BaseUseCase<P, R>`** (tự bọc `Flow` + `flowOn(IO)`, và gọi bên trong `flow { }` nên lỗi ném ra
lúc dựng Flow cũng vào `.catch` của ViewModel thay vì crash). Không có tham số → `P = Unit`.

**Loại 1 — one-shot**: override `execute`:

```kotlin
class LoadCompressMediaUseCase @Inject constructor(
    private val repository: CompressRepository
) : BaseUseCase<LoadCompressMediaUseCase.Params, List<MediaItem>>() {

    data class Params(val mediaType: MediaType, val sort: MediaSort = MediaSort.SIZE_DESC)

    override suspend fun execute(params: Params): List<MediaItem> =
        repository.loadMedia(params.mediaType, params.sort)
}
```

**Loại 2 — streaming / nhiều giá trị** (progress, observe, Paging…): vẫn kế thừa `BaseUseCase`, override `stream`:

```kotlin
class CompressMediaUseCase @Inject constructor(
    private val repository: CompressRepository
) : BaseUseCase<CompressMediaUseCase.Params, CompressProgress>() {

    data class Params(val item: MediaItem, val quality: CompressQuality)

    override fun stream(params: Params): Flow<CompressProgress> =
        repository.compress(params.item, params.quality)
}
```

Params nhiều tham số → dùng `data class Params` lồng trong UseCase.

### 6.4. Repository (interface ở domain)
Chỉ khai báo, nhận/trả **domain model**; KDoc khi hợp đồng hàm không tự rõ qua tên (§5.1). Việc dựng `Flow` phức tạp (callbackFlow, debounce, dedupe)
đặt ở **UseCase**, không đặt ở repo.

---

## 7. Data layer

- **DataSource** (`data/source/…`) chỉ truy cập nguồn dữ liệu (MediaStore, ContentResolver, Room, file, prefs, socket):
  trả **data model** (`XxxDto` / `XxxEntity`), nhận primitive / data model / enum làm tham số — **không trả domain model**.
- **Mapper** (`data/mapper/XxxMapper.kt`) chuyển đổi 2 chiều, thuần hàm extension:

```kotlin
fun MediaDto.toDomain(mediaType: MediaType): MediaItem = MediaItem(id = id, uri = uri, /* … */ mediaType = mediaType)
fun MediaItem.toDto(): MediaDto = MediaDto(id = id, uri = uri, /* … */)
fun TransferHistoryEntity.toDomain(): TransferRecord? = runCatching { /* … */ }.getOrNull()
fun TransferRecord.toEntity(): TransferHistoryEntity = TransferHistoryEntity(/* … */)
```

- **RepositoryImpl** (`@Singleton`, `@Inject constructor`) implement interface domain: gọi DataSource → map sang domain.
- RepositoryImpl gọi API (Retrofit) **kế thừa `BaseRepository`** và bọc mọi lệnh gọi bằng `safeApiCall`:
  tự chạy trên IO, lỗi chuẩn hoá về `AppException` (`NetworkException`, `TimeoutException`, `DataParseException`,
  `ServerException(code, message)`, `UnknownException`). Không tự `try/catch` hay đọc `errorBody()` trong repo.

```kotlin
@Singleton
class UserRepositoryImpl @Inject constructor(
    private val api: UserApi
) : BaseRepository(), UserRepository {

    override suspend fun getUser(id: String): User = safeApiCall({ api.getUser(id) }) { it.toDomain() }

    override suspend fun deleteUser(id: String) = safeApiCallNoBody { api.deleteUser(id) }
}
```

- API service khai báo `suspend fun ...(): Response<XxxDto>` để `BaseRepository` đọc được mã lỗi HTTP.

```kotlin
override suspend fun loadDocuments(): List<DocumentItem> = dataSource.query().mapNotNull { dto ->
    val type = DocumentType.fromFileName(dto.name) ?: return@mapNotNull null
    dto.toDomain(type = type, locked = type == DocumentType.PDF && pdfLockChecker.isLocked(dto))
}
```

- Logic nặng tách thành class riêng được inject (`ImageCompressor`, `VideoCompressor`, `MediaStoreWriter`,
  `HashCalculator`, `PerceptualHasher`, `UnionFind`…), không nhồi hết vào repo.
- Helper dùng chung giữa DataSource đặt 1 chỗ (vd `data/source/local/CursorExt.kt` → `Cursor.getStringOrNull()`).
- Chạy nền: dựa vào `flowOn(IO)` của `BaseUseCase`; hàm repo là `suspend`, không tự bọc `Flow`.
- Ngoại lệ có chủ đích: `TransferEngine` / `HotspotController` là bộ điều phối trạng thái realtime của phiên P2P nên
  giữ trực tiếp `TransferSession` / `HotspotState` (domain); gói tin mạng vẫn là data model riêng (`XxxMsg`)
  và chuyển qua mapper (`OfferMsg.toDomain()`, `WirePeer.toDomain()`). Kiến trúc + giao thức share file đọc ở
  [SHARE_FILE_ARCHITECTURE.md](SHARE_FILE_ARCHITECTURE.md).
- Thông báo retention (kịch bản, key Remote Config, luật chung, cách test) đọc ở
  [NOTIFY_RETENTION.md](NOTIFY_RETENTION.md).

---

## 8. Dependency Injection (Hilt)

- Bind interface → impl bằng `@Binds` trong module `di/` (`@InstallIn(SingletonComponent::class)`):

```kotlin
@Module @InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton
    abstract fun bindCompressRepository(impl: CompressRepositoryImpl): CompressRepository
}
```

- Room: `DatabaseModule` cung cấp `AppDatabase` + DAO (`data/source/local/database/`).
- ViewModel: `@HiltViewModel class XxxViewModel @Inject constructor(... useCases ..., savedStateHandle)`.
- Compose lấy VM bằng `hiltViewModel()` của `androidx.hilt.lifecycle.viewmodel.compose` (lib `hilt-lifecycle-viewmodel-compose`); **không** dùng `androidx.hilt.navigation.compose.hiltViewModel` (đã deprecated).

---

## 9. Presentation — MVI

### 9.1. Model MVI (mỗi thứ 1 file trong `model/`)

```kotlin
// model/CompressListState.kt — bất biến, ưu tiên computed property cho giá trị dẫn xuất
data class CompressListState(
    val mediaType: MediaType = MediaType.IMAGE,
    /** Dữ liệu tải bất đồng bộ bọc Resource (xem §12) — KHÔNG dùng cặp `loading` + `items`. */
    val media: Resource<List<MediaItem>> = Resource.Loading(),
    val filter: CompressFilter = CompressFilter(),
    val showFilter: Boolean = false,
    /** Thao tác 1 lần gần nhất (xoá / gửi / đổi tên…): Error → TopError. */
    val action: Resource<Unit>? = null
) {
    val items: List<MediaItem> get() = media.data.orEmpty()
    val count: Int get() = items.size
    val isVideo: Boolean get() = mediaType == MediaType.VIDEO
}

// model/CompressListIntent.kt — hành động từ UI → VM
sealed interface CompressListIntent {
    data object Refresh : CompressListIntent
    data object OpenFilter : CompressListIntent
    data class ApplyFilter(val filter: CompressFilter) : CompressListIntent
    data class OpenItem(val item: MediaItem) : CompressListIntent
}

// model/CompressListEffect.kt — sự kiện 1 lần (điều hướng, toast…)
sealed interface CompressListEffect {
    data class OpenDetail(val mediaType: MediaType, val id: Long) : CompressListEffect
}
```

UI model phụ (`CompressFilter`, `CompressSortOption`…) mỗi class 1 file trong cùng `model/`; hàm áp bộ lọc/biến đổi
của chính model đó đặt cùng file model (`List<MediaItem>.applyCompressFilter` trong `CompressFilter.kt`).

### 9.2. ViewModel skeleton

```kotlin
@HiltViewModel
class CompressListViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,               // đọc nav args tại VM, KHÔNG qua tham số Composable
    private val loadCompressMediaUseCase: LoadCompressMediaUseCase,
    private val deleteMediaUseCase: DeleteMediaUseCase
) : ViewModel() {

    private val mediaType = runCatching {
        MediaType.valueOf(savedStateHandle.get<String>(Screen.MEDIA_TYPE_KEY) ?: MediaType.IMAGE.name)
    }.getOrDefault(MediaType.IMAGE)

    private val _state = MutableStateFlow(CompressListState(mediaType = mediaType))
    val state = _state.asStateFlow()

    private val _effect = Channel<CompressListEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private var loadJob: Job? = null

    init { load(showLoading = true) }

    fun onIntent(intent: CompressListIntent) {           // 1 entry point duy nhất
        when (intent) {
            CompressListIntent.Refresh   -> load(showLoading = false)
            CompressListIntent.OpenFilter -> _state.update { it.copy(showFilter = true) }
            is CompressListIntent.ApplyFilter -> _state.update { it.copy(filter = intent.filter, showFilter = false) }
            is CompressListIntent.OpenItem ->
                viewModelScope.launch { _effect.send(CompressListEffect.OpenDetail(mediaType, intent.item.id)) }
        }
    }

    private fun load(showLoading: Boolean) {
        loadJob?.cancel()                                 // huỷ job cũ trước khi chạy job mới
        loadJob = viewModelScope.launch {
            loadCompressMediaUseCase(LoadCompressMediaUseCase.Params(mediaType))
                .onStart { if (showLoading) _state.update { it.copy(media = Resource.Loading()) } }
                .catch { e -> _state.update { it.copy(media = Resource.Error(e.toUiException(R.string.load_failed))) } }
                .collect { items -> _state.update { it.copy(media = Resource.Success(items)) } }
        }
    }

    private fun delete(items: List<MediaItem>) {
        viewModelScope.launch {
            deleteMediaUseCase(items)
                .onStart { _state.update { it.copy(action = Resource.Loading()) } }
                .catch { e -> _state.update { it.copy(action = Resource.Error(e.toUiException(R.string.delete_failed))) } }
                .collect { request ->
                    _state.update { it.copy(action = Resource.Success(Unit)) }
                    // … xử lý kết quả (effect điều hướng / hộp thoại hệ thống)
                }
        }
    }
}
```

Quy ước MVI:
- `state`: `MutableStateFlow` private + `asStateFlow()` public (hoặc `combine(...).stateIn(...)`). Cập nhật bằng `_state.update { it.copy(...) }`.
- `effect`: `Channel(Channel.BUFFERED)` + `receiveAsFlow()`. Dùng cho điều hướng / toast (one-shot).
- Chỉ 1 hàm public `onIntent(intent)` với `when` theo sealed interface — kể cả sự kiện lifecycle
  (vd `MusicListIntent.VisibleChanged(visible)`), không mở thêm hàm public khác.
- Nav args đọc bằng `SavedStateHandle` tại VM.
- Job dài (quét, nén) giữ ở biến `Job?` và `cancel()` trước khi chạy lại.

---

## 10. Presentation — Compose

### 10.1. File Screen chỉ chứa 1 composable:
1. Lấy `state` bằng `collectAsStateWithLifecycle()`.
2. Thu `effect` trong `LaunchedEffect(Unit) { viewModel.effect.collect { ... } }` để điều hướng (viết thẳng trong Screen,
   không bọc thành composable handler riêng).
3. (Nếu cần) `DisposableEffect` cho `ON_RESUME` (kiểm tra quyền / refresh).
4. Layout gốc gọi các **component** + đẩy `onIntent`.
5. Được phép thêm hằng số `private` và hàm **không phải composable** phục vụ điều hướng (vd `FilesEffect.OpenCategory.route()`).

```kotlin
@Composable
fun CompressListScreen(
    navController: NavController = rememberNavController(),
    viewModel: CompressListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is CompressListEffect.OpenDetail -> navController.navigate(
                    Screen.CompressDetailScreen.buildRoute(
                        mapOf(Screen.MEDIA_TYPE_KEY to effect.mediaType.name, Screen.MEDIA_ID_KEY to effect.id)
                    )
                )
            }
        }
    }

    Box(Modifier.fillMaxSize()) {
        ScaffoldApp(modifier = Modifier.fillMaxSize().background(Color.White), containerColor = Color.White) { pad ->
            Column(Modifier.fillMaxSize().padding(pad)) {
                CompressListHeader(/* primitives + callback */)
                // Vùng dữ liệu: Loading / Success / Error do HandleResource điều phối (Error → TopError).
                HandleResource(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    state = state.media,
                    contentSuccess = { MediaGrid(/* … */) }
                )
            }
        }

        // Thao tác 1 lần: lỗi → TopError trên cùng (hasLoading = false nếu không cần chặn màn khi đang chạy).
        HandleResource(
            modifier = Modifier.fillMaxSize().statusBarsPadding(),
            state = state.action,
            hasLoading = false
        )
    }
}
```

### 10.2. Component
- Mỗi file `component/XxxCompose.kt` = **1 composable public** (+ các composable con `private` chỉ nó dùng).
- Nội dung lớn của Screen (body theo tab, lưới, dialog…) → tách thành component riêng, đặt tên theo feature
  (`SelectFileTabBody`, `VideoMediaGrid`) để tránh tên chung chung.
- Component nhận **primitive + callback** (hoặc dữ liệu tối thiểu), tránh nhận nguyên `State` để dễ tái dùng:
  `CompressSizeRow(originalBytes, targetBytes)` thay vì `CompressSizeRow(state)`.
  (Ngoại lệ: body lớn chỉ dùng cho 1 màn như `SelectFileTabBody(state, onIntent)`.)

### 10.2.1. Native ad trong Compose — bắt buộc destroy

Mọi `rememberNativeAdHelper(...)` **bắt buộc** đi kèm `DisposableEffect` gọi `destroy()` ở `onDispose`,
đặt ngay dưới dòng tạo helper. Không destroy thì NativeAd vẫn giữ tài nguyên SDK sau khi rời màn (leak + request thừa).

```kotlin
val nativeHelper = rememberNativeAdHelper(NativeAd.LANGUAGE_1, isPreloadAfterShow = false, isPreloadOnResume = false)

DisposableEffect(nativeHelper) {
    onDispose {
        nativeHelper?.destroy()
    }
}

LanguageContent(
    nativeAd = nativeHelper?.let { helper -> { NativeAdHelperView(helper) } },
)
```

- Nhiều helper trong 1 màn: destroy tất cả trong cùng 1 `DisposableEffect`
  (`listOf(helper1, helper2).forEach { it?.destroy() }`).
- Helper `null` khi vị trí tắt trên Remote Config / user Premium → luôn gọi `?.destroy()`.
- Vẽ ad bằng `NativeAdHelperView(helper)`; không tự dựng wrapper riêng.

### 10.2.2. Quảng cáo — dùng module `ads-kit`

- Code quảng cáo nằm ở module `ads-kit` (`com.libads.monet.kit`), **không** import gì của app. Cách tích hợp: [ads-kit/README.md](../../../../../../../../../ads-kit/README.md).
- Ad unit khai báo ở `app/.../ads/AppAdUnits.kt` (key trùng `units` của `ads_config`), vị trí hiển thị ở `AppAdPlacements.kt`
  (`InterAd`, `NativeAd`…). Thêm vị trí mới = thêm 1 dòng ở đó, không sửa `ads-kit`.
- Bật/tắt: `placement.isEnabled` hoặc `MonetAds.isEnabled(unitKey, placementKey)`; field app đọc qua `AppConfigHelper.config`,
  field quảng cáo qua `MonetAds.remoteConfig`.
- Show inter / reward truyền `AdShowCallback` (hoặc lambda `onNext`); điều hướng luôn đặt trong `onNext`.
- Tracking quảng cáo viết ở `AppAdsCallbacks` (`AdEventListener`), không gọi Firebase trong `ads-kit`.

### 10.3. Dùng lại helper sẵn có (KHÔNG viết lại)
| Helper | Ở đâu | Dùng để |
|--------|-------|---------|
| `Modifier.safeClick(...)`, `Modifier.appCardStyle(...)` | `common/extension/compose/ModifierExt.kt` | click chống double-tap + ripple / style thẻ |
| `ImageResource(...)` (url/resId/painter/imageVector) | `common/extension/compose/ImageResourceCompose.kt` | vẽ ảnh/icon (Coil) |
| `HandleResource(state, contentLoading/Success/Error)` | `common/extension/compose/HandleResourceCompose.kt` | render theo `Resource`; Error → `TopError` (tự ẩn sau 3s) |
| `TopError(label)` | `common/extension/compose/TopErrorCompose.kt` | banner lỗi đỏ (`ColorF02727`) |
| `UiException(R.string.xxx, args)`, `Throwable.toUiException(res)` | `common/state/UiException.kt` | lỗi kèm thông điệp cho TopError |
| `HideSystemBars()` | `common/extension/compose/HideSystemBarsCompose.kt` | ẩn status bar + thanh điều hướng (Splash) |
| `TopSuccess(label)` | `common/extension/compose/TopSuccessCompose.kt` | banner thông báo thành công |
| `PermissionRequester(...)` | `common/extension/compose/PermissionRequesterCompose.kt` | xin quyền |
| `runTimedProgress(durationMs) { p -> }` | `common/extension/compose/TimedProgressExt.kt` | progress 0 → 1 đúng thời gian cấu hình (không bị animator scale làm chạy tắt) |
| `LazyListState.scrollToItemIfHidden(index)` | `common/extension/compose/LazyListStateExt.kt` | cuộn tới item chỉ khi nó chưa hiện trọn |
| `PagerDotsIndicator(count, current)` | `presentation/a_config/component/PagerDotsIndicatorCompose.kt` | chấm chỉ trang cho HorizontalPager |
| `ScaffoldApp { pad -> }` | `presentation/a_config/component/ScaffoldApp.kt` | Scaffold chuẩn |

Màu: luôn dùng token trong `ui/theme/Color.kt`, không hardcode `Color(0xFF...)` rải rác. Bảng màu chung (theo ShareIt):
xanh chính `Color2C57C6` (nút, tab/ô đang chọn, link), xanh phụ `Color3783E0` (nhãn thanh action / menu, đầu sáng gradient),
nền `ColorF2F2F2`, nền nhạt xanh `ColorEFF0FB`, chữ `Color202020`, chữ phụ / icon chưa chọn `Color909090`,
viền / đường kẻ `ColorDADADA`, thành công `Color0DB732`, lỗi / xoá `ColorF02727`. Icon XML dùng cùng mã hex.

---

## 11. Navigation

Khai báo trong `presentation/a_config/route/Screen.kt` (sealed class), key arg đặt ở `companion object`:

```kotlin
data object CompressDetailScreen : Screen(
    route = CompressDetailScreen::class.java.simpleName,
    queryParams = listOf(MEDIA_TYPE_KEY, MEDIA_ID_KEY)
)

companion object {
    const val MEDIA_TYPE_KEY = "MEDIA_TYPE_KEY"
    const val MEDIA_ID_KEY = "MEDIA_ID_KEY"
}
```

- `Screen.fullRoute` → template `"CompressDetailScreen?MEDIA_TYPE_KEY={MEDIA_TYPE_KEY}&..."` để đăng ký trong `NavHost`.
- `Screen.buildRoute(mapOf(key to value))` → route thật để `navigate(...)` (tự `Uri.encode`).
- Đăng ký ở `AppNavigation.kt` với `navArgument { type = ...; defaultValue = ... }`.
- Đọc arg ở VM qua `SavedStateHandle`. Với Uri truyền qua arg: đọc lại bằng `Uri.parse(Uri.decode(raw))`.

---

## 12. State bọc `Resource` + lỗi hiện `TopError`

Mọi kết quả gọi UseCase đi qua `common/state/Resource.kt` (`Loading` / `Success` / `Error`) và render bằng
`HandleResource(...)` → **chỗ nào lỗi đều hiện `TopError`**, không nuốt lỗi, không báo lỗi bằng toast.

| Loại dữ liệu | Trong State | Trên Screen |
|--------------|-------------|-------------|
| Dữ liệu chính của màn (danh sách, chi tiết) | `val media: Resource<List<X>> = Resource.Loading()` + getter `items = media.data.orEmpty()` | `HandleResource(state = state.media, contentLoading = { Skeleton }, contentSuccess = { … })` |
| Thao tác 1 lần (xoá, gửi, đổi tên, nén, giải nén…) | `val action: Resource<Unit>? = null` (thao tác có UI chờ riêng thì đặt tên riêng, vd `compress`, `extract`) | `HandleResource(state = state.action, hasLoading = false, contentLoading = { Dialog chờ nếu có })` đặt cuối `Box` gốc |
| Dữ liệu phụ (số đếm, dung lượng, header) | field thường; lỗi của nó ghi vào `action` | TopError qua overlay `action` |
| Nhiều mục độc lập (Home Swipe, Analyze, nguồn Select file) | `Map<KEY, Resource<T>>` | mỗi ô tự `HandleResource(showErrorTop = false)`, lỗi đẩy thêm vào `action` để hiện 1 TopError chung |

Thông điệp TopError:
- Lỗi có ngữ cảnh → `e.toUiException(R.string.delete_failed)` (string: `load_failed`, `delete_failed`, `send_failed`,
  `rename_failed`, `compress_failed`, `zip_extract_failed`, `ringtone_failed`, `connect_failed`…).
- UseCase trả kết quả "thất bại" không ném lỗi (vd `FileWriteResult.Failed`, `RingtoneResult.FAILED`, import rỗng)
  → `Resource.Error(UiException(R.string.xxx))`.
- Lỗi phía UI (không có app mở file…) → Screen gửi `XxxIntent.ShowError(R.string.document_open_failed)` về VM.
- Lỗi không bọc → câu chung `action_failed`; chi tiết chỉ ghi log (không hiện message kỹ thuật cho người dùng).
- Toast chỉ dùng cho thông báo **thành công / thông tin** (đã thêm vào két, đặt nhạc chuông xong…).

---

## 13. Coroutines / Flow

- Dữ liệu nền: để `BaseUseCase` `flowOn(IO)` lo; VM `collect` trên `viewModelScope` (Main).
- **Luôn** tiêu thụ Flow của UseCase bằng toán tử: `.onStart { Loading }` (khi cần) → `.catch { e -> Error(e) }` →
  `.collect { Success(data) }`. **Cấm**: `.first()` / `.firstOrNull()` / `runCatching { useCase().first() }`,
  `catch { }` rỗng, `.catch { }.collect()` nuốt lỗi.
- Các bước nối tiếp (vd import vào két rồi mới xoá bản gốc): gọi bước sau trong `collect` của bước trước
  (hàm `suspend` riêng, có `catch` riêng); bước trước lỗi thì dừng, không chạy tiếp.
- Chỉ được `catch { emit(fallback) }` khi lỗi đã có đường thay thế hợp lệ và người dùng không cần biết
  (vd không lấy được đường dẫn file → vẫn mở bằng app ngoài); ghi comment lý do.
- Stream nhiều giá trị: `callbackFlow { ... awaitClose { } }`.
- Gộp thông báo dồn dập: `.debounce(...)`; khử trùng lặp theo nội dung: `.map { signature }.distinctUntilChanged()`
  (mẫu ở `ObserveMediaChangesUseCase`).
- Sự kiện toàn app qua `common/eventbus/` (mỗi event 1 file kèm `notifyXxx()` / `observeXxx()` của nó).
- Job dài giữ tham chiếu và `cancel()` trước khi chạy lại (không để chạy chồng).

---

## 14. Checklist khi thêm 1 feature mới

- [ ] Tạo package `presentation/…/<feature>/` (+ sub-package cho từng màn nếu nhiều bước).
- [ ] `model/`: `<Feature>State.kt`, `<Feature>Intent.kt`, `<Feature>Effect.kt` + mỗi UI model / enum UI 1 file.
- [ ] `<Feature>ViewModel.kt`: `@HiltViewModel`, `state`/`effect`, 1 hàm `onIntent(...)`, đọc arg qua `SavedStateHandle`.
- [ ] Mọi UseCase: `onStart → catch → collect` ghi vào `Resource` trong State; lỗi hiện `TopError` qua `HandleResource`.
- [ ] `<Feature>Screen.kt`: chỉ 1 composable — `collectAsStateWithLifecycle`, thu `effect`, gọi component, đẩy `onIntent`.
- [ ] `component/`: 1 composable public / file; con-riêng-1-chỗ để `private`; dùng chung → file riêng `internal`.
- [ ] Domain: model trong `domain/model/<feature>/`, UseCase trong `domain/usecase/<feature>/`
  (mọi UseCase kế thừa BaseUseCase: one-shot override execute / streaming override stream), Repository interface.
- [ ] Data: `XxxDto`/`XxxEntity` trong `data/model/<feature>/`, mapper trong `data/mapper/`,
  DataSource trả data model, `RepositoryImpl` map sang domain; bind trong `di/`.
- [ ] Native ad: mỗi `rememberNativeAdHelper` có `DisposableEffect { onDispose { helper?.destroy() } }` (§10.2.1).
- [ ] Route: thêm `Screen` + key arg (companion) + đăng ký `AppNavigation`.
- [ ] Dùng lại helper (`safeClick`, `ImageResource`, `appCardStyle`, `HandleResource`, `ScaffoldApp`,
  `PrimaryButton`, màu trong `Color.kt`).
- [ ] String vào `res/values/strings.xml`; icon vector vào `res/drawable/`.
- [ ] Hạn chế comment: chỉ giữ comment "tại sao" / hành vi không hiển nhiên (§5.1), bỏ comment thừa;
  magic number vào `companion object` / `private const`.
- [ ] **KHÔNG tự động build** khi code xong (không chạy `./gradlew` build/assemble/install, không cài lên máy).
  Người dùng tự build & chạy; chỉ build khi được yêu cầu rõ ràng.

---

## 15. Quy tắc làm việc (cho AI/agent)

- Hoàn thành code → dừng lại và báo kết quả, **không tự build / chạy / cài app** để kiểm tra.
- Chỉ build (`./gradlew :app:compileDevelopDebugKotlin`…) hoặc chạy trên thiết bị khi người dùng yêu cầu.