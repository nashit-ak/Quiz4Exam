package `in`.bitware.quiz4exam.util

/**
 * Centralized bilingual strings dictionary for English ("en") and Hindi ("hi").
 * Provides strict separation without mixed Hinglish or slash characters.
 */
object AppStrings {
    fun appTitle(lang: String): String = "Quiz4Exam"

    fun selectTitle(lang: String): String =
        if (lang == "hi") "श्रेणी चुनें" else "Select One"

    fun chooseText(lang: String): String =
        if (lang == "hi") "अभ्यास के लिए अपनी श्रेणी चुनें" else "Choose your practice category"

    fun centralText(lang: String): String =
        if (lang == "hi") "केंद्रीय प्रतियोगी परीक्षा" else "Central Competitive Exam"

    fun stateText(lang: String): String =
        if (lang == "hi") "राज्य प्रतियोगी परीक्षा" else "State Competitive Exam"

    fun reasoningText(lang: String): String = "Brain-Matrix"

    fun reasoningTitle(lang: String): String =
        if (lang == "hi") "Brain-Matrix स्तर" else "Brain-Matrix Levels"

    fun selectLevelSubtitle(lang: String): String =
        if (lang == "hi")
            "अगला स्तर खोलने के लिए कम से कम 5 उत्तर सही दें (5/10)"
        else
            "Score at least 5 out of 10 to unlock the next level"

    fun back(lang: String): String =
        if (lang == "hi") "वापस" else "Back"

    fun levelsText(lang: String): String =
        if (lang == "hi") "स्तरों पर जाएं" else "Back to Levels"

    fun timeLeft(lang: String): String =
        if (lang == "hi") "समय शेष" else "Time Left"

    fun timeLeft(lang: String, formatted: String): String =
        "${timeLeft(lang)}: $formatted"

    fun timeUpAlert(lang: String): String =
        if (lang == "hi") "समय समाप्त हो गया है! क्विज़ सबमिट की जा रही है।" else "Time is up! Submitting quiz."

    fun questionProgress(lang: String, current: Int, total: Int): String =
        if (lang == "hi") "प्रश्न $current/$total" else "Question $current/$total"

    fun nextButtonLabel(lang: String): String =
        if (lang == "hi") "आगे →" else "Next →"

    fun prevButtonLabel(lang: String): String =
        if (lang == "hi") "← पिछला" else "← Prev"

    fun previous(lang: String): String =
        if (lang == "hi") "पिछला" else "Prev"

    fun next(lang: String): String =
        if (lang == "hi") "अगला" else "Next"

    fun skip(lang: String): String =
        if (lang == "hi") "छोड़ें" else "Skip"

    fun submit(lang: String): String =
        if (lang == "hi") "जमा करें" else "Submit"

    fun question(lang: String): String =
        if (lang == "hi") "प्रश्न" else "Question"

    fun selectOptionAlert(lang: String): String =
        if (lang == "hi") "कृपया पहले एक विकल्प चुनें।" else "Please select an option first."

    fun completedTitle(lang: String): String =
        if (lang == "hi") "क्विज़ पूर्ण हुई" else "Quiz Completed"

    fun detailedReviewTitle(lang: String): String =
        if (lang == "hi") "विस्तृत समीक्षा" else "Detailed Review"

    // Localized terms required strictly:
    fun yourAnswerLabel(lang: String): String =
        if (lang == "hi") "आपका उत्तर" else "Your Answer"

    fun correctAnswerLabel(lang: String): String =
        if (lang == "hi") "सही उत्तर" else "Correct Answer"

    fun explanationLabel(lang: String): String =
        if (lang == "hi") "व्याख्या" else "Explanation"

    fun skippedNotAttempted(lang: String): String =
        if (lang == "hi") "छोड़ा गया (उत्तर नहीं दिया)" else "Skipped (Not attempted)"

    fun badgeCorrect(lang: String): String =
        if (lang == "hi") "सही" else "Correct"

    fun badgeWrong(lang: String): String =
        if (lang == "hi") "गलत" else "Wrong"

    fun badgeSkipped(lang: String): String =
        if (lang == "hi") "छोड़ा गया" else "Skipped"

    fun yourScore(lang: String, score: Int, total: Int): String =
        if (lang == "hi") "आपका स्कोर: $score / $total" else "Your Score: $score / $total"

