package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 8: English Grammar - Active/Passive Voice & Direct/Indirect Speech
 */
object GeneralLanguageLevel8 {
    const val TOPIC_EN = "English Grammar - Active/Passive Voice & Direct/Indirect Speech"
    const val TOPIC_HI = "अंग्रेजी व्याकरण - वाच्य एवं प्रत्यक्ष/अप्रत्यक्ष कथन"

    val questions: List<Question> = listOf(
        Question(
            id = 371,
            questionText = "Change into Passive Voice: \"The chef cooked a delicious meal.\"",
            options = listOf(
                "A delicious meal is cooked by the chef.",
                "A delicious meal had cooked by the chef.",
                "A delicious meal was cooked by the chef.",
                "A delicious meal was being cooked by the chef."
            ),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "In simple past passive structure: Object + was/were + past participle (V3) + by + Subject."
        ),
        Question(
            id = 372,
            questionText = "Change into Passive Voice: \"They are renovating the old bridge.\"",
            options = listOf(
                "The old bridge is being renovated by them.",
                "The old bridge was renovated by them.",
                "The old bridge has been renovated by them.",
                "The old bridge is renovated by them."
            ),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "In present continuous passive: Object + is/am/are + being + V3 + by + Subject."
        ),
        Question(
            id = 373,
            questionText = "Change into Indirect Speech: He said, \"I am reading a book.\"",
            options = listOf(
                "He said that I was reading a book.",
                "He said that he is reading a book.",
                "He says that he was reading a book.",
                "He said that he was reading a book."
            ),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "When reporting verb is past ('said'), the present continuous ('am reading') converts to past continuous ('was reading'), and 1st person pronoun 'I' changes to 'he'."
        ),
        Question(
            id = 374,
            questionText = "Change into Indirect Speech: The teacher said to the students, \"The Sun rises in the East.\"",
            options = listOf(
                "The teacher told the students that the Sun rose in the East.",
                "The teacher told the students that the Sun rises in the East.",
                "The teacher said to students that Sun was rising in East.",
                "The teacher asked the students if Sun rises in East."
            ),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "Tense does NOT change in indirect speech if the reported clause is a universal scientific fact or eternal truth."
        ),
        Question(
            id = 375,
            questionText = "Change into Passive Voice: \"Who wrote this famous novel?\"",
            options = listOf(
                "By whom is this famous novel written?",
                "Who was written this famous novel?",
                "By whom was this famous novel written?",
                "Whom was this novel written by who?"
            ),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "Interrogative 'Who' changes to 'By whom' + auxiliary was/were + Object + V3 (written)?"
        ),
        Question(
            id = 376,
            questionText = "Change into Indirect Speech: She said to me, \"Where do you live?\"",
            options = listOf(
                "She asked me where I lived.",
                "She asked me where did I live.",
                "She asked me where I do live.",
                "She told me where I lived."
            ),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "Reporting verb becomes 'asked', wh-word 'where' connects the clause, and word order becomes affirmative ('I lived') instead of interrogative."
        ),
        Question(
            id = 377,
            questionText = "Change into Passive Voice: \"Open the door immediately.\"",
            options = listOf(
                "The door must open immediately.",
                "Let door opened immediately.",
                "You are told open door immediately.",
                "Let the door be opened immediately."
            ),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "Imperative command sentences in passive take the structure: Let + Object + be + V3 (past participle)."
        ),
        Question(
            id = 378,
            questionText = "Change into Indirect Speech: Ravi said, \"Hurrah! We have won the match.\"",
            options = listOf(
                "Ravi said with joy that we have won the match.",
                "Ravi exclaimed with joy that they had won the match.",
                "Ravi exclaimed that they won the match.",
                "Ravi shouted that we had won the match."
            ),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'Hurrah!' expresses happiness, so it translates to 'exclaimed with joy that', and present perfect 'have won' changes to past perfect 'had won'."
        ),
        Question(
            id = 379,
            questionText = "Change into Active Voice: \"The letter was delivered by the postman.\"",
            options = listOf(
                "The postman delivered the letter.",
                "The postman has delivered the letter.",
                "The postman was delivering the letter.",
                "The postman delivers the letter."
            ),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "Converting 'was delivered' (past passive) into active gives simple past 'delivered'."
        ),
        Question(
            id = 380,
            questionText = "Change into Indirect Speech: She said, \"I will visit Delhi tomorrow.\"",
            options = listOf(
                "She said that she will visit Delhi tomorrow.",
                "She said that she would visit Delhi tomorrow.",
                "She said that she would visit Delhi the next day.",
                "She said that she visited Delhi the next day."
            ),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "In indirect past reporting: 'will' changes to 'would', and time marker 'tomorrow' changes to 'the next day' or 'the following day'."
        )
    )

    val questionsEn: List<Question> = questions

