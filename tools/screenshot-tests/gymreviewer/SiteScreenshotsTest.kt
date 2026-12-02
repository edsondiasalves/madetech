package com.gymreviewer.app.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.junit4.createComposeRule
import com.gymreviewer.app.model.AppUiState
import com.gymreviewer.app.model.MapBounds
import com.gymreviewer.app.model.MapState
import com.gymreviewer.app.model.RankingState
import com.gymreviewer.app.ui.screen.addreview.AddReviewScreen
import com.gymreviewer.app.ui.screen.gymdetail.GymDetailScreen
import com.gymreviewer.app.ui.screen.map.ListTabContent
import com.gymreviewer.app.ui.screen.profile.ProfileScreen
import com.gymreviewer.app.ui.screen.ranking.RankingContent
import com.gymreviewer.app.ui.theme.GymReviewerTheme
import com.gymreviewer.app.ui.util.LocalAppUiState
import com.gymreviewer.app.usecase.CancelAccountUseCase
import com.gymreviewer.app.usecase.LoadProfileUseCase
import com.gymreviewer.app.usecase.SaveProfileUseCase
import com.gymreviewer.app.util.DefaultAppDispatchers
import com.gymreviewer.app.viewmodel.ProfileViewModel
import com.gymreviewer.core.util.AppResult
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SiteScreenshotsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setUp() {
        SiteScreenshotCapture.applyLanguage()
    }

    private fun shot(name: String, content: @Composable () -> Unit) {
        composeTestRule.setContent {
            GymReviewerTheme(useDarkTheme = true) {
                content()
            }
        }
        composeTestRule.waitForIdle()
        SiteScreenshotCapture.capture(name)
    }

    private fun profileViewModel(): ProfileViewModel {
        val repository = SiteScreenshotUserRepository()
        return ProfileViewModel(
            SiteScreenshotData.user,
            LoadProfileUseCase(repository),
            SaveProfileUseCase(repository),
            CancelAccountUseCase(repository),
            DefaultAppDispatchers()
        )
    }

    @Test
    fun captureMapList() {
        val bounds = MapBounds(38.0, 39.0, -10.0, -9.0)
        shot("01-mapa") {
            ListTabContent(
                uiState = MapState(hasMapTabBeenEntered = true, visibleBounds = bounds),
                visibleGyms = SiteScreenshotData.gyms,
                userLatitude = 38.7117,
                userLongitude = -9.1394,
                userId = "user1",
                showSuggestGymButton = true,
                onSortOptionSelected = {},
                onGymClick = {},
                onNavigateToSuggestGym = {}
            )
        }
    }

    @Test
    fun captureReviewCriteria() {
        shot("02-criterios") {
            AddReviewScreen(
                gym = SiteScreenshotData.gym,
                onBack = {},
                onSubmit = {}
            )
        }
    }

    @Test
    fun captureRankings() {
        shot("03-rankings") {
            RankingContent(
                uiState = RankingState(gymsResult = AppResult.Success(SiteScreenshotData.gyms)),
                appUiState = AppUiState(isPremium = true),
                onLogout = {},
                onNavigateToMyReviews = {},
                onNavigateToSupport = {},
                onNavigateToGym = {},
                onNavigateToSuggestGym = {},
                onPullToRefresh = {},
                onCategorySelected = {},
                onToggleFavoritesOnly = {},
                userLat = 38.7117,
                userLng = -9.1394,
                isGuest = false
            )
        }
    }

    @Test
    fun captureGymDetail() {
        shot("04-unificacao") {
            GymDetailScreen(
                gym = SiteScreenshotData.gym,
                googleReviews = SiteScreenshotData.gym.reviews,
                isLoadingGoogleReviews = false,
                userId = "user1",
                onBack = {},
                shouldShowInterstitial = { false },
                onAddressClick = {},
                onWriteReviewClick = {},
                onDeleteReview = {},
                isDeleting = false,
                isFavorite = true,
                onLoadMoreReviews = {}
            )
        }
    }

    @Test
    fun capturePremium() {
        shot("05-premium") {
            CompositionLocalProvider(LocalAppUiState provides AppUiState(isPremium = false)) {
                ProfileScreen(
                    user = SiteScreenshotData.user,
                    onLogout = {},
                    onNavigateToMyReviews = {},
                    onNavigateToSupport = {},
                    onNavigateToSuggestGym = {},
                    onAccountCancelled = {},
                    viewModel = profileViewModel()
                )
            }
        }
    }

    @Test
    fun captureProfileGuest() {
        shot("06-perfil") {
            CompositionLocalProvider(
                LocalAppUiState provides AppUiState(isGuest = true, isPremium = true)
            ) {
                ProfileScreen(
                    user = SiteScreenshotData.user,
                    onLogout = {},
                    onNavigateToMyReviews = {},
                    onNavigateToSupport = {},
                    onNavigateToSuggestGym = {},
                    onAccountCancelled = {},
                    viewModel = profileViewModel(),
                    isGuest = true
                )
            }
        }
    }
}
