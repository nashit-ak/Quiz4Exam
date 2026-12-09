package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 9: Environment, Ecology & Climate Change
 */
object GeneralStudiesLevel9 {
    const val TOPIC_EN = "Environment, Ecology & Climate Change"
    const val TOPIC_HI = "पर्यावरण, पारिस्थितिकी एवं जलवायु परिवर्तन"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 281,
            questionText = "The term 'Ecosystem' was first coined by which British ecologist in 1935?",
            options = listOf("Ernst Haeckel", "Arthur Tansley", "Eugene Odum", "Charles Elton"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Sir Arthur Tansley coined the term 'Ecosystem' in 1935 to describe a biological community of interacting organisms and their physical environment."
        ),
        Question(
            id = 282,
            questionText = "In any food chain, what percentage of energy is transferred from one trophic level to the next higher level according to Lindeman's Rule?",
            options = listOf("5%", "10%", "20%", "50%"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Lindeman's Ten Percent Law states that only roughly 10% of energy transferred between organic trophic steps is converted to new biomass."
        ),
        Question(
            id = 283,
            questionText = "Which international agreement adopted in 1987 aims to protect the stratospheric ozone layer by phasing out CFCs?",
            options = listOf("Kyoto Protocol", "Montreal Protocol", "Paris Agreement", "Ramsar Convention"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Montreal Protocol was agreed on 16 September 1987 to phase out ozone-depleting substances such as chlorofluorocarbons (CFCs)."
        ),
        Question(
            id = 284,
            questionText = "World Environment Day is observed globally every year on which date?",
            options = listOf("22 April", "5 June", "16 September", "22 May"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Established by the UN General Assembly in 1972 at the Stockholm Conference, World Environment Day is celebrated on 5 June."
        ),
        Question(
            id = 285,
            questionText = "Which gas contributes the maximum proportion to the atmospheric greenhouse effect on Earth?",
            options = listOf("Carbon Dioxide (CO2)", "Water Vapour (H2O)", "Methane (CH4)", "Nitrous Oxide (N2O)"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "While carbon dioxide is the dominant human-emitted greenhouse gas, natural water vapor contributes 36-70% of the overall natural greenhouse effect."
        ),
        Question(
            id = 286,
            questionText = "The Ramsar Convention signed in 1971 in Iran is an international treaty for the conservation of which ecosystems?",
            options = listOf("Coral Reefs", "Wetlands", "Tropical Rainforests", "Mangroves"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Ramsar Convention provides the framework for national action and international cooperation for the conservation and wise use of wetlands."
        ),
        Question(
            id = 287,
            questionText = "The Kaziranga National Park in Assam is world-renowned for the conservation of which endangered mammal?",
            options = listOf("Great One-horned Rhinoceros", "Royal Bengal Tiger", "Asiatic Lion", "Ganges River Dolphin"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Kaziranga National Park hosts around two-thirds of the world's remaining population of the Great Indian One-horned Rhinoceros."
        ),
        Question(
            id = 288,
            questionText = "The Chipko Movement, a non-violent forest conservation movement of the 1970s, originated in which Indian state?",
            options = listOf("Uttarakhand (then Uttar Pradesh)", "Himachal Pradesh", "Madhya Pradesh", "Karnataka"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The Chipko Movement began in 1973 in Reni village, Chamoli district, under environmentalists Sunderlal Bahuguna, Gaura Devi, and Chandi Prasad Bhatt."
        ),
        Question(
            id = 289,
            questionText = "The 'Red Data Book', which documents rare and endangered species of flora and fauna, is maintained and published by which organization?",
            options = listOf("WWF", "IUCN", "UNEP", "UNESCO"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The International Union for Conservation of Nature (IUCN) maintains the authoritative Red List of Threatened Species worldwide."
        ),
        Question(
            id = 290,
            questionText = "The Keibul Lamjao National Park, the world's only floating national park on Loktak Lake, is located in which state?",
            options = listOf("Manipur", "Meghalaya", "Mizoram", "Nagaland"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Keibul Lamjao National Park is situated on the phumdis (floating mats of organic matter) of Loktak Lake in Manipur, home to the Sangai deer."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 281,
            questionText = "1935 में किस ब्रिटिश पारिस्थितिकी विज्ञानी द्वारा पहली बार 'पारिस्थितिकी तंत्र' (Ecosystem) शब्द गढ़ा गया था?",
            options = listOf("अर्नेस्ट हेकेल", "आर्थर टांसले (Arthur Tansley)", "यूजीन ओडम", "चार्ल्स एल्टन"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "सर आर्थर टांसले ने 1935 में जीवों और उनके भौतिक पर्यावरण के पारस्परिक संबंधों के लिए 'इकोसिस्टम' शब्द दिया था।"
        ),
        Question(
            id = 282,
            questionText = "लिंडेमैन के नियम के अनुसार किसी भी खाद्य श्रृंखला में एक पोषण स्तर से अगले उच्च स्तर पर कितने प्रतिशत ऊर्जा स्थानांतरित होती है?",
            options = listOf("5%", "10%", "20%", "50%"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "लिंडेमैन के 10 प्रतिशत नियम के अनुसार केवल 10% ऊर्जा ही अगले पोषण स्तर में जैवभार के रूप में पहुंचती है।"
        ),
        Question(
            id = 283,
            questionText = "1987 में अपनाया गया कौन सा अंतरराष्ट्रीय समझौता सीएफसी को समाप्त करके ओजोन परत की रक्षा करना चाहता है?",
            options = listOf("क्योटो प्रोटोकॉल", "मॉन्ट्रियल प्रोटोकॉल (Montreal Protocol)", "पेरिस समझौता", "रामसर सम्मेलन"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "ओजोन परत को नुकसान पहुंचाने वाले पदार्थों (CFCs आदि) के उत्पादन पर रोक के लिए 16 सितंबर 1987 को मॉन्ट्रियल प्रोटोकॉल पर हस्ताक्षर हुए।"
        ),
        Question(
            id = 284,
            questionText = "विश्व पर्यावरण दिवस प्रत्येक वर्ष विश्व स्तर पर किस तिथि को मनाया जाता है?",
            options = listOf("22 अप्रैल", "5 जून", "16 सितंबर", "22 मई"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "संयुक्त राष्ट्र द्वारा 1972 के स्टॉकहोम सम्मेलन में घोषित विश्व पर्यावरण दिवस हर साल 5 जून को मनाया जाता है।"
        ),
        Question(
            id = 285,
            questionText = "पृथ्वी पर वायुमंडलीय ग्रीनहाउस प्रभाव में किस गैस का अधिकतम योगदान है?",
            options = listOf("कार्बन डाइऑक्साइड (CO2)", "जलवाष्प (Water Vapour)", "मीथेन (CH4)", "नाइट्रस ऑक्साइड (N2O)"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "यद्यपि CO2 मानवजनित मुख्य गैस है, प्राकृतिक रूप से जलवाष्प पृथ्वी के कुल प्राकृतिक ग्रीनहाउस प्रभाव का 36-70% हिस्सा बनाती है।"
        ),
        Question(
            id = 286,
            questionText = "1971 में ईरान में हस्ताक्षरित रामसर सम्मेलन किस पारिस्थितिकी तंत्र के संरक्षण के लिए एक अंतरराष्ट्रीय संधि है?",
            options = listOf("प्रवाल भित्तियाँ", "आर्द्रभूमि (Wetlands)", "उष्णकटिबंधीय वर्षावन", "मैंग्रोव"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "रामसर कन्वेंशन दुनिया भर की महत्वपूर्ण आर्द्रभूमियों (Wetlands) के संरक्षण और संधारणीय उपयोग के लिए एक वैश्विक संधि है।"
        ),
        Question(
            id = 287,
            questionText = "असम का काजीरंगा राष्ट्रीय उद्यान किस लुप्तप्राय स्तनपायी के संरक्षण के लिए विश्व प्रसिद्ध है?",
            options = listOf("एक सींग वाला भारतीय गैंडा", "रॉयल बंगाल टाइगर", "एशियाई शेर", "गंगा नदी डॉल्फ़िन"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "काजीरंगा राष्ट्रीय उद्यान दुनिया की दो-तिहाई से अधिक एक सींग वाले गैंडों (Great One-horned Rhino) की आबादी का घर है।"
        ),
        Question(
            id = 288,
            questionText = "1970 के दशक का चिपको आंदोलन (वन संरक्षण आंदोलन) किस भारतीय राज्य से शुरू हुआ था?",
            options = listOf("उत्तराखंड (तत्कालीन उत्तर प्रदेश)", "हिमाचल प्रदेश", "मध्य प्रदेश", "कर्नाटक"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "चिपको आंदोलन 1973 में चमोली जिले (उत्तराखंड) के रेणी गांव से सुंदरलाल बहुगुणा, गौरा देवी और चंडी प्रसाद भट्ट के नेतृत्व में शुरू हुआ था।"
        ),
        Question(
            id = 289,
            questionText = "दुर्लभ और संकटग्रस्त प्रजातियों का दस्तावेजीकरण करने वाली 'रेड डाटा बुक' किस संगठन द्वारा प्रकाशित की जाती है?",
            options = listOf("WWF", "IUCN", "UNEP", "UNESCO"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "इंटरनेशनल यूनियन फॉर कंजर्वेशन ऑफ नेचर (IUCN) द्वारा संकटग्रस्त प्रजातियों की आधिकारिक रेड लिस्ट और रेड डाटा बुक जारी की जाती है।"
        ),
        Question(
            id = 290,
            questionText = "लोकटक झील पर दुनिया का एकमात्र तैरता हुआ राष्ट्रीय उद्यान 'केइबुल लामजाओ' किस राज्य में स्थित है?",
            options = listOf("मणिपुर", "मेघालय", "मिजोरम", "नागालैंड"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "केइबुल लामजाओ राष्ट्रीय उद्यान मणिपुर में लोकटक झील की तैरती फुमडियों पर स्थित है और संगाई हिरण का एकमात्र प्राकृतिक निवास है।"
        )
    )
}
