package com.scrutinium.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
import com.scrutinium.app.data.model.Question
import com.scrutinium.app.data.model.VoteResult
import com.scrutinium.app.ui.screens.demographics.DemographicsScreen
import com.scrutinium.app.ui.screens.history.HistoryScreen
import com.scrutinium.app.ui.screens.home.MainScreen
import com.scrutinium.app.ui.screens.privacy.PrivacyAccountScreen
import com.scrutinium.app.ui.screens.submit.SubmitCandidateQuestionScreen
import com.scrutinium.app.ui.screens.upcoming.UpcomingQuestionsScreen
import com.scrutinium.app.ui.theme.AnimatedBgColors
import com.scrutinium.app.ui.theme.ScrutiniumTheme
import com.scrutinium.app.ui.viewmodel.app.AppUiState
import com.scrutinium.app.ui.viewmodel.candidate.CandidateUiState
import com.scrutinium.app.ui.viewmodel.demographics.DemographicsUiState
import com.scrutinium.app.ui.viewmodel.history.HistoryUiState
import com.scrutinium.app.ui.viewmodel.home.HomeUiState
import com.scrutinium.app.ui.viewmodel.upcoming.UpcomingUiState
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SiteScreenshotsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val siteLanguage: String
        get() = SiteScreenshotCapture.language

    private val appLanguage: String
        get() = if (siteLanguage == "en") "en" else "pt"

    @Before
    fun setUp() {
        SiteScreenshotCapture.applyLanguage()
    }

    private fun shot(name: String, content: @Composable () -> Unit) {
        composeTestRule.setContent {
            ScrutiniumTheme(isDark = false, lang = appLanguage) {
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(Brush.linearGradient(AnimatedBgColors(false)))
                        .safeContentPadding()
                ) {
                    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
                        Spacer(Modifier.height(12.dp))
                        content()
                        Spacer(Modifier.height(16.dp))
                    }
                }
            }
        }
        composeTestRule.waitForIdle()
        SiteScreenshotCapture.capture(name)
    }

    @Test
    fun captureVote() {
        shot("01-vote") {
            MainScreen(
                appState = AppUiState(loading = false, appConfig = SiteScreenshotData.config),
                homeState = HomeUiState(
                    currentQuestion = SiteScreenshotData.question(appLanguage),
                    todayDate = SiteScreenshotData.todayDate(appLanguage),
                    dailyActions = SiteScreenshotData.dailyActions(appLanguage),
                ),
                todayDate = SiteScreenshotData.todayDate(appLanguage),
                onVote = {},
                onShowResults = {},
                onShare = {},
                onSubmitClick = {},
                onDismissLimitDialog = {},
                onViewPrevDay = {},
                onViewNextDay = {},
            )
        }
    }

    @Test
    fun captureResults() {
        shot("02-results") {
            MainScreen(
                appState = AppUiState(loading = false, appConfig = SiteScreenshotData.config),
                homeState = HomeUiState(
                    currentQuestion = SiteScreenshotData.question(appLanguage),
                    vote = SiteScreenshotData.question(appLanguage).optionA,
                    showResults = true,
                    result = VoteResult(842, 538),
                    todayDate = SiteScreenshotData.todayDate(appLanguage),
                    dailyActions = SiteScreenshotData.dailyActions(appLanguage),
                ),
                todayDate = SiteScreenshotData.todayDate(appLanguage),
                onVote = {},
                onShowResults = {},
                onShare = {},
                onSubmitClick = {},
                onDismissLimitDialog = {},
                onViewPrevDay = {},
                onViewNextDay = {},
            )
        }
    }

    @Test
    fun captureUpcoming() {
        shot("03-upcoming") {
            UpcomingQuestionsScreen(
                state = UpcomingUiState(
                    candidates = SiteScreenshotData.candidates(appLanguage),
                    dailyActions = SiteScreenshotData.dailyActions(appLanguage),
                ),
                appState = AppUiState(loading = false, appConfig = SiteScreenshotData.config),
                onCandidateAction = { _, _ -> },
                onClearCandidateVotes = {},
                onSubmitNew = {},
            )
        }
    }

    @Test
    fun captureHistory() {
        shot("04-history") {
            HistoryScreen(
                state = HistoryUiState(history = SiteScreenshotData.history(appLanguage)),
                appConfig = SiteScreenshotData.config,
                onRecordClick = {},
            )
        }
    }

    @Test
    fun captureSubmit() {
        shot("05-submit") {
            SubmitCandidateQuestionScreen(
                state = CandidateUiState(candidatesQuestions = SiteScreenshotData.candidates(appLanguage)),
                homeState = HomeUiState(
                    currentQuestion = SiteScreenshotData.question(appLanguage),
                    todayDate = SiteScreenshotData.todayDate(appLanguage),
                ),
                todayDate = SiteScreenshotData.todayDate(appLanguage),
                uid = "u-rita",
                allowNewQuestions = true,
                onSubmit = {},
            )
        }
    }

    @Test
    fun capturePrivacy() {
        shot("06-privacy") {
            PrivacyAccountScreen(
                signedIn = true,
                deleting = false,
                message = null,
                onDeleteAccount = {},
                onDismissMessage = {},
            )
        }
    }
}