    fun pointsEarnedSummary(lang: String, points: Int): String =
        if (lang == "hi") "+$points अंक प्राप्त हुए (+3 अंक प्रति सही उत्तर)" else "+$points Points Earned (+3 pts per correct)"

    fun statusPassedLabel(lang: String): String =
        if (lang == "hi") "स्थिति: उत्तीर्ण 🎉" else "Status: PASSED 🎉"

    fun statusFailedLabel(lang: String): String =
        if (lang == "hi") "स्थिति: अनुत्तीर्ण" else "Status: FAILED"

    fun congratulationsTitle(lang: String): String =
        if (lang == "hi") "बधाई हो! 🎉" else "Congratulations! 🎉"

    fun levelCompletedSuccessfully(lang: String, level: Int): String =
        if (lang == "hi") "स्तर $level सफलतापूर्वक उत्तीर्ण हुआ!" else "Level $level Passed Successfully!"

    fun playNextLevel(lang: String): String =
        if (lang == "hi") "अगला स्तर खेलें →" else "Play Next Level →"

    fun reviewAnswers(lang: String): String =
        if (lang == "hi") "उत्तर समीक्षा" else "Review Answers"

    fun reattempt(lang: String): String =
        if (lang == "hi") "पुनः प्रयास" else "Reattempt"

    fun levelIncompleteTitle(lang: String): String =
        if (lang == "hi") "स्तर अपूर्ण रहा" else "Level Incomplete"

    fun levelIncompleteDesc(lang: String, score: Int, total: Int, points: Int): String =
        if (lang == "hi")
            "अगला स्तर खोलने के लिए 10 में से कम से कम 5 प्रश्नों के सही उत्तर आवश्यक हैं। आपका स्कोर $score/$total (+$points अंक) रहा।"
        else
            "A minimum score of 5 correct answers out of 10 is required to unlock the next level. You scored $score out of $total (+$points Points)."

    fun retry(lang: String): String =
        if (lang == "hi") "पुनः प्रयास" else "Reattempt"

    fun settingsTitle(lang: String): String =
        if (lang == "hi") "सेटिंग्स" else "Settings"

    fun languageTitle(lang: String): String =
        if (lang == "hi") "भाषा चुनें" else "Select Language"

    fun comingSoonMessage(lang: String): String =
        if (lang == "hi") "यह अनुभाग जल्द ही उपलब्ध होगा।" else "This category will be available soon."

    fun pointsEarnedLabel(lang: String): String =
        if (lang == "hi") "प्राप्त अंक" else "Points Earned"

    fun totalPointsLabel(lang: String): String =
        if (lang == "hi") "कुल संचित अंक" else "Total Points"

    fun levelUnlockedSuccess(lang: String, level: Int): String =
        if (lang == "hi") "शानदार! स्तर $level अब खुल गया है!" else "Great job! Level $level is now Unlocked!"

    fun soundEffectsTitle(lang: String): String =
        if (lang == "hi") "ध्वनि प्रभाव" else "Sound Effects"

    fun soundEffectsSubtitle(lang: String): String =
        if (lang == "hi") "उत्तर और क्लिक पर ध्वनि बजाएं" else "Play audio on answers and clicks"

    fun soundOn(lang: String): String =
        if (lang == "hi") "चालू" else "ON"

    fun soundOff(lang: String): String =
        if (lang == "hi") "बंद" else "OFF"

    fun vibrationTitle(lang: String): String =
        if (lang == "hi") "हैप्टिक कंपन" else "Haptic Vibration"

    fun vibrationSubtitle(lang: String): String =
        if (lang == "hi") "टच और क्विज़ प्रतिक्रिया पर कंपन करें" else "Vibrate on touch and quiz feedback"

    fun vibrationOn(lang: String): String =
        if (lang == "hi") "चालू" else "ON"

    fun vibrationOff(lang: String): String =
        if (lang == "hi") "बंद" else "OFF"

    // Report Question Feature
    fun reportQuestion(lang: String): String =
        if (lang == "hi") "प्रश्न रिपोर्ट करें" else "Report Question"

    fun reportIssueBtn(lang: String): String =
        if (lang == "hi") "समस्या रिपोर्ट करें" else "Report Issue"

    fun reportIssueTitle(lang: String): String =
        if (lang == "hi") "प्रश्न की समस्या रिपोर्ट करें" else "Report Question Issue"

