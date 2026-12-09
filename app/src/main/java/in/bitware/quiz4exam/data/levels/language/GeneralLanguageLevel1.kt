package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 1: Hindi Vyakaran - Varnamala, Sandhi & Shabda Vichar
 */
object GeneralLanguageLevel1 {
    const val TOPIC_EN = "Hindi Vyakaran - Varnamala, Sandhi & Shabda Vichar"
    const val TOPIC_HI = "हिन्दी व्याकरण - वर्णमाला, संधि एवं शब्द विचार"

    val questions: List<Question> = listOf(
        Question(
            id = 301,
            questionText = "हिन्दी वर्णमाला में मूल हृस्व स्वरों (ह्रस्व स्वर) की संख्या कितनी है?",
            options = listOf("7", "4", "11", "2"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "हिन्दी में मूल ह्रस्व स्वर चार हैं: अ, इ, उ, ऋ। इनके उच्चारण में सबसे कम समय लगता है।"
        ),
        Question(
            id = 302,
            questionText = "'सूर्योदय' शब्द का सही संधि-विच्छेद क्या होगा?",
            options = listOf("सूर्यो + दय", "सूर्य + दय", "सूर्य + उदय", "सूर + उदय"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "यह गुण स्वर संधि का उदाहरण है। 'सूर्य' का अंतिम स्वर 'अ' और 'उदय' का प्रथम स्वर 'उ' मिलकर 'ओ' बन जाते हैं (अ + उ = ओ)।"
        ),
        Question(
            id = 303,
            questionText = "निम्नलिखित में से कौन सा वर्ण 'कंठ्य' ध्वनि का उदाहरण है?",
            options = listOf("क", "च", "ट", "त"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'क-वर्ग' (क, ख, ग, घ, ङ) के वर्णों का उच्चारण कंठ (गले) से होता है, इसलिए इन्हें कंठ्य ध्वनियाँ कहते हैं।"
        ),
        Question(
            id = 304,
            questionText = "'पवन' शब्द का सही संधि-विच्छेद कौन सा है?",
            options = listOf("पौ + अन", "प + वन", "पा + अन", "पो + अन"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "यह अयादि स्वर संधि का उदाहरण है। यहाँ 'ओ' का मेल 'अ' से होने पर 'अव' बन जाता है (पो + अन = पवन)।"
        ),
        Question(
            id = 305,
            questionText = "व्युत्पत्ति या बनावट के आधार पर शब्द के कितने भेद होते हैं?",
            options = listOf("4", "3", "5", "2"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "बनावट के आधार पर शब्द तीन प्रकार के होते हैं: रूढ़, यौगिक और योगरूढ़ शब्द।"
        ),
        Question(
            id = 306,
            questionText = "निम्नलिखित में से कौन सा शब्द 'योगरूढ़' शब्द का सही उदाहरण है?",
            options = listOf("विद्यालय", "घर", "दूधवाला", "पंकज"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "जो शब्द दो शब्दों के मेल से बने हों लेकिन किसी विशेष अर्थ (कमल) में रूढ़ हो चुके हों, उन्हें योगरूढ़ कहते हैं।"
        ),
        Question(
            id = 307,
            questionText = "'इत्यादि' शब्द में कौन सी संधि प्रयुक्त हुई है?",
            options = listOf("यण संधि", "दीर्घ संधि", "वृद्धि संधि", "गुण संधि"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "इति + आदि = इत्यादि। यहाँ 'इ' के बाद भिन्न स्वर 'आ' आने पर 'इ' का 'य्' हो जाता है (यण संधि)।"
        ),
        Question(
            id = 308,
            questionText = "हिन्दी वर्णमाला में 'ज्ञ' वर्ण किन दो वर्णों के संयोग से बना है?",
            options = listOf("ज + ञ", "ज् + ञ", "ग + य", "ज् + य"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'ज्ञ' एक संयुक्त व्यंजन है, जो हलंत लगे 'ज्' और 'ञ' के मेल से बनता है (ज् + ञ = ज्ञ)।"
        ),
        Question(
            id = 309,
            questionText = "'सद्भावना' का सही संधि-विच्छेद क्या है?",
            options = listOf("सद् + भावना", "सदा + भावना", "सत् + भावना", "सदो + भावना"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "यह व्यंजन संधि है। यदि वर्ग के पहले वर्ण (त्) के बाद सघोष ध्वनि आए तो पहला वर्ण अपने ही वर्ग के तीसरे वर्ण (द्) में बदल जाता है।"
        ),
        Question(
            id = 310,
            questionText = "जिन ध्वनियों के उच्चारण में स्वर-तंत्रियों में कंपन होता है, उन्हें क्या कहा जाता है?",
            options = listOf("सघोष (घोष)", "अघोष", "अल्पप्राण", "महाप्राण"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "जिन वर्णों के उच्चारण में स्वर-तंत्रियों में कंपन (झंकार) पैदा होती है, उन्हें सघोष या घोष वर्ण कहा जाता है।"
        )
    )

    val questionsEn: List<Question> = questions
    val questionsHi: List<Question> = questions
}
