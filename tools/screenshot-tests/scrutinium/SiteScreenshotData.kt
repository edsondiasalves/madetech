package com.scrutinium.app.screens

import com.scrutinium.app.data.config.AppConfig
import com.scrutinium.app.data.model.AnswerRecord
import com.scrutinium.app.data.model.CandidateQuestion
import com.scrutinium.app.data.model.DailyActions
import com.scrutinium.app.data.model.DemographicBreakdown
import com.scrutinium.app.data.model.Question
import com.scrutinium.app.data.model.QuestionDemographics
import com.scrutinium.app.data.model.VoteResult

object SiteScreenshotData {

    private fun langCode(siteLanguage: String): String =
        if (siteLanguage == "en") "en" else "pt"

    fun question(language: String): Question {
        val pt = langCode(language) == "pt"
        return Question(
            id = 42,
            text = if (pt) "Deve o voto ser obrigatório em Portugal?" else "Should voting be mandatory in Portugal?",
            optionA = if (pt) "Sim, para todos" else "Yes, for everyone",
            optionB = if (pt) "Não, deve ser livre" else "No, it should be optional",
            creatorName = if (pt) "Ana Martins" else "Ana Martins",
            lang = langCode(language),
        )
    }

    fun candidates(language: String): List<CandidateQuestion> {
        val pt = langCode(language) == "pt"
        return listOf(
            CandidateQuestion(
                id = 101,
                text = if (pt) "Devem as escolas servir refeições vegetarianas todos os dias?" else "Should schools serve vegetarian meals every day?",
                optionA = if (pt) "Sim" else "Yes",
                optionB = if (pt) "Não" else "No",
                votes = 48,
                date = "2026-12-02",
                creatorName = "Rita",
                creatorUid = "u-rita",
                lang = langCode(language),
                status = "approved",
            ),
            CandidateQuestion(
                id = 102,
                text = if (pt) "Deve o transporte público ser gratuito aos fins de semana?" else "Should public transport be free at weekends?",
                optionA = if (pt) "Sim" else "Yes",
                optionB = if (pt) "Não" else "No",
                votes = 35,
                date = "2026-12-02",
                creatorName = "Miguel",
                creatorUid = "u-miguel",
                lang = langCode(language),
                status = "approved",
            ),
            CandidateQuestion(
                id = 103,
                text = if (pt) "Devemos limitar o uso de telemóveis nas escolas?" else "Should mobile phone use in schools be limited?",
                optionA = if (pt) "Sim" else "Yes",
                optionB = if (pt) "Não" else "No",
                votes = 27,
                date = "2026-12-02",
                creatorName = "Inês",
                creatorUid = "u-ines",
                lang = langCode(language),
                status = "approved",
            ),
            CandidateQuestion(
                id = 104,
                text = if (pt) "Deve haver mais zonas verdes nas cidades?" else "Should cities have more green spaces?",
                optionA = if (pt) "Sim" else "Yes",
                optionB = if (pt) "Não" else "No",
                votes = 19,
                date = "2026-12-02",
                creatorName = "Tomás",
                creatorUid = "u-tomas",
                lang = langCode(language),
                status = "approved",
            ),
        )
    }

