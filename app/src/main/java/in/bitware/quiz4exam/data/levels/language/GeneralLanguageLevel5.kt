package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 5: Hindi Vyakaran - Karak, Samas, Upsarg & Pratyay
 */
object GeneralLanguageLevel5 {
    const val TOPIC_EN = "Hindi Vyakaran - Karak, Samas, Upsarg & Pratyay"
    const val TOPIC_HI = "हिन्दी व्याकरण - कारक, समास, उपसर्ग एवं प्रत्यय"

    val questions: List<Question> = listOf(
        Question(
            id = 341,
            questionText = "'पेड़ से पत्ता गिरा।' इस वाक्य में 'पेड़ से' में कौन सा कारक है?",
            options = listOf("करण कारक", "अपादान कारक", "कर्म कारक", "अधिकरण कारक"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "जहाँ किसी वस्तु का किसी स्थान या वस्तु से अलग होने (अलगाव) का भाव हो, वहाँ अपादान कारक होता है (विभक्ति: 'से')।"
        ),
        Question(
            id = 342,
            questionText = "'यथाशक्ति' शब्द में कौन सा समास है?",
            options = listOf("तत्पुरुष समास", "द्वंद्व समास", "कर्मधारय समास", "अव्ययीभाव समास"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "जिस समास का पहला पद अव्यय/उपसर्ग हो और वही प्रधान हो, उसे अव्ययीभाव समास कहते हैं (यथाशक्ति = शक्ति के अनुसार)।"
        ),
        Question(
            id = 343,
            questionText = "'चौराहा' शब्द में कौन सा समास है?",
            options = listOf("द्विगु समास", "द्वंद्व समास", "बहुव्रीहि समास", "तत्पुरुष समास"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "जिस समस्त पद का पूर्व पद संख्यावाचक विशेषण हो, उसे द्विगु समास कहते हैं (चौराहा = चार राहों का समाहार)।"
        ),
        Question(
            id = 344,
            questionText = "'लंबोदर' (लंबा है उदर जिसका अर्थात् श्री गणेश) किस समास का उदाहरण है?",
            options = listOf("कर्मधारय समास", "बहुव्रीहि समास", "तत्पुरुष समास", "द्विगु समास"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "जिस समास में दोनों पद मिलकर किसी तीसरे अन्य पद की ओर संकेत करते हैं, वहाँ बहुव्रीहि समास होता है।"
        ),
        Question(
            id = 345,
            questionText = "'अपमान' शब्द में कौन सा उपसर्ग प्रयुक्त हुआ है?",
            options = listOf("अ", "मान", "अपि", "अप"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "'अप' उपसर्ग का अर्थ बुरा या हीन होता है। 'अप' + 'मान' = अपमान।"
        ),
        Question(
            id = 346,
            questionText = "'घबराहट' शब्द में कौन सा प्रत्यय लगा हुआ है?",
            options = listOf("आहट", "हट", "घबरा", "ट"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "घबराना क्रिया के धातु रूप में भाववाचक कृत् प्रत्यय 'आहट' जोड़ने से 'घबराहट' शब्द बनता है।"
        ),
        Question(
            id = 347,
            questionText = "'कर्ता' कारक का विभक्ति चिह्न (परसर्ग) क्या है?",
            options = listOf("को", "ने", "से", "में"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "कर्ता कारक का परसर्ग 'ने' है (जैसे- राम ने खाना खाया)।"
        ),
        Question(
            id = 348,
            questionText = "'माता-पिता' और 'रात-दिन' में कौन सा समास है?",
            options = listOf("द्वंद्व समास", "द्विगु समास", "कर्मधारय समास", "अव्ययीभाव समास"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "जिस समास के दोनों पद प्रधान हों और विग्रह करने पर 'और', 'या' लगे, उसे द्वंद्व समास कहते हैं।"
        ),
        Question(
            id = 349,
            questionText = "'नीलकमल' (नीला है जो कमल) में कौन सा समास पाया जाता है?",
            options = listOf("तत्पुरुष समास", "बहुव्रीहि समास", "कर्मधारय समास", "द्वंद्व समास"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "जहाँ पहला पद विशेषण और दूसरा पद विशेष्य हो, वहाँ कर्मधारय समास होता है।"
        ),
        Question(
            id = 350,
            questionText = "'अत्याचार' शब्द में मूल रूप से कौन सा उपसर्ग जुड़ा हुआ है?",
            options = listOf("अत्", "अत्य", "अति", "आ"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "यण संधि नियम के अनुसार: अति + आचार = अत्याचार। अतः इसमें 'अति' उपसर्ग है।"
        )
    )

    val questionsEn: List<Question> = questions
    val questionsHi: List<Question> = questions
}