    fun reportOptionWrongAnswer(lang: String): String =
        if (lang == "hi") "गलत उत्तर या विकल्प" else "Wrong Answer / Options"

    fun reportOptionTypo(lang: String): String =
        if (lang == "hi") "टाइपिंग या वर्तनी की त्रुटि" else "Typographical / Spelling Error"

    fun reportOptionIncorrectExplanation(lang: String): String =
        if (lang == "hi") "गलत व्याख्या" else "Incorrect Explanation"

    fun reportOptionOther(lang: String): String =
        if (lang == "hi") "अन्य" else "Other"

    fun reportCommentPlaceholder(lang: String): String =
        if (lang == "hi") "कृपया समस्या का विवरण लिखें..." else "Please describe the issue in detail..."

    fun reportCancel(lang: String): String =
        if (lang == "hi") "रद्द करें" else "Cancel"

    fun reportSend(lang: String): String =
        if (lang == "hi") "रिपोर्ट भेजें" else "Send Report"

    // Language screen specifics:
    fun brandSubtitle(lang: String): String =
        if (lang == "hi") "प्रतियोगी परीक्षाओं में सफलता की तैयारी" else "Master your competitive exams"

    fun preferredLanguageTitle(lang: String): String =
        if (lang == "hi") "अपनी पसंदीदा भाषा चुनें" else "Select Your Preferred Language"

    fun changeLanguageLaterNote(lang: String): String =
        if (lang == "hi") "आप इसे बाद में कभी भी सेटिंग्स में बदल सकते हैं" else "You can change this anytime later in Settings"

    fun langHeading(lang: String): String =
        if (lang == "hi") "भाषा चुनें" else "Select Language"

    fun langSubtitle(lang: String): String =
        if (lang == "hi") "अपनी पसंदीदा भाषा का चयन करें" else "Choose your preferred language"

    fun langButton(lang: String): String =
        if (lang == "hi") "आगे बढ़ें →" else "Continue →"

    fun termsAndConditions(lang: String): String =
        if (lang == "hi") "नियम और शर्तें" else "Terms and Conditions"

    fun privacyPolicy(lang: String): String =
        if (lang == "hi") "गोपनीयता नीति" else "Privacy Policy"

    fun selectSectorTitle(lang: String): String =
        if (lang == "hi") "सेक्टर चुनें" else "Select Sector"

    fun jharkhandExamsSubtitle(lang: String): String =
        if (lang == "hi") "झारखंड प्रतियोगी परीक्षाएं" else "Jharkhand Exams"

    fun chooseSectorHeading(lang: String): String =
        if (lang == "hi") "तैयारी सेक्टर चुनें" else "Choose Preparation Sector"

    fun chooseSectorSubheading(lang: String): String =
        if (lang == "hi") "अपनी परीक्षा श्रेणी चुनें" else "Select your target exam category"

    fun tagJharkhandState(lang: String): String =
        if (lang == "hi") "झारखंड राज्य" else "JHARKHAND STATE"

    fun streakDays(lang: String): String =
        if (lang == "hi") "दिन" else "Days"

    fun streakPts(lang: String): String =
        if (lang == "hi") "अंक" else "pts"

    fun govtJobsSubjectsTitle(lang: String): String =
        if (lang == "hi") "विषय चयन" else "Subjects"

    fun govtJobsSubjectsHeaderTitle(lang: String): String =
        if (lang == "hi") "सरकारी नौकरियां (JPSC / JSSC) विषय" else "Govt Jobs (JPSC / JSSC) Subjects"

    fun govtJobsSubjectsHeaderSubtitle(lang: String): String =
        if (lang == "hi") "अभ्यास शुरू करने के लिए एक विषय चुनें" else "Choose a subject to start practicing."

    fun levelText(lang: String): String =
        if (lang == "hi") "स्तर" else "Level"

    fun savedQuestionsTitle(lang: String): String =
        if (lang == "hi") "सहेजे गए प्रश्न" else "Saved Questions"

    fun savedQuestionsSubtitle(lang: String): String =
        if (lang == "hi") "रिवीजन एवं अभ्यास" else "Revision & Study List"

    fun savedQuestionsCountPill(lang: String, count: Int): String =
        if (lang == "hi") "$count सहेजे गए" else "$count Saved"

