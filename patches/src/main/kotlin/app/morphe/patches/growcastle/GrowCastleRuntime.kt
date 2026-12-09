package app.morphe.patches.growcastle

import app.morphe.patcher.patch.rawResourcePatch
import app.morphe.patcher.patch.resourcePatch
import org.w3c.dom.Element

private const val LIB_MODMENU = "lib/arm64-v8a/libmodmenu.so"

internal val growCastleExtractNativeLibsPatch = resourcePatch {
    execute {
        document("AndroidManifest.xml").use { document ->
            val application = document.getElementsByTagName("application").item(0) as? Element
            application?.setAttribute("android:extractNativeLibs", "true")

            val activities = document.getElementsByTagName("activity")
            for (i in 0 until activities.length) {
                val activity = activities.item(i) as? Element ?: continue
                activity.setAttribute("android:supportsPictureInPicture", "true")
                activity.setAttribute("android:resizeableActivity", "true")
            }
        }
    }
}

internal val growCastleNativeLibPatch = rawResourcePatch {
    execute {
        val resourceStream = object {}.javaClass.getResourceAsStream("/growcastle/libmodmenu.so")
            ?: throw IllegalStateException("Missing bundled resource: /growcastle/libmodmenu.so")

        val targetFile = get(LIB_MODMENU, copy = false)
        targetFile.parentFile?.mkdirs()
        resourceStream.use { input ->
            targetFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
    }
}
