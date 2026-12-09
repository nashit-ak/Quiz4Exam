package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 9: Idioms, Phrases & Lokoktiyan (Hindi & English)
 */
object GeneralLanguageLevel9 {
    const val TOPIC_EN = "Idioms, Phrases & Lokoktiyan (Hindi & English)"
    const val TOPIC_HI = "मुहावरे, लोकोक्तियाँ एवं वाक्यांश (हिन्दी व अंग्रेजी)"

    val questions: List<Question> = listOf(
        Question(
            id = 381,
            questionText = "'आँखों का तारा होना' मुहावरे का सही अर्थ क्या है?",
            options = listOf("कम दिखाई देना", "बहुत सुंदर होना", "अत्यधिक प्रिय होना", "आंखों में दर्द होना"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'आँखों का तारा होना' का लाक्षणिक अर्थ होता है किसी का बहुत प्यारा या दुलारा होना।"
        ),
        Question(
            id = 382,
            questionText = "What is the meaning of the English idiom 'Once in a blue moon'?",
            options = listOf("Every full moon", "Very rarely", "Frequently", "In the night"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "The idiom 'once in a blue moon' means an event or incident that occurs very seldom or infrequently."
        ),
        Question(
            id = 383,
            questionText = "'अधजल गगरी छलकत जाए' लोकोक्ति का सटीक अर्थ क्या है?",
            options = listOf(
                "कम ज्ञान वाला व्यक्ति अधिक दिखावा करता है",
                "घड़े में पानी कम होना",
                "गंभीर व्यक्ति चुप रहता है",
                "मूर्ख व्यक्ति का बोलना"
            ),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "जिसके पास अल्प ज्ञान या योग्यता होती है, वह व्यर्थ का दिखावा और अहंकार अधिक करता है।"
        ),
        Question(
            id = 384,
            questionText = "What does the idiom 'To burn the midnight oil' mean?",
            options = listOf(
                "To waste precious oil",
                "To cause accidental fire",
                "To sleep early",
                "To work or study late into the night"
            ),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "'Burning the midnight oil' refers to working hard, reading, or researching late into the night."
        ),
        Question(
            id = 385,
            questionText = "'दांत खट्टे करना' मुहावरे का सही अर्थ क्या है?",
            options = listOf("खट्टी चीजें खाना", "पराजित करना (हरा देना)", "दांत खराब होना", "क्रोधित होना"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "युद्ध या प्रतियोगिता में विपक्षी को बुरी तरह हरा देने के लिए 'दांत खट्टे करना' मुहावरे का प्रयोग किया जाता है।"
        ),
        Question(
            id = 386,
            questionText = "What is the meaning of 'To cry over spilt milk'?",
            options = listOf(
                "To clean up a spill",
                "To lament over past unavoidable losses",
                "To mourn for a pet",
                "To cry loudly"
            ),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "It means to regret or waste time worrying about something that has already happened and cannot be reversed or fixed."
        ),
        Question(
            id = 387,
            questionText = "'घाट-घाट का पानी पीना' मुहावरे का क्या तात्पर्य है?",
            options = listOf(
                "अलग-अलग जगह की यात्रा करना",
                "प्यास बुझाना",
                "विस्तृत और गहरा अनुभव होना",
                "कठिन परिश्रम करना"
            ),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'घाट-घाट का पानी पीना' का अर्थ होता है सांसारिक जीवन का अत्यधिक व्यावहारिक और व्यापक अनुभव होना।"
        ),
        Question(
            id = 388,
            questionText = "What does the idiom 'A piece of cake' signify?",
            options = listOf(
                "A sweet bakery dish",
                "A birthday celebration",
                "A difficult puzzle",
                "Something very easy to accomplish"
            ),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "When a task or test is described as 'a piece of cake', it means it is simple, effortless, and easy to complete."
        ),
        Question(
            id = 389,
            questionText = "'कोयले की दलाली में हाथ काला' लोकोक्ति का क्या भावार्थ है?",
            options = listOf(
                "कोयले का व्यापार करना",
                "हाथ गंदे होना",
                "बुरे व्यक्तियों की संगति से कलंक लगता ही है",
                "धोखेबाजी करना"
            ),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "बुरे कर्म या दुर्जन व्यक्तियों के साथ रहने से व्यक्ति की प्रतिष्ठा पर आंच या बदनामी जरूर आती है।"
        ),
        Question(
            id = 390,
            questionText = "What is meant by the idiom 'To bite the bullet'?",
            options = listOf(
                "To face a grim situation bravely",
                "To chew metallic objects",
                "To get shot in battle",
                "To run away in fear"
            ),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'To bite the bullet' means to force oneself to endure a painful, difficult, or unpleasant situation with courage."
        )
    )

    val questionsEn: List<Question> = questions

    val questionsHi: List<Question> = listOf(
        questions[0],
        Question(
            id = 382,
            questionText = "अंग्रेजी मुहावरे 'Once in a blue moon' का सही अर्थ क्या है?",
            options = listOf("हर पूर्णिमा को", "बहुत कम / कभी-कभार (Very rarely)", "बार-बार", "रात में"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Once in a blue moon' मुहावरे का अर्थ है कोई ऐसी घटना जो बहुत ही दुर्लभ या कभी-कभार घटित होती हो।"
        ),
        questions[2],
        Question(
            id = 384,
            questionText = "अंग्रेजी मुहावरे 'To burn the midnight oil' का क्या अर्थ होता है?",
            options = listOf(
                "कीमती तेल बर्बाद करना",
                "दुर्घटनावश आग लगाना",
                "जल्दी सो जाना",
                "देर रात तक कठिन परिश्रम या अध्ययन करना"
            ),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "'Burning the midnight oil' का अर्थ है देर रात तक जागकर मेहनत करना, पढ़ना या शोध करना।"
        ),
        questions[4],
        Question(
            id = 386,
            questionText = "'To cry over spilt milk' मुहावरे का सही अर्थ क्या है?",
            options = listOf(
                "फैले दूध को साफ करना",
                "बीते हुए अपरिहार्य नुकसान पर व्यर्थ पछताना",
                "पालतू जानवर के लिए शोक मनाना",
                "जोर-जोर से रोना"
            ),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "इसका अर्थ है किसी ऐसी घटना पर पछताना या चिंता करना जो पहले ही हो चुकी है और जिसे अब बदला नहीं जा सकता।"
        ),
        questions[6],
        Question(
            id = 388,
            questionText = "'A piece of cake' मुहावरे का क्या तात्पर्य है?",
            options = listOf(
                "एक मीठा बेकरी व्यंजन",
                "जन्मदिन का उत्सव",
                "एक कठिन पहेली",
                "बहुत ही आसान कार्य (Something very easy)"
            ),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "जब किसी कार्य या परीक्षा को 'a piece of cake' कहा जाता है, तो उसका अर्थ होता है कि वह अत्यंत सरल और आसान है।"
        ),
        questions[8],
        Question(
            id = 390,
            questionText = "'To bite the bullet' मुहावरे का सही अर्थ क्या है?",
            options = listOf(
                "कठिन या अप्रिय परिस्थिति का साहसपूर्वक सामना करना",
                "धातु की वस्तुएं चबाना",
                "युद्ध में गोली लगना",
                "डरकर भाग जाना"
            ),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "'To bite the bullet' का अर्थ है किसी कष्टदायक, कठिन या अप्रिय स्थिति को साहस और धैर्य के साथ स्वीकार कर उसका सामना करना।"
        )
    )
}