    fun history(language: String): List<AnswerRecord> {
        val pt = langCode(language) == "pt"
        return listOf(
            AnswerRecord(
                question = Question(
                    1,
                    if (pt) "Deve o horário de verão acabar?" else "Should daylight saving time end?",
                    if (pt) "Sim" else "Yes",
                    if (pt) "Não" else "No",
                    lang = langCode(language),
                ),
                chosenOption = if (pt) "Sim" else "Yes",
                result = VoteResult(742, 318),
                date = "2026-12-01",
                lang = langCode(language),
            ),
            AnswerRecord(
                question = Question(
                    2,
                    if (pt) "Devem os transportes públicos ser gratuitos?" else "Should public transport be free?",
                    if (pt) "Sim" else "Yes",
                    if (pt) "Não" else "No",
                    lang = langCode(language),
                ),
                chosenOption = if (pt) "Sim" else "Yes",
                result = VoteResult(604, 431),
                date = "2026-11-30",
                lang = langCode(language),
            ),
            AnswerRecord(
                question = Question(
                    3,
                    if (pt) "Deve o teletrabalho ser um direito?" else "Should remote work be a right?",
                    if (pt) "Sim" else "Yes",
                    if (pt) "Não" else "No",
                    lang = langCode(language),
                ),
                chosenOption = if (pt) "Não" else "No",
                result = VoteResult(455, 512),
                date = "2026-11-29",
                lang = langCode(language),
            ),
            AnswerRecord(
                question = Question(
                    4,
                    if (pt) "Mais ciclovias nas cidades?" else "More bike lanes in cities?",
                    if (pt) "Sim" else "Yes",
                    if (pt) "Não" else "No",
                    lang = langCode(language),
                ),
                chosenOption = if (pt) "Sim" else "Yes",
                result = VoteResult(821, 204),
                date = "2026-11-28",
                lang = langCode(language),
            ),
            AnswerRecord(
                question = Question(
                    5,
                    if (pt) "Devem as redes sociais ser verificadas?" else "Should social media be verified?",
                    if (pt) "Sim" else "Yes",
                    if (pt) "Não" else "No",
                    lang = langCode(language),
                ),
                chosenOption = if (pt) "Sim" else "Yes",
                result = VoteResult(538, 387),
                date = "2026-11-27",
                lang = langCode(language),
            ),
        )
    }

    fun demographics(language: String): QuestionDemographics {
        val pt = langCode(language) == "pt"
        fun label(a: String, b: String) = if (pt) a else b
        return QuestionDemographics(
            overallA = 0.61f,
            overallB = 0.39f,
            byGender = listOf(
                DemographicBreakdown(label("Feminino", "Female"), 0.66f, 0.34f),
                DemographicBreakdown(label("Masculino", "Male"), 0.55f, 0.45f),
                DemographicBreakdown(label("Outro", "Other"), 0.60f, 0.40f),
            ),
            byAge = listOf(
                DemographicBreakdown("18–24", 0.72f, 0.28f),
                DemographicBreakdown("25–34", 0.64f, 0.36f),
                DemographicBreakdown("35–44", 0.58f, 0.42f),
                DemographicBreakdown("45–54", 0.52f, 0.48f),
                DemographicBreakdown("55+", 0.47f, 0.53f),
            ),
            byEducation = listOf(
                DemographicBreakdown(label("Básico", "Primary"), 0.48f, 0.52f),
                DemographicBreakdown(label("Secundário", "Secondary"), 0.57f, 0.43f),
                DemographicBreakdown(label("Licenciatura", "Degree"), 0.66f, 0.34f),
                DemographicBreakdown(label("Mestrado+", "Master's+"), 0.70f, 0.30f),
            ),
            byContinent = listOf(
                DemographicBreakdown(label("Europa", "Europe"), 0.61f, 0.39f),
                DemographicBreakdown(label("América do Sul", "South America"), 0.58f, 0.42f),
                DemographicBreakdown(label("África", "Africa"), 0.63f, 0.37f),
                DemographicBreakdown(label("Ásia", "Asia"), 0.59f, 0.41f),
            ),
            byPoliticalOrientation = listOf(
                DemographicBreakdown(label("Esquerda", "Left"), 0.73f, 0.27f),
                DemographicBreakdown(label("Centro", "Centre"), 0.62f, 0.38f),
                DemographicBreakdown(label("Direita", "Right"), 0.49f, 0.51f),
            ),
        )
    }

    fun todayDate(language: String): String = "2026-12-02"

    fun dailyActions(language: String): DailyActions = DailyActions(
        date = "2026-12-02",
        voteCounts = mapOf(langCode(language) to 2),
    )

    val config: AppConfig
        get() = AppConfig(
            showAdsBanner = false,
            showAdsInterstitial = false,
            showAdsNative = false,
            allowNewQuestions = true,
            allowVotesToday = true,
            allowVotesTomorrow = true,
            allowResults = true,
            allowPreviousQuestions = true,
        )
}
