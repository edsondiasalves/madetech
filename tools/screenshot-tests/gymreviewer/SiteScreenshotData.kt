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
    private val chiadoHours = listOf(
        "Monday: 07:00 AM – 09:00 PM",
        "Tuesday: 07:00 AM – 09:00 PM",
        "Wednesday: 07:00 AM – 09:00 PM",
        "Thursday: 07:00 AM – 09:00 PM",
        "Friday: 07:00 AM – 09:00 PM",
        "Saturday: 08:00 AM – 01:00 PM",
        "Sunday: Closed"
    )

    private val gcpHours = listOf(
        "Monday: 07:00 AM – 10:00 PM",
        "Tuesday: 07:00 AM – 10:00 PM",
        "Wednesday: 07:00 AM – 10:00 PM",
        "Thursday: 07:00 AM – 10:00 PM",
        "Friday: 07:00 AM – 10:00 PM",
        "Saturday: 09:00 AM – 08:00 PM",
        "Sunday: 09:00 AM – 02:00 PM"
    )

    private val vivaGymHours = listOf(
        "Monday: 06:00 AM – 11:00 PM",
        "Tuesday: 06:00 AM – 11:00 PM",
        "Wednesday: 06:00 AM – 11:00 PM",
        "Thursday: 06:00 AM – 11:00 PM",
        "Friday: 06:00 AM – 11:00 PM",
        "Saturday: 08:30 AM – 08:30 PM",
        "Sunday: 08:30 AM – 03:00 PM"
    )

    private val holmesPlaceHours = listOf(
        "Monday: 06:30 AM – 11:00 PM",
        "Tuesday: 06:30 AM – 11:00 PM",
        "Wednesday: 06:30 AM – 11:00 PM",
        "Thursday: 06:30 AM – 11:00 PM",
        "Friday: 06:30 AM – 11:00 PM",
        "Saturday: 09:00 AM – 08:00 PM",
        "Sunday: 09:00 AM – 06:00 PM"
    )

    val gym = Gym(
        id = "chiado-training-club",
        name = "Chiado Training Club",
        address = "R. Vítor Cordon 43, 1200-483 Lisboa",
        website = "https://www.chiadotrainingclub.com",
        phone = "+351 935 422 128",
        rating = 4.7,
        googleRating = 4.6,
        reviewCount = 96,
        type = "gym",
        openState = "Open",
        city = "Lisboa",
        country = "Portugal",
        latitude = 38.7079946,
        longitude = -9.1410430,
        openingHours = chiadoHours,
        reviews = listOf(
            GymReview(
                authorName = "João Silva",
                rating = 5,
                text = "Estúdio muito cuidado no Chiado, treino personalizado e ambiente calmo.",
                time = 1764547200000,
                relativeTimeDescription = "há 2 semanas",
                type = "user_review",
                userId = "user1"
            ),
            GymReview(
                authorName = "Marta Costa",
                rating = 4,
                text = "Excelente acompanhamento e bons horários. Ao final do dia fica mais cheio.",
                time = 1764115200000,
                relativeTimeDescription = "há 3 semanas",
                type = "user_review",
                userId = "user2"
            ),
            GymReview(
                authorName = "Ricardo Nunes",
                rating = 5,
                text = "Localização perfeita no centro de Lisboa e equipamento recente.",
                time = 1763510400000,
                relativeTimeDescription = "há 1 mês",
                type = "google_review"
            )
        )
    )

    val gym2 = Gym(
        id = "ginasio-clube-portugues",
        name = "Ginásio Clube Português",
        address = "Praça Ginásio Clube Português 1, 1250-111 Lisboa",
        website = "https://gcp.pt",
        phone = "+351 969 293 196",
        rating = 4.6,
        googleRating = 4.6,
        reviewCount = 989,
        type = "gym",
        openState = "Open",
        city = "Lisboa",
        country = "Portugal",
        latitude = 38.7216233,
        longitude = -9.1567611,
        openingHours = gcpHours
    )

    val gym3 = Gym(
        id = "vivagym-marques-pombal",
        name = "VivaGym Marquês de Pombal",
        address = "R. Alexandre Herculano 2, 1150-006 Lisboa",
        website = "https://www.vivagym.com/pt-pt/ginasios/lisboa/lisboa-centro/",
        phone = null,
        rating = 4.0,
        googleRating = 4.0,
        reviewCount = 959,
        type = "gym",
        openState = "Open",
        city = "Lisboa",
        country = "Portugal",
        latitude = 38.7247265,
        longitude = -9.1463257,
        openingHours = vivaGymHours
    )

    val gym4 = Gym(
        id = "holmes-place-palacio-sottomayor",
        name = "Holmes Place Palácio SottoMayor",
        address = "Av. Fontes Pereira de Melo 16, 1150-999 Lisboa",
        website = "https://www.holmesplace.com/pt/pt",
        phone = null,
        rating = 4.0,
        googleRating = 4.0,
        reviewCount = 1375,
        type = "gym",
        openState = "Open",
        city = "Lisboa",
        country = "Portugal",
        latitude = 38.7285322,
        longitude = -9.1472341,
        openingHours = holmesPlaceHours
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
