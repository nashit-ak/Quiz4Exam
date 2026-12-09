package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 3: Hindi Vyakaran - Sangya, Sarvanam, Visheshan & Kriya
 */
object GeneralLanguageLevel3 {
    const val TOPIC_EN = "Hindi Vyakaran - Sangya, Sarvanam, Visheshan & Kriya"
    const val TOPIC_HI = "हिन्दी व्याकरण - संज्ञा, सर्वनाम, विशेषण एवं क्रिया"

    val questions: List<Question> = listOf(
        Question(
            id = 321,
            questionText = "'मिठास' शब्द संज्ञा के किस भेद के अंतर्गत आता है?",
            options = listOf("जातिवाचक संज्ञा", "भाववाचक संज्ञा", "व्यक्तिवाचक संज्ञा", "द्रव्यवाचक संज्ञा"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'मिठास' किसी वस्तु के स्वाद या भाव/गुण को व्यक्त करता है, इसलिए यह भाववाचक संज्ञा है।"
        ),
        Question(
            id = 322,
            questionText = "'श्रोता' या 'सुनने वाले' के लिए किस सर्वनाम का प्रयोग किया जाता है?",
            options = listOf("उत्तम पुरुषवाचक सर्वनाम", "अन्य पुरुषवाचक सर्वनाम", "मध्यम पुरुषवाचक सर्वनाम", "निजवाचक सर्वनाम"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "बोलने वाला (वक्ता) उत्तम पुरुष (मैं, हम), सुनने वाला (श्रोता) मध्यम पुरुष (तू, तुम, आप) और जिसके बारे में बात हो वह अन्य पुरुष कहलाता है।"
        ),
        Question(
            id = 323,
            questionText = "'दाल में कुछ काला है।' इस वाक्य में रेखांकित शब्द 'कुछ' किस प्रकार का सर्वनाम है?",
            options = listOf("अनिश्चयवाचक सर्वनाम", "निश्चयवाचक सर्वनाम", "संबंधवाचक सर्वनाम", "निजवाचक सर्वनाम"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'कुछ' और 'कोई' शब्द निश्चित वस्तु या व्यक्ति का बोध नहीं कराते, इसलिए इन्हें अनिश्चयवाचक सर्वनाम कहा जाता है।"
        ),
        Question(
            id = 324,
            questionText = "'राम ने श्याम को पुस्तक दी।' इस वाक्य में क्रिया का कौन सा भेद है?",
            options = listOf("अकर्मक क्रिया", "प्रेरणार्थक क्रिया", "संयुक्त क्रिया", "द्विकर्मक क्रिया"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "यहाँ दो कर्म मौजूद हैं: 'श्याम' (गौण कर्म) और 'पुस्तक' (मुख्य कर्म)। दो कर्म होने के कारण यह द्विकर्मक सकर्मक क्रिया है।"
        ),
        Question(
            id = 325,
            questionText = "'आलस्य' शब्द का सही विशेषण रूप क्या होगा?",
            options = listOf("अलसाना", "आलसी", "आलस्यवान", "आलस"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'आलस्य' भाववाचक संज्ञा है, और इससे बनने वाला गुणवाचक विशेषण शब्द 'आलसी' (जैसे- आलसी लड़का) है।"
        ),
        Question(
            id = 326,
            questionText = "'यह गाय बहुत दूध देती है।' इस वाक्य में 'बहुत' शब्द क्या है?",
            options = listOf("प्रविशेषण", "सार्वनामिक विशेषण", "गुणवाचक विशेषण", "अव्यय"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "जो शब्द विशेषण की भी विशेषता बताते हैं, उन्हें 'प्रविशेषण' कहा जाता है। यहाँ 'बहुत' परिमाण की तीव्रता बता रहा है।"
        ),
        Question(
            id = 327,
            questionText = "'अध्यापक ने छात्र से पाठ पढ़वाया।' इस वाक्य में कौन सी क्रिया प्रयुक्त हुई है?",
            options = listOf("नामधातु क्रिया", "कृदंत क्रिया", "प्रेरणार्थक क्रिया", "पूर्वकालिक क्रिया"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "जब कर्ता स्वयं कार्य न करके किसी दूसरे को कार्य करने के लिए प्रेरित करता है, तो उसे प्रेरणार्थक क्रिया कहते हैं।"
        ),
        Question(
            id = 328,
            questionText = "'वह पढ़कर सो गया।' इस वाक्य में 'पढ़कर' शब्द किस प्रकार की क्रिया है?",
            options = listOf("पूर्वकालिक क्रिया", "सहायक क्रिया", "अकर्मक क्रिया", "द्विकर्मक क्रिया"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "जब कर्ता एक क्रिया समाप्त करके तुरंत दूसरी क्रिया शुरू करता है, तो पहली क्रिया पूर्वकालिक क्रिया कहलाती है (कर/करके लगा होता है)।"
        ),
        Question(
            id = 329,
            questionText = "'बुढ़ापा एक प्रकार का अभिशाप है।' रेखांकित शब्द 'बुढ़ापा' में कौन सी संज्ञा है?",
            options = listOf("जातिवाचक संज्ञा", "व्यक्तिवाचक संज्ञा", "समूहवाचक संज्ञा", "भाववाचक संज्ञा"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "बूढ़ा (जातिवाचक) से भाववाचक संज्ञा 'बुढ़ापा' बनती है, जो जीवन की एक अवस्था और भाव को दर्शाती है।"
        ),
        Question(
            id = 330,
            questionText = "'मुझे दो लीटर दूध चाहिए।' इस वाक्य में 'दो लीटर' किस प्रकार का विशेषण है?",
            options = listOf("निश्चित परिमाणवाचक", "अनिश्चित परिमाणवाचक", "निश्चित संख्यावाचक", "गुणवाचक"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "जहाँ नाप-तौल की निश्चित मात्रा (लीटर, मीटर, किलो) बताई जाए, वहाँ निश्चित परिमाणवाचक विशेषण होता है।"
        )
    )

    val questionsEn: List<Question> = questions
    val questionsHi: List<Question> = questions
}
