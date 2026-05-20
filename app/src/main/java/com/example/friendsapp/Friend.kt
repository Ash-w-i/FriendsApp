package com.example.friendsapp

data class Friend(
    val name: String,
    val photoRes: Int,
    val hobbyUrl: String,
    val bio: String
)

// A shared list both screens can access instantly
object FriendsData {
    val list = listOf(
        Friend("Alex", R.drawable.profile_alex, "https://www.cooking.com", "Loves baking sourdough and trying new recipes."),
        Friend("Jamie", R.drawable.profile_jamie, "https://www.wikipedia.org", "Landscape photographer and avid world traveler."),
        Friend("Taylor", R.drawable.profile_taylor, "https://www.chess.com", "Competitive esports enthusiast and chess streamer."),
        Friend("Morgan", R.drawable.profile_morgan, "https://www.nature.org", "Urban gardener obsessed with rare plants.")
    )
}