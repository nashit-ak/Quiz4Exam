package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 3: Modern Indian History & Freedom Struggle
 */
object GeneralStudiesLevel3 {
    const val TOPIC_EN = "Modern Indian History & Freedom Struggle"
    const val TOPIC_HI = "आधुनिक भारतीय इतिहास एवं स्वतंत्रता संग्राम"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 221,
            questionText = "In which year did the Battle of Plassey establish British East India Company supremacy in Bengal?",
            options = listOf("1757", "1764", "1761", "1773"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "On 23 June 1757, Robert Clive defeated Siraj-ud-Daulah at the Battle of Plassey due to the treachery of Mir Jafar."
        ),
        Question(
            id = 222,
            questionText = "The Sepoy Mutiny of 1857 was initiated from which cantonment town on 10 May 1857?",
            options = listOf("Barrackpore", "Meerut", "Delhi", "Kanpur"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The open mutiny broke out in Meerut on 10 May 1857, following unrest caused by the execution of Mangal Pandey in Barrackpore earlier that year."
        ),
        Question(
            id = 223,
            questionText = "Who founded the Brahmo Samaj in 1828 to promote monotheism and eradicate social evils like Sati?",
            options = listOf("Raja Ram Mohan Roy", "Swami Dayananda Saraswati", "Ishwar Chandra Vidyasagar", "Swami Vivekananda"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Raja Ram Mohan Roy established the Brahmo Samaj in 1828 and worked tirelessly with Lord William Bentinck to abolish Sati in 1829."
        ),
        Question(
            id = 224,
            questionText = "Who was the founder of the Indian National Congress (INC) in 1885?",
            options = listOf("W.C. Bonnerjee", "Allan Octavian Hume (A.O. Hume)", "Dadabhai Naoroji", "Surendranath Banerjee"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Retired British civil servant A.O. Hume founded the INC, and its first session was presided over by W.C. Bonnerjee in Bombay in December 1885."
        ),
        Question(
            id = 225,
            questionText = "The Partition of Bengal in 1905 was enacted by which British Viceroy of India?",
            options = listOf("Lord Curzon", "Lord Ripon", "Lord Minto", "Lord Dalhousie"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Lord Curzon partitioned Bengal in 1905 under the pretext of administrative efficiency, triggering the Swadeshi and Boycott movements."
        ),
        Question(
            id = 226,
            questionText = "The tragic Jallianwala Bagh massacre occurred on 13 April 1919 in which city?",
            options = listOf("Lahore", "Amritsar", "Jalandhar", "Rawalpindi"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "General Reginald Dyer ordered troops to fire upon an unarmed gathering celebrating Baisakhi at Jallianwala Bagh, Amritsar."
        ),
        Question(
            id = 227,
            questionText = "The Non-Cooperation Movement was called off by Mahatma Gandhi following which violent incident in 1922?",
            options = listOf("Kakori Action", "Chauri Chaura Incident", "Dandi March", "Bardoli Satyagraha"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "On 4 February 1922, protesters set fire to a police station in Chauri Chaura (Gorakhpur), prompting Gandhi to suspend the movement due to violence."
        ),
        Question(
            id = 228,
            questionText = "From where did Mahatma Gandhi begin his historic 24-day Dandi Salt March in 1930?",
            options = listOf("Wardha Ashram", "Sabarmati Ashram", "Champaran", "Sevagram"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Mahatma Gandhi started the Dandi March on 12 March 1930 from Sabarmati Ashram in Ahmedabad, concluding at Dandi to break the salt law."
        ),
        Question(
            id = 229,
            questionText = "In which session did the Indian National Congress pass the historic 'Purna Swaraj' (Complete Independence) resolution?",
            options = listOf("Calcutta Session (1928)", "Lahore Session (1929)", "Karachi Session (1931)", "Lucknow Session (1916)"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Under the presidency of Jawaharlal Nehru, the Lahore Session of 1929 declared Complete Independence (Purna Swaraj) as the goal of the INC."
        ),
        Question(
            id = 230,
            questionText = "Which freedom fighter was famously known by the title 'Netaji' and formed the Azad Hind Fauj (INA)?",
            options = listOf("Bhagat Singh", "Subhas Chandra Bose", "Chandra Shekhar Azad", "Rash Behari Bose"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Netaji Subhas Chandra Bose reorganized the Indian National Army (Azad Hind Fauj) in Singapore in 1943 to wage an armed struggle against British rule."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 221,
            questionText = "प्लासी का युद्ध किस वर्ष हुआ था जिसने बंगाल में ब्रिटिश ईस्ट इंडिया कंपनी का वर्चस्व स्थापित किया?",
            options = listOf("1757", "1764", "1761", "1773"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "23 जून 1757 को मीर जाफर के विश्वासघात के कारण रॉबर्ट क्लाइव ने प्लासी के युद्ध में सिराजुद्दौला को पराजित किया था।"
        ),
        Question(
            id = 222,
            questionText = "1857 का सिपाही विद्रोह 10 मई 1857 को किस छावनी शहर से शुरू हुआ था?",
            options = listOf("बैरकपुर", "मेरठ", "दिल्ली", "कानपुर"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "10 मई 1857 को मेरठ छावनी से खुला विद्रोह भड़क उठा, जो पूरे उत्तर भारत में तेजी से फैल गया।"
        ),
        Question(
            id = 223,
            questionText = "एकेश्वरवाद को बढ़ावा देने और सती प्रथा जैसी सामाजिक बुराइयों को मिटाने के लिए 1828 में ब्रह्म समाज की स्थापना किसने की थी?",
            options = listOf("राजा राम मोहन राय", "स्वामी दयानंद सरस्वती", "ईश्वर चंद्र विद्यासागर", "स्वामी विवेकानंद"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "राजा राम मोहन राय ने 1828 में ब्रह्म समाज की स्थापना की और लॉर्ड विलियम बेंटिक के साथ मिलकर 1829 में सती प्रथा का उन्मूलन कराया।"
        ),
        Question(
            id = 224,
            questionText = "1885 में भारतीय राष्ट्रीय कांग्रेस (INC) के संस्थापक कौन थे?",
            options = listOf("डब्ल्यू.सी. बनर्जी", "एलन ऑक्टेवियन ह्यूम (ए.ओ. ह्यूम)", "दादाभाई नौरोजी", "सुरेंद्रनाथ बनर्जी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "सेवानिवृत्त ब्रिटिश सिविल सेवक ए.ओ. ह्यूम ने कांग्रेस की स्थापना की, जिसका पहला अधिवेशन बंबई में व्योमेश चंद्र बनर्जी की अध्यक्षता में हुआ।"
        ),
        Question(
            id = 225,
            questionText = "1905 में बंगाल का विभाजन किस ब्रिटिश वायसराय द्वारा लागू किया गया था?",
            options = listOf("लॉर्ड कर्जन", "लॉर्ड रिपन", "लॉर्ड मिंटो", "लॉर्ड डलहौजी"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "लॉर्ड कर्जन ने 1905 में प्रशासनिक दक्षता के बहाने बंगाल का विभाजन किया, जिसके विरोध में स्वदेशी आंदोलन शुरू हुआ।"
        ),
        Question(
            id = 226,
            questionText = "जलियांवाला बाग का दुखद नरसंहार 13 अप्रैल 1919 को किस शहर में हुआ था?",
            options = listOf("लाहौर", "अमृतसर", "जालंधर", "रावलपिंडी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "जनरल डायर ने अमृतसर के जलियांवाला बाग में बैसाखी के दिन शांतिपूर्ण निहत्थी सभा पर गोलियां चलाने का आदेश दिया था।"
        ),
        Question(
            id = 227,
            questionText = "1922 में किस हिंसक घटना के बाद महात्मा गांधी ने असहयोग आंदोलन वापस ले लिया था?",
            options = listOf("काकोरी एक्शन", "चौरी चौरा कांड", "दांडी मार्च", "बारदोली सत्याग्रह"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "4 फरवरी 1922 को चौरी चौरा (गोरखपुर) में भीड़ द्वारा पुलिस थाने को जलाने की हिंसा के बाद गांधीजी ने आंदोलन स्थगित कर दिया।"
        ),
        Question(
            id = 228,
            questionText = "महात्मा गांधी ने 1930 में अपनी ऐतिहासिक 24 दिवसीय दांडी नमक यात्रा कहाँ से शुरू की थी?",
            options = listOf("वर्धा आश्रम", "साबरमती आश्रम", "चंपारण", "सेवाग्राम"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "गांधीजी ने 12 मार्च 1930 को अहमदाबाद के साबरमती आश्रम से दांडी तक नमक कानून तोड़ने के लिए ऐतिहासिक मार्च निकाला था।"
        ),
        Question(
            id = 229,
            questionText = "भारतीय राष्ट्रीय कांग्रेस ने किस ऐतिहासिक अधिवेशन में 'पूर्ण स्वराज' का प्रस्ताव पारित किया था?",
            options = listOf("कलकत्ता अधिवेशन (1928)", "लाहौर अधिवेशन (1929)", "कराची अधिवेशन (1931)", "लखनऊ अधिवेशन (1916)"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "पंडित जवाहरलाल नेहरू की अध्यक्षता में 1929 के लाहौर अधिवेशन में कांग्रेस का अंतिम लक्ष्य 'पूर्ण स्वराज' घोषित किया गया।"
        ),
        Question(
            id = 230,
            questionText = "किस स्वतंत्रता सेनानी को 'नेताजी' की उपाधि से जाना गया और उन्होंने आजाद हिंद फौज (INA) का नेतृत्व किया?",
            options = listOf("भगत सिंह", "सुभाष चंद्र बोस", "चंद्रशेखर आजाद", "रास बिहारी बोस"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "नेताजी सुभाष चंद्र बोस ने 1943 में सिंगापुर में आजाद हिंद फौज का पुनर्गठन कर ब्रिटिश हुकूमत के खिलाफ सशस्त्र संघर्ष किया।"
        )
    )
}
