package app.morphe.patches.growcastle

import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val noAdsPatch = bytecodePatch(
    name = "Remove ads",
    description = "Disables in-game ads by forcing CanShowAd() (0x22196D4) to return false.",
) {
    compatibleWith("com.raongames.growcastle"("1.51.10"))
    dependsOn(growCastleExtractNativeLibsPatch, growCastleNativeLibPatch)
    extendWith("growcastle/classes.dex")

    execute {
        val activity = mutableClassDefBy("Lcom/unity3d/player/UnityPlayerActivity;")
        val onCreate = activity.methods.first { it.name == "onCreate" }
        onCreate.addInstruction(
            1,
            "const/4 v0, 0x6\nconst/4 v1, 0x1\ninvoke-static {v0, v1}, Lcom/modmenu/OverlayMenu;->nativeSetFlag(IZ)V"
        )
    }
}