    fun practiceAllSavedButton(lang: String, count: Int): String =
        if (lang == "hi") "सभी सहेजे गए प्रश्नों का अभ्यास करें ($count)"
        else "Practice All Saved ($count)"

    fun noSavedQuestionsHeading(lang: String): String =
        if (lang == "hi") "अभी तक कोई प्रश्न सहेजा नहीं गया है" else "No Saved Questions Yet"

    fun noSavedQuestionsSubtext(lang: String): String =
        if (lang == "hi")
            "त्वरित रिवीजन के लिए किसी भी क्विज़ के दौरान कठिन प्रश्नों को सहेजने के लिए बुकमार्क आइकन पर टैप करें।"
        else
            "Tap the bookmark icon during any quiz to save tricky questions here for quick revision."

    fun startPracticingButton(lang: String): String =
        if (lang == "hi") "अभ्यास शुरू करें" else "Start Practicing"

    fun savedRevisionCompleted(lang: String): String =
        if (lang == "hi") "रिवीजन पूर्ण" else "Revision Completed"

    fun savedRevisionBannerPassed(lang: String): String =
        if (lang == "hi") "शानदार रिवीजन! आपने सहेजे गए प्रश्नों का बेहतरीन अभ्यास किया 🏆"
        else "Great revision session! You mastered your saved questions 🏆"

    fun savedRevisionBannerRetry(lang: String): String =
        if (lang == "hi") "अभ्यास जारी रखें! सहेजे गए प्रश्नों की समीक्षा कर पुनः प्रयास करें"
        else "Keep practicing! Review your saved questions and try again"

    fun questionBookmarkedToast(lang: String): String =
        if (lang == "hi") "प्रश्न बुकमार्क किया गया" else "Question Bookmarked"

    fun bookmarkRemovedToast(lang: String): String =
        if (lang == "hi") "बुकमार्क से हटाया गया" else "Removed from Bookmarks"

    fun noSavedQuestions(lang: String): String = noSavedQuestionsSubtext(lang)

    fun removeFromSaved(lang: String): String =
        if (lang == "hi") "हटाएं" else "Remove"

    fun allSubjectsFilter(lang: String): String =
        if (lang == "hi") "सभी विषय" else "All Subjects"

    // ==========================================
    // Home Screen Dynamic Bilingual Strings
    // ==========================================

    fun homeAppSubtitle(lang: String): String =
        if (lang == "hi") "आज का अभ्यास | बेहतर कल" else "Practice Today | Better Tomorrow"

    fun homeStreakText(lang: String, streak: Int, points: Int, target: Int): String {
        val daysLabel = if (lang == "hi") "दिन" else "Days"
        val ptsLabel = if (lang == "hi") "अंक" else "pts"
        return "$streak $daysLabel ($points/$target $ptsLabel)"
    }

    /**
     * Compact streak pill format for balanced Top App Bar headers on 360dp+ screens.
     * EN: "🔥 0d • 0/15"
     * HI: "🔥 0दि • 0/15"
     */
    fun compactStreakPillText(lang: String, streak: Int, points: Int, target: Int): String {
        val unit = if (lang == "hi") "दि" else "d"
        return "🔥 ${streak}${unit} • $points/$target"
    }

    fun compactStreakValueText(lang: String, streak: Int, points: Int, target: Int): String {
        val unit = if (lang == "hi") "दि" else "d"
        return "${streak}${unit} • $points/$target"
    }

    fun welcomeHeading(lang: String): String =
        if (lang == "hi") "वापसी पर स्वागत है, चैंपियन!" else "Welcome Back, Champion!"

    fun welcomeSubtitle(lang: String): String =
        if (lang == "hi") "आज आप क्या सीखना चाहेंगे?" else "What would you like to learn today?"

    fun savedQuestionsCardTitle(lang: String): String =
        if (lang == "hi") "सहेजे गए प्रश्न / रिवीजन" else "Saved Questions / Revision"

    fun savedQuestionsCardSubtitle(lang: String): String =
        if (lang == "hi") "क्विज के दौरान बुकमार्क प्रश्नों का अभ्यास करें" else "Practice questions bookmarked during quizzes"

    // Brain Matrix Card
    fun brainMatrixTitle(lang: String): String =
        if (lang == "hi") "ब्रेन-मैट्रिक्स" else "Brain-Matrix"

    fun brainMatrixSubtitle(lang: String): String =
        if (lang == "hi") "मिश्रित विषयों के 100 स्पीड प्रश्न" else "100 Speed Questions across Mixed Topics"

