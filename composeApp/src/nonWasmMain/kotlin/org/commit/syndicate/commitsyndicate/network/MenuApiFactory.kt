package org.commit.syndicate.commitsyndicate.network

actual object MenuApiFactory {
    actual fun createMenuApi(): MenuApi = KtorMenuApi()
} 