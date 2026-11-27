package com.rcolejnr.portfolio.core.utils

import com.rcolejnr.portfolio.data.Education
import com.rcolejnr.portfolio.data.Experience
import com.rcolejnr.portfolio.data.Project
import com.rcolejnr.portfolio.data.ProjectLink
import portfolio.composeapp.generated.resources.*

object AppConstants {

    /** Where the site is published; the CVs are served next to index.html (webMain/resources). */
    private const val SITE_URL = "https://rcolejnr.github.io/Portfolio/"

    /** The CV in the site's language: Portuguese when the site is in Portuguese, English otherwise. */
    fun resumeUrl(locale: String) = SITE_URL +
        if (locale.startsWith("pt", ignoreCase = true)) "CV_Ricardo_Miambo_Junior_PT.pdf"
        else "CV_Ricardo_Miambo_Junior_EN.pdf"

    private fun github(url: String) = ProjectLink(Res.string.about_github, url, Res.drawable.github)

    fun getProjects() = listOf(
        Project(
            id = "1",
            name = Res.string.project_ec_name,
            description = Res.string.project_ec_desc,
            shortDescription = Res.string.project_ec_short_desc,
            growth = Res.string.project_ec_growth,
            duration = Res.string.project_ec_duration,
            durationDescription = Res.string.project_ec_duration_desc,
            image = Res.drawable.e_catalogs_background,
            logo = Res.drawable.e_catalogs_logo,
            platform = "Android",
            technologies = getEcsTechStack(),
            challenges = getEcsChallenges(),
            keyFeatures = getEcsKeyFeatures(),
            links = listOf(
                github("https://github.com/rColeJnr/E-Catalog"),
                ProjectLink(
                    Res.string.google_play_store,
                    "https://play.google.com/store/apps/details?id=com.rick.moviecatalog&pcampaignid=web_share",
                    Res.drawable.google_play,
                ),
            ),
        ),
        Project(
            id = "4",
            name = Res.string.project_ps_name,
            description = Res.string.project_ps_desc,
            shortDescription = Res.string.project_ps_short_desc,
            growth = Res.string.project_ps_growth,
            image = Res.drawable.compose_multiplatform,
            logo = Res.drawable.compose_multiplatform,
            duration = Res.string.project_ps_duration,
            durationDescription = Res.string.project_ps_duration_desc,
            platform = "KMP & Microservices",
            technologies = getPsTechStack(),
            challenges = getPsChallenges(),
            keyFeatures = getPsKeyFeatures(),
            // The backend services are public under this account; the KMP app repo is private
            links = listOf(github("https://github.com/ProductiveSocial")),
        ),
        Project(
            id = "5",
            name = Res.string.project_api_name,
            description = Res.string.project_api_desc,
            shortDescription = Res.string.project_api_short_desc,
            growth = Res.string.project_api_growth,
            image = Res.drawable.go_api,
            logo = Res.drawable.go_api,
            duration = Res.string.project_api_duration,
            durationDescription = Res.string.project_api_duration_desc,
            platform = "Go · Backend",
            technologies = getApiTechStack(),
            challenges = getApiChallenges(),
            keyFeatures = getApiKeyFeatures(),
            links = listOf(github("https://github.com/rColeJnr/Jujutsu-Kaisen-API")),
        ),
        Project(
            id = "6",
            name = Res.string.project_cli_name,
            description = Res.string.project_cli_desc,
            shortDescription = Res.string.project_cli_short_desc,
            growth = Res.string.project_cli_growth,
            image = Res.drawable.go_cli,
            logo = Res.drawable.go_cli,
            duration = Res.string.project_cli_duration,
            durationDescription = Res.string.project_cli_duration_desc,
            platform = "Go · CLI/TUI",
            technologies = getCliTechStack(),
            challenges = getCliChallenges(),
            keyFeatures = getCliKeyFeatures(),
            // Not on GitHub yet: add github("https://github.com/rColeJnr/<repo>") once pushed
            links = emptyList(),
        ),
        Project(
            id = "7",
            name = Res.string.project_data_name,
            description = Res.string.project_data_desc,
            shortDescription = Res.string.project_data_short_desc,
            growth = Res.string.project_data_growth,
            image = Res.drawable.data_ml,
            logo = Res.drawable.data_ml,
            duration = Res.string.project_data_duration,
            durationDescription = Res.string.project_data_duration_desc,
            platform = "Python · Data & ML",
            technologies = getDataTechStack(),
            challenges = getDataChallenges(),
            keyFeatures = getDataKeyFeatures(),
            links = listOf(
                ProjectLink(
                    Res.string.link_ml_course,
                    "https://github.com/rColeJnr/Fundamentos-de-Machine-Learning",
                    Res.drawable.github,
                ),
                ProjectLink(
                    Res.string.link_score_predictor,
                    "https://github.com/rColeJnr/predict_anime_score",
                    Res.drawable.github,
                ),
            ),
        ),
        Project(
            id = "2",
            name = Res.string.project_vt_name,
            description = Res.string.project_vt_desc,
            shortDescription = Res.string.project_vt_short_desc,
            growth = Res.string.project_vt_growth,
            image = Res.drawable.viper_todo_list_background,
            logo = Res.drawable.viper_todo_list_logo,
            duration = Res.string.project_vt_duration,
            durationDescription = Res.string.project_vt_duration_desc,
            platform = "iOS",
            technologies = getVTATechStack(),
            challenges = getVTAChallenges(),
            keyFeatures = getVTAKeyFeatures(),
            links = listOf(github("https://github.com/rColeJnr/Viper-Todo-List")),
        ),
        /* Project(
            id = "3",
            name = Res.string.project_bs_name,
            description = Res.string.project_bs_desc,
            shortDescription = Res.string.project_bs_short_desc,
            growth = Res.string.project_bs_growth,
            image = Res.drawable.blank_space_background,
            logo = Res.drawable.blank_space_logo,
            duration = Res.string.project_bs_duration,
            durationDescription = Res.string.project_bs_duration_desc,
            platform = "Android",
            technologies = getBlankSpaceTechStack(),
            challenges = getBlankSpaceChallenges(),
            keyFeatures = getBlankSpaceKeyFeatures(),
            links = listOf(github("https://github.com/spongycode/blank-space")),
        ), */
    )

