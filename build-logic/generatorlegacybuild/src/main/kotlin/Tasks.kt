import org.gradle.api.Task
import org.gradle.api.file.Directory
import org.gradle.api.provider.Provider
import java.io.File

val Task.nodeModules: File
    get() = project.rootProject.layout.buildDirectory
        .dir("js/node_modules").get().asFile

val Task.rootGeneratedDir: Directory
    get() = project.layout.buildDirectory.dir("generated").get()

val Task.webGeneratedDir: Directory
    get() = rootGeneratedDir.dir("src/webMain/generated")

val Task.jsGeneratedDir: Directory
    get() = rootGeneratedDir.dir("src/jsMain/generated")

val Task.mdnContentDir: Provider<Directory>
    get() = project.layout.buildDirectory.dir("mdn-content")
