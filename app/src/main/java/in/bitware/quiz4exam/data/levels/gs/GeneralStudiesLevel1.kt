package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 1: Indian Polity & Constitution Basics
 */
object GeneralStudiesLevel1 {
    const val TOPIC_EN = "Indian Polity & Constitution Basics"
    const val TOPIC_HI = "भारतीय राजव्यवस्था एवं संविधान के मूल सिद्धांत"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 201,
            questionText = "Who was the permanent President of the Constituent Assembly of India?",
            options = listOf("Dr. B.R. Ambedkar", "Dr. Rajendra Prasad", "Pt. Jawaharlal Nehru", "Sardar Vallabhbhai Patel"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Dr. Rajendra Prasad was elected as the permanent President of the Constituent Assembly on December 11, 1946, while Dr. Sachchidananda Sinha was the interim president."
        ),
        Question(
            id = 202,
            questionText = "Which Article of the Indian Constitution is known as the 'Heart and Soul' of the Constitution according to Dr. B.R. Ambedkar?",
            options = listOf("Article 14", "Article 19", "Article 21", "Article 32"),
            correctOptionIndex = 3,
            category = "General Studies",
            explanation = "Article 32 gives the Right to Constitutional Remedies, allowing citizens to approach the Supreme Court directly for the enforcement of fundamental rights."
        ),
        Question(
            id = 203,
            questionText = "How many Fundamental Duties are currently incorporated in Part IV-A of the Indian Constitution?",
            options = listOf("9", "10", "11", "12"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Originally, 10 Fundamental Duties were added by the 42nd Amendment Act in 1976. The 11th duty was added by the 86th Constitutional Amendment in 2002."
        ),
        Question(
            id = 204,
            questionText = "What is the minimum age required to contest elections for the office of the President of India?",
            options = listOf("25 years", "30 years", "35 years", "40 years"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Under Article 58 of the Constitution, a citizen must be at least 35 years of age to be eligible for election as President."
        ),
        Question(
            id = 205,
            questionText = "The concept of Fundamental Rights in the Indian Constitution was borrowed from which country?",
            options = listOf("United Kingdom", "USA", "USSR", "Ireland"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Fundamental Rights (Part III) were inspired by the American Bill of Rights in the US Constitution."
        ),
        Question(
            id = 206,
            questionText = "Who administers the oath of office to the Chief Justice of India?",
            options = listOf("The President of India", "The Prime Minister", "The Speaker of Lok Sabha", "The Outgoing CJI"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The President of India administers the oath of office to the Chief Justice of India according to the Third Schedule."
        ),
        Question(
            id = 207,
            questionText = "Which Constitutional Amendment Act lowered the voting age in India from 21 to 18 years?",
            options = listOf("42nd Amendment", "44th Amendment", "61st Amendment", "73rd Amendment"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "The 61st Constitutional Amendment Act of 1988 reduced the voting age for the Lok Sabha and Legislative Assemblies from 21 to 18 years."
        ),
        Question(
            id = 208,
            questionText = "Under which Article can the President of India declare a National Emergency?",
            options = listOf("Article 352", "Article 356", "Article 360", "Article 368"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Article 352 empowers the President to proclaim a National Emergency on grounds of war, external aggression, or armed rebellion."
        ),
        Question(
            id = 209,
            questionText = "Panchayati Raj institutions were given constitutional status by which amendment?",
            options = listOf("71st Amendment", "73rd Amendment", "74th Amendment", "86th Amendment"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The 73rd Constitutional Amendment Act, 1992 added Part IX and the Eleventh Schedule, granting constitutional status to Panchayati Raj."
        ),
        Question(
            id = 210,
            questionText = "Which Schedule of the Indian Constitution contains the list of recognized official languages?",
            options = listOf("Seventh Schedule", "Eighth Schedule", "Ninth Schedule", "Tenth Schedule"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Eighth Schedule of the Indian Constitution lists the 22 officially recognized languages of India."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 201,
            questionText = "भारत की संविधान सभा के स्थायी अध्यक्ष कौन थे?",
            options = listOf("डॉ. बी.आर. अंबेडकर", "डॉ. राजेंद्र प्रसाद", "पं. जवाहरलाल नेहरू", "सरदार वल्लभभाई पटेल"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "डॉ. राजेंद्र प्रसाद को 11 दिसंबर 1946 को संविधान सभा का स्थायी अध्यक्ष चुना गया था, जबकि डॉ. सच्चिदानंद सिन्हा अंतरिम अध्यक्ष थे।"
        ),
        Question(
            id = 202,
            questionText = "डॉ. बी.आर. अंबेडकर के अनुसार भारतीय संविधान के किस अनुच्छेद को संविधान का 'हृदय और आत्मा' कहा गया है?",
            options = listOf("अनुच्छेद 14", "अनुच्छेद 19", "अनुच्छेद 21", "अनुच्छेद 32"),
            correctOptionIndex = 3,
            category = "सामान्य अध्ययन",
            explanation = "अनुच्छेद 32 संवैधानिक उपचारों का अधिकार देता है, जिसके तहत नागरिक मौलिक अधिकारों के प्रवर्तन के लिए सीधे सर्वोच्च न्यायालय जा सकते हैं।"
        ),
        Question(
            id = 203,
            questionText = "भारतीय संविधान के भाग IV-A में वर्तमान में कितने मौलिक कर्तव्य शामिल हैं?",
            options = listOf("9", "10", "11", "12"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "मूल रूप से 1976 में 42वें संशोधन द्वारा 10 मौलिक कर्तव्य जोड़े गए थे। 11वां कर्तव्य 2002 में 86वें संविधान संशोधन द्वारा जोड़ा गया था।"
        ),
        Question(
            id = 204,
            questionText = "भारत के राष्ट्रपति पद के चुनाव लड़ने के लिए न्यूनतम आयु क्या है?",
            options = listOf("25 वर्ष", "30 वर्ष", "35 वर्ष", "40 वर्ष"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "संविधान के अनुच्छेद 58 के अनुसार, राष्ट्रपति चुनाव के लिए न्यूनतम आयु 35 वर्ष होनी चाहिए।"
        ),
        Question(
            id = 205,
            questionText = "भारतीय संविधान में मौलिक अधिकारों की अवधारणा किस देश से ली गई थी?",
            options = listOf("यूनाइटेड किंगडम", "संयुक्त राज्य अमेरिका (USA)", "यूएसएसआर (USSR)", "आयरलैंड"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "मौलिक अधिकार (भाग III) अमेरिकी संविधान के बिल ऑफ राइट्स से प्रेरित हैं।"
        ),
        Question(
            id = 206,
            questionText = "भारत के मुख्य न्यायाधीश को पद की शपथ कौन दिलाता है?",
            options = listOf("भारत के राष्ट्रपति", "प्रधानमंत्री", "लोकसभा अध्यक्ष", "निवर्तमान सीजेआई"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "तीसरी अनुसूची के अनुसार भारत के राष्ट्रपति मुख्य न्यायाधीश को पद की शपथ दिलाते हैं।"
        ),
        Question(
            id = 207,
            questionText = "किस संविधान संशोधन अधिनियम द्वारा भारत में मतदान की आयु 21 वर्ष से घटाकर 18 वर्ष कर दी गई?",
            options = listOf("42वां संशोधन", "44वां संशोधन", "61वां संशोधन", "73वां संशोधन"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "1988 के 61वें संविधान संशोधन अधिनियम द्वारा मतदान की आयु 21 से घटाकर 18 वर्ष की गई थी।"
        ),
        Question(
            id = 208,
            questionText = "भारत के राष्ट्रपति किस अनुच्छेद के तहत राष्ट्रीय आपातकाल की घोषणा कर सकते हैं?",
            options = listOf("अनुच्छेद 352", "अनुच्छेद 356", "अनुच्छेद 360", "अनुच्छेद 368"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "अनुच्छेद 352 युद्ध, बाह्य आक्रमण या सशस्त्र विद्रोह के आधार पर राष्ट्रपति को राष्ट्रीय आपातकाल लगाने का अधिकार देता है।"
        ),
        Question(
            id = 209,
            questionText = "पंचायती राज संस्थाओं को किस संशोधन द्वारा संवैधानिक दर्जा दिया गया था?",
            options = listOf("71वां संशोधन", "73वां संशोधन", "74वां संशोधन", "86वां संशोधन"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "73वें संविधान संशोधन अधिनियम, 1992 ने भाग IX और 11वीं अनुसूची जोड़कर पंचायती राज को संवैधानिक दर्जा दिया।"
        ),
        Question(
            id = 210,
            questionText = "भारतीय संविधान की किस अनुसूची में मान्यता प्राप्त आधिकारिक भाषाओं की सूची शामिल है?",
            options = listOf("सातवीं अनुसूची", "आठवीं अनुसूची", "नौवीं अनुसूची", "दसवीं अनुसूची"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "भारतीय संविधान की 8वीं अनुसूची में भारत की 22 आधिकारिक भाषाओं की सूची दी गई है।"
        )
    )
}