    fun getExperience() = listOf(
        Experience(
            company = "Patres",
            place = Res.string.exp_patres_place,
            role = Res.string.exp_patres_role,
            period = Res.string.exp_patres_period,
            description = Res.string.exp_patres_desc,
            bullets = listOf(
                Res.string.exp_patres_bullet_1,
                Res.string.exp_patres_bullet_2,
                Res.string.exp_patres_bullet_3,
                Res.string.exp_patres_bullet_4,
                Res.string.exp_patres_bullet_5,
                Res.string.exp_patres_bullet_6,
            ),
        ),
        Experience(
            company = "Byndyusoft",
            place = Res.string.exp_byndyusoft_place,
            role = Res.string.exp_byndyusoft_role,
            period = Res.string.exp_byndyusoft_period,
            description = null,
            bullets = listOf(Res.string.exp_byndyusoft_bullet_1),
        ),
    )

    fun getEducation() = listOf(
        Education(
            institution = Res.string.edu_itmo_name,
            degree = Res.string.edu_itmo_degree,
            period = "2024 – 2026",
            details = listOf(Res.string.edu_itmo_thesis, Res.string.edu_itmo_scholarship),
        ),
        Education(
            institution = Res.string.edu_bstu_name,
            degree = Res.string.edu_bstu_degree,
            period = "2020 – 2024",
            details = listOf(
                Res.string.edu_bstu_thesis,
                Res.string.edu_bstu_scholarship,
                Res.string.edu_bstu_second_degree,
            ),
        ),
        Education(
            institution = Res.string.edu_cert_name,
            degree = Res.string.edu_cert_go,
            period = "",
            details = emptyList(),
        ),
        Education(
            institution = Res.string.edu_udemy_name,
            degree = Res.string.edu_cert_tdd,
            period = "2021",
            details = emptyList(),
        ),
    )

