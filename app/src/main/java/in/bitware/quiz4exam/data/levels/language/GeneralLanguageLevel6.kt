package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 6: English Vocabulary - Synonyms & Antonyms
 */
object GeneralLanguageLevel6 {
    const val TOPIC_EN = "English Vocabulary - Synonyms & Antonyms"
    const val TOPIC_HI = "अंग्रेजी शब्दावली - पर्यायवाची एवं विलोम शब्द"

    val questions: List<Question> = listOf(
        Question(
            id = 351,
            questionText = "What is the accurate SYNONYM of the word 'CANDID'?",
            options = listOf("Deceptive", "Frank / Honest", "Shy", "Arrogant"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'Candid' describes someone who is completely truthful, straightforward, and sincere in speech."
        ),
        Question(
            id = 352,
            questionText = "What is the ANTONYM of the word 'METICULOUS'?",
            options = listOf("Thorough", "Painstaking", "Careless", "Accurate"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'Meticulous' means showing great attention to detail and being very careful; its direct opposite is 'careless'."
        ),
        Question(
            id = 353,
            questionText = "Choose the correct SYNONYM for 'AMELIORATE':",
            options = listOf("Improve", "Worsen", "Destroy", "Delay"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'To ameliorate' means to make something bad or unsatisfactory better or more tolerable (to improve)."
        ),
        Question(
            id = 354,
            questionText = "Choose the correct ANTONYM for 'EPHEMERAL':",
            options = listOf("Transient", "Permanent", "Short-lived", "Fleeting"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'Ephemeral' means lasting for a very short time; therefore, 'permanent' is the exact antonym."
        ),
        Question(
            id = 355,
            questionText = "What is the SYNONYM of the word 'PRAGMATIC'?",
            options = listOf("Theoretical", "Idealistic", "Imaginary", "Practical"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "'Pragmatic' refers to dealing with things sensibly and realistically based on practical considerations rather than theory."
        ),
        Question(
            id = 356,
            questionText = "What is the ANTONYM of 'VERBOSE'?",
            options = listOf("Talkative", "Wordy", "Concise", "Lengthy"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'Verbose' means using or expressing in more words than needed; 'concise' or 'succinct' is its direct opposite."
        ),
        Question(
            id = 357,
            questionText = "Identify the SYNONYM for 'LUCID':",
            options = listOf("Clear", "Confusing", "Opaque", "Ambiguous"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'Lucid' means expressed clearly and easy to understand (intelligible)."
        ),
        Question(
            id = 358,
            questionText = "Choose the correct ANTONYM for the word 'BENIGN':",
            options = listOf("Gentle", "Friendly", "Harmless", "Malignant"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "'Benign' means gentle, kind, or non-harmful (in medicine: non-cancerous), while 'malignant' means harmful or deadly."
        ),
        Question(
            id = 359,
            questionText = "What is the SYNONYM of 'OBSTINATE'?",
            options = listOf("Flexible", "Stubborn", "Yielding", "Polite"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'Obstinate' means stubbornly refusing to change one's opinion or chosen course of action."
        ),
        Question(
            id = 360,
            questionText = "What is the ANTONYM of 'AUTHENTIC'?",
            options = listOf("Spurious / Fake", "Genuine", "Real", "Original"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'Authentic' means of undisputed origin and genuine; its antonym is 'spurious' or 'counterfeit'."
        )
    )

    val questionsEn: List<Question> = questions

    val questionsHi: List<Question> = listOf(
        Question(
            id = 351,
            questionText = "'CANDID' शब्द का सही पर्यायवाची (Synonym) क्या है?",
            options = listOf("Deceptive (धोखेबाज)", "Frank / Honest (स्पष्टवादी / ईमानदार)", "Shy (शर्मीला)", "Arrogant (घमंडी)"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Candid' का अर्थ पूर्णतः सच्चा, स्पष्टवादी और निष्कपट होता है; अतः 'Frank / Honest' इसका सही पर्यायवाची है।"
        ),
        Question(
            id = 352,
            questionText = "'METICULOUS' शब्द का सही विलोम (Antonym) क्या है?",
            options = listOf("Thorough (गहन)", "Painstaking (परिश्रमी)", "Careless (लापरवाह)", "Accurate (सटीक)"),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "'Meticulous' का अर्थ अत्यंत सावधान और सूक्ष्म विवरणों पर ध्यान देने वाला होता है; इसका सीधा विलोम 'Careless' (लापरवाह) है।"
        ),
        Question(
            id = 353,
            questionText = "'AMELIORATE' शब्द का सही पर्यायवाची (Synonym) चुनिए:",
            options = listOf("Improve (सुधारना)", "Worsen (बिगाड़ना)", "Destroy (नष्ट करना)", "Delay (देरी करना)"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "'Ameliorate' का अर्थ किसी खराब या असंतोषजनक स्थिति को बेहतर बनाना या सुधारना (Improve) होता है।"
        ),
        Question(
            id = 354,
            questionText = "'EPHEMERAL' शब्द का सही विलोम (Antonym) चुनिए:",
            options = listOf("Transient (क्षणिक)", "Permanent (स्थायी)", "Short-lived (अल्पकालिक)", "Fleeting (अस्थायी)"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Ephemeral' का अर्थ बहुत कम समय तक रहने वाला (क्षणभंगुर) होता है; इसलिए इसका सटीक विलोम 'Permanent' (स्थायी) है।"
        ),
        Question(
            id = 355,
            questionText = "'PRAGMATIC' शब्द का पर्यायवाची (Synonym) क्या है?",
            options = listOf("Theoretical (सैद्धांतिक)", "Idealistic (आदर्शवादी)", "Imaginary (काल्पनिक)", "Practical (व्यावहारिक)"),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "'Pragmatic' का अर्थ सिद्धांत के बजाय व्यावहारिक और यथार्थवादी दृष्टिकोण से कार्य करना होता है; इसका पर्यायवाची 'Practical' है।"
        ),
        Question(
            id = 356,
            questionText = "'VERBOSE' शब्द का विलोम (Antonym) क्या है?",
            options = listOf("Talkative (बातूनी)", "Wordy (शब्दाडंबरपूर्ण)", "Concise (संक्षिप्त)", "Lengthy (लंबा)"),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "'Verbose' का अर्थ आवश्यकता से अधिक शब्दों का प्रयोग करना होता है; इसका सीधा विलोम 'Concise' (संक्षिप्त) है।"
        ),
        Question(
            id = 357,
            questionText = "'LUCID' शब्द का पर्यायवाची (Synonym) पहचानिए:",
            options = listOf("Clear (स्पष्ट)", "Confusing (भ्रामक)", "Opaque (अपारदर्शी)", "Ambiguous (अस्पष्ट)"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "'Lucid' का अर्थ स्पष्ट रूप से व्यक्त और समझने में आसान (Clear) होता है।"
        ),
        Question(
            id = 358,
            questionText = "'BENIGN' शब्द का सही विलोम (Antonym) चुनिए:",
            options = listOf("Gentle (सौम्य)", "Friendly (मित्रवत)", "Harmless (अहानिकर)", "Malignant (घातक / हानिकारक)"),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "'Benign' का अर्थ सौम्य या हानिरहित होता है, जबकि 'Malignant' का अर्थ घातक या हानिकारक होता है।"
        ),
        Question(
            id = 359,
            questionText = "'OBSTINATE' शब्द का पर्यायवाची (Synonym) क्या है?",
            options = listOf("Flexible (लचीला)", "Stubborn (जिद्दी / हठी)", "Yielding (विनम्र)", "Polite (शिष्ट)"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Obstinate' का अर्थ हठपूर्वक अपने विचार या निर्णय पर अड़े रहना (Stubborn / जिद्दी) होता है।"
        ),
        Question(
            id = 360,
            questionText = "'AUTHENTIC' शब्द का विलोम (Antonym) क्या है?",
            options = listOf("Spurious / Fake (नकली / जाली)", "Genuine (असली)", "Real (वास्तविक)", "Original (मूल)"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "'Authentic' का अर्थ प्रामाणिक या असली होता है; इसका विलोम 'Spurious / Fake' (नकली या जाली) होता है।"
        )
    )
}
