package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 4: English Grammar - Prepositions, Tenses & Subject-Verb Agreement
 */
object GeneralLanguageLevel4 {
    const val TOPIC_EN = "English Grammar - Prepositions, Tenses & Subject-Verb Agreement"
    const val TOPIC_HI = "अंग्रेजी व्याकरण - प्रीपोजीशन, काल एवं कर्ता-क्रिया संगति"

    val questions: List<Question> = listOf(
        Question(
            id = 331,
            questionText = "Fill in the blank: \"She has been waiting for the bus ___ 8 o'clock this morning.\"",
            options = listOf("for", "from", "since", "at"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'Since' is used to denote a specific point of time in the past when using the present perfect continuous tense."
        ),
        Question(
            id = 332,
            questionText = "Choose the correct preposition: \"The patient died ___ cholera after drinking contaminated water.\"",
            options = listOf("of", "from", "with", "by"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "In standard English grammar, one dies 'of' a specific disease/illness, but dies 'from' an external cause, wound, or overwork."
        ),
        Question(
            id = 333,
            questionText = "Subject-Verb Agreement: \"Neither the principal nor the teachers ___ present in the auditorium.\"",
            options = listOf("was", "were", "is", "has been"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "When two subjects are joined by 'neither... nor', the verb must agree in person and number with the closer subject ('the teachers' -> plural 'were')."
        ),
        Question(
            id = 334,
            questionText = "Fill in the blank: \"The train had already departed before we ___ the station.\"",
            options = listOf("had reached", "reach", "were reaching", "reached"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "In past perfect past sequences, the earlier action takes the past perfect ('had departed') and the subsequent later action takes simple past ('reached')."
        ),
        Question(
            id = 335,
            questionText = "Choose the correct form: \"Bread and butter ___ his favorite breakfast everyday.\"",
            options = listOf("are", "is", "were", "have been"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "When two singular nouns joined by 'and' express a collective compound idea or single item of food/thought, a singular verb ('is') is used."
        ),
        Question(
            id = 336,
            questionText = "Fill in the blank: \"The cat jumped ___ the kitchen counter to catch the mouse.\"",
            options = listOf("onto", "in", "at", "above"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'Onto' indicates movement ending on top of a surface, capturing the dynamic motion of jumping."
        ),
        Question(
            id = 337,
            questionText = "Choose the grammatically correct sentence:",
            options = listOf(
                "Each of the boys have submitted their assignment.",
                "Each of the boy has submitted his assignment.",
                "Each of the boys has submitted his assignment.",
                "Each of the boys has submitted their assignment."
            ),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "Distributive pronouns like 'Each of' require a plural noun ('boys'), a singular verb ('has'), and a singular possessive pronoun ('his')."
        ),
        Question(
            id = 338,
            questionText = "Fill in the blank: \"I prefer tea ___ coffee in the morning.\"",
            options = listOf("than", "over", "to", "against"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "The adjective 'prefer' and 'preferable' are followed by the preposition 'to', never 'than'."
        ),
        Question(
            id = 339,
            questionText = "Fill in the blank: \"If he runs fast, he ___ the morning train.\"",
            options = listOf("would catch", "will catch", "caught", "would have caught"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "This is a First Conditional sentence (Present Real): If + Simple Present (runs) -> Main Clause with will/can + base verb (will catch)."
        ),
        Question(
            id = 340,
            questionText = "Choose the correct preposition: \"The property was divided equally ___ the two brothers.\"",
            options = listOf("between", "among", "amidst", "within"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'Between' is used when referring to two distinct persons or entities, whereas 'among' applies to three or more."
        )
    )

    val questionsEn: List<Question> = questions

    val questionsHi: List<Question> = listOf(
        Question(
            id = 331,
            questionText = "रिक्त स्थान भरिए: \"She has been waiting for the bus ___ 8 o'clock this morning.\"",
            options = listOf("for", "from", "since", "at"),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "Present Perfect Continuous Tense में भूतकाल के निश्चित समय बिंदु (Point of Time) को दर्शाने के लिए 'since' का प्रयोग किया जाता है।"
        ),
        Question(
            id = 332,
            questionText = "सही प्रीपोजीशन चुनिए: \"The patient died ___ cholera after drinking contaminated water.\"",
            options = listOf("of", "from", "with", "by"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "अंग्रेजी व्याकरण के अनुसार किसी रोग या बीमारी से मृत्यु होने पर 'died of' का प्रयोग होता है, जबकि बाहरी कारण या चोट से मृत्यु होने पर 'died from' लगता है।"
        ),
        Question(
            id = 333,
            questionText = "कर्ता-क्रिया संगति (Subject-Verb Agreement): \"Neither the principal nor the teachers ___ present in the auditorium.\"",
            options = listOf("was", "were", "is", "has been"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "जब दो कर्ता 'neither... nor' से जुड़े हों, तो क्रिया निकटतम कर्ता के अनुसार लगती है ('the teachers' बहुवचन है -> 'were')।"
        ),
        Question(
            id = 334,
            questionText = "रिक्त स्थान भरिए: \"The train had already departed before we ___ the station.\"",
            options = listOf("had reached", "reach", "were reaching", "reached"),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "भूतकाल की दो घटनाओं में पहले घटित होने वाले कार्य के साथ Past Perfect ('had departed') और बाद में होने वाले कार्य के साथ Simple Past ('reached') का प्रयोग होता है।"
        ),
        Question(
            id = 335,
            questionText = "सही क्रिया रूप चुनिए: \"Bread and butter ___ his favorite breakfast everyday.\"",
            options = listOf("are", "is", "were", "have been"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "जब 'and' से जुड़ी दो एकवचन संज्ञाएं एक ही संयुक्त विचार या भोजन को दर्शाती हैं, तो एकवचन क्रिया ('is') का प्रयोग किया जाता है।"
        ),
        Question(
            id = 336,
            questionText = "रिक्त स्थान भरिए: \"The cat jumped ___ the kitchen counter to catch the mouse.\"",
            options = listOf("onto", "in", "at", "above"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "'Onto' किसी सतह के ऊपर की ओर होने वाली गति (movement) को दर्शाता है, जो कूदने की क्रिया के लिए सटीक है।"
        ),
        Question(
            id = 337,
            questionText = "व्याकरणिक रूप से शुद्ध वाक्य का चयन कीजिए:",
            options = listOf(
                "Each of the boys have submitted their assignment.",
                "Each of the boy has submitted his assignment.",
                "Each of the boys has submitted his assignment.",
                "Each of the boys has submitted their assignment."
            ),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "'Each of' के बाद बहुवचन संज्ञा ('boys'), एकवचन क्रिया ('has') और एकवचन संबंधवाचक सर्वनाम ('his') का प्रयोग होता है।"
        ),
        Question(
            id = 338,
            questionText = "रिक्त स्थान भरिए: \"I prefer tea ___ coffee in the morning.\"",
            options = listOf("than", "over", "to", "against"),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "'Prefer' और 'preferable' के बाद तुलना के लिए हमेशा प्रीपोजीशन 'to' का प्रयोग होता है, न कि 'than' का।"
        ),
        Question(
            id = 339,
            questionText = "रिक्त स्थान भरिए: \"If he runs fast, he ___ the morning train.\"",
            options = listOf("would catch", "will catch", "caught", "would have caught"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "यह प्रथम शर्तवाचक वाक्य (First Conditional) है: If + Simple Present (runs) के साथ मुख्य उपवाक्य में will/can + क्रिया का मूल रूप ('will catch') आता है।"
        ),
        Question(
            id = 340,
            questionText = "सही प्रीपोजीशन चुनिए: \"The property was divided equally ___ the two brothers.\"",
            options = listOf("between", "among", "amidst", "within"),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "दो व्यक्तियों या वस्तुओं के बीच विभाजन के लिए 'between' का प्रयोग होता है, जबकि तीन या अधिक के लिए 'among' प्रयुक्त होता है।"
        )
    )
}