    fun getProgrammingLanguages() = listOf(
        Res.string.skill_kotlin,
        Res.string.skill_golang,
        Res.string.skill_python,
        Res.string.skill_swift,
        Res.string.skill_java,
        Res.string.skill_sql,
    )

    fun getTechSkills() = listOf(
        Res.string.skill_android,
        Res.string.skill_ios,
        Res.string.skill_kmp,
        Res.string.skill_ktor,
        Res.string.tech_fastapi,
        Res.string.skill_rest_api,
        Res.string.tech_postgresql,
        Res.string.skill_docker,
        Res.string.skill_ml,
        Res.string.skill_data_pipelines,
        Res.string.skill_testing,
        Res.string.skill_security,
        Res.string.skill_git,
        Res.string.skill_firebase,
        Res.string.skill_design_patterns,
        Res.string.skill_leetcode,
        Res.string.skill_play_console,
        Res.string.skill_app_store,
    )

    fun getEcsTechStack() = listOf(
        Res.string.skill_kotlin,
        Res.string.tech_android_views,
        Res.string.tech_jetpack_compose,
        Res.string.tech_coroutines,
        Res.string.tech_workmanager,
        Res.string.tech_protobuf,
        Res.string.tech_fb_perf,
        Res.string.tech_fb_analytics,
        Res.string.tech_fb_auth,
        Res.string.skill_hilt,
        Res.string.tech_retrofit,
        Res.string.tech_room,
        Res.string.tech_proto_ds,
        Res.string.tech_jacoco,
        Res.string.tech_paging3,
        Res.string.tech_ui_tests,
        Res.string.tech_keystore,
        Res.string.tech_gradle,
    )

    fun getEcsChallenges() = listOf(
        Res.string.ec_challenge_1,
        Res.string.ec_challenge_2,
        Res.string.ec_challenge_3,
        Res.string.ec_challenge_4,
        Res.string.ec_challenge_5,
        Res.string.ec_challenge_6,
        Res.string.ec_challenge_7,
        Res.string.ec_challenge_8,
        Res.string.ec_challenge_9,
        Res.string.ec_challenge_10,
        Res.string.ec_challenge_11,
        Res.string.ec_challenge_12,
    )

    fun getEcsKeyFeatures() = listOf(
        Res.string.ec_feature_1,
        Res.string.ec_feature_2,
        Res.string.ec_feature_3,
        Res.string.ec_feature_4,
        Res.string.ec_feature_5,
        Res.string.ec_feature_6,
        Res.string.ec_feature_7,
        Res.string.ec_feature_8,
        Res.string.ec_feature_9,
        Res.string.ec_feature_10,
        Res.string.ec_feature_11,
    )

    fun getPsTechStack() = listOf(
        Res.string.skill_kmp,
        Res.string.skill_kotlin,
        Res.string.skill_ktor,
        Res.string.skill_python,
        Res.string.tech_jetpack_compose,
        Res.string.tech_coroutines,
        Res.string.tech_sqldelight,
        Res.string.tech_postgresql,
        Res.string.tech_fastapi,
        Res.string.tech_llm_ai,
        Res.string.tech_streamlit,
        Res.string.tech_docker,
        Res.string.skill_rest_api,
        Res.string.tech_gradle,
    )

    fun getPsChallenges() = listOf(
        Res.string.ps_challenge_1,
        Res.string.ps_challenge_2,
        Res.string.ps_challenge_3,
        Res.string.ps_challenge_4,
    )

    fun getPsKeyFeatures() = listOf(
        Res.string.ps_feature_1,
        Res.string.ps_feature_2,
        Res.string.ps_feature_3,
        Res.string.ps_feature_4,
        Res.string.ps_feature_5,
        Res.string.ps_feature_6,
        Res.string.ps_feature_7,
    )

