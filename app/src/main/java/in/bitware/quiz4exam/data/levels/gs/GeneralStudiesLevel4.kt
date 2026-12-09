package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 4: Physical & Indian Geography
 */
object GeneralStudiesLevel4 {
    const val TOPIC_EN = "Physical & Indian Geography"
    const val TOPIC_HI = "भौतिक एवं भारत का भूगोल"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 231,
            questionText = "What is the southern-most point of the Indian Union territory called?",
            options = listOf("Kanyakumari", "Indira Point", "Indira Col", "Kibithu"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Indira Point (formerly Pygmalion Point), located at Great Nicobar Island, is the southernmost point of the Indian territory."
        ),
        Question(
            id = 232,
            questionText = "The Tropic of Cancer (23.5° N) passes through how many Indian states?",
            options = listOf("6", "7", "8", "9"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "The Tropic of Cancer passes through 8 states: Gujarat, Rajasthan, Madhya Pradesh, Chhattisgarh, Jharkhand, West Bengal, Tripura, and Mizoram."
        ),
        Question(
            id = 233,
            questionText = "Which mountain pass connects Srinagar to Leh in Ladakh?",
            options = listOf("Rohtang Pass", "Zoji La", "Nathu La", "Shipki La"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Zoji La is a strategic high-altitude mountain pass in the Himalayas that connects the Kashmir Valley with the Ladakh region."
        ),
        Question(
            id = 234,
            questionText = "Which is the highest mountain peak located entirely within the territory of India?",
            options = listOf("K2 (Mount Godwin-Austen)", "Kangchenjunga", "Nanda Devi", "Kamet"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Kangchenjunga (8,586 m), situated on the Sikkim-Nepal border, is the highest peak in India (since K2 lies in Pakistan-occupied Kashmir)."
        ),
        Question(
            id = 235,
            questionText = "Which major Indian river originates from the Mansarovar Lake near Mount Kailash in Tibet?",
            options = listOf("Ganga", "Brahmaputra (Yarlung Tsangpo)", "Yamuna", "Godavari"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Brahmaputra originates near Mansarovar Lake in Tibet as the Yarlung Tsangpo and enters Arunachal Pradesh as the Dihang."
        ),
        Question(
            id = 236,
            questionText = "The Majuli Island, which is the world's largest inhabited river island, is located on which river?",
            options = listOf("Ganga", "Brahmaputra", "Indus", "Godavari"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Majuli is a large fluvial river island situated on the Brahmaputra River in Assam."
        ),
        Question(
            id = 237,
            questionText = "Which is the longest peninsular river in India, often known as 'Dakshin Ganga'?",
            options = listOf("Krishna", "Godavari", "Cauvery", "Narmada"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Godavari River is the longest river in Peninsular India (1,465 km) and originates from Trimbakeshwar in Maharashtra."
        ),
        Question(
            id = 238,
            questionText = "Which of the following rivers flows through a rift valley between the Vindhya and Satpura ranges?",
            options = listOf("Narmada", "Godavari", "Mahanadi", "Cauvery"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The Narmada flows westward through a linear tectonic rift valley between the Vindhya Range on the north and the Satpura Range on the south."
        ),
        Question(
            id = 239,
            questionText = "The standard meridian of India (82°30' E) passes through which city?",
            options = listOf("Mirzapur (near Prayagraj)", "Nagpur", "Bhopal", "Patna"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Indian Standard Time (IST) is calculated based on the 82°30' E longitude passing through Mirzapur in Uttar Pradesh (5 hours 30 mins ahead of GMT)."
        ),
        Question(
            id = 240,
            questionText = "Which soil type is most widely spread and covers roughly 40% of the total land area of India?",
            options = listOf("Black Soil (Regur)", "Alluvial Soil", "Red and Yellow Soil", "Laterite Soil"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Deposited by the Indus, Ganga, and Brahmaputra river systems, Alluvial soil covers the vast northern plains and river valleys."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 231,
            questionText = "भारतीय संघ का सबसे दक्षिणतम बिंदु क्या कहलाता है?",
            options = listOf("कन्याकुमारी", "इंदिरा पॉइंट", "इंदिरा कोल", "किबिथू"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "ग्रेट निकोबार द्वीप पर स्थित इंदिरा पॉइंट (पूर्व में पिग्मेलियन पॉइंट) भारत का सबसे दक्षिणी बिंदु है।"
        ),
        Question(
            id = 232,
            questionText = "कर्क रेखा (23.5° N) भारत के कितने राज्यों से होकर गुजरती है?",
            options = listOf("6", "7", "8", "9"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "कर्क रेखा 8 राज्यों से गुजरती है: गुजरात, राजस्थान, मध्य प्रदेश, छत्तीसगढ़, झारखंड, पश्चिम बंगाल, त्रिपुरा और मिजोरम।"
        ),
        Question(
            id = 233,
            questionText = "कौन सा पर्वतीय दर्रा श्रीनगर को लद्दाख के लेह से जोड़ता है?",
            options = listOf("रोहतांग दर्रा", "ज़ोजिला दर्रा", "नाथू ला", "शिपकी ला"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "ज़ोजिला दर्रा हिमालय का एक रणनीतिक दर्रा है जो कश्मीर घाटी को लद्दाख क्षेत्र से जोड़ता है।"
        ),
        Question(
            id = 234,
            questionText = "पूरी तरह से भारतीय सीमा के भीतर स्थित सबसे ऊंची पर्वत चोटी कौन सी है?",
            options = listOf("के2 (गॉडविन-ऑस्टिन)", "कंचनजंगा", "नंदा देवी", "कामेत"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "सिक्किम-नेपाल सीमा पर स्थित कंचनजंगा (8,586 मीटर) भारत में स्थित सबसे ऊंची चोटी है (क्योंकि के2 पाक अधिकृत कश्मीर में है)।"
        ),
        Question(
            id = 235,
            questionText = "तिब्बत में कैलाश पर्वत के पास मानसरोवर झील से किस प्रमुख भारतीय नदी का उद्गम होता है?",
            options = listOf("गंगा", "ब्रह्मपुत्र (यारलुंग त्सांगपो)", "यमुना", "गोदावरी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "ब्रह्मपुत्र तिब्बत में मानसरोवर झील के पास से यारलुंग त्सांगपो के रूप में निकलती है और अरुणाचल में दिहांग के रूप में प्रवेश करती है।"
        ),
        Question(
            id = 236,
            questionText = "माजुली द्वीप, जो दुनिया का सबसे बड़ा आबाद नदी द्वीप है, किस नदी पर स्थित है?",
            options = listOf("गंगा", "ब्रह्मपुत्र", "सिंधु", "गोदावरी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "माजुली असम में ब्रह्मपुत्र नदी पर स्थित एक विशाल नदीय द्वीप है।"
        ),
        Question(
            id = 237,
            questionText = "प्रायद्वीपीय भारत की सबसे लंबी नदी कौन सी है जिसे अक्सर 'दक्षिण गंगा' कहा जाता है?",
            options = listOf("कृष्णा", "गोदावरी", "कावेरी", "नर्मदा"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "गोदावरी प्रायद्वीपीय भारत की सबसे लंबी नदी (1,465 किमी) है जो महाराष्ट्र के त्र्यंबकेश्वर से निकलती है।"
        ),
        Question(
            id = 238,
            questionText = "निम्नलिखित में से कौन सी नदी विंध्य और सतपुड़ा पर्वतमाला के बीच भ्रंश घाटी (रिफ्ट वैली) से होकर बहती है?",
            options = listOf("नर्मदा", "गोदावरी", "महानदी", "कावेरी"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "नर्मदा नदी उत्तर में विंध्य और दक्षिण में सतपुड़ा पर्वत श्रृंखलाओं के बीच भ्रंश घाटी से पश्चिम की ओर बहती है।"
        ),
        Question(
            id = 239,
            questionText = "भारत का मानक याम्योत्तर (82°30' पूर्व) किस शहर से होकर गुजरता है?",
            options = listOf("मिर्जापुर (प्रयागराज के पास)", "नागपुर", "भोपाल", "पटना"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "भारतीय मानक समय (IST) उत्तर प्रदेश के मिर्जापुर से गुजरने वाली 82°30' पूर्वी देशांतर रेखा से निर्धारित होता है।"
        ),
        Question(
            id = 240,
            questionText = "कौन सी मिट्टी भारत में सबसे व्यापक है और कुल भूमि क्षेत्र के लगभग 40% हिस्से को कवर करती है?",
            options = listOf("काली मिट्टी (रेगुर)", "जलोढ़ मिट्टी", "लाल और पीली मिट्टी", "लेटराइट मिट्टी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "सिंधु, गंगा और ब्रह्मपुत्र नदी प्रणालियों द्वारा लाई गई जलोढ़ मिट्टी उत्तर भारत के विशाल मैदानों में फैली है।"
        )
    )
}
