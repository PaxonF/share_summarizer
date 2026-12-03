package com.paxonf.sharesummarizer.utils

object Constants {
    const val DEFAULT_MODEL_ID = "gemini-4-hydrogen"
    const val CUSTOM_MODEL_ID = "custom"

    val AVAILABLE_MODELS: LinkedHashMap<String, String> =
            linkedMapOf(
                    "gemini-4-hydrogen" to "Gemini 4 Hydrogen",
                    "gemini-4-neon" to "Gemini 4 Neon",
                    "gemini-4-argon" to "Gemini 4 Argon",
                    "gemini-4-carbon" to "Gemini 4 Carbon",
                    "gemini-3.8-flash" to "Gemini 3.8 Flash",
                    "gemini-3.5-flash-lite" to "Gemini 3.5 Flash Lite",
                    CUSTOM_MODEL_ID to "Custom API String"
            )

    const val DEFAULT_SUMMARY_PROMPT =
            """Summarize the following text, only using raw markdown formatting if it makes the summary more readable.

The beginning of your response should be a heading of the title of the text being summarized like so:

# Title
"""
}
