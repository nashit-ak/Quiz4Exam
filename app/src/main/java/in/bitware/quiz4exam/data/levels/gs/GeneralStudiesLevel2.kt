package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 2: Ancient & Medieval Indian History
 */
object GeneralStudiesLevel2 {
    const val TOPIC_EN = "Ancient & Medieval Indian History"
    const val TOPIC_HI = "प्राचीन एवं मध्यकालीन भारतीय इतिहास"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 211,
            questionText = "The Great Bath was discovered in which major Indus Valley Civilization site?",
            options = listOf("Harappa", "Mohenjo-daro", "Lothal", "Kalibangan"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Great Bath, a large public water tank built of baked bricks, was discovered at Mohenjo-daro in Sindh (now Pakistan)."
        ),
        Question(
            id = 212,
            questionText = "Which dockyard site of the Harappan civilization had a tidal port connected to the Arabian Sea?",
            options = listOf("Lothal", "Dholavira", "Banawali", "Rakhigarhi"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Lothal in Gujarat possessed an artificial dockyard basin connected to the ancient course of the Sabarmati/Bhogavo river."
        ),
        Question(
            id = 213,
            questionText = "The famous Gayatri Mantra found in the Rigveda is addressed to which solar deity?",
            options = listOf("Indra", "Agni", "Savitr", "Varuna"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "The Gayatri Mantra is composed in the third Mandala of the Rigveda by sage Vishvamitra and dedicated to the solar deity Savitr."
        ),
        Question(
            id = 214,
            questionText = "In which language were the early teachings and sermons of Gautama Buddha delivered?",
            options = listOf("Sanskrit", "Pali", "Prakrit", "Ardhamagadhi"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Gautama Buddha delivered his discourses predominantly in Pali, the common spoken vernacular of ordinary people at that time."
        ),
        Question(
            id = 215,
            questionText = "Who was the founder of the Maurya Empire who defeated the Nanda dynasty?",
            options = listOf("Ashoka", "Chandragupta Maurya", "Bindusara", "Brihadratha"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Chandragupta Maurya, aided by Chanakya (Kautilya), overthrew Dhanananda to establish the Maurya Empire around 321 BCE."
        ),
        Question(
            id = 216,
            questionText = "The rock-cut Kailash Temple at Ellora was built under the patronage of which dynasty?",
            options = listOf("Rashtrakutas", "Pallavas", "Cholas", "Chalukyas"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Kailash Temple (Cave 16) at Ellora was monolithic carved out of a single rock cliff under Rashtrakuta King Krishna I."
        ),
        Question(
            id = 217,
            questionText = "Who was the first Sultan of Delhi to introduce market control and price regulation systems?",
            options = listOf("Iltutmish", "Balban", "Alauddin Khilji", "Muhammad bin Tughlaq"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Alauddin Khilji instituted strict market reforms, price controls, and the Shahna-i-Mandi to maintain a massive standing army cheaply."
        ),
        Question(
            id = 218,
            questionText = "The First Battle of Panipat (1526) was fought between Babur and whom?",
            options = listOf("Ibrahim Lodi", "Rana Sanga", "Hem Chandra Vikramaditya", "Sher Shah Suri"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Babur defeated Ibrahim Lodi at Panipat on 21 April 1526, laying the foundation of the Mughal Empire in India."
        ),
        Question(
            id = 219,
            questionText = "Which medieval ruler introduced the silver coin called 'Rupiya' and rebuilt the Grand Trunk Road?",
            options = listOf("Akbar", "Sher Shah Suri", "Alauddin Khilji", "Firoz Shah Tughlaq"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Sher Shah Suri reformed administrative infrastructure, standardized the silver Rupiya (178 grains), and renovated the Sadak-e-Azam (GT Road)."
        ),
        Question(
            id = 220,
            questionText = "Which Mughal emperor built the famous Jama Masjid and the Red Fort in Delhi?",
            options = listOf("Akbar", "Jahangir", "Shah Jahan", "Aurangzeb"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Shah Jahan shifted the capital from Agra to Delhi (Shahjahanabad) and commissioned both the Red Fort and the Jama Masjid."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 211,
            questionText = "विशाल स्नानागार (The Great Bath) सिंधु घाटी सभ्यता के किस प्रमुख स्थल पर खोजा गया था?",
            options = listOf("हड़प्पा", "मोहनजोदड़ो", "लोथल", "कालीबंगन"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "पक्की ईंटों से निर्मित विशाल स्नानागार सिंध (अब पाकिस्तान) में मोहनजोदड़ो में पाया गया था।"
        ),
        Question(
            id = 212,
            questionText = "हड़प्पा सभ्यता का कौन सा गोदीबाड़ा (डॉकयार्ड) स्थल अरब सागर से जुड़ा एक ज्वारीय बंदरगाह था?",
            options = listOf("लोथल", "धोलावीरा", "बनावली", "राखीगढ़ी"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "गुजरात में लोथल एक कृत्रिम गोदीबाड़ा (डॉकयार्ड) था जो प्राचीन साबरमती/भोगवो नदी के माध्यम से समुद्र से जुड़ा था।"
        ),
        Question(
            id = 213,
            questionText = "ऋग्वेद में वर्णित प्रसिद्ध गायत्री मंत्र किस सौर देवता को समर्पित है?",
            options = listOf("इंद्र", "अग्नि", "सवितृ (सूर्य)", "वरुण"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "गायत्री मंत्र की रचना महर्षि विश्वामित्र ने ऋग्वेद के तीसरे मंडल में की थी और यह सवितृ (सूर्य देव) को समर्पित है।"
        ),
        Question(
            id = 214,
            questionText = "गौतम बुद्ध के आरंभिक उपदेश एवं प्रवचन किस भाषा में दिए गए थे?",
            options = listOf("संस्कृत", "पालि", "प्राकृत", "अर्धमागधी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "गौतम बुद्ध ने अपने उपदेश आम जनता द्वारा बोली जाने वाली भाषा 'पालि' में दिए थे।"
        ),
        Question(
            id = 215,
            questionText = "नंद वंश को पराजित कर मौर्य साम्राज्य की स्थापना करने वाले संस्थापक कौन थे?",
            options = listOf("अशोक", "चंद्रगुप्त मौर्य", "बिंदुसार", "बृहद्रथ"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "चाणक्य (कौटिल्य) की सहायता से चंद्रगुप्त मौर्य ने धनानंद को हराकर 321 ई.पू. में मौर्य साम्राज्य की स्थापना की थी।"
        ),
        Question(
            id = 216,
            questionText = "एलोरा का प्रसिद्ध एकाश्म कैलाश मंदिर किस राजवंश के संरक्षण में बनवाया गया था?",
            options = listOf("राष्ट्रकूट", "पल्लव", "चोल", "चालुक्य"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "एलोरा की गुफा 16 का कैलाश मंदिर राष्ट्रकूट राजा कृष्ण प्रथम द्वारा एक ही विशाल चट्टान को तराशकर बनवाया गया था।"
        ),
        Question(
            id = 217,
            questionText = "बाजार नियंत्रण और मूल्य नियमन प्रणाली शुरू करने वाला दिल्ली का पहला सुल्तान कौन था?",
            options = listOf("इल्तुतमिश", "बलबन", "अलाउद्दीन खिलजी", "मोहम्मद बिन तुगलक"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "अलाउद्दीन खिलजी ने एक विशाल स्थायी सेना को कम खर्च पर बनाए रखने के लिए सख्त बाजार नियंत्रण और शहना-ए-मंडी की स्थापना की।"
        ),
        Question(
            id = 218,
            questionText = "पानीपत का प्रथम युद्ध (1526) बाबर और किसके बीच लड़ा गया था?",
            options = listOf("इब्राहिम लोदी", "राणा सांगा", "हेमू विक्रमादित्य", "शेरशाह सूरी"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "21 अप्रैल 1526 को पानीपत के मैदान में बाबर ने इब्राहिम लोदी को हराकर भारत में मुगल साम्राज्य की नींव रखी।"
        ),
        Question(
            id = 219,
            questionText = "किस मध्यकालीन शासक ने 'रुपिया' नामक चांदी का सिक्का चलाया और ग्रांड ट्रंक रोड का पुनर्निर्माण कराया?",
            options = listOf("अकबर", "शेरशाह सूरी", "अलाउद्दीन खिलजी", "फिरोज शाह तुगलक"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "शेरशाह सूरी ने 178 ग्रेन का मानक चांदी का रुपिया चलाया और सड़क-ए-आजम (जीटी रोड) का पुनर्निर्माण कराया।"
        ),
        Question(
            id = 220,
            questionText = "दिल्ली की प्रसिद्ध जामा मस्जिद और लाल किले का निर्माण किस मुगल बादशाह ने करवाया था?",
            options = listOf("अकबर", "जहांगीर", "शाहजहां", "औरंगजेब"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "शाहजहां ने राजधानी आगरा से दिल्ली (शाहजहानाबाद) स्थानांतरित की और वहां लाल किला व जामा मस्जिद का निर्माण कराया।"
        )
    )
}
