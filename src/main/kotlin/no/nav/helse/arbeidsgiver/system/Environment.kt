package no.nav.helse.arbeidsgiver.system

import io.ktor.config.ApplicationConfig

enum class AppEnv {
    TEST,
    LOCAL,
    PREPROD,
    PROD
}

fun ApplicationConfig.getEnvironment(): AppEnv {
    return AppEnv.valueOf(getString("koin.profile"))
}

fun ApplicationConfig.getString(path: String): String {
    return property(path).getString()
}
