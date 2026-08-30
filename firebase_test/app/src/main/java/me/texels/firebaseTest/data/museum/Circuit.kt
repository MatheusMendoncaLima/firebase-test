package me.texels.firebaseTest.data.museum

data class Circuit(
    val id: Int,
    val name: String,
    val year: String,
    val inventor: String,
    val category: String,
    val image: Int,
    val shortDescription: String,
    val history: String,
    val howItWorks: String,
    val components: List<String>,
    val curiosities: List<String>
)