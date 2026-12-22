# crystal-cpvp1.21.4~1.21.11 — Khung Fabric Client Mod (1.21.x, Java 21)

## Có gì trong khung này
- **Core**: `EventBus`, `Module` + `Category`, `ModuleManager`, `StateMachineModule`
  (state machine + cooldown + `checkPreconditions()`), `Setting`
  (`BooleanSetting`/`NumberSetting`/`ModeSetting`), `ConfigManager` (Gson JSON),
  `InventoryHelper`, `RotationHelper`, `TimerUtil`.
- **GUI**: `HudRenderer` (danh sách module đang bật + bộ đếm dùng chung kiểu
  "Pop Totem"), `ClickGuiScreen` (danh sách category/module tối giản).
- **Mixin** (chỉ phát event, không có logic cheat cụ thể):
  `MinecraftClientMixin`, `CameraMixin`, `EntityRenderDispatcherMixin`,
  `ClientPlayNetworkHandlerMixin`, `KeyboardMixin`, `ClientPlayerEntityMixin`.
- `build.gradle`, `settings.gradle`, `gradle.properties`, `fabric.mod.json`,
  `crystal-cpvp.mixins.json`.

## Không có trong khung này
16 module cụ thể (Esp/Freecam/Freelock/Hitbox, AnchorMacro/AnchorAura,
CrystalMacro/CrystalAura, AutoTotem/PopTotem, AutoPearlSilent, KillAura,
AutoClick, Phase, AutoEz, AntiKickNotice/AntiBanNotice) **không được triển
khai**: phần lớn là logic tạo lợi thế PvP không công bằng hoặc né anti-cheat
trên server nhiều người chơi, vi phạm ToS/fair-play. Bạn tự đăng ký module của
mình vào `ModuleManager` tại điểm `TODO` trong `ModuleManager.java` và
`CrystalCpvp.java`, kế thừa `Module` hoặc `StateMachineModule`.

## Điểm cần kiểm tra khi đổi minor version (1.21 → 1.21.11)
1. **Yarn mappings**: `yarn_mappings` trong `gradle.properties` phải khớp đúng
   build cho `minecraft_version` mới — tra tại
   `https://maven.fabricmc.net/net/fabricmc/yarn/` hoặc Linkie.
2. **Fabric API**: `fabric_version` phải là bản build cho đúng
   `minecraft_version` (tên gói có hậu tố `+1.21.x`).
3. **Fabric Loader**: thường tương thích ngược nhiều version, nhưng nên dùng
   bản loader mới nhất đã test với version đích.
4. **Mixin target method/descriptor**: các điểm đã đánh dấu `TODO 1.21.x`
   trong từng Mixin — đặc biệt `EntityRenderDispatcher#render(...)` (hay bị
   đổi tham số qua các bản refactor render state) và
   `ClientPlayNetworkHandler#onGameJoin` (tên packet S2C có thể đổi gói).
5. **Trường/`getter` nội bộ**: ví dụ `ClientPlayerEntity`/`PlayerEntity` truy
   cập inventory bằng field hay method tùy build — đã ghi chú trong
   `InventoryHelper`.
6. **`compatibilityLevel` trong mixins.json**: giữ `JAVA_21` vì Minecraft
   1.21.x yêu cầu Java 21 runtime.
7. Sau khi đổi version, chạy `./gradlew genSources` (nếu dùng) để decompile
   lại và đối chiếu signature thật trước khi build release.

## Build
```bash
# Lần đầu (tải Minecraft + mappings + Fabric API, cần mạng)
./gradlew build

# Nếu đổi version/mapping, nên dọn cache Loom trước khi build lại
./gradlew clean build
```
File `.jar` kết quả nằm ở `build/libs/crystal-cpvp-<version>.jar`. Copy vào thư
mục `mods` của một Fabric Loader + Fabric API đúng version để chạy.

> Môi trường tạo khung này không có mạng nên **chưa chạy được
> `./gradlew build` để xác minh**. Toàn bộ code tuân thủ cú pháp Java 21 hợp
> lệ, nhưng vẫn cần build thật (có Loom tải Minecraft + Yarn) để bắt các lỗi
> lệch signature Mixin nêu ở trên.
