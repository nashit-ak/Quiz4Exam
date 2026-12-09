package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 2: English Grammar - Parts of Speech & Articles
 */
object GeneralLanguageLevel2 {
    const val TOPIC_EN = "English Grammar - Parts of Speech & Articles"
    const val TOPIC_HI = "अंग्रेजी व्याकरण - पार्ट्स ऑफ स्पीच एवं आर्टिकल्स"

    val questions: List<Question> = listOf(
        Question(
            id = 311,
            questionText = "Choose the correct article: \"Copper is ___ useful metal.\"",
            options = listOf("an", "a", "the", "no article required"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "Although 'useful' begins with the vowel letter 'u', its initial phonetic sound is a consonant sound ('yu' /j/), so 'a' is used instead of 'an'."
        ),
        Question(
            id = 312,
            questionText = "Identify the abstract noun among the following options:",
            options = listOf("Gold", "Teacher", "Honesty", "Fleet"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'Honesty' is an abstract noun as it represents an intangible quality, state, or concept that cannot be physically touched or seen."
        ),
        Question(
            id = 313,
            questionText = "Which sentence correctly uses a reflexive pronoun?",
            options = listOf(
                "He hurt himself while playing.",
                "He hurt him while playing.",
                "Himself played well.",
                "He and himself went there."
            ),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'Himself' functions as a reflexive pronoun when the subject and the direct object of the verb refer to the exact same person."
        ),
        Question(
            id = 314,
            questionText = "Choose the correct collective noun: \"A ___ of lions was spotted resting under the shade.\"",
            options = listOf("pack", "pride", "herd", "flock"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "The standard collective noun used specifically for a group or family of lions is a 'pride'."
        ),
        Question(
            id = 315,
            questionText = "Fill in the blank with the correct degree of adjective: \"Mount Everest is the ___ peak in the world.\"",
            options = listOf("higher", "most high", "high", "highest"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "When comparing more than two entities globally with the definite article 'the', the superlative degree ('highest') must be used."
        ),
        Question(
            id = 316,
            questionText = "In the sentence \"She sang very sweetly\", what part of speech is the word 'sweetly'?",
            options = listOf("Adverb", "Adjective", "Verb", "Noun"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'Sweetly' modifies the action verb 'sang' by specifying how she sang, which makes it an adverb of manner."
        ),
        Question(
            id = 317,
            questionText = "Fill in the blank: \"She is ___ European scientist working on clean energy.\"",
            options = listOf("an", "the", "a", "no article"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "The word 'European' begins with the phonetic consonant glide sound /j/ ('yoo'), so the indefinite article 'a' is grammatically correct."
        ),
        Question(
            id = 318,
            questionText = "Identify the conjunction in the sentence: \"He worked hard yet he failed.\"",
            options = listOf("hard", "worked", "failed", "yet"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "'Yet' connects two independent clauses expressing contrast, functioning as a coordinating conjunction."
        ),
        Question(
            id = 319,
            questionText = "What is the plural form of the irregular noun 'Hypothesis'?",
            options = listOf("Hypotheses", "Hypothesis", "Hypothesises", "Hypothesi"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "Classical Greek-derived English nouns ending in '-is' change to '-es' in their plural forms (e.g., basis -> bases, hypothesis -> hypotheses)."
        ),
        Question(
            id = 320,
            questionText = "Which word is an uncountable noun that never takes an indefinite article 'a/an'?",
            options = listOf("Table", "Information", "Coin", "Pen"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'Information' is strictly an uncountable noun in English; it cannot be made plural ('informations' is incorrect) and cannot take 'a/an'."
        )
    )

    val questionsEn: List<Question> = questions

    val questionsHi: List<Question> = listOf(
        Question(
            id = 311,
            questionText = "सही आर्टिकल चुनिए: \"Copper is ___ useful metal.\"",
            options = listOf("an", "a", "the", "कोई आर्टिकल आवश्यक नहीं"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "यद्यपि 'useful' स्वर अक्षर 'u' से शुरू होता है, इसकी प्रारंभिक ध्वनि व्यंजन ('यू' /j/) है, इसलिए 'an' के स्थान पर 'a' का प्रयोग होगा।"
        ),
        Question(
            id = 312,
            questionText = "निम्नलिखित विकल्पों में से भाववाचक संज्ञा (Abstract Noun) पहचानिए:",
            options = listOf("Gold (सोना)", "Teacher (शिक्षक)", "Honesty (ईमानदारी)", "Fleet (बेड़ा)"),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "'Honesty' (ईमानदारी) एक भाववाचक संज्ञा (Abstract Noun) है क्योंकि यह एक अमूर्त गुण या भाव को दर्शाती है जिसे छुआ या देखा नहीं जा सकता।"
        ),
        Question(
            id = 313,
            questionText = "किस वाक्य में निजवाचक सर्वनाम (Reflexive Pronoun) का सही प्रयोग हुआ है?",
            options = listOf(
                "He hurt himself while playing.",
                "He hurt him while playing.",
                "Himself played well.",
                "He and himself went there."
            ),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "जब वाक्य का कर्ता और कर्म एक ही व्यक्ति हों, तब 'Himself' निजवाचक सर्वनाम (Reflexive Pronoun) के रूप में कार्य करता है।"
        ),
        Question(
            id = 314,
            questionText = "सही समूहवाचक संज्ञा (Collective Noun) चुनिए: \"A ___ of lions was spotted resting under the shade.\"",
            options = listOf("pack", "pride", "herd", "flock"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "अंग्रेजी में शेरों के समूह के लिए प्रयुक्त मानक समूहवाचक संज्ञा 'pride' है।"
        ),
        Question(
            id = 315,
            questionText = "विशेषण की सही अवस्था (Degree of Adjective) से रिक्त स्थान भरिए: \"Mount Everest is the ___ peak in the world.\"",
            options = listOf("higher", "most high", "high", "highest"),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "दो से अधिक वस्तुओं की तुलना करने और निश्चित आर्टिकल 'the' के साथ हमेशा उत्तमावस्था (Superlative Degree — 'highest') का प्रयोग किया जाता है।"
        ),
        Question(
            id = 316,
            questionText = "वाक्य \"She sang very sweetly\" में 'sweetly' शब्द किस शब्द-भेद (Part of Speech) का उदाहरण है?",
            options = listOf("Adverb (क्रियाविशेषण)", "Adjective (विशेषण)", "Verb (क्रिया)", "Noun (संज्ञा)"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "'Sweetly' क्रिया 'sang' की विशेषता बताता है कि उसने कैसे गाया, इसलिए यह रीतिवाचक क्रियाविशेषण (Adverb of Manner) है।"
        ),
        Question(
            id = 317,
            questionText = "रिक्त स्थान भरिए: \"She is ___ European scientist working on clean energy.\"",
            options = listOf("an", "the", "a", "कोई आर्टिकल नहीं"),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "'European' शब्द का उच्चारण व्यंजन ध्वनि /j/ ('यू') से प्रारंभ होता है, इसलिए व्याकरणिक रूप से 'a' सही आर्टिकल है।"
        ),
        Question(
            id = 318,
            questionText = "वाक्य \"He worked hard yet he failed.\" में समुच्चयबोधक (Conjunction) शब्द पहचानिए:",
            options = listOf("hard", "worked", "failed", "yet"),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "'Yet' दो स्वतंत्र उपवाक्यों के बीच विरोध को जोड़ता है, इसलिए यह एक समन्वयक समुच्चयबोधक (Coordinating Conjunction) है।"
        ),
        Question(
            id = 319,
            questionText = "अनियमित संज्ञा 'Hypothesis' का बहुवचन (Plural) रूप क्या है?",
            options = listOf("Hypotheses", "Hypothesis", "Hypothesises", "Hypothesi"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "ग्रीक मूल के '-is' पर समाप्त होने वाले अंग्रेजी शब्दों का बहुवचन '-es' में बदलकर बनता है (जैसे basis -> bases, hypothesis -> hypotheses)।"
        ),
        Question(
            id = 320,
            questionText = "निम्नलिखित में से कौन सा शब्द अगणनीय संज्ञा (Uncountable Noun) है जिसके पहले कभी 'a/an' नहीं लगता?",
            options = listOf("Table", "Information", "Coin", "Pen"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Information' अंग्रेजी में एक अगणनीय संज्ञा (Uncountable Noun) है; इसका बहुवचन ('informations') नहीं बनता और इसके आगे 'a/an' नहीं लगता।"
        )
    )
}