    fun brainMatrixButton(lang: String): String =
        if (lang == "hi") "शुरू करें!" else "Let's Go!"

    fun brainMatrixTag100(lang: String): String =
        if (lang == "hi") "100 प्रश्न" else "100 Questions"

    fun brainMatrixTagMixed(lang: String): String =
        if (lang == "hi") "मिश्रित विषय" else "Mixed Topics"

    fun brainMatrixTagInstant(lang: String): String =
        if (lang == "hi") "त्वरित परिणाम" else "Instant Results"

    // State Exam Card
    fun stateExamCardTitle(lang: String): String =
        if (lang == "hi") "राज्य प्रतियोगी परीक्षा" else "State Competitive Exam"

    fun stateExamCardSubtitle(lang: String): String =
        if (lang == "hi") "राज्य लोक सेवा आयोग, पुलिस, शिक्षण और अन्य की तैयारी करें" else "Prepare for State PSC, Police, Teaching & more"

    fun stateExamCardAction(lang: String): String =
        if (lang == "hi") "देखें" else "Explore"

    fun stateExamTagContent(lang: String): String =
        if (lang == "hi") "राज्य कंटेंट" else "State Content"

    fun stateExamTagBilingual(lang: String): String =
        if (lang == "hi") "द्विभाषी" else "Bilingual"

    fun stateExamTagExploreNow(lang: String): String =
        if (lang == "hi") "अभी देखें" else "Explore Now"

    // Central Exam Card
    fun centralExamCardTitle(lang: String): String =
        if (lang == "hi") "केंद्रीय प्रतियोगी परीक्षा" else "Central Competitive Exam"

    fun centralExamCardSubtitle(lang: String): String =
        if (lang == "hi") "यूपीएससी, एसएससी, बैंकिंग, रेलवे आदि की तैयारी करें" else "Prepare for UPSC, SSC, Banking, Railways & more"

    fun centralExamTagAllSubjects(lang: String): String =
        if (lang == "hi") "सभी विषय" else "All Subjects"

    fun centralExamTagLevelWise(lang: String): String =
        if (lang == "hi") "स्तर-वार" else "Level-wise"

    fun centralExamStatusSoon(lang: String): String =
        if (lang == "hi") "जल्द आ रहा है" else "Coming Soon"

    fun centralExamStatusComingSoon(lang: String): String =
        if (lang == "hi") "जल्द आ रहा है" else "Coming Soon"

    fun centralExamSnackbarMessage(lang: String): String =
        if (lang == "hi") "केंद्रीय परीक्षा मॉड्यूल अगले अपडेट में आ रहा है!" else "Central Exams module coming in the next update!"

    // Footer Quote
    fun footerQuoteLine1(lang: String): String =
        if (lang == "hi") "हर दिन छोटे कदम" else "Small steps every day"

    fun footerQuoteLine2(lang: String): String =
        if (lang == "hi") "बड़े परिणाम लाते हैं।" else "lead to big results."

    fun footerMottoBetterYou(lang: String): String =
        if (lang == "hi") "बेहतर आप" else "Better You"

    fun footerMottoBrighterFuture(lang: String): String =
        if (lang == "hi") "उज्ज्वल भविष्य" else "Brighter Future"

    // ==========================================
    // Static 100% Offline Question Bank Strings
    // ==========================================

    fun offlineBankCardTitle(lang: String): String =
        if (lang == "hi") "100% ऑफलाइन प्रश्न बैंक" else "100% Offline Question Bank"

    fun offlineBankCardSubtitle(lang: String): String =
        if (lang == "hi") "7 विषयों और 70 स्तरों के 700+ द्विभाषी प्रश्न इन-बिल्ट ✓"
        else "700+ bilingual questions across 7 subjects & 70 levels built-in ✓"

    fun offlineReadyPill(lang: String): String =
        if (lang == "hi") "ऑफ़लाइन तैयार ✓" else "Offline Ready ✓"

    // ==========================================
    // App & Support, Privacy Policy & Branding
    // ==========================================

    fun developedByBitware(lang: String): String =
        if (lang == "hi") "Bitware द्वारा निर्मित" else "Developed by Bitware"

    fun appAndSupportTitle(lang: String): String =
        if (lang == "hi") "ऐप और सहायता" else "App & Support"

