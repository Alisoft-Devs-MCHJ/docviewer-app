package uz.alisoft.office.data.utils

fun handleMalformednutrimentsJson(malformedJson: String): String =
    malformedJson.replace("unit\":,", "unit\":\"   --   \",")
        .replace(":,", ":-1,")
fun handleMalformedNutrimentsJson(malformedJson: String): String =
    malformedJson.replace("unit\":,", "unit\":\"   --   \",")
        .replace(":,", ":-1,")
