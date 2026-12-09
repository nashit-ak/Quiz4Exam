package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Authentic Hindi translations for Mental Ability & Reasoning Levels 1–5 (IDs 601–650).
 */
object ReasoningHindiTranslationsPart1 {

    val level1Hi: List<Question> = listOf(
        Question(
            id = 601,
            questionText = "श्रेणी में अगला पद ज्ञात कीजिए: 3, 7, 15, 31, 63, ?",
            options = listOf("127", "125", "120", "131"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "नियम: (पिछली संख्या × 2) + 1। 3×2+1=7, 7×2+1=15, 15×2+1=31, 31×2+1=63, 63×2+1 = 127।"
        ),
        Question(
            id = 602,
            questionText = "लुप्त पद ज्ञात कीजिए: 2, 6, 12, 20, 30, ?",
            options = listOf("42", "40", "44", "46"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "नियम: n(n + 1) या क्रमिक सम संख्याओं का योग (+4, +6, +8, +10, +12)। अतः 30 + 12 = 42।"
        ),
        Question(
            id = 603,
            questionText = "श्रृंखला में अगला अक्षर ज्ञात कीजिए: B, D, G, K, P, ?",
            options = listOf("V", "W", "U", "X"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "अक्षरों के स्थान में वृद्धि: B(+2)=D, D(+3)=G, G(+4)=K, K(+5)=P, P(+6)=V (16 + 6 = 22वां अक्षर)।"
        ),
        Question(
            id = 604,
            questionText = "श्रृंखला में अगली संख्या ज्ञात कीजिए: 1, 4, 9, 16, 25, 36, ?",
            options = listOf("49", "64", "48", "50"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "यह श्रृंखला क्रमिक संख्याओं के वर्गों की है: 1², 2², 3², 4², 5², 6², 7² = 49।"
        ),
        Question(
            id = 605,
            questionText = "अक्षर-संख्यात्मक श्रृंखला को पूरा कीजिए: A2Z, C4X, E8V, G16T, ?",
            options = listOf("I32R", "I32S", "H32R", "I16R"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "प्रथम अक्षर +2 से बढ़ता है (A, C, E, G, I), मध्य संख्या दोगुनी होती है (2, 4, 8, 16, 32), और अंतिम अक्षर -2 से घटता है (Z, X, V, T, R)। अतः उत्तर I32R है।"
        ),
        Question(
            id = 606,
            questionText = "श्रृंखला में अगला पद ज्ञात कीजिए: 11, 13, 17, 19, 23, ?",
            options = listOf("29", "25", "27", "31"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "यह क्रमिक अभाज्य संख्याओं (Prime Numbers) की श्रृंखला है: 11, 13, 17, 19, 23 के बाद अगली अभाज्य संख्या 29 है।"
        ),
        Question(
            id = 607,
            questionText = "प्रश्नवाचक चिह्न (?) के स्थान पर कौन-सी संख्या आएगी? 120, 99, 80, 63, 48, ?",
            options = listOf("35", "38", "32", "30"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "नियम (n² - 1) है: 11²-1=120, 10²-1=99, 9²-1=80, 8²-1=63, 7²-1=48, 6²-1=35। अंतर क्रमशः -21, -19, -17, -15, -13 है।"
        ),
        Question(
            id = 608,
            questionText = "अक्षर श्रृंखला को पूरा कीजिए: C, F, I, L, O, ?",
            options = listOf("R", "S", "Q", "T"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "प्रत्येक अक्षर +3 स्थान आगे बढ़ता है: C(3), F(6), I(9), L(12), O(15), और 15 + 3 = 18 जो कि R है।"
        ),
        Question(
            id = 609,
            questionText = "श्रृंखला में अगली संख्या ज्ञात कीजिए: 4, 18, 48, 100, 180, ?",
            options = listOf("294", "280", "290", "300"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "नियम n³ - n² है: 2³-2²=4, 3³-3²=18, 4³-4²=48, 5³-5²=100, 6³-6²=180, 7³-7² = 343 - 49 = 294।"
        ),
        Question(
            id = 610,
            questionText = "अनुक्रम में लुप्त पद ज्ञात कीजिए: AZ, BY, CX, DW, ?",
            options = listOf("EV", "FU", "EW", "EU"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "ये अंग्रेजी वर्णमाला के विपरीत अक्षरों के जोड़े हैं जिनका स्थानीय योग 27 है: A(1)+Z(26)=27, B(2)+Y(25)=27, C(3)+X(24)=27, D(4)+W(23)=27, E(5)+V(22)=27।"
        )
    )

    val level2Hi: List<Question> = listOf(
        Question(
            id = 611,
            questionText = "एक निश्चित कूट भाषा में यदि 'MADRAS' को 'NBESBT' लिखा जाता है, तो 'BOMBAY' को कैसे लिखा जाएगा?",
            options = listOf("CPNCBZ", "CPNCBY", "CPOCBZ", "CQOCBZ"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "प्रत्येक अक्षर को +1 आगे बढ़ाया गया है: M+1=N, A+1=B, D+1=E, R+1=S, A+1=B, S+1=T। इसी प्रकार BOMBAY का कूट CPNCBZ होगा।"
        ),
        Question(
            id = 612,
            questionText = "यदि 'ROSE' का कूट '6821', 'CHAIR' का कूट '73456' और 'PREACH' का कूट '961473' है, तो 'SEARCH' का कूट क्या होगा?",
            options = listOf("214673", "214763", "124673", "216473"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "सीधे अक्षर प्रतिस्थापन के अनुसार: S=2, E=1, A=4, R=6, C=7, H=3। अतः SEARCH = 214673 होगा।"
        ),
        Question(
            id = 613,
            questionText = "यदि किसी कूट भाषा में 'TEACHER' को 'VGCEJGT' लिखा जाता है, तो 'CHILDREN' को कैसे लिखा जाएगा?",
            options = listOf("EJKNFTGP", "EJKNFTHP", "EJKMFTGP", "FKLNFTGP"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "प्रत्येक अक्षर को +2 आगे बढ़ाया गया है: C+2=E, H+2=J, I+2=K, L+2=N, D+2=F, R+2=T, E+2=G, N+2=P। अतः उत्तर EJKNFTGP है।"
        ),
        Question(
            id = 614,
            questionText = "यदि A = 2, B = 4, C = 6 और यही क्रम आगे जारी रहे, तो शब्द 'BOX' का संख्यात्मक मान क्या होगा?",
            options = listOf("82", "80", "84", "78"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "प्रत्येक अक्षर का मान उसके वर्णमाला क्रम का दोगुना है: B = 2×2 = 4, O = 15×2 = 30, X = 24×2 = 48। कुल योग = 4 + 30 + 48 = 82।"
        ),
        Question(
            id = 615,
            questionText = "यदि 'सफेद' को 'नीला', 'नीला' को 'लाल', 'लाल' को 'पीला', 'पीला' को 'हरा' और 'हरा' को 'काला' कहा जाए, तो मानव रक्त का रंग कैसा होगा?",
            options = listOf("पीला", "लाल", "नीला", "हरा"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "मानव रक्त का रंग लाल होता है। दी गई कूट भाषा के अनुसार 'लाल' को 'पीला' कहा जाता है।"
        ),
        Question(
            id = 616,
            questionText = "यदि 'ROAD' को 'URDG' लिखा जाता है, तो उसी कूट में 'SWAN' को कैसे लिखा जाएगा?",
            options = listOf("VZDQ", "VYDQ", "VZDP", "UXDQ"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "प्रत्येक अक्षर को +3 आगे बढ़ाया गया है: S+3=V, W+3=Z, A+3=D, N+3=Q। अतः SWAN का कूट VZDQ होगा।"
        ),
        Question(
            id = 617,
            questionText = "एक कूट भाषा में 'pit dar na' का अर्थ 'you are good', 'dar tok pa' का अर्थ 'good and bad', और 'na tim tok' का अर्थ 'they are bad' है। तो 'they' के लिए कौन-सा कूट शब्द प्रयुक्त हुआ है?",
            options = listOf("tim", "na", "tok", "pit"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "कथन (1) और (3) से 'na' = 'are' तथा (2) और (3) से 'tok' = 'bad' है। अतः कथन (3) में शेष शब्द 'tim' का अर्थ 'they' होगा।"
        ),
        Question(
            id = 618,
            questionText = "यदि 'RACKET' को 'TCEKGV' लिखा जाता है, तो उसी नियम से 'PLAYER' का कूट क्या होगा?",
            options = listOf("RNCAGT", "RNCAHT", "RMBAHT", "ROCAHT"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "प्रत्येक अक्षर में +2 की वृद्धि है: P+2=R, L+2=N, A+2=C, Y+2=A, E+2=G, R+2=T। अतः PLAYER = RNCAGT।"
        ),
        Question(
            id = 619,
            questionText = "यदि 'GLOVE' का कूट '7-12-15-22-5' है, तो 'SHIRT' का कूट क्या होगा?",
            options = listOf("19-8-9-18-20", "19-7-9-18-20", "18-8-9-18-20", "19-8-10-18-20"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "अक्षरों को सीधे उनके अंग्रेजी वर्णमाला क्रम से कूटबद्ध किया गया है: S=19, H=8, I=9, R=18, T=20।"
        ),
        Question(
            id = 620,
            questionText = "यदि 'DELHI' को 'CCIDD' लिखा जाता है, तो घटते क्रम (-1, -2, -3, -4, -5, -6) के नियम से 'BOMBAY' का कूट क्या होगा?",
            options = listOf("AMJXVS", "AMKXVS", "ALJXVS", "BMJXVS"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "B-1=A, O-2=M, M-3=J, B-4=X (28-4=24), A-5=V (27-5=22), Y-6=S (25-6=19)। अतः उत्तर AMJXVS होगा।"
        )
    )

    val level3Hi: List<Question> = listOf(
        Question(
            id = 621,
            questionText = "चंद्रमा : उपग्रह :: पृथ्वी : ?",
            options = listOf("ग्रह", "सूर्य", "क्षुद्रग्रह", "सौरमंडल"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "चंद्रमा एक प्राकृतिक उपग्रह है, जबकि पृथ्वी एक ग्रह है।"
        ),
        Question(
            id = 622,
            questionText = "घड़ी : समय :: थर्मामीटर : ?",
            options = listOf("तापमान", "ऊष्मा", "विकिरण", "ऊर्जा"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "घड़ी समय मापने का यंत्र है और थर्मामीटर तापमान मापने का यंत्र है।"
        ),
        Question(
            id = 623,
            questionText = "संबंध पूरा कीजिए: 8 : 64 :: 11 : ?",
            options = listOf("121", "131", "110", "144"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "यहाँ संबंध n : n² का है। 8² = 64, इसलिए 11² = 121 होगा।"
        ),
        Question(
            id = 624,
            questionText = "पुस्तक : लेखक :: मूर्ति : ?",
            options = listOf("मूर्तिकार", "चित्रकार", "राजमिस्त्री", "वास्तुकार"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "लेखक पुस्तक की रचना करता है, उसी प्रकार मूर्तिकार मूर्ति का निर्माण करता है।"
        ),
        Question(
            id = 625,
            questionText = "संबंध पूरा कीजिए: 6 : 222 :: 7 : ?",
            options = listOf("350", "343", "336", "352"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "नियम n : (n³ + n) है। 6 के लिए 6³ + 6 = 216 + 6 = 222। इसी प्रकार 7 के लिए 7³ + 7 = 343 + 7 = 350।"
        ),
        Question(
            id = 626,
            questionText = "पक्षी : घोंसला :: घोड़ा : ?",
            options = listOf("अस्तबल", "सूकरशाला", "मांद", "कुत्ताघर"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "पक्षी घोंसले में रहता है, जबकि घोड़ा अस्तबल में रहता है।"
        ),
        Question(
            id = 627,
            questionText = "वनस्पति विज्ञान : पौधे :: कीट विज्ञान : ?",
            options = listOf("कीट-पतंगे", "पक्षी", "साँप", "जीवाश्म"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "वनस्पति विज्ञान (Botany) में पौधों का अध्ययन किया जाता है; कीट विज्ञान (Entomology) में कीट-पतंगों का अध्ययन किया जाता है।"
        ),
        Question(
            id = 628,
            questionText = "संबंध पूरा कीजिए: 25 : 37 :: 49 : ?",
            options = listOf("65", "64", "60", "70"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "25 = 5² और 37 = 6² + 1 है। इसी प्रकार 49 = 7², तो अगली संख्या 8² + 1 = 64 + 1 = 65 होगी।"
        ),
        Question(
            id = 629,
            questionText = "डॉक्टर : स्टेथोस्कोप :: मूर्तिकार : ?",
            options = listOf("छेनी", "निहाई", "कन्नी", "कलम"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "स्टेथोस्कोप डॉक्टर का मुख्य उपकरण है, उसी प्रकार छेनी मूर्तिकार का मुख्य औजार है।"
        ),
        Question(
            id = 630,
            questionText = "झारखंड : राँची :: बिहार : ?",
            options = listOf("पटना", "गया", "मुजफ्फरपुर", "भागलपुर"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "राँची झारखंड की राजधानी है और पटना बिहार की राजधानी है।"
        )
    )

    val level4Hi: List<Question> = listOf(
        Question(
            id = 631,
            questionText = "निम्नलिखित में से विषम (भिन्न) विकल्प चुनिए:",
            options = listOf("आलू", "सेब", "आम", "संतरा"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "आलू एक भूमिगत तना/सब्जी है, जबकि सेब, आम और संतरा फल हैं।"
        ),
        Question(
            id = 632,
            questionText = "दिए गए समूह से विषम संख्या ज्ञात कीजिए:",
            options = listOf("144", "27", "64", "125"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "144 एक पूर्ण वर्ग (12²) है, जबकि 27 (3³), 64 (4³) और 125 (5³) प्राकृत संख्याओं के घन हैं।"
        ),
        Question(
            id = 633,
            questionText = "निम्नलिखित में से कौन-सा इस समूह से संबंधित नहीं है?",
            options = listOf("प्लास्टिक", "ताँबा", "चाँदी", "सोना"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "ताँबा, चाँदी और सोना धातुएँ तथा विद्युत की सुचालक हैं, जबकि प्लास्टिक एक कृत्रिम बहुलक और कुचालक है।"
        ),
        Question(
            id = 634,
            questionText = "उस ज्यामितीय आकृति को चुनिए जो अन्य तीनों से भिन्न है:",
            options = listOf("वृत्त", "त्रिभुज", "वर्ग", "आयत"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "वृत्त वक्र रेखा से बनी बंद आकृति है जिसमें कोई भुजा या शीर्ष नहीं होता, जबकि त्रिभुज, वर्ग और आयत सरल रेखाओं से बने बहुभुज हैं।"
        ),
        Question(
            id = 635,
            questionText = "उस संख्या को चुनिए जो समूह की अन्य संख्याओं से भिन्न है:",
            options = listOf("27", "13", "17", "23"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "13, 17 और 23 अभाज्य संख्याएँ हैं, जबकि 27 एक भाज्य संख्या (3 × 3 × 3) है।"
        ),
        Question(
            id = 636,
            questionText = "उस अंग की पहचान कीजिए जो अन्य से भिन्न है:",
            options = listOf("गुर्दा (किडनी)", "आँख", "कान", "नाक"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "आँख, कान और नाक बाह्य ज्ञानेंद्रियाँ हैं, जबकि गुर्दा (किडनी) एक आंतरिक उत्सर्जन अंग है।"
        ),
        Question(
            id = 637,
            questionText = "वर्णमाला अंतराल के आधार पर विषम अक्षर युग्म चुनिए:",
            options = listOf("PQ", "BD", "EG", "KM"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "BD (B+2=D), EG (E+2=G) और KM (K+2=M) में दूसरा अक्षर +2 आगे है, जबकि PQ में अंतर केवल +1 का है।"
        ),
        Question(
            id = 638,
            questionText = "उस युग्म को चुनिए जो पशु और उसकी ध्वनि के सही संबंध का पालन नहीं करता:",
            options = listOf("गाय : चहचहाना", "कुत्ता : भौंकना", "घोड़ा : हिनहिनाना", "बिल्ली : म्याऊँ करना"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "कुत्ता भौंकता है, घोड़ा हिनहिनाता है और बिल्ली म्याऊँ करती है। गाय रँभाती है, जबकि पक्षी चहचहाते हैं।"
        ),
        Question(
            id = 639,
            questionText = "घन संख्या नियम के आधार पर विषम संख्या ज्ञात कीजिए: 28, 65, 126, 215",
            options = listOf("215", "28", "65", "126"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "28 = 3³+1, 65 = 4³+1 और 126 = 5³+1 सभी (n³+1) के रूप में हैं, जबकि 215 = 6³-1 (216-1) है।"
        ),
        Question(
            id = 640,
            questionText = "निम्नलिखित शहरों में से कौन-सा शहर अन्य से भिन्न है?",
            options = listOf("बोकारो", "राँची", "पटना", "दिसपुर"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "राँची (झारखंड), पटना (बिहार) और दिसपुर (असम) राज्यों की राजधानियाँ हैं, जबकि बोकारो झारखंड का एक औद्योगिक नगर है।"
        )
    )

    val level5Hi: List<Question> = listOf(
        Question(
            id = 641,
            questionText = "एक पुरुष की तस्वीर की ओर इशारा करते हुए राहुल ने कहा, \"वह मेरे पिता की माँ का इकलौता पुत्र है।\" राहुल का उस पुरुष से क्या संबंध है?",
            options = listOf("पुत्र", "भाई", "पिता", "भतीजा"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "राहुल के पिता की माँ = राहुल की दादी। दादी का इकलौता पुत्र = राहुल के पिता। अतः वह पुरुष राहुल का पिता है और राहुल उसका पुत्र है।"
        ),
        Question(
            id = 642,
            questionText = "A, B की बहन है। C, B की माँ है। D, C का पिता है। E, D की माँ है। तो A का D से क्या संबंध है?",
            options = listOf("नातिन (पोती)", "पुत्री", "दादी/नानी", "बहन"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "A, B की बहन है और C, B की माँ है, अतः A, C की पुत्री है। D, C का पिता है, इसलिए A, D की पुत्री की पुत्री (नातिन) हुई।"
        ),
        Question(
            id = 643,
            questionText = "एक महिला की ओर इशारा करते हुए एक पुरुष कहता है, \"उसकी माँ मेरी सास की इकलौती पुत्री है।\" उस पुरुष का उस महिला से क्या संबंध है?",
            options = listOf("पिता", "भाई", "पति", "चाचा/मामा"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "पुरुष की सास की इकलौती पुत्री उस पुरुष की पत्नी है। चूँकि महिला की माँ पुरुष की पत्नी है, इसलिए वह पुरुष उस महिला का पिता है।"
        ),
        Question(
            id = 644,
            questionText = "P, Q का भाई है। M, Q की बहन है। T, P का भाई है। J, M की माँ है। J का T से क्या संबंध है?",
            options = listOf("माँ", "चाची/मौसी", "बहन", "पुत्री"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "P, Q, M और T सभी आपस में भाई-बहन हैं। चूँकि J, M की माँ है, इसलिए वह T की भी माँ है।"
        ),
        Question(
            id = 645,
            questionText = "एक लड़के का परिचय कराते हुए एक लड़की ने कहा, \"वह मेरे मामा के पिता की पुत्री का पुत्र है।\" उस लड़के का लड़की से क्या संबंध है?",
            options = listOf("भाई", "मामा", "पिता", "चचेरा/ममेरा भाई"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "मामा के पिता = नाना। नाना की पुत्री = लड़की की माँ। लड़की की माँ का पुत्र = लड़की का भाई।"
        ),
        Question(
            id = 646,
            questionText = "A और B भाई हैं। C और D बहनें हैं। A का पुत्र, D का भाई है। B का C से क्या संबंध है?",
            options = listOf("चाचा", "पिता", "भाई", "दादा"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "A का पुत्र D और C का भाई है, अर्थात C और D, A की पुत्रियाँ हैं। B, A का भाई है, इसलिए B, C का चाचा है।"
        ),
        Question(
            id = 647,
            questionText = "एक व्यक्ति की ओर इशारा करते हुए एक पुरुष ने एक महिला से कहा, \"उसकी माँ तुम्हारे पिता की इकलौती पुत्री है।\" उस महिला का उस व्यक्ति से क्या संबंध है?",
            options = listOf("माँ", "बहन", "चाची/बुआ", "पुत्री"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "महिला के पिता की इकलौती पुत्री स्वयं वह महिला है। अतः उस व्यक्ति की माँ स्वयं वह महिला है।"
        ),
        Question(
            id = 648,
            questionText = "यदि 'A × B' का अर्थ है 'A, B का पिता है' और 'A + B' का अर्थ है 'A, B का भाई है', तो कौन-सा व्यंजक यह सिद्ध करता है कि C, M का पुत्र है?",
            options = listOf("M × C + F", "M + C × F", "C × M + F", "M + F × C"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "M × C + F में M, C का पिता है और C + F दर्शाता है कि C पुरुष (F का भाई) है। अतः C, M का पुत्र है।"
        ),
        Question(
            id = 649,
            questionText = "दीपक, रवि का भाई है। रीना, अतुल की बहन है। रवि, रीना का पुत्र है। दीपक का रीना से क्या संबंध है?",
            options = listOf("पुत्र", "भतीजा", "भाई", "पिता"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "रवि रीना का पुत्र है और दीपक रवि का भाई है, इसलिए दीपक भी रीना का पुत्र है।"
        ),
        Question(
            id = 650,
            questionText = "एक महिला एक पुरुष का परिचय अपनी माँ के भाई के पुत्र के रूप में कराती है। उस पुरुष का महिला से क्या संबंध है?",
            options = listOf("ममेरा भाई (कज़िन)", "भाई", "मामा", "भतीजा"),
            correctOptionIndex = 0,
            category = "मानसिक क्षमता",
            explanation = "महिला की माँ का भाई उसका मामा हुआ, और मामा का पुत्र उसका ममेरा भाई (कज़िन) होता है।"
        )
    )
}
