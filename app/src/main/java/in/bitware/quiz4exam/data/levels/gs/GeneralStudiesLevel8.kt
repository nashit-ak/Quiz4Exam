package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 8: General Science - Biology & Human Body
 */
object GeneralStudiesLevel8 {
    const val TOPIC_EN = "General Science - Biology & Human Body"
    const val TOPIC_HI = "सामान्य विज्ञान - जीव विज्ञान एवं मानव शरीर"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 271,
            questionText = "Which cell organelle is commonly called the 'Powerhouse of the Cell'?",
            options = listOf("Ribosome", "Mitochondria", "Lysosome", "Golgi Apparatus"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Mitochondria generate the chemical energy currency of the cell in the form of Adenosine Triphosphate (ATP) via cellular respiration."
        ),
        Question(
            id = 272,
            questionText = "Which organelle is famously designated as the 'Suicide Bag' of a cell?",
            options = listOf("Lysosome", "Centrosome", "Endoplasmic Reticulum", "Vacuole"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Lysosomes contain hydrolytic digestive enzymes that break down waste; if ruptured, they can digest the host cell itself."
        ),
        Question(
            id = 273,
            questionText = "Which blood group is universally known as the 'Universal Donor'?",
            options = listOf("AB Positive (AB+)", "O Negative (O-)", "A Positive (A+)", "B Negative (B-)"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Red blood cells of O Negative blood lack A, B, and Rh antigens, allowing safe transfusion into individuals of any other ABO blood group."
        ),
        Question(
            id = 274,
            questionText = "Insulin, which regulates blood sugar levels, is secreted by which organ?",
            options = listOf("Liver", "Pancreas", "Thyroid Gland", "Kidney"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Beta cells located within the Islets of Langerhans in the pancreas synthesize and secrete insulin into the bloodstream."
        ),
        Question(
            id = 275,
            questionText = "What is the total normal count of bones in an adult human skeleton?",
            options = listOf("196", "206", "214", "300"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "An adult human skeleton comprises exactly 206 individual fused and unfused bones, whereas newborns have approximately 270-300 bones."
        ),
        Question(
            id = 276,
            questionText = "Deficiency of Vitamin D in children leads to which disease characterized by weak bones?",
            options = listOf("Scurvy", "Rickets", "Beriberi", "Night Blindness"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Lack of Vitamin D and calcium absorption causes poor bone mineralization, resulting in bone softening and deformities known as Rickets."
        ),
        Question(
            id = 277,
            questionText = "Which component of human blood is primarily responsible for forming clots to stop bleeding?",
            options = listOf("Red Blood Cells (Erythrocytes)", "White Blood Cells (Leukocytes)", "Platelets (Thrombocytes)", "Blood Plasma"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Platelets (thrombocytes) aggregate at blood vessel injury sites and trigger fibrin clot formation to prevent excessive hemorrhage."
        ),
        Question(
            id = 278,
            questionText = "The green pigment responsible for photosynthesis in plants is called:",
            options = listOf("Chlorophyll", "Carotenoid", "Xanthophyll", "Anthocyanin"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Chlorophyll molecules located inside plant chloroplasts absorb solar energy primarily in the blue and red wavelengths for photosynthesis."
        ),
        Question(
            id = 279,
            questionText = "In the human brain, which part is primarily responsible for regulating involuntary functions like heartbeat, respiration, and blood pressure?",
            options = listOf("Cerebrum", "Cerebellum", "Medulla Oblongata", "Hypothalamus"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "The Medulla Oblongata located in the brainstem houses vital autonomic cardiac, vasomotor, and respiratory reflex centers."
        ),
        Question(
            id = 280,
            questionText = "Which functional units in the human kidneys carry out the filtration of blood and urine formation?",
            options = listOf("Neurons", "Nephrons", "Alveoli", "Hepatocytes"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Each kidney contains approximately one million microscopic filtering units called Nephrons, which filter waste from blood."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 271,
            questionText = "किस कोशिकांग (Cell Organelle) को सामान्यतः 'कोशिका का पावरहाउस' कहा जाता है?",
            options = listOf("राइबोसोम", "माइटोकॉन्ड्रिया (Mitochondria)", "लाइसोसोम", "गॉल्जी काय"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "माइटोकॉन्ड्रिया कोशिकीय श्वसन द्वारा एटीपी (ATP) के रूप में ऊर्जा उत्पन्न करता है, इसलिए इसे कोशिका का ऊर्जाघर कहते हैं।"
        ),
        Question(
            id = 272,
            questionText = "किस कोशिकांग को कोशिका की 'आत्मघाती थैली' (Suicide Bag) कहा जाता है?",
            options = listOf("लाइसोसोम (Lysosome)", "तारककाय", "अंतःप्रद्रव्यी जालिका", "रसधानी"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "लाइसोसोम में शक्तिशाली पाचक एंजाइम होते हैं; कोशिका के क्षतिग्रस्त होने पर यह फटकर अपनी ही कोशिका को पचा सकता है।"
        ),
        Question(
            id = 273,
            questionText = "किस रक्त समूह को सार्वभौमिक रूप से 'सर्वदाता' (Universal Donor) कहा जाता है?",
            options = listOf("AB पॉजिटिव (AB+)", "O नेगेटिव (O-)", "A पॉजिटिव (A+)", "B नेगेटिव (B-)"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "O नेगेटिव रक्त की लाल रक्त कोशिकाओं पर A, B और Rh एंटीजन नहीं होते, इसलिए यह किसी भी रक्त समूह वाले व्यक्ति को दिया जा सकता है।"
        ),
        Question(
            id = 274,
            questionText = "रक्त शर्करा (Blood Sugar) के स्तर को नियंत्रित करने वाला इंसुलिन हार्मोन किस अंग द्वारा स्रावित होता है?",
            options = listOf("यकृत (लीवर)", "अग्न्याशय (Pancreas)", "थायरॉयड ग्रंथि", "वृक्क (किडनी)"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "अग्न्याशय की लैंगरहैंस की द्वीपिकाओं में स्थित बीटा कोशिकाएं इंसुलिन हार्मोन का उत्पादन और स्राव करती हैं।"
        ),
        Question(
            id = 275,
            questionText = "एक वयस्क मानव कंकाल में सामान्यतः कुल कितनी हड्डियाँ होती हैं?",
            options = listOf("196", "206", "214", "300"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "वयस्क मानव शरीर में कुल 206 हड्डियां होती हैं, जबकि नवजात शिशु में लगभग 270-300 हड्डियां होती हैं।"
        ),
        Question(
            id = 276,
            questionText = "बच्चों में विटामिन D की कमी से हड्डियों की कमजोरी वाला कौन सा रोग हो जाता है?",
            options = listOf("स्कर्वी", "रिकेट्स (सूखा रोग)", "बेरीबेरी", "रतौंधी"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "विटामिन D की कमी से हड्डियों में कैल्शियम का अवशोषण नहीं हो पाता, जिससे हड्डियां मुड़ और कमजोर हो जाती हैं (रिकेट्स)।"
        ),
        Question(
            id = 277,
            questionText = "मानव रक्त का कौन सा घटक रक्तस्राव को रोकने के लिए थक्का (Clot) बनाने के लिए प्राथमिक रूप से जिम्मेदार है?",
            options = listOf("लाल रक्त कणिकाएं (RBC)", "श्वेत रक्त कणिकाएं (WBC)", "प्लेटलेट्स (Thrombocytes)", "रक्त प्लाज्मा"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "प्लेटलेट्स चोट वाली जगह पर एकत्रित होकर फाइब्रिन जाल बनाते हैं जिससे रक्त का थक्का जम जाता है और खून बहना बंद हो जाता है।"
        ),
        Question(
            id = 278,
            questionText = "पौधों में प्रकाश संश्लेषण के लिए जिम्मेदार हरा वर्णक क्या कहलाता है?",
            options = listOf("क्लोरोफिल (पर्णहरित)", "कैरोटीनॉयड", "जैंथोफिल", "एंथोसायनिन"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "क्लोरोफिल पत्तियों के क्लोरोप्लास्ट में पाया जाता है और सूर्य के प्रकाश को अवशोषित कर प्रकाश संश्लेषण करता है।"
        ),
        Question(
            id = 279,
            questionText = "मानव मस्तिष्क में हृदय गति, श्वसन और रक्तचाप जैसी अनैच्छिक क्रियाओं को नियंत्रित करने वाला मुख्य भाग कौन सा है?",
            options = listOf("प्रमस्तिष्क (सेरेब्रम)", "अनुमस्तिष्क (सेरिबैलम)", "मेडुला ऑबलागेटा", "हाइपोथैलेमस"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "ब्रेनस्टेम में स्थित मेडुला ऑबलागेटा हृदय गति, श्वसन, निगलने और रक्तचाप के अनैच्छिक स्वायत्त केंद्रों का संचालन करता है।"
        ),
        Question(
            id = 280,
            questionText = "मानव वृक्क (Kidney) में रक्त के निस्पंदन और मूत्र निर्माण का कार्य कौन सी कार्यात्मक इकाइयाँ करती हैं?",
            options = listOf("न्यूरॉन्स", "नेफ्रॉन्स (Nephrons)", "कूपिकाएं (एल्वियोली)", "हेपेटोसाइट्स"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "प्रत्येक गुर्दे में लगभग 10 लाख सूक्ष्म निस्यंदन इकाइयां पाई जाती हैं जिन्हें नेफ्रॉन कहा जाता है।"
        )
    )
}