    fun shareAppTitle(lang: String): String =
        if (lang == "hi") "ऐप साझा करें" else "Share App"

    fun shareAppSubtitle(lang: String): String =
        if (lang == "hi") "दोस्तों के साथ Quiz4Exam साझा करें" else "Invite friends preparing for exams"

    fun shareAppChooserTitle(lang: String): String =
        if (lang == "hi") "Quiz4Exam साझा करें" else "Share Quiz4Exam"

    fun shareAppMessage(lang: String, packageName: String): String =
        if (lang == "hi")
            "Quiz4Exam के साथ JPSC, JSSC और राज्य प्रतियोगी परीक्षाओं की तैयारी 100% ऑफ़लाइन करें! अभी डाउनलोड करें: https://play.google.com/store/apps/details?id=$packageName"
        else
            "Prepare for JPSC, JSSC & State Competitive Exams offline with Quiz4Exam! Download now: https://play.google.com/store/apps/details?id=$packageName"

    fun shareAppUnavailableToast(lang: String): String =
        if (lang == "hi") "साझा करने के लिए कोई ऐप उपलब्ध नहीं है।" else "No app available to share right now."

    fun rateUsTitle(lang: String): String =
        if (lang == "hi") "हमें रेट करें" else "Rate Us"

    fun rateUsSubtitle(lang: String): String =
        if (lang == "hi") "Google Play पर अपनी रेटिंग और फीडबैक दें" else "Support Quiz4Exam on Google Play"

    fun rateUsUnavailableToast(lang: String): String =
        if (lang == "hi") "इस समय Play Store नहीं खोला जा सका।" else "Unable to open the store page right now."

    fun privacyPolicyTitle(lang: String): String =
        if (lang == "hi") "गोपनीयता नीति" else "Privacy Policy"

    fun privacyPolicySubtitle(lang: String): String =
        if (lang == "hi") "100% ऑफ़लाइन • कोई व्यक्तिगत डेटा संग्रह नहीं" else "100% offline • No personal data collected"

    fun aboutAndVersionTitle(lang: String): String =
        if (lang == "hi") "ऐप के बारे में" else "About & Version"

    fun aboutOfflineBankStatus(lang: String, questionCount: Int, subjectCount: Int): String {
        val safeQuestions = if (questionCount > 0) questionCount else 700
        val safeSubjects = if (subjectCount > 0) subjectCount else 7
        return if (lang == "hi")
            "$safeQuestions प्रश्न • $safeSubjects विषय • 100% ऑफ़लाइन तैयार"
        else
            "$safeQuestions Questions • $safeSubjects Subjects • 100% Offline Ready"
    }

    fun aboutDialogDescription(lang: String): String =
        if (lang == "hi")
            "Quiz4Exam झारखंड (JPSC, JSSC) एवं अन्य राज्य प्रतियोगी परीक्षाओं के लिए बनाया गया एक संपूर्ण द्विभाषी (हिंदी/अंग्रेजी) और 100% ऑफ़लाइन अभ्यास ऐप है।"
        else
            "Quiz4Exam is a complete bilingual (Hindi & English) 100% offline practice app crafted for JPSC, JSSC, and State Competitive Exam aspirants."

    fun closeButton(lang: String): String =
        if (lang == "hi") "बंद करें" else "Close"

    fun privacyPolicyIntro(lang: String): String =
        if (lang == "hi")
            "Quiz4Exam में आपकी गोपनीयता हमारी सर्वोच्च प्राथमिकता है। यह ऐप आपकी परीक्षा तैयारी के लिए 100% ऑफ़लाइन कार्य करने हेतु बनाया गया है।"
        else
            "At Quiz4Exam, your privacy is our top priority. This app is built to work 100% offline for your competitive exam preparation."

    fun privacySection1Title(lang: String): String =
        if (lang == "hi") "1. कोई व्यक्तिगत डेटा संग्रह नहीं" else "1. No Personal Data Collection"

    fun privacySection1Body(lang: String): String =
        if (lang == "hi")
            "हम आपका नाम, ईमेल, फ़ोन नंबर, लोकेशन या किसी भी प्रकार की व्यक्तिगत पहचान योग्य जानकारी (PII) एकत्र, संग्रहीत, साझा या विक्रय नहीं करते हैं। ऐप का उपयोग करने के लिए किसी लॉगिन या खाते की आवश्यकता नहीं है।"
        else
            "We do not collect, store, share, or sell your name, email address, phone number, location, or any personal user data. No account registration or login is required to practice quizzes."

