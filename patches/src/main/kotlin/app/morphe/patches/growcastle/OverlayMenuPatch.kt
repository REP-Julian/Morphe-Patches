package app.morphe.patches.growcastle

import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val overlayMenuPatch = bytecodePatch(
    name = "Overlay menu",
    description = "Adds the MORPHE floating overlay menu with 26 runtime toggles for GrowCastle.",
) {
    compatibleWith("com.raongames.growcastle"("1.51.10"))

    execute {
        val activity = mutableClassDefBy("Lcom/unity3d/player/UnityPlayerActivity;")
        val onCreate = activity.methods.first { it.name == "onCreate" }
        onCreate.addInstruction(
            1,
            "invoke-static {p0}, Lcom/modmenu/OverlayMenu;->attach(Landroid/app/Activity;)V"
        )
    }
}
