package `in`.bitware.quiz4exam.data.levels.language

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 10: Sentence Correction, Spellings & One Word Substitution
 */
object GeneralLanguageLevel10 {
    const val TOPIC_EN = "Sentence Correction, Spellings & One Word Substitution"
    const val TOPIC_HI = "वाक्य शुद्धि, वर्तनी एवं अनेक शब्दों के लिए एक शब्द"

    val questions: List<Question> = listOf(
        Question(
            id = 391,
            questionText = "निम्नलिखित में से किस शब्द की वर्तनी (Spelling) पूर्णतः शुद्ध है?",
            options = listOf("उज्वल", "उज्जवल", "उजवल", "उज्ज्वल"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "उत् + ज्वल = उज्ज्वल। इसमें दो बार आधा 'ज' (ज् + ज्) आता है। यह वर्तनी परीक्षा में सर्वाधिक पूछी जाती है।"
        ),
        Question(
            id = 392,
            questionText = "Choose the correctly spelled word among the options:",
            options = listOf("Accomodation", "Accommodation", "Acommodation", "Accommadation"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'Accommodation' has double 'c' and double 'm' (A-c-c-o-m-m-o-d-a-t-i-o-n)."
        ),
        Question(
            id = 393,
            questionText = "'जो सब कुछ जानता हो' वाक्यांश के लिए एक शब्द क्या होगा?",
            options = listOf("अल्पज्ञ", "सर्वज्ञ", "विज्ञ", "सर्वव्यापी"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "जो सब कुछ जानता हो = सर्वज्ञ; जो कम जानता हो = अल्पज्ञ; जो सब जगह उपस्थित हो = सर्वव्यापी।"
        ),
        Question(
            id = 394,
            questionText = "What is the one-word substitution for \"A person who cannot make a mistake\"?",
            options = listOf("Incorrigible", "Invincible", "Infallible", "Impeccable"),
            correctOptionIndex = 2,
            category = "General Language",
            explanation = "'Infallible' describes someone incapable of making errors or failing; 'Invincible' means too powerful to be defeated."
        ),
        Question(
            id = 395,
            questionText = "निम्नलिखित में से शुद्ध वाक्य का चयन कीजिए:",
            options = listOf(
                "उसके पास केवल मात्र एक पुस्तक है।",
                "उसके पास केवल एक पुस्तक है।",
                "वह प्रातःकाल के समय टहलता है।",
                "कृपया आप यहां बैठने की कृपा करें।"
            ),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "'केवल' और 'मात्र' दोनों का एक साथ प्रयोग पुनरुक्ति दोष (अशुद्धि) होता है। अतः पहला वाक्य शुद्ध है।"
        ),
        Question(
            id = 396,
            questionText = "Identify the grammatically correct sentence:",
            options = listOf(
                "One of my friends is an engineer.",
                "One of my friends are an engineer.",
                "One of my friend is an engineer.",
                "One of my friends have an engineer."
            ),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "The subject 'One' takes a singular verb ('is'), while the preposition 'of' is followed by a plural noun ('friends')."
        ),
        Question(
            id = 397,
            questionText = "'जिसकी कोई उपमा न दी जा सके' वाक्यांश के लिए सही शब्द क्या है?",
            options = listOf("अतुलनीय", "अनुपम", "अपूर्व", "अनुपमेय"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "जिसकी कोई उपमा न हो = अनुपम; जिसकी किसी से तुलना न की जा सके = अतुलनीय।"
        ),
        Question(
            id = 398,
            questionText = "What is a person who looks at the bright, optimistic side of things called?",
            options = listOf("Pessimist", "Altruist", "Philanthropist", "Optimist"),
            correctOptionIndex = 3,
            category = "General Language",
            explanation = "An 'optimist' looks at the positive side of life, while a 'pessimist' looks at the darker, negative side."
        ),
        Question(
            id = 399,
            questionText = "निम्नलिखित में से शुद्ध वर्तनी वाले शब्द का चयन कीजिए:",
            options = listOf("कवयित्री", "कविइत्री", "कवयत्री", "कविनी"),
            correctOptionIndex = 0,
            category = "General Language",
            explanation = "'कवि' का स्त्रीलिंग रूप 'कवयित्री' होता है, जिसमें 'य' पर छोटी 'ि' और 'त्र' पर बड़ी 'ी' की मात्रा आती है।"
        ),
        Question(
            id = 400,
            questionText = "Choose the correct one-word substitution: \"A remedy for all diseases or difficulties.\"",
            options = listOf("Placebo", "Panacea", "Antibiotic", "Elixir"),
            correctOptionIndex = 1,
            category = "General Language",
            explanation = "A 'Panacea' (रामबाण इलाज) is a cure-all solution or universal remedy for all sicknesses and troubles."
        )
    )

    val questionsEn: List<Question> = questions

    val questionsHi: List<Question> = listOf(
        questions[0],
        Question(
            id = 392,
            questionText = "निम्नलिखित विकल्पों में से शुद्ध अंग्रेजी वर्तनी (Correctly Spelled Word) चुनिए:",
            options = listOf("Accomodation", "Accommodation", "Acommodation", "Accommadation"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Accommodation' की शुद्ध वर्तनी में दो बार 'c' और दो बार 'm' आता है (A-c-c-o-m-m-o-d-a-t-i-o-n)।"
        ),
        questions[2],
        Question(
            id = 394,
            questionText = "वाक्यांश \"A person who cannot make a mistake\" (जो कभी गलती न करे) के लिए एक शब्द क्या होगा?",
            options = listOf("Incorrigible", "Invincible", "Infallible", "Impeccable"),
            correctOptionIndex = 2,
            category = "सामान्य भाषा",
            explanation = "'Infallible' का अर्थ है अचूक या जो कभी गलती न करे; जबकि 'Invincible' का अर्थ अजेय होता है।"
        ),
        questions[4],
        Question(
            id = 396,
            questionText = "व्याकरणिक रूप से शुद्ध अंग्रेजी वाक्य पहचानिए:",
            options = listOf(
                "One of my friends is an engineer.",
                "One of my friends are an engineer.",
                "One of my friend is an engineer.",
                "One of my friends have an engineer."
            ),
            correctOptionIndex = 0,
            category = "सामान्य भाषा",
            explanation = "कर्ता 'One' एकवचन है, इसलिए इसके साथ एकवचन क्रिया ('is') लगती है, जबकि 'of' के बाद बहुवचन संज्ञा ('friends') आती है।"
        ),
        questions[6],
        Question(
            id = 398,
            questionText = "वह व्यक्ति जो जीवन के उज्ज्वल और सकारात्मक पक्ष को देखता है, उसे अंग्रेजी में क्या कहा जाता है?",
            options = listOf("Pessimist (निराशावादी)", "Altruist (परोपकारी)", "Philanthropist (मानवप्रेमी)", "Optimist (आशावादी)"),
            correctOptionIndex = 3,
            category = "सामान्य भाषा",
            explanation = "'Optimist' (आशावादी) जीवन के सकारात्मक पक्ष को देखता है, जबकि 'Pessimist' (निराशावादी) नकारात्मक पक्ष को देखता है।"
        ),
        questions[8],
        Question(
            id = 400,
            questionText = "सही एक-शब्द प्रतिस्थापन चुनिए: \"A remedy for all diseases or difficulties\" (सभी रोगों या समस्याओं की एक दवा):",
            options = listOf("Placebo", "Panacea", "Antibiotic", "Elixir"),
            correctOptionIndex = 1,
            category = "सामान्य भाषा",
            explanation = "'Panacea' (रामबाण इलाज) सभी रोगों और कठिनाइयों के सर्वव्यापी समाधान या औषधि को कहा जाता है।"
        )
    )
}