    val questionsHi: List<Question> = listOf(
        Question(
            id = 371,
            questionText = "कर्मवाच्य (Passive Voice) में बदलिए: \"The chef cooked a delicious meal.\"",
            options = listOf(
                "A delicious meal is cooked by the chef.",
                "A delicious meal had cooked by the chef.",
                "A delicious meal was cooked by the chef.",
                "A delicious meal was being cooked by the chef."
            ),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "Simple Past के Passive Voice की संरचना होती है: Object + was/were + क्रिया का तीसरा रूप (V3) + by + Subject।"
        ),
        Question(
            id = 372,
            questionText = "कर्मवाच्य (Passive Voice) में बदलिए: \"They are renovating the old bridge.\"",
            options = listOf(
                "The old bridge is being renovated by them.",
                "The old bridge was renovated by them.",
                "The old bridge has been renovated by them.",
                "The old bridge is renovated by them."
            ),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "Present Continuous के Passive Voice की संरचना: Object + is/am/are + being + V3 + by + Subject।"
        ),
        Question(
            id = 373,
            questionText = "अप्रत्यक्ष कथन (Indirect Speech) में बदलिए: He said, \"I am reading a book.\"",
            options = listOf(
                "He said that I was reading a book.",
                "He said that he is reading a book.",
                "He says that he was reading a book.",
                "He said that he was reading a book."
            ),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "जब रिपोर्टिंग क्रिया भूतकाल ('said') में हो, तो Present Continuous ('am reading') Past Continuous ('was reading') में बदल जाता है और सर्वनाम 'I', 'he' बन जाता है।"
        ),
        Question(
            id = 374,
            questionText = "अप्रत्यक्ष कथन (Indirect Speech) में बदलिए: The teacher said to the students, \"The Sun rises in the East.\"",
            options = listOf(
                "The teacher told the students that the Sun rose in the East.",
                "The teacher told the students that the Sun rises in the East.",
                "The teacher said to students that Sun was rising in East.",
                "The teacher asked the students if Sun rises in East."
            ),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "यदि कथित वाक्य कोई सार्वभौमिक सत्य या वैज्ञानिक तथ्य हो, तो Indirect Speech में उसका काल (Tense) नहीं बदलता।"
        ),
        Question(
            id = 375,
            questionText = "कर्मवाच्य (Passive Voice) में बदलिए: \"Who wrote this famous novel?\"",
            options = listOf(
                "By whom is this famous novel written?",
                "Who was written this famous novel?",
                "By whom was this famous novel written?",
                "Whom was this novel written by who?"
            ),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "प्रश्नवाचक 'Who' Passive Voice में 'By whom' + सहायक क्रिया (was/were) + Object + V3 ('written') में बदल जाता है।"
        ),
        Question(
            id = 376,
            questionText = "अप्रत्यक्ष कथन (Indirect Speech) में बदलिए: She said to me, \"Where do you live?\"",
            options = listOf(
                "She asked me where I lived.",
                "She asked me where did I live.",
                "She asked me where I do live.",
                "She told me where I lived."
            ),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "प्रश्नवाचक वाक्य में 'said to' बदलकर 'asked' हो जाता है, 'where' संयोजक बनता है और वाक्य का क्रम साधारण ('I lived') हो जाता है।"
        ),
        Question(
            id = 377,
            questionText = "कर्मवाच्य (Passive Voice) में बदलिए: \"Open the door immediately.\"",
            options = listOf(
                "The door must open immediately.",
                "Let door opened immediately.",
                "You are told open door immediately.",
                "Let the door be opened immediately."
            ),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "आज्ञार्थक (Imperative) वाक्यों के Passive Voice की संरचना होती है: Let + Object + be + V3 (past participle)।"
        ),
        Question(
            id = 378,
            questionText = "अप्रत्यक्ष कथन (Indirect Speech) में बदलिए: Ravi said, \"Hurrah! We have won the match.\"",
            options = listOf(
                "Ravi said with joy that we have won the match.",
                "Ravi exclaimed with joy that they had won the match.",
                "Ravi exclaimed that they won the match.",
                "Ravi shouted that we had won the match."
            ),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Hurrah!' हर्ष व्यक्त करता है, अतः यह 'exclaimed with joy that' में बदलता है और Present Perfect ('have won') Past Perfect ('had won') बन जाता है।"
        ),
        Question(
            id = 379,
            questionText = "कर्तृवाच्य (Active Voice) में बदलिए: \"The letter was delivered by the postman.\"",
            options = listOf(
                "The postman delivered the letter.",
                "The postman has delivered the letter.",
                "The postman was delivering the letter.",
                "The postman delivers the letter."
            ),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "'was delivered' (Simple Past Passive) को Active Voice में बदलने पर Simple Past क्रिया 'delivered' का प्रयोग होता है।"
        ),
        Question(
            id = 380,
            questionText = "अप्रत्यक्ष कथन (Indirect Speech) में बदलिए: She said, \"I will visit Delhi tomorrow.\"",
            options = listOf(
                "She said that she will visit Delhi tomorrow.",
                "She said that she would visit Delhi tomorrow.",
                "She said that she would visit Delhi the next day.",
                "She said that she visited Delhi the next day."
            ),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "भूतकाल की Indirect Speech में 'will' बदलकर 'would' हो जाता है और समय सूचक शब्द 'tomorrow', 'the next day' में परिवर्तित हो जाता है।"
        )
    )
}
