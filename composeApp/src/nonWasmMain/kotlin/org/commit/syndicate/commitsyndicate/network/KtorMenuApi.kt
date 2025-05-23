package org.commit.syndicate.commitsyndicate.network

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.commit.syndicate.commitsyndicate.model.MenuItem

class KtorMenuApi : MenuApi {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                isLenient = true
            })
        }
    }

    override suspend fun getMenuItems(): List<MenuItem> {
        val items: List<MenuItem> = client.get("https://commitsyndicate.onrender.com/res_details").body()
        return items.map { item ->
            item.copy(image_url = "${item.dish_name.replace(" ", "%20")}.jpg")
        }
    }
} 