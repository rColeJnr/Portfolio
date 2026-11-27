package com.rcolejnr.portfolio.data

import org.jetbrains.compose.resources.StringResource

/** A job in the Experience section. */
data class Experience(
    val company: String,
    /** City and country, plus "remote" where it applies. */
    val place: StringResource,
    val role: StringResource,
    val period: StringResource,
    val description: StringResource?,
    val bullets: List<StringResource>,
)

/** A degree (or certificate) in the Education section. */
data class Education(
    val institution: StringResource,
    val degree: StringResource,
    val period: String,
    val details: List<StringResource>,
)
