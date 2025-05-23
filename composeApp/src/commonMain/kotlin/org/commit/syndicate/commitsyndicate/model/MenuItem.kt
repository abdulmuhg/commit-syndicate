package org.commit.syndicate.commitsyndicate.model

import kotlinx.serialization.Serializable

@Serializable
data class MenuItem(
    val price: String,
    val description: String,
    val category: String,
    val dish_name: String,
    val image_url: String = ""
) 