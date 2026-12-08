package com.example.data

import com.example.R
import com.example.model.ChickenProduct
import com.example.model.CutCategory
import com.example.model.MarinatedSubFilter

object ChickenCatalog {
    const val WHATSAPP_PHONE_E164 = "918709065334"
    const val WHATSAPP_DISPLAY = "+91 8709065334"
    const val COUPON_CODE = "HAMZA20"
    const val COUPON_AMOUNT = 20

    val items: List<ChickenProduct> = listOf(
        ChickenProduct(
            id = "curry_classic",
            name = "Classic Chicken Curry Cut",
            category = CutCategory.CURRY_CUT,
            description = "Skinless, evenly trimmed bone-in pieces with tender thigh, drumstick, and breast for rich Patna-style curries.",
            price500g = 145,
            price1Kg = 275,
            pieces500g = "10–12 pieces",
            pieces1Kg = "20–24 pieces",
            prepHighlight = "Cleaned & washed • Ready for kadhai",
            imageRes = R.drawable.img_fresh_cuts_1796697143593,
            isBestseller = true
        ),
        ChickenProduct(
            id = "curry_skin_on",
            name = "Homestyle Curry Cut (Skin-On)",
            category = CutCategory.CURRY_CUT,
            description = "Traditional skin-on bone-in cut that locks in natural juices and deep flavour for slow-simmered gravies.",
            price500g = 135,
            price1Kg = 255,
            pieces500g = "10–12 pieces",
            pieces1Kg = "20–24 pieces",
            prepHighlight = "Farm-fresh morning batch",
            imageRes = R.drawable.img_fresh_cuts_1796697143593
        ),
        ChickenProduct(
            id = "biryani_royal",
            name = "Royal Patna Biryani Cut",
            category = CutCategory.BIRYANI_CUT,
            description = "Generous meaty bone-in cuts proportioned to stay juicy and intact through layered dum cooking.",
            price500g = 155,
            price1Kg = 295,
            pieces500g = "7–9 large pieces",
            pieces1Kg = "14–18 large pieces",
            prepHighlight = "Chef-sized for Dum Biryani",
            imageRes = R.drawable.img_fresh_cuts_1796697143593,
            isBestseller = true
        ),
        ChickenProduct(
            id = "biryani_leg_thigh",
            name = "Drumstick & Thigh Biryani Pack",
            category = CutCategory.BIRYANI_CUT,
            description = "All dark-meat whole drumsticks and rich thigh cuts prized for Mughlai & Nawabi biryani.",
            price500g = 175,
            price1Kg = 335,
            pieces500g = "5–6 whole cuts",
            pieces1Kg = "10–12 whole cuts",
            prepHighlight = "Extra juicy • Dark meat only",
            imageRes = R.drawable.img_fresh_cuts_1796697143593
        ),
        ChickenProduct(
            id = "boneless_breast",
            name = "Prime Chicken Breast Boneless",
            category = CutCategory.BONELESS,
            description = "Lean, skinless, zero-bone breast fillets trimmed clean for grills, stir-fries, and high-protein meals.",
            price500g = 195,
            price1Kg = 375,
            pieces500g = "2–3 whole fillets",
            pieces1Kg = "4–6 whole fillets",
            prepHighlight = "100% boneless • High protein",
            imageRes = R.drawable.img_boneless_cuts_1796697145141,
            isBestseller = true
        ),
        ChickenProduct(
            id = "boneless_cubes",
            name = "Tender Boneless Tikka Cubes",
            category = CutCategory.BONELESS,
            description = "Uniform bite-sized boneless thigh and breast cubes ready for curries, chilli chicken, or tawa fry.",
            price500g = 205,
            price1Kg = 395,
            pieces500g = "18–22 cubes",
            pieces1Kg = "36–44 cubes",
            prepHighlight = "Evenly diced • Zero waste",
            imageRes = R.drawable.img_boneless_cuts_1796697145141
        ),
        ChickenProduct(
            id = "marinated_tandoori",
            name = "Shahi Tandoori Chicken",
            category = CutCategory.MARINATED,
            marinadeStyle = MarinatedSubFilter.TANDOORI,
            description = "Scored bone-in cuts marinated in hung curd, Kashmiri red chilli, ginger-garlic & roasted kasuri methi.",
            price500g = 220,
            price1Kg = 420,
            pieces500g = "4–5 scored pieces",
            pieces1Kg = "8–10 scored pieces",
            prepHighlight = "Tandoori • Ready to roast/air-fry",
            imageRes = R.drawable.img_marinated_cuts_1796697143355,
            isBestseller = true
        ),
        ChickenProduct(
            id = "marinated_afghani",
            name = "Creamy Afghani Malai Chicken",
            category = CutCategory.MARINATED,
            marinadeStyle = MarinatedSubFilter.AFGHANI,
            description = "Velvety cashew paste, fresh cream, white pepper, and green cardamom marinade for rich melt-in-mouth bites.",
            price500g = 240,
            price1Kg = 455,
            pieces500g = "12–14 succulent pieces",
            pieces1Kg = "24–28 succulent pieces",
            prepHighlight = "Afghani • Mild & creamy spice",
            imageRes = R.drawable.img_marinated_cuts_1796697143355
        ),
        ChickenProduct(
            id = "marinated_tikka",
            name = "Charcoal Chicken Tikka",
            category = CutCategory.MARINATED,
            marinadeStyle = MarinatedSubFilter.TIKKA,
            description = "Juicy boneless cubes coated in smoky mustard oil, roasted cumin, and house-ground royal garam masala.",
            price500g = 235,
            price1Kg = 445,
            pieces500g = "16–18 tikka cubes",
            pieces1Kg = "32–36 tikka cubes",
            prepHighlight = "Tikka • Boneless & smoky",
            imageRes = R.drawable.img_marinated_cuts_1796697143355,
            isBestseller = true
        )
    )
}