    fun privacySection2Title(lang: String): String =
        if (lang == "hi") "2. 100% स्थानीय ऑफ़लाइन स्टोरेज" else "2. 100% On-Device Local Storage"

    fun privacySection2Body(lang: String): String =
        if (lang == "hi")
            "आपकी क्विज़ प्रगति, अनलॉक किए गए स्तर, दैनिक स्ट्राइक, भाषा प्राथमिकता और बुकमार्क (सहेजे गए प्रश्न) केवल आपके डिवाइस पर ही सुरक्षित रूप से सहेजे जाते हैं। ऐप को अनइंस्टॉल करने पर यह स्थानीय डेटा हट जाता है।"
        else
            "Your quiz scores, unlocked levels, daily streaks, language preference, and bookmarked questions are stored strictly locally on your device. Uninstalling the app removes this local data."

    fun privacySection3Title(lang: String): String =
        if (lang == "hi") "3. अनुमतियाँ एवं बाहरी लिंक" else "3. Permissions & External Links"

    fun privacySection3Body(lang: String): String =
        if (lang == "hi")
            "ऐप केवल न्यूनतम आवश्यक अनुमतियों का उपयोग करता है (जैसे दैनिक अभ्यास रिमाइंडर हेतु वैकल्पिक नोटिफिकेशन और हैप्टिक कंपन)। 'ऐप साझा करें' या 'हमें रेट करें' चुनने पर आपके डिवाइस का मानक शेयर मेनू या Google Play खुलता है।"
        else
            "Quiz4Exam requests only minimal permissions needed for core features (such as optional daily study reminder notifications and haptic feedback). Tapping Share App or Rate Us uses standard Android system intents."

    fun privacySection4Title(lang: String): String =
        if (lang == "hi") "4. संपर्क एवं निर्माता" else "4. Developer Attribution"

    fun privacySection4Body(lang: String): String =
        if (lang == "hi")
            "Quiz4Exam को छात्रों के लिए सुरक्षित, विज्ञापन-मुक्त अनुभव और भरोसेमंद ऑफ़लाइन तैयारी प्रदान करने हेतु Bitware द्वारा निर्मित किया गया है।"
        else
            "Quiz4Exam is developed by Bitware to provide a trustworthy, distraction-free, and 100% offline study companion for exam aspirants."

    // ==========================================
    // Offline Terms & Conditions Dialog Strings
    // ==========================================

    fun termsDialogTitle(lang: String): String =
        if (lang == "hi") "नियम एवं शर्तें" else "Terms & Conditions"

    fun termsDialogSubtitle(lang: String): String =
        if (lang == "hi") "Quiz4Exam • शैक्षिक अभ्यास हेतु उपयोग की शर्तें"
        else "Quiz4Exam • Educational Practice Usage Terms"

    fun termsDialogIntro(lang: String): String =
        if (lang == "hi")
            "Quiz4Exam का उपयोग करके आप निम्नलिखित सरल और पारदर्शी नियम एवं शर्तों से सहमत होते हैं।"
        else
            "By using Quiz4Exam, you agree to the following clear and transparent terms of use."

    fun termsSection1Title(lang: String): String =
        if (lang == "hi") "1. शैक्षिक और अभ्यास उद्देश्य" else "1. Educational & Practice Purpose"

    fun termsSection1Body(lang: String): String =
        if (lang == "hi")
            "Quiz4Exam केवल प्रतियोगी परीक्षाओं (जैसे JPSC, JSSC और राज्य स्तरीय परीक्षाएं) की स्व-अध्ययन तैयारी के लिए बनाया गया है। यह किसी भी सरकारी संस्था, आयोग या परीक्षा बोर्ड से संबद्ध नहीं है।"
        else
            "Quiz4Exam is designed solely for self-study and competitive exam practice (such as JPSC, JSSC, and state-level exams). It is not affiliated with or endorsed by any government body or official exam board."

    fun termsSection2Title(lang: String): String =
        if (lang == "hi") "2. 100% ऑफ़लाइन उपयोग व स्थानीय डेटा" else "2. 100% Offline Usage & Local Data"

