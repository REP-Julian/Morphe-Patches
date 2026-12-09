package app.morphe.patches.growcastle

import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val highFpsPatch = bytecodePatch(
    name = "Unlock 120 FPS",
    description = "Unlocks 120 FPS rendering (vSyncCount=0, targetFrameRate=120) without altering game simulation speed.",
) {
    compatibleWith("com.raongames.growcastle"("1.51.10"))
    dependsOn(growCastleExtractNativeLibsPatch, growCastleNativeLibPatch)
    extendWith("growcastle/classes.dex")

    execute {
        val activity = mutableClassDefBy("Lcom/unity3d/player/UnityPlayerActivity;")
        val onCreate = activity.methods.first { it.name == "onCreate" }
        onCreate.addInstruction(
            1,
            "const/16 v0, 0x19\nconst/4 v1, 0x1\ninvoke-static {v0, v1}, Lcom/modmenu/OverlayMenu;->nativeSetFlag(IZ)V"
        )
    }
}
