package com.gymreviewer.app.screens

import com.gymreviewer.app.auth.UserProfile
import com.gymreviewer.app.model.ProfileState
import com.gymreviewer.app.repository.UserRepository
import com.gymreviewer.app.usecase.FeatureToggles
import com.gymreviewer.core.model.Gym
import com.gymreviewer.core.model.GymReview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

object SiteScreenshotData {
    private val weekHours = listOf(
        "Monday: 07:00 AM – 11:00 PM",
        "Tuesday: 07:00 AM – 11:00 PM",
        "Wednesday: 07:00 AM – 11:00 PM",
        "Thursday: 07:00 AM – 11:00 PM",
        "Friday: 07:00 AM – 11:00 PM",
        "Saturday: 09:00 AM – 07:00 PM",
        "Sunday: 09:00 AM – 03:00 PM"
    )

    val gym = Gym(
        id = "fitness-hut-almada",
        name = "Fitness Hut Almada",
        address = "Almada Forum, R. Sérgio Malpique 10 a 14, 2815-500 Almada",
        website = "https://fitnesshut.pt",
        phone = null,
        rating = 4.7,
        googleRating = 4.2,
        reviewCount = 137,
        type = "gym",
        openState = "Open",
        city = "Almada",
        country = "Portugal",
        latitude = 38.6625,
        longitude = -9.1690,
        openingHours = weekHours,
        reviews = listOf(
            GymReview(
                authorName = "João Silva",
                rating = 5,
                text = "Muito bem equipado e com ótimo ambiente. Os treinos de grupo são excelentes.",
                time = 1764547200000,
                relativeTimeDescription = "há 2 semanas",
                type = "user_review",
                userId = "user1"
            ),
            GymReview(
                authorName = "Marta Costa",
                rating = 4,
                text = "Bom ginásio e com bons horários. Ao final da tarde fica bastante cheio.",
                time = 1764115200000,
                relativeTimeDescription = "há 3 semanas",
                type = "user_review",
                userId = "user2"
            ),
            GymReview(
                authorName = "Ricardo Nunes",
                rating = 4,
                text = "Boa localização junto ao Almada Forum e equipamento recente.",
                time = 1763510400000,
                relativeTimeDescription = "há 1 mês",
                type = "google_review"
            )
        )
    )

    val gym2 = Gym(
        id = "solinca-light-almada",
        name = "Solinca Light Almada",
        address = "R. Joaquim Pires Jorge 18, 2810-083 Almada",
        website = "https://www.solinca.pt",
        phone = "+351 930 574 174",
        rating = 4.5,
        googleRating = 3.9,
        reviewCount = 209,
        type = "gym",
        openState = "Open",
        city = "Almada",
        country = "Portugal",
        latitude = 38.6554,
        longitude = -9.1607,
        openingHours = weekHours
    )

    val gym3 = Gym(
        id = "fitness-up-almada",
        name = "Fitness UP Almada",
        address = "R. Garcia de Orta 2, 2800-698 Almada",
        website = "https://www.fitnessup.pt",
        phone = "+351 252 023 493",
        rating = 4.3,
        googleRating = 3.6,
        reviewCount = 201,
        type = "gym",
        openState = "Open",
        city = "Almada",
        country = "Portugal",
        latitude = 38.6797,
        longitude = -9.1573,
        openingHours = weekHours
    )

    val gym4 = Gym(
        id = "level-health-club-almada",
        name = "Level Health Club",
        address = "R. Marcos de Assunção 8, 2805-290 Almada",
        website = "https://levelhealthclub.pt",
        phone = "+351 21 099 5117",
        rating = 4.0,
        googleRating = 3.3,
        reviewCount = 125,
        type = "gym",
        openState = "Open",
        city = "Almada",
        country = "Portugal",
        latitude = 38.6742,
        longitude = -9.1684,
        openingHours = weekHours
    )

    val gyms = listOf(gym, gym2, gym3, gym4)

    val user = UserProfile(
        uid = "user1",
        displayName = "João Silva",
        email = "joao@example.com",
        photoUrl = null
    )
}

class SiteScreenshotUserRepository : UserRepository {
    override suspend fun ensureUserExists(
        uid: String,
        displayName: String?,
        email: String?,
        photoUrl: String?
    ): Boolean = true

    override suspend fun saveProfile(uid: String, state: ProfileState): Boolean = true
    override suspend fun loadProfile(uid: String): ProfileState? = null
    override suspend fun isVerified(uid: String): Boolean = true
    override suspend fun isPremium(uid: String): Boolean = true
    override suspend fun setPremium(uid: String, value: Boolean): Boolean = true
    override suspend fun cancelAccount(uid: String): Boolean = true
    override fun observeBlockedStatus(uid: String): Flow<Boolean> = MutableStateFlow(false)
    override fun observeFavorites(uid: String): Flow<Set<String>> = MutableStateFlow(emptySet())
    override suspend fun toggleFavorite(uid: String, gymId: String): Boolean = true
    override fun observeFeatureToggles(): Flow<FeatureToggles> = MutableStateFlow(
        FeatureToggles(
            showAddReviewButton = true,
            showSuggestGymButton = true,
            showGoogleReviews = true,
            showAppReviews = true
        )
    )
}