    fun termsSection2Body(lang: String): String =
        if (lang == "hi")
            "सभी प्रश्न, स्तर प्रगति, स्कोर, दैनिक स्ट्राइक और बुकमार्क आपके डिवाइस पर स्थानीय रूप से संग्रहीत होते हैं। डिवाइस बदलने या ऐप अनइंस्टॉल करने पर स्थानीय प्रगति सुरक्षित रखने की जिम्मेदारी उपयोगकर्ता की है।"
        else
            "All questions, level progress, scores, daily streaks, and bookmarks are stored locally on your device. Uninstalling the app or clearing app data permanently removes local progress."

    fun termsSection3Title(lang: String): String =
        if (lang == "hi") "3. सामग्री की सटीकता और सुधार" else "3. Content Accuracy & Corrections"

    fun termsSection3Body(lang: String): String =
        if (lang == "hi")
            "हम सटीक द्विभाषी प्रश्न और व्याख्या प्रदान करने का पूरा प्रयास करते हैं, फिर भी मानवीय त्रुटि संभव है। कृपया किसी भी त्रुटि की सूचना ऐप में दिए गए 'रिपोर्ट' विकल्प के माध्यम से दें और आधिकारिक पाठ्यक्रम से मिलान अवश्य करें।"
        else
            "While we strive for high accuracy across all bilingual questions and explanations, occasional typographical or factual errors may occur. Please report issues using the in-app Report button and verify critical exam facts against official syllabi."

    fun termsSection4Title(lang: String): String =
        if (lang == "hi") "4. उचित उपयोग एवं स्वामित्व" else "4. Fair Use & Intellectual Property"

    fun termsSection4Body(lang: String): String =
        if (lang == "hi")
            "यह ऐप व्यक्तिगत, गैर-व्यावसायिक अध्ययन उपयोग के लिए प्रदान किया जाता है। Bitware द्वारा निर्मित इस ऐप की सामग्री या कोड की अनधिकृत नकल या पुनर्वितरण प्रतिबंधित है।"
        else
            "This app is licensed for personal, non-commercial study use. Unauthorized copying, scraping, or redistribution of Quiz4Exam content or software built by Bitware is prohibited."

    // ==========================================
    // Daily Streak Reminders Settings Strings
    // ==========================================

    fun dailyRemindersTitle(lang: String): String =
        if (lang == "hi") "दैनिक स्ट्राइक रिमाइंडर" else "Daily Streak Reminders"

    fun dailyRemindersSubtitle(lang: String): String =
        if (lang == "hi") "शाम 7:00 बजे दैनिक अभ्यास की सूचना पाएं"
        else "Get a gentle 7:00 PM nudge to keep your streak"

    fun dailyRemindersOn(lang: String): String =
        if (lang == "hi") "चालू (शाम 7:00 बजे)" else "ON (7:00 PM daily)"

    fun dailyRemindersOff(lang: String): String =
        if (lang == "hi") "बंद" else "OFF"

    fun dailyRemindersEnabledToast(lang: String): String =
        if (lang == "hi") "दैनिक स्ट्राइक रिमाइंडर चालू हो गया है!"
        else "Daily streak reminders enabled!"

    fun dailyRemindersPermissionDeniedToast(lang: String): String =
        if (lang == "hi") "नोटिफिकेशन अनुमति नहीं मिली। आप इसे फ़ोन सेटिंग्स से कभी भी चालू कर सकते हैं।"
        else "Notification permission declined. You can enable it anytime in system settings."

    fun reportEmailChooserTitle(lang: String): String =
        if (lang == "hi") "रिपोर्ट भेजने के लिए ईमेल ऐप चुनें" else "Choose an email app"

    fun reportIssueSupportTitle(lang: String): String =
        if (lang == "hi") "समस्या रिपोर्ट करें / सहायता" else "Report an Issue / Support"

    fun reportIssueSupportSubtitle(lang: String): String =
        if (lang == "hi") "ऐप की समस्या या सुझाव ${AppConstants.SUPPORT_EMAIL} पर भेजें"
        else "Send app feedback or bug report to ${AppConstants.SUPPORT_EMAIL}"

    fun noEmailAppFoundToast(lang: String): String =
        if (lang == "hi") "कोई ईमेल ऐप नहीं मिला। संपर्क करें: ${AppConstants.SUPPORT_EMAIL}"
        else "No email app found. Contact: ${AppConstants.SUPPORT_EMAIL}"
}
