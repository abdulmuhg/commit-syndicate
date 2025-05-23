package org.commit.syndicate.commitsyndicate.network

import kotlinx.coroutines.await
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.jsonObject
import org.commit.syndicate.commitsyndicate.model.MenuItem
import org.w3c.fetch.RequestInit
import org.w3c.fetch.Response
import kotlin.js.Promise
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.serializer

@JsExport
private external fun fetch(url: String): Promise<Response>

//@JsExport
private external interface JsResponse {
    fun text(): Promise<JsString>
    val ok: Boolean
    val status: Short
}

class WasmMenuApi : MenuApi {
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        isLenient = true
        useArrayPolymorphism = true
        coerceInputValues = true
    }

    private val proxyUrl = "https://api.allorigins.win/raw?url=https://commitsyndicate.onrender.com/res_details"

    override suspend fun getMenuItems(): List<MenuItem> {
        return try {
            val response = fetch(proxyUrl).await() as JsResponse
            if (!response.ok) {
                println("Error response: ${response.status}")
                emptyList()
            } else {
                val text = response.text().await<JsString>().toString()
                println("Received JSON text: $text")

                try {
                    val jsonArray = json.parseToJsonElement(text).jsonArray
                    jsonArray.map { element ->
                        val obj = element.jsonObject
                        MenuItem(
                            price = obj["price"]?.toString()?.trim('"') ?: "",
                            description = obj["description"]?.toString()?.trim('"') ?: "",
                            category = obj["category"]?.toString()?.trim('"') ?: "",
                            dish_name = obj["dish_name"]?.toString()?.trim('"') ?: "",
                            image_url = "${obj["dish_name"]?.toString()?.trim('"')?.replace(" ", "%20")}"
                        )
                    }
                } catch (e: Exception) {
                    println("Error parsing JSON: ${e.message}")
                    e.printStackTrace()
                    emptyList()
                }
            }
        } catch (e: Exception) {
            println("Error fetching menu items: ${e.message}")
            e.printStackTrace()
            emptyList()
        }
    }
} 