    fun getApiTechStack() = listOf(
        Res.string.skill_golang,
        Res.string.tech_go_nethttp,
        Res.string.tech_jwt,
        Res.string.tech_sqlite,
        Res.string.tech_rate_limit,
        Res.string.skill_rest_api,
    )

    fun getApiChallenges() = listOf(
        Res.string.api_challenge_1,
        Res.string.api_challenge_2,
        Res.string.api_challenge_3,
    )

    fun getApiKeyFeatures() = listOf(
        Res.string.api_feature_1,
        Res.string.api_feature_2,
        Res.string.api_feature_3,
        Res.string.api_feature_4,
    )

    fun getCliTechStack() = listOf(
        Res.string.skill_golang,
        Res.string.tech_cobra_viper,
        Res.string.tech_termdash,
        Res.string.tech_sqlite,
        Res.string.tech_go_testing,
    )

    fun getCliChallenges() = listOf(
        Res.string.cli_challenge_1,
        Res.string.cli_challenge_2,
        Res.string.cli_challenge_3,
    )

    fun getCliKeyFeatures() = listOf(
        Res.string.cli_feature_1,
        Res.string.cli_feature_2,
        Res.string.cli_feature_3,
        Res.string.cli_feature_4,
        Res.string.cli_feature_5,
    )

    fun getDataTechStack() = listOf(
        Res.string.skill_python,
        Res.string.tech_pandas_sklearn,
        Res.string.tech_xgboost,
        Res.string.tech_streamlit,
        Res.string.tech_snakemake_nextflow,
        Res.string.tech_sqlite,
    )

    fun getDataChallenges() = listOf(
        Res.string.data_challenge_1,
        Res.string.data_challenge_2,
        Res.string.data_challenge_3,
    )

    fun getDataKeyFeatures() = listOf(
        Res.string.data_feature_1,
        Res.string.data_feature_2,
        Res.string.data_feature_3,
        Res.string.data_feature_4,
    )

    fun getVTATechStack() = listOf(
        Res.string.skill_swift,
        Res.string.tech_uikit,
        Res.string.tech_coredata,
        Res.string.tech_userdefaults,
        Res.string.tech_keychain,
        Res.string.tech_urlsession
    )

    fun getVTAChallenges() = listOf(
        Res.string.vt_challenge_1,
        Res.string.vt_challenge_2,
        Res.string.vt_challenge_3,
        Res.string.vt_challenge_4,
        Res.string.vt_challenge_5,
        Res.string.vt_challenge_6
    )

    fun getVTAKeyFeatures() = listOf(
        Res.string.vt_feature_1,
        Res.string.vt_feature_2,
        Res.string.vt_feature_3,
        Res.string.vt_feature_4,
        Res.string.vt_feature_5
    )

    fun getBlankSpaceTechStack() = listOf(
        Res.string.skill_kotlin,
        Res.string.tech_coroutines,
        Res.string.tech_viewmodel,
        Res.string.tech_lifecycle,
        Res.string.tech_nav_component,
        Res.string.skill_firebase,
        Res.string.tech_retrofit,
        Res.string.tech_room,
        Res.string.tech_glide,
        Res.string.tech_material_design,
        Res.string.tech_workmanager,
        Res.string.tech_notifications
    )

    fun getBlankSpaceChallenges() = listOf(
        Res.string.bs_challenge_1,
        Res.string.bs_challenge_2,
        Res.string.bs_challenge_3,
    )

    fun getBlankSpaceKeyFeatures() = listOf(
        Res.string.bs_feature_1,
        Res.string.bs_feature_2,
        Res.string.bs_feature_3,
        Res.string.bs_feature_4,
        Res.string.bs_feature_5,
        Res.string.bs_feature_6,
        Res.string.bs_feature_7,
        Res.string.bs_feature_8
    )
}
