package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 10: Advanced General Studies & Indian Heritage
 */
object GeneralStudiesLevel10 {
    const val TOPIC_EN = "Advanced General Studies & Indian Heritage"
    const val TOPIC_HI = "उन्नत सामान्य अध्ययन एवं भारतीय विरासत"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 291,
            questionText = "The Ajanta Caves in Maharashtra predominantly depict wall paintings and murals related to which religion?",
            options = listOf("Buddhism (Jataka tales)", "Jainism", "Hinduism", "Ajivika"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The 30 rock-cut Ajanta Caves date from 2nd century BCE to 6th century CE and represent Buddhist masterworks illustrating Jataka stories."
        ),
        Question(
            id = 292,
            questionText = "Which classical dance form is historically native to the state of Kerala and characterized by elaborate green face makeup and costume?",
            options = listOf("Bharatanatyam", "Kathakali", "Kathak", "Kuchipudi"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Kathakali is a classical dance-drama originating from Kerala, renowned for its distinctive green facial makeup (Paccha) and colorful masks."
        ),
        Question(
            id = 293,
            questionText = "The Iron Pillar near the Qutub Minar complex in Delhi, known for its rust resistance, was constructed during the reign of which king?",
            options = listOf("Chandragupta II (Vikramaditya)", "Ashoka", "Samudragupta", "Harsha"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The 7-meter-tall rust-resistant Iron Pillar carries a Sanskrit Brahmi inscription attributing it to King Chandra, identified as Chandragupta II."
        ),
        Question(
            id = 294,
            questionText = "Under which Article of the Indian Constitution is the Financial Emergency provision defined?",
            options = listOf("Article 352", "Article 356", "Article 360", "Article 365"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Article 360 empowers the President of India to proclaim a Financial Emergency if the financial stability or credit of India is threatened (never invoked till date)."
        ),
        Question(
            id = 295,
            questionText = "Who was the leader of the historic Bardoli Satyagraha (1928), where local peasant women conferred upon him the title 'Sardar'?",
            options = listOf("Vallabhbhai Patel", "Mahatma Gandhi", "Jawaharlal Nehru", "Morarji Desai"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Vallabhbhai Patel led the successful no-tax agitation for farmers in Bardoli (Gujarat), earning the venerated title 'Sardar' from the women of Bardoli."
        ),
        Question(
            id = 296,
            questionText = "The Sun Temple at Konark (Black Pagoda) in Odisha was built by which monarch of the Eastern Ganga dynasty?",
            options = listOf("King Narasimhadeva I", "Anantavarman Chodaganga", "Kharavela", "Kapilendradeva"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Konark Sun Temple was constructed in the 13th century (circa 1250 CE) by Eastern Ganga King Narasimhadeva I in the shape of a colossal chariot."
        ),
        Question(
            id = 297,
            questionText = "Which ocean current is a cold ocean current flowing in the Atlantic Ocean?",
            options = listOf("Gulf Stream", "Kuroshio Current", "Benguela Current", "Brazilian Current"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "The Benguela Current is a cold, low-salinity ocean current that flows northward along the south-western coast of Africa in the South Atlantic Ocean."
        ),
        Question(
            id = 298,
            questionText = "In the Indian financial system, what is the regulatory authority that oversees and regulates the stock and securities markets?",
            options = listOf("RBI", "SEBI", "IRDAI", "PFRDA"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Securities and Exchange Board of India (SEBI), given statutory powers in 1992, regulates securities markets and protects retail investors."
        ),
        Question(
            id = 299,
            questionText = "The fundamental property that determines the pitch of a sound wave heard by the human ear is its:",
            options = listOf("Frequency", "Amplitude", "Wavelength", "Speed"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The pitch of a sound depends directly on the frequency of its vibrations; higher frequency produces a shriller, higher-pitched sound."
        ),
        Question(
            id = 300,
            questionText = "Which Indian scientist was awarded the Nobel Prize in Physics in 1930 for the discovery of the inelastic scattering of light?",
            options = listOf("Sir C.V. Raman", "Homi J. Bhabha", "Satyendra Nath Bose", "Subrahmanyan Chandrasekhar"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Sir C.V. Raman was awarded the Nobel Prize in Physics in 1930 for discovering the 'Raman Effect' (inelastic photon scattering) announced on 28 February 1928."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 291,
            questionText = "महाराष्ट्र में अजंता की गुफाएं मुख्य रूप से किस धर्म से संबंधित भित्तिचित्रों को दर्शाती हैं?",
            options = listOf("बौद्ध धर्म (जातक कथाएं)", "जैन धर्म", "हिंदू धर्म", "आजीवक"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "अजंता की 30 शैलकृत गुफाएं बौद्ध धर्म और जातक कथाओं के उत्कृष्ट चित्रों व मूर्तियों के लिए प्रसिद्ध हैं।"
        ),
        Question(
            id = 292,
            questionText = "कौन सा शास्त्रीय नृत्य रूप ऐतिहासिक रूप से केरल राज्य से संबंधित है और हरे चेहरे के मेकअप और वेशभूषा की विशेषता रखता है?",
            options = listOf("भरतनाट्यम", "कथकली (Kathakali)", "कथक", "कुचिपुड़ी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "कथकली केरल का शास्त्रीय नृत्य-नाटक है, जिसमें विशिष्ट हरा मुखौटा (पच्चा) और रंगीन वेशभूषा का उपयोग होता है।"
        ),
        Question(
            id = 293,
            questionText = "दिल्ली में कुतुब मीनार परिसर के पास स्थित जंग-रोधी लौह स्तंभ का निर्माण किस राजा के शासनकाल में हुआ था?",
            options = listOf("चंद्रगुप्त द्वितीय (विक्रमादित्य)", "अशोक", "समुद्रगुप्त", "हर्षवर्धन"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "7 मीटर ऊंचे लौह स्तंभ पर राजा चंद्र का ब्राह्मी शिलालेख है, जिनकी पहचान गुप्त सम्राट चंद्रगुप्त द्वितीय (विक्रमादित्य) से की जाती है।"
        ),
        Question(
            id = 294,
            questionText = "भारतीय संविधान के किस अनुच्छेद के तहत वित्तीय आपातकाल (Financial Emergency) का प्रावधान है?",
            options = listOf("अनुच्छेद 352", "अनुच्छेद 356", "अनुच्छेद 360", "अनुच्छेद 365"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "अनुच्छेद 360 राष्ट्रपति को वित्तीय आपातकाल घोषित करने की शक्ति देता है (भारत में आज तक कभी लागू नहीं हुआ)।"
        ),
        Question(
            id = 295,
            questionText = "ऐतिहासिक बारदोली सत्याग्रह (1928) के नेता कौन थे, जहां स्थानीय किसान महिलाओं ने उन्हें 'सरदार' की उपाधि दी थी?",
            options = listOf("वल्लभभाई पटेल", "महात्मा गांधी", "जवाहरलाल नेहरू", "मोरारजी देसाई"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "वल्लभभाई पटेल ने 1928 में बारदोली में कर-विरोधी आंदोलन का सफल नेतृत्व किया, जिसके बाद वहां की महिलाओं ने उन्हें 'सरदार' कहा।"
        ),
        Question(
            id = 296,
            questionText = "ओडिशा में कोणार्क का सूर्य मंदिर (ब्लैक पैगोडा) पूर्वी गंग वंश के किस शासक द्वारा बनवाया गया था?",
            options = listOf("राजा नरसिंहदेव प्रथम", "अनंतवर्मन चोडगंग", "खारवेल", "कपिलेंद्रदेव"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "कोणार्क का सूर्य मंदिर 13वीं शताब्दी में पूर्वी गंग वंश के राजा नरसिंहदेव प्रथम द्वारा एक विशाल रथ के आकार में बनवाया गया था।"
        ),
        Question(
            id = 297,
            questionText = "अटलांटिक महासागर में बहने वाली कौन सी महासागरीय जलधारा एक ठंडी जलधारा है?",
            options = listOf("गल्फ स्ट्रीम", "क्यूरोशियो जलधारा", "बेंगुएला जलधारा (Benguela)", "ब्राजील जलधारा"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "बेंगुएला धारा दक्षिण अटलांटिक महासागर में अफ्रीका के दक्षिण-पश्चिमी तट के साथ उत्तर की ओर बहने वाली एक ठंडी जलधारा है।"
        ),
        Question(
            id = 298,
            questionText = "भारतीय वित्तीय प्रणाली में शेयर एवं प्रतिभूति बाजारों की देखरेख और विनियमन करने वाला नियामक प्राधिकरण कौन सा है?",
            options = listOf("आरबीआई", "सेबी (SEBI)", "आईआरडीएआई", "पीएफआरडीए"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "भारतीय प्रतिभूति और विनिमय बोर्ड (SEBI) प्रतिभूति बाजार का विनियमन करता है और निवेशकों के हितों की रक्षा करता है।"
        ),
        Question(
            id = 299,
            questionText = "मानव कान द्वारा सुनी जाने वाली ध्वनि तरंग का तारत्व (Pitch) किस मूलभूत गुण द्वारा निर्धारित होता है?",
            options = listOf("आवृत्ति (Frequency)", "आयाम (Amplitude)", "तरंगदैर्ध्य", "गति"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "ध्वनि का तारत्व (तीखापन) सीधे उसकी कंपन आवृत्ति पर निर्भर करता है; उच्च आवृत्ति से तीखी और पतली आवाज बनती है।"
        ),
        Question(
            id = 300,
            questionText = "प्रकाश के अप्रत्यास्थ प्रकीर्णन (Inelastic Scattering) की खोज के लिए 1930 में किस भारतीय वैज्ञानिक को भौतिकी का नोबेल पुरस्कार दिया गया?",
            options = listOf("सर सी.वी. रमन", "होमी जे. भाभा", "सत्येंद्र नाथ बोस", "सुब्रह्मण्यन चंद्रशेखर"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "सर सी.वी. रमन को 28 फरवरी 1928 को 'रमन प्रभाव' की खोज के लिए 1930 में भौतिकी का नोबेल पुरस्कार प्रदान किया गया।"
        )
    )
}
