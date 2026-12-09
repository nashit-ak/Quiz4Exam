package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 7: Hindi Shabdavali - Vilom, Paryayvachi & Anekarthi
 */
object GeneralLanguageLevel7 {
    const val TOPIC_EN = "Hindi Shabdavali - Vilom, Paryayvachi & Anekarthi"
    const val TOPIC_HI = "हिन्दी शब्दावली - विलोम, पर्यायवाची एवं अनेकार्थी"

    val questions: List<Question> = listOf(
        Question(
            id = 361,
            questionText = "'अनुराग' शब्द का सही विलोम शब्द क्या होगा?",
            options = listOf("राग", "विराग", "प्रेम", "नफरत"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'अनुराग' का अर्थ प्रेम या आसक्ति होता है, और इसका सही विलोम शब्द 'विराग' (उदासीनता/आसक्ति रहित) है।"
        ),
        Question(
            id = 362,
            questionText = "निम्नलिखित में से कौन सा शब्द 'बादल' का पर्यायवाची नहीं है?",
            options = listOf("जलद", "मेघ", "वारिज", "नीरद"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'जलद', 'मेघ' और 'नीरद' बादल के पर्यायवाची हैं, जबकि 'वारिज' (वारि में जन्म लेने वाला) कमल का पर्यायवाची है।"
        ),
        Question(
            id = 363,
            questionText = "'स्थावर' शब्द का सटीक विलोम शब्द क्या है?",
            options = listOf("जंगम", "स्थिर", "चंचल", "चेतन"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'स्थावर' का अर्थ जो एक जगह स्थिर रहे और 'जंगम' का अर्थ जो चल-फिर सके। यह परीक्षा में सर्वाधिक पूछा जाने वाला विलोम युग्म है।"
        ),
        Question(
            id = 364,
            questionText = "'अमृत' शब्द का सही पर्यायवाची शब्द कौन सा है?",
            options = listOf("गरल", "हलाहल", "वारि", "पीयूष"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "'पीयूष', 'सुधा', 'अमी' अमृत के पर्यायवाची हैं, जबकि 'गरल' और 'हलाहल' विष के पर्यायवाची हैं।"
        ),
        Question(
            id = 365,
            questionText = "'मूक' शब्द का सही विलोम शब्द क्या है?",
            options = listOf("गूंगा", "वाचाल", "शांत", "कटु"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'मूक' का अर्थ चुप रहने वाला होता है और 'वाचाल' का अर्थ बहुत अधिक बोलने वाला होता है।"
        ),
        Question(
            id = 366,
            questionText = "'अंक' शब्द का अनेकार्थी शब्द कौन सा समूह दर्शाता है?",
            options = listOf("पैर, हाथ, नेत्र", "गोद, संख्या, नाटक का भाग", "जल, वायु, आकाश", "राजा, सेवक, सिपाही"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'अंक' एक अनेकार्थी शब्द है जिसके मुख्य अर्थ होते हैं: संख्या/नंबर, माता की गोद, और नाटक का एक खंड (अंक)।"
        ),
        Question(
            id = 367,
            questionText = "'तिमिर' शब्द का सही विलोम शब्द क्या होगा?",
            options = listOf("आलोक", "अंधकार", "रात्रि", "धुंध"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'तिमिर' का अर्थ अंधकार होता है, और इसका विपरीतार्थक शब्द 'आलोक' (प्रकाश/उजाला) है।"
        ),
        Question(
            id = 368,
            questionText = "'सारंग' का पर्यायवाची कौन सा जीव है?",
            options = listOf("हाथी", "बैल", "हिरण (मृग)", "ऊंट"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'सारंग' एक बहुप्रचलित पर्यायवाची है जिसका मुख्य अर्थ हिरण, धनुष, मोर और भौंरा होता है।"
        ),
        Question(
            id = 369,
            questionText = "'उत्कर्ष' शब्द का विलोम शब्द क्या होगा?",
            options = listOf("पतन", "अपकर्ष", "अवनति", "ह्रास"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'उत्कर्ष' (उन्नति/ऊपर उठना) का सटीक विलोम शब्द 'अपकर्ष' (नीचे गिरना) होता है।"
        ),
        Question(
            id = 370,
            questionText = "'दामिनी' शब्द किसका पर्यायवाची है?",
            options = listOf("वर्षा", "गंगा", "रात", "विद्युत (बिजली)"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "'दामिनी', 'चंचला', 'तड़ित' और 'सौदामिनी' बिजली के प्रमुख पर्यायवाची शब्द हैं।"
        )
    )

    val questionsEn: List<Question> = questions
    val questionsHi: List<Question> = questions
}
