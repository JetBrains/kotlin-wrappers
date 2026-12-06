import de.undercouch.gradle.tasks.download.Download

plugins {
    id("de.undercouch.download")
}

val downloadMdnContentRepo = tasks.register<Download>("downloadMdnContentRepo") {
    src("https://github.com/mdn/content/archive/refs/heads/main.zip")
    dest(temporaryDir.resolve("mdn-content-repo.zip"))
    onlyIfModified(true)
    useETag(true)
}

val downloadMdnContent = tasks.register<Sync>("downloadMdnContent") {
    val apiPath = "content-main/files/en-us/web/"

    from(zipTree(downloadMdnContentRepo.map { it.dest })) {
        include("${apiPath}**/*.*")
    }
    into(mdnContentDir)

    eachFile {
        path = path.removePrefix(apiPath)
    }

    includeEmptyDirs = false
}
