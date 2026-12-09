package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 7: General Science - Chemistry
 */
object GeneralStudiesLevel7 {
    const val TOPIC_EN = "General Science - Chemistry"
    const val TOPIC_HI = "सामान्य विज्ञान - रसायन विज्ञान"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 261,
            questionText = "What is the pH value of pure distilled water at 25°C?",
            options = listOf("0", "5", "7", "14"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Pure neutral water has an equal concentration of hydrogen (H+) and hydroxide (OH-) ions, which corresponds to a neutral pH value of 7."
        ),
        Question(
            id = 262,
            questionText = "What is the chemical formula of common washing soda?",
            options = listOf("NaHCO3", "Na2CO3·10H2O", "Ca(OH)2", "CaOCl2"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Washing soda is chemically sodium carbonate decahydrate (Na2CO3·10H2O), while baking soda is sodium hydrogen carbonate (NaHCO3)."
        ),
        Question(
            id = 263,
            questionText = "Which gas is commonly filled inside modern electric filament bulbs to prevent oxidation of the tungsten filament?",
            options = listOf("Argon / Nitrogen", "Oxygen", "Hydrogen", "Chlorine"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Chemically unreactive gases like argon or nitrogen are used to fill bulbs to prevent the high-temperature degradation and oxidation of tungsten."
        ),
        Question(
            id = 264,
            questionText = "Which element is considered the lightest chemical element in the periodic table?",
            options = listOf("Helium", "Hydrogen", "Lithium", "Carbon"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "With an atomic number of 1 and standard atomic weight of 1.008, Hydrogen is the lightest and most abundant chemical element."
        ),
        Question(
            id = 265,
            questionText = "Rusting of iron is an example of which type of chemical reaction?",
            options = listOf("Reduction only", "Oxidation and Redox reaction", "Displacement only", "Endothermic reaction"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Rusting involves iron reacting with atmospheric oxygen in the presence of water to form hydrated iron(III) oxide (Fe2O3·xH2O), a classic redox reaction."
        ),
        Question(
            id = 266,
            questionText = "Which allotrope of carbon is the hardest naturally occurring substance on Earth?",
            options = listOf("Graphite", "Fullerene", "Diamond", "Graphene"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Diamond's carbon atoms are arranged in a rigid three-dimensional tetrahedral lattice of strong covalent bonds, making it extraordinarily hard."
        ),
        Question(
            id = 267,
            questionText = "Which metal exists in a liquid state at room temperature (25°C)?",
            options = listOf("Mercury", "Bromine", "Sodium", "Lead"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Mercury (Hg) is the only transition metallic element that remains liquid under standard room temperature and pressure conditions (Bromine is a liquid non-metal)."
        ),
        Question(
            id = 268,
            questionText = "Brass is an alloy made up of which two primary metals?",
            options = listOf("Copper and Zinc", "Copper and Tin", "Lead and Tin", "Iron and Carbon"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Brass is an alloy consisting of copper and zinc, whereas bronze is primarily made of copper and tin."
        ),
        Question(
            id = 269,
            questionText = "The process of coating zinc on iron sheets to prevent corrosion is called:",
            options = listOf("Electrolysis", "Galvanization", "Vulcanization", "Annealing"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Galvanization is the metallurgical process of applying a protective sacrificial zinc coating to steel or iron to prevent rust."
        ),
        Question(
            id = 270,
            questionText = "Which chemical compound is the primary constituent of natural gas and biogas?",
            options = listOf("Propane", "Butane", "Methane", "Ethane"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Methane (CH4) makes up roughly 70-90% of natural gas and over 55-65% of biogas produced via anaerobic digestion."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 261,
            questionText = "25°C पर शुद्ध आसुत जल (Distilled Water) का pH मान क्या होता है?",
            options = listOf("0", "5", "7", "14"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "शुद्ध उदासीन जल में हाइड्रोजन (H+) और हाइड्रॉक्साइड (OH-) आयनों की सांद्रता समान होती है, जिसका pH मान 7 होता है।"
        ),
        Question(
            id = 262,
            questionText = "साधारण धावन सोडा (Washing Soda) का रासायनिक सूत्र क्या है?",
            options = listOf("NaHCO3", "Na2CO3·10H2O", "Ca(OH)2", "CaOCl2"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "धावन सोडा रासायनिक रूप से सोडियम कार्बोनेट डेकाहाइड्रेट (Na2CO3·10H2O) है, जबकि बेकिंग सोडा NaHCO3 है।"
        ),
        Question(
            id = 263,
            questionText = "टंगस्टन फिलामेंट के ऑक्सीकरण को रोकने के लिए आधुनिक बल्बों में कौन सी गैस भरी जाती है?",
            options = listOf("ऑर्गन / नाइट्रोजन", "ऑक्सीजन", "हाइड्रोजन", "क्लोरीन"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "उच्च तापमान पर टंगस्टन के क्षरण और ऑक्सीकरण को रोकने के लिए आर्गन या नाइट्रोजन जैसी अक्रिय गैसें भरी जाती हैं।"
        ),
        Question(
            id = 264,
            questionText = "आवर्त सारणी में सबसे हल्का रासायनिक तत्व कौन सा माना जाता है?",
            options = listOf("हीलियम", "हाइड्रोजन (Hydrogen)", "लिथियम", "कार्बन"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "परमाणु क्रमांक 1 और 1.008 परमाणु भार के साथ हाइड्रोजन ब्रह्मांड और आवर्त सारणी का सबसे हल्का तत्व है।"
        ),
        Question(
            id = 265,
            questionText = "लोहे पर जंग लगना (Rusting) किस प्रकार की रासायनिक अभिक्रिया का उदाहरण है?",
            options = listOf("केवल अपचयन", "ऑक्सीकरण एवं रेडॉक्स अभिक्रिया", "केवल विस्थापन", "ऊष्माशोषी अभिक्रिया"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "जंग लगने में लोहा नमी और वायुमंडलीय ऑक्सीजन के साथ प्रतिक्रिया कर हाइड्रेटेड आयरन ऑक्साइड बनाता है, जो एक रेडॉक्स अभिक्रिया है।"
        ),
        Question(
            id = 266,
            questionText = "कार्बन का कौन सा अपररूप (Allotrope) पृथ्वी पर सबसे कठोर प्राकृतिक पदार्थ है?",
            options = listOf("ग्रेफाइट", "फुलरीन", "हीरा (Diamond)", "ग्राफीन"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "हीरे में कार्बन परमाणु त्रि-आयामी चतुष्फलकीय जालक में मजबूत सहसंयोजक बंधों से जुड़े होते हैं, जिससे यह अत्यंत कठोर होता है।"
        ),
        Question(
            id = 267,
            questionText = "कमरे के तापमान (25°C) पर कौन सी धातु द्रव अवस्था में पाई जाती है?",
            options = listOf("पारा (Mercury)", "ब्रोमीन", "सोडियम", "सीसा (Lead)"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "पारा (Hg) एकमात्र ऐसी धातु है जो कमरे के सामान्य तापमान पर द्रव अवस्था में रहती है (ब्रोमीन एक द्रव अधातु है)।"
        ),
        Question(
            id = 268,
            questionText = "पीतल (Brass) किन दो प्रमुख धातुओं का मिश्रधातु है?",
            options = listOf("तांबा और जस्ता (Copper & Zinc)", "तांबा और टिन", "सीसा और टिन", "लोहा और कार्बन"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "पीतल तांबे और जस्ता का मिश्रधातु है, जबकि कांसा (Bronze) तांबे और टिन से बनता है।"
        ),
        Question(
            id = 269,
            questionText = "संक्षारण से बचाने के लिए लोहे की चादरों पर जस्ते (Zinc) की परत चढ़ाने की प्रक्रिया क्या कहलाती है?",
            options = listOf("विद्युत अपघटन", "गैल्वनीकरण (यशदलेपन)", "वल्कनीकरण", "एनीलिंग"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "लोहे को जंग से बचाने के लिए उस पर जस्ते की बलिदानी परत चढ़ाने की प्रक्रिया गैल्वनीकरण (Galvanization) कहलाती है।"
        ),
        Question(
            id = 270,
            questionText = "प्राकृतिक गैस और बायोगैस का प्राथमिक घटक कौन सा रासायनिक यौगिक है?",
            options = listOf("प्रोपेन", "ब्यूटेन", "मीथेन (CH4)", "ईथेन"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "मीथेन (CH4) प्राकृतिक गैस का लगभग 70-90% और अवायवीय पाचन द्वारा निर्मित बायोगैस का 55-65% मुख्य घटक है।"
        )
    )
}
