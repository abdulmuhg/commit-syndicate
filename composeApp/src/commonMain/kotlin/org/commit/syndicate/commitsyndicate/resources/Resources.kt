package org.commit.syndicate.commitsyndicate.resources

import commitsyndicate.composeapp.generated.resources.Res
import commitsyndicate.composeapp.generated.resources.agi_tofu
import commitsyndicate.composeapp.generated.resources.breaded_oyster
import commitsyndicate.composeapp.generated.resources.chicken_gyoza
import commitsyndicate.composeapp.generated.resources.crab_cream_croquette
import commitsyndicate.composeapp.generated.resources.crispy_chicken_udon
import commitsyndicate.composeapp.generated.resources.deep_fry_salmon_belly_3pcs
import commitsyndicate.composeapp.generated.resources.grilled_chicken
import commitsyndicate.composeapp.generated.resources.grilled_chicken_bowl
import commitsyndicate.composeapp.generated.resources.grilled_chicken_chashu
import commitsyndicate.composeapp.generated.resources.grilled_chicken_salmon
import commitsyndicate.composeapp.generated.resources.grilled_chicken_sukiya_beef
import commitsyndicate.composeapp.generated.resources.grilled_chicken_udon
import commitsyndicate.composeapp.generated.resources.iberico_pork_bowl
import commitsyndicate.composeapp.generated.resources.ishiro_chashu_bowl
import commitsyndicate.composeapp.generated.resources.ishiro_chashu_udon
import commitsyndicate.composeapp.generated.resources.japanese_pearl_rice
import commitsyndicate.composeapp.generated.resources.karaage_2pcs
import commitsyndicate.composeapp.generated.resources.mentaiko_chicken_katsu
import commitsyndicate.composeapp.generated.resources.mentaiko_chicken_katsu_bowl
import commitsyndicate.composeapp.generated.resources.mentaiko_deep_fry_salmon_belly
import commitsyndicate.composeapp.generated.resources.mentaiko_salmon_bowl
import commitsyndicate.composeapp.generated.resources.mentaiko_sauce
import commitsyndicate.composeapp.generated.resources.mentaiko_spicy_chicken_katsu
import commitsyndicate.composeapp.generated.resources.mentaiko_spicy_chicken_katsu_bowl
import commitsyndicate.composeapp.generated.resources.mentaiko_tamago
import commitsyndicate.composeapp.generated.resources.miso_soup
import commitsyndicate.composeapp.generated.resources.on_sen_eggs
import commitsyndicate.composeapp.generated.resources.spicy_chicken_wing
import commitsyndicate.composeapp.generated.resources.sukiya_beef
import commitsyndicate.composeapp.generated.resources.sukiya_beef_bowl
import commitsyndicate.composeapp.generated.resources.sukiya_beef_iberico_pork
import commitsyndicate.composeapp.generated.resources.tempura_prawn
import commitsyndicate.composeapp.generated.resources.tiger_tempura_prawn
import commitsyndicate.composeapp.generated.resources.togarashi_chicken_karaage
import commitsyndicate.composeapp.generated.resources.unagi
import commitsyndicate.composeapp.generated.resources.unagi_chashu
import commitsyndicate.composeapp.generated.resources.unagi_sukiya_beef
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
object HackyResources {
    fun getImageResource(imageUrl: String): DrawableResource? {
        return when (imageUrl) {
            "grilled_chicken" -> Res.drawable.grilled_chicken
            "grilled_chicken_bowl" -> Res.drawable.grilled_chicken_bowl
            "grilled_chicken_udon" -> Res.drawable.grilled_chicken_udon
            "grilled_chicken_chashu" -> Res.drawable.grilled_chicken_chashu
            "grilled_chicken_salmon" -> Res.drawable.grilled_chicken_salmon
            "grilled_chicken_sukiya_beef" -> Res.drawable.grilled_chicken_sukiya_beef
            "crispy_chicken_udon" -> Res.drawable.crispy_chicken_udon

            // Beef dishes
            "sukiya_beef" -> Res.drawable.sukiya_beef
            "sukiya_beef_bowl" -> Res.drawable.sukiya_beef_bowl
            "sukiya_beef_iberico_pork" -> Res.drawable.sukiya_beef_iberico_pork

            // Pork dishes
            "iberico_pork_bowl" -> Res.drawable.iberico_pork_bowl
            "ishiro_chashu_bowl" -> Res.drawable.ishiro_chashu_bowl
            "ishiro_chashu_udon" -> Res.drawable.ishiro_chashu_udon

            // Seafood dishes
            "deep_fry_salmon_belly_3pcs" -> Res.drawable.deep_fry_salmon_belly_3pcs
            "tempura_prawn" -> Res.drawable.tempura_prawn
            "tiger_tempura_prawn" -> Res.drawable.tiger_tempura_prawn
            "breaded_oyster" -> Res.drawable.breaded_oyster
            "crab_cream_croquette" -> Res.drawable.crab_cream_croquette

            // Mentaiko dishes
            "mentaiko_chicken_katsu" -> Res.drawable.mentaiko_chicken_katsu
            "mentaiko_chicken_katsu_bowl" -> Res.drawable.mentaiko_chicken_katsu_bowl
            "mentaiko_spicy_chicken_katsu" -> Res.drawable.mentaiko_spicy_chicken_katsu
            "mentaiko_spicy_chicken_katsu_bowl" -> Res.drawable.mentaiko_spicy_chicken_katsu_bowl
            "mentaiko_salmon_bowl" -> Res.drawable.mentaiko_salmon_bowl
            "mentaiko_deep_fry_salmon_belly" -> Res.drawable.mentaiko_deep_fry_salmon_belly
            "mentaiko_tamago" -> Res.drawable.mentaiko_tamago
            "mentaiko_sauce" -> Res.drawable.mentaiko_sauce

            // Unagi dishes
            "unagi" -> Res.drawable.unagi
            "unagi_chashu" -> Res.drawable.unagi_chashu
            "unagi_sukiya_beef" -> Res.drawable.unagi_sukiya_beef

            // Side dishes
            "chicken_gyoza" -> Res.drawable.chicken_gyoza
            "karaage_2pcs" -> Res.drawable.karaage_2pcs
            "spicy_chicken_wing" -> Res.drawable.spicy_chicken_wing
            "togarashi_chicken_karaage" -> Res.drawable.togarashi_chicken_karaage
            "agi_tofu" -> Res.drawable.agi_tofu

            // Rice and soup
            "japanese_pearl_rice" -> Res.drawable.japanese_pearl_rice
            "miso_soup" -> Res.drawable.miso_soup
            "on_sen_eggs" -> Res.drawable.on_sen_eggs

            else -> null
        }
    }
}
