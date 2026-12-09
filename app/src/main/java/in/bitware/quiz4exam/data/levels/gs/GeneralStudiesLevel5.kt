package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 5: Indian Economy & Planning
 */
object GeneralStudiesLevel5 {
    const val TOPIC_EN = "Indian Economy & Planning"
    const val TOPIC_HI = "भारतीय अर्थव्यवस्था एवं नियोजन"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 241,
            questionText = "Which agency replaced the Planning Commission of India on 1 January 2015?",
            options = listOf("Finance Commission", "NITI Aayog", "National Development Council", "RBI Advisory Board"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "NITI Aayog (National Institution for Transforming India) was established to replace the Planning Commission and promote cooperative federalism."
        ),
        Question(
            id = 242,
            questionText = "Who serves as the ex-officio Chairperson of NITI Aayog?",
            options = listOf("The President of India", "The Prime Minister of India", "The Finance Minister", "The Governor of RBI"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Prime Minister of India is the ex-officio Chairperson of NITI Aayog."
        ),
        Question(
            id = 243,
            questionText = "Which Five-Year Plan in India was based on the Harrod-Domar growth model?",
            options = listOf("First Five-Year Plan (1951-56)", "Second Five-Year Plan (1956-61)", "Third Five-Year Plan (1961-66)", "Fourth Five-Year Plan (1969-74)"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The First Five-Year Plan focused heavily on agriculture and irrigation and was based on the Harrod-Domar model."
        ),
        Question(
            id = 244,
            questionText = "In which year was the Reserve Bank of India (RBI) established under the RBI Act?",
            options = listOf("1935", "1947", "1949", "1950"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "The RBI was established on 1 April 1935 in Calcutta based on the recommendations of the Hilton Young Commission."
        ),
        Question(
            id = 245,
            questionText = "What is the rate at which the Reserve Bank of India lends short-term money to commercial banks called?",
            options = listOf("Reverse Repo Rate", "Repo Rate", "Bank Rate", "Cash Reserve Ratio (CRR)"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Repo Rate (Repurchasing Option) is the benchmark interest rate at which the RBI lends short-term funds against government securities to commercial banks."
        ),
        Question(
            id = 246,
            questionText = "The Goods and Services Tax (GST) was implemented in India on which date?",
            options = listOf("1 April 2017", "1 July 2017", "1 January 2018", "15 August 2017"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "GST was officially rolled out across India at midnight on 1 July 2017 via the 101st Constitutional Amendment Act."
        ),
        Question(
            id = 247,
            questionText = "The economic reforms of LPG (Liberalisation, Privatisation, and Globalisation) were introduced in which year?",
            options = listOf("1985", "1991", "1995", "2000"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The landmark New Economic Policy was unveiled in 1991 under Prime Minister P.V. Narasimha Rao and Finance Minister Dr. Manmohan Singh."
        ),
        Question(
            id = 248,
            questionText = "Which sector contributes the highest share to India's Gross Domestic Product (GDP)?",
            options = listOf("Primary (Agriculture)", "Secondary (Manufacturing & Industry)", "Tertiary (Services)", "Quaternary"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "The Services sector (Tertiary) contributes over 53% to India's total Gross Value Added (GVA), making it the largest contributor to GDP."
        ),
        Question(
            id = 249,
            questionText = "The 'Green Revolution' in India was primarily associated with the introduction of high-yielding varieties of which crops?",
            options = listOf("Wheat and Rice", "Cotton and Jute", "Pulses and Oilseeds", "Maize and Barley"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Initiated in the late 1960s under agronomist Dr. M.S. Swaminathan, the Green Revolution transformed agricultural productivity for wheat and rice."
        ),
        Question(
            id = 250,
            questionText = "Which institution is responsible for calculating and publishing the official Consumer Price Index (CPI) inflation in India?",
            options = listOf("Reserve Bank of India (RBI)", "National Statistical Office (NSO)", "NITI Aayog", "Ministry of Finance"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The National Statistical Office (NSO) under the Ministry of Statistics and Programme Implementation (MoSPI) compiles and releases CPI numbers."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 241,
            questionText = "1 जनवरी 2015 को भारत के योजना आयोग के स्थान पर किस संस्था की स्थापना की गई थी?",
            options = listOf("वित्त आयोग", "नीति आयोग (NITI Aayog)", "राष्ट्रीय विकास परिषद", "आरबीआई सलाहकार बोर्ड"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "सहकारी संघवाद को बढ़ावा देने और योजना आयोग को बदलने के लिए 1 जनवरी 2015 को नीति आयोग का गठन किया गया।"
        ),
        Question(
            id = 242,
            questionText = "नीति आयोग का पदेन अध्यक्ष कौन होता है?",
            options = listOf("भारत के राष्ट्रपति", "भारत के प्रधानमंत्री", "केंद्रीय वित्त मंत्री", "आरबीआई गवर्नर"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "भारत के प्रधानमंत्री नीति आयोग के पदेन अध्यक्ष (Ex-officio Chairperson) होते हैं।"
        ),
        Question(
            id = 243,
            questionText = "भारत की कौन सी पंचवर्षीय योजना हैरोड-डोमर समृद्धि मॉडल पर आधारित थी?",
            options = listOf("प्रथम पंचवर्षीय योजना (1951-56)", "द्वितीय पंचवर्षीय योजना (1956-61)", "तृतीय पंचवर्षीय योजना (1961-66)", "चतुर्थ पंचवर्षीय योजना (1969-74)"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "प्रथम पंचवर्षीय योजना कृषि और सिंचाई पर केंद्रित थी और हैरोड-डोमर मॉडल पर आधारित थी।"
        ),
        Question(
            id = 244,
            questionText = "भारतीय रिज़र्व बैंक (RBI) की स्थापना किस वर्ष हुई थी?",
            options = listOf("1935", "1947", "1949", "1950"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "हिल्टन यंग कमीशन की सिफारिशों के आधार पर 1 अप्रैल 1935 को कोलकाता में आरबीआई की स्थापना हुई थी।"
        ),
        Question(
            id = 245,
            questionText = "वह दर जिस पर भारतीय रिज़र्व बैंक वाणिज्यिक बैंकों को अल्पकालिक ऋण देता है, क्या कहलाती है?",
            options = listOf("रिवर्स रेपो रेट", "रेपो रेट (Repo Rate)", "बैंक दर", "नकद आरक्षित अनुपात (CRR)"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "रेपो रेट (Repo Rate) वह मानक ब्याज दर है जिस पर आरबीआई सरकारी प्रतिभूतियों के बदले वाणिज्यिक बैंकों को अल्पकालिक धन उधार देता है।"
        ),
        Question(
            id = 246,
            questionText = "भारत में वस्तु एवं सेवा कर (GST) किस तिथि को लागू किया गया था?",
            options = listOf("1 अप्रैल 2017", "1 जुलाई 2017", "1 जनवरी 2018", "15 अगस्त 2017"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "101वें संविधान संशोधन अधिनियम द्वारा 1 जुलाई 2017 की मध्यरात्रि को पूरे देश में जीएसटी लागू किया गया था।"
        ),
        Question(
            id = 247,
            questionText = "एलपीजी (उदारीकरण, निजीकरण एवं वैश्वीकरण) के आर्थिक सुधार किस वर्ष शुरू किए गए थे?",
            options = listOf("1985", "1991", "1995", "2000"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "वर्ष 1991 में तत्कालीन प्रधानमंत्री पी.वी. नरसिम्हा राव और वित्त मंत्री डॉ. मनमोहन सिंह के नेतृत्व में ऐतिहासिक आर्थिक सुधार शुरू किए गए।"
        ),
        Question(
            id = 248,
            questionText = "भारत के सकल घरेलू उत्पाद (GDP) में किस क्षेत्र का योगदान सबसे अधिक है?",
            options = listOf("प्राथमिक (कृषि)", "द्वितीयक (उद्योग व विनिर्माण)", "तृतीयक (सेवा क्षेत्र)", "चतुर्थक"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "सेवा क्षेत्र (तृतीयक क्षेत्र) भारत के सकल मूल्य वर्धित (GVA) में 53% से अधिक का योगदान देता है।"
        ),
        Question(
            id = 249,
            questionText = "भारत में 'हरित क्रांति' मुख्य रूप से किन फसलों की उच्च उपज वाली किस्मों से जुड़ी थी?",
            options = listOf("गेहूं और चावल", "कपास और जूट", "दालें और तिलहन", "मक्का और जौ"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "1960 के दशक के अंत में डॉ. एम.एस. स्वामीनाथन के नेतृत्व में हरित क्रांति ने मुख्य रूप से गेहूं और चावल के उत्पादन में अभूतपूर्व वृद्धि की।"
        ),
        Question(
            id = 250,
            questionText = "भारत में आधिकारिक उपभोक्ता मूल्य सूचकांक (CPI) मुद्रास्फीति की गणना और प्रकाशन के लिए कौन सी संस्था जिम्मेदार है?",
            options = listOf("भारतीय रिज़र्व बैंक (RBI)", "राष्ट्रीय सांख्यिकी कार्यालय (NSO)", "नीति आयोग", "वित्त मंत्रालय"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "सांख्यिकी एवं कार्यक्रम कार्यान्वयन मंत्रालय के तहत राष्ट्रीय सांख्यिकी कार्यालय (NSO) उपभोक्ता मूल्य सूचकांक आंकड़े जारी करता है।"
        )
    )
}
