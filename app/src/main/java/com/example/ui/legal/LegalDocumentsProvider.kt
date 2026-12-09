package com.example.ui.legal

/**
 * Immutable read-only legal section stored in compiled Kotlin DEX bytecode
 * (outside ProGuard/R8 -keep rules so R8 obfuscates class and member names in release builds).
 */
internal data class LegalSection(
    val heading: String,
    val body: String
)

/**
 * Provides the complete, verbatim Quiz4Exam Terms & Conditions compiled directly
 * into Kotlin bytecode rather than a plain-text asset file.
 */
internal object LegalDocumentsProvider {

    const val TERMS_DOCUMENT_TITLE = "QUIZ4EXAM — TERMS & CONDITIONS"
    const val TERMS_LAST_UPDATED = "Last Updated: 23 September 2026"
    const val PRIVACY_DOCUMENT_TITLE = "QUIZ4EXAM — PRIVACY POLICY"
    const val PRIVACY_LAST_UPDATED = "Last Updated: 23 September 2026"

    fun getPrivacyPolicySections(): List<LegalSection> = buildList {
        add(
            LegalSection(
                heading = "Introduction",
                body = """
Quiz4Exam ("we," "us," "our," or "the App") respects your privacy and is committed to protecting your personal information.
Quiz4Exam is a lightweight, offline-focused competitive examination preparation and practice application designed to help students and aspirants improve their speed, accuracy, and exam performance through structured, level-based practice.
This Privacy Policy explains what information may be collected, how it may be used, and how we protect it when you use Quiz4Exam.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "1. Information We Collect",
                body = "Quiz4Exam is designed to work primarily offline. We aim to collect only the information reasonably necessary to provide and improve the App."
            )
        )
        add(
            LegalSection(
                heading = "a. Information You Provide",
                body = """
• User/Device Identifier: The App may generate or use a unique 10-digit UID to identify an installation or user environment when submitting an error report or support request. This UID is not intended to reveal your real-world identity.
• Error Reports and Feedback: If you voluntarily submit an error report, feedback, or technical issue, the information you provide may be processed to investigate and resolve the reported issue.
• Quiz and Progress Data: The App may store information such as quiz scores, points, levels unlocked, completed quizzes, answers, results, and progress. This information may be stored locally on your device.
• Language Preference: The App may store your selected language, such as Hindi or English, to provide the appropriate interface and content.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "b. Information Stored Automatically",
                body = """
Quiz4Exam may store certain information locally on your device, including:
• Quiz history and scores.
• Points and level progression.
• Selected answers and quiz results.
• App settings and preferences.
• Language preferences.
• Information required for the App to function properly.
This information may remain on your device and may not be transmitted to our servers unless a feature specifically requires an internet connection.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "2. Offline-First Operation",
                body = """
Quiz4Exam is designed to function primarily without an active internet connection.
Core features such as quiz practice, timers, question navigation, scoring, level progression, and review of answers may operate locally on your device.
Because of this offline-first design, we do not need to continuously transmit your quiz activity to a remote server merely for the App's core functionality.
Some optional features, such as advertisements, error reporting, updates, or other online services, may require an internet connection.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "3. How We Use Information",
                body = """
Information processed by Quiz4Exam may be used to:
• Provide and operate the App.
• Save quiz progress, scores, and levels.
• Provide personalized or language-specific app settings.
• Process voluntarily submitted error reports.
• Investigate technical problems and improve the App.
• Maintain security and prevent misuse.
• Provide optional online features.
• Comply with applicable legal obligations.
We do not use your quiz performance to make decisions about you outside the functionality of the App.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "4. Quiz and Educational Data",
                body = """
Quiz4Exam may process information related to your use of quizzes, including questions attempted, selected answers, scores, points, levels, pass/fail results, and review information.
This information is primarily intended to provide the quiz and progression features of the App.
Where such information is stored locally, it remains on your device unless you voluntarily submit it through a feature that requires transmission.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "5. Error Reporting",
                body = """
Quiz4Exam provides an error-reporting mechanism that may use a unique 10-digit UID.
If you voluntarily submit an error report, information associated with the report may be transmitted to us when an internet connection is available.
The information may be used to:
• Identify the reported issue.
• Understand the affected question or feature.
• Investigate technical problems.
• Correct inaccurate questions, answers, or explanations.
• Improve future versions of the App.
Please avoid including unnecessary personal or sensitive information in error reports.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "6. Advertisements and Third-Party Services",
                body = """
If advertisements are displayed in Quiz4Exam, third-party advertising providers may process certain information according to their own privacy policies and applicable laws.
Depending on the advertising service used, this may include information such as device information, advertising identifiers, approximate location, or interaction with advertisements.
Quiz4Exam does not control how independent third-party services process information. Users should review the privacy policies of applicable third-party providers.
If the App does not contain advertising or third-party online services in a particular version, the corresponding data processing will not apply to that version.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "7. Internet Connection",
                body = """
An internet connection may be required for certain optional features, including:
• Submitting error reports or feedback.
• Downloading App updates.
• Displaying advertisements.
• Accessing future online features or services.
The core offline quiz functionality is designed to remain usable without a continuous internet connection.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "8. Data Sharing",
                body = """
We do not sell your personal information.
Information may be shared only when reasonably necessary to operate the relevant feature or comply with applicable law, including:
• Service Providers: Information may be processed by third-party providers used for services such as hosting, error reporting, analytics, advertising, or technical infrastructure.
• Legal Requirements: Information may be disclosed where required by applicable law, legal process, or a valid governmental request.
• Security and Protection: Information may be processed where reasonably necessary to protect the App, its users, or the rights and property of the developer.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "9. Data Retention",
                body = """
Information stored locally by the App may remain on your device until you delete it, clear the App's data, uninstall the App, or otherwise remove it through available App or device settings.
Information voluntarily submitted through online features may be retained for as long as reasonably necessary to provide the relevant service, investigate issues, improve the App, or comply with legal obligations.
Retention periods may vary depending on the type and purpose of the information.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "10. Children's Privacy",
                body = """
Quiz4Exam is an educational application intended for students and examination aspirants.
Where applicable, users below the relevant age of digital consent should use the App with the involvement and permission of a parent or legal guardian.
We do not intentionally request unnecessary personal information from children.
If you believe that personal information has been submitted to us by a child in circumstances where it should not have been collected, please contact us so that appropriate action can be taken.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "11. Data Security",
                body = """
We take reasonable technical and organizational measures to protect information processed through Quiz4Exam.
Because no electronic storage system or method of transmission can be guaranteed to be completely secure, we cannot guarantee absolute security.
The offline-first design also helps limit unnecessary transmission of core quiz and progress data.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "12. Your Choices and Control",
                body = """
Depending on the features available in your version of Quiz4Exam, you may be able to control or remove locally stored information through your device or App settings.
You can generally:
• Stop using the App.
• Uninstall the App.
• Clear the App's stored data through your device settings.
• Choose whether to use optional online features.
• Avoid submitting personal information in feedback or error reports.
Where applicable, you may also have additional privacy rights under the laws of your country or region.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "13. Third-Party Links and Services",
                body = """
Quiz4Exam may, now or in the future, contain links to or integrations with third-party websites or services.
We are not responsible for the privacy practices, security, or content of third-party services.
You should review the privacy policy of any third-party service before providing personal information to it.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "14. Changes to This Privacy Policy",
                body = """
We may update this Privacy Policy from time to time to reflect changes to the App, its features, applicable laws, or our data practices.
When we make changes, we may update the "Last Updated" date at the beginning of this Privacy Policy and, where appropriate, provide additional notice within the App.
We encourage users to review this Privacy Policy periodically.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "15. Contact and Privacy Questions",
                body = """
If you have questions, concerns, requests, or complaints regarding this Privacy Policy or the handling of your information, please contact the Quiz4Exam developer through the official contact details provided within the App or its official store listing.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "16. Your Acceptance",
                body = """
By installing, accessing, or using Quiz4Exam, you acknowledge that you have read and understood this Privacy Policy.
If you do not agree with the practices described in this Privacy Policy, please discontinue use of the App.
Thank you for using Quiz4Exam.
                """.trimIndent()
            )
        )
    }

    fun getTermsSections(): List<LegalSection> = buildList {
        add(
            LegalSection(
                heading = "Introduction",
                body = """
Welcome to Quiz4Exam ("Quiz4Exam," "the App," "we," "us," or "our").
Quiz4Exam is a lightweight, offline-focused competitive examination preparation and practice application designed for students, aspirants, and learners who want to improve their speed, accuracy, question-solving ability, and familiarity with competitive-exam-style tests.
These Terms & Conditions ("Terms") govern your access to and use of Quiz4Exam and its features. By installing, accessing, or using the App, you agree to be bound by these Terms. If you do not agree with these Terms, please do not use the App.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "1. Purpose of Quiz4Exam",
                body = """
Quiz4Exam is designed as a practice and preparation tool, not as an official examination authority, examination board, coaching institution, or government organization.
The App may provide structured practice through different competitive-examination categories, difficulty levels, timed quizzes, scoring systems, level progression, answer reviews, and explanations.
The primary purpose of the App is to help users practice and improve their preparation. Quiz4Exam does not guarantee that using the App will result in passing any examination, achieving a particular score, obtaining admission, securing employment, or achieving any other specific outcome.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "2. Categories and Practice Content",
                body = """
Quiz4Exam may organize questions into dedicated categories, which may include:
• Central Competitive Exams
• State Competitive Exams
• Reasoning
• Other examination or practice categories introduced in future updates
The categories, questions, difficulty levels, explanations, and other educational content may be modified, expanded, removed, or reorganized in future versions of the App.
The availability of a particular category does not mean that Quiz4Exam is officially affiliated with, endorsed by, or associated with the examination authority responsible for that examination.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "3. Levels, Points, and Progression",
                body = """
Quiz4Exam may use a gamified progression system in which users earn points or scores through quiz participation and performance.
Depending on the version of the App:
• Users may begin with an initial level.
• Additional levels may remain locked until the required points or progression criteria are achieved.
• Level requirements may differ between categories or versions.
• Points and progression may depend on quiz performance.
• The developer may modify scoring rules, level requirements, or progression systems through future updates.
Points, levels, rankings, badges, achievements, or similar in-app progress indicators have no monetary value and cannot be exchanged for cash, goods, services, or other real-world benefits unless explicitly stated by the developer.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "4. Timed Quiz Environment",
                body = """
Quiz4Exam may provide timed quizzes designed to simulate certain aspects of a competitive examination environment.
A quiz may include:
• A countdown timer.
• Question navigation.
• Answer selection.
• Next and previous controls.
• Question completion status.
• Automatic submission or completion when the allotted time expires.
The timed environment is provided for practice purposes. It does not guarantee that the App's timing, navigation, marking system, or interface will exactly match any real examination.
Users are responsible for managing their time while attempting quizzes.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "5. Scores, Results, and Pass/Fail Status",
                body = """
After completing a quiz, Quiz4Exam may provide information such as:
• Total score.
• Correct and incorrect answers.
• Attempted and unanswered questions.
• Pass/fail status.
• Points earned.
• Level progression.
• Correct answers.
• Explanations or solutions.
Any pass/fail status shown inside the App is an in-app practice indicator based on the rules configured for that particular quiz.
It should not be interpreted as an official examination result, qualification, certification, or guarantee of performance in an actual examination.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "6. Questions, Answers, Solutions, and Educational Content",
                body = """
Quiz4Exam may provide questions, correct answers, step-by-step solutions, explanations, and other educational material.
We aim to provide useful and accurate educational content; however, we do not guarantee that every question, answer, explanation, calculation, solution, or piece of information will always be completely accurate, complete, current, or free from errors.
Educational content may contain mistakes due to human error, automated processing, AI-assisted generation, updates, source limitations, or other reasons.
Users should verify important information using official examination notifications, authoritative educational resources, textbooks, or qualified educators.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "7. AI-Assisted or Automatically Generated Content",
                body = """
Some questions, explanations, solutions, or other content may be created, processed, reviewed, or assisted by artificial intelligence or automated systems.
AI-assisted content can occasionally contain incorrect, incomplete, outdated, or misleading information.
The presence of a question or explanation in Quiz4Exam does not constitute an official statement from any examination authority.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "8. Offline-First Functionality",
                body = """
Quiz4Exam is designed with an offline-first approach.
Core features may be available without a continuous internet connection, including quiz practice, timers, question navigation, scoring, level progression, and review features.
Because many functions operate locally on the user's device, Quiz4Exam does not require a heavy backend or continuous server connection for its core quiz functionality.
Certain optional features may require an internet connection, including error reporting, advertisements, application updates, or other online functionality introduced in future versions.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "9. 10-Digit UID and Error Reporting",
                body = """
Quiz4Exam may provide a unique 10-digit UID associated with the App installation or user environment for the purpose of identifying and processing error reports.
The UID is primarily intended to help identify an error report without requiring users to provide unnecessary personal information.
When an error-reporting feature is used, information associated with the report may be transmitted when an internet connection is available.
Users should not intentionally include passwords, financial information, authentication credentials, or other sensitive personal information in an error report.
The UID itself should not be considered an identity document, government identification number, or proof of examination eligibility.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "10. Hindi and English Language Support",
                body = """
Quiz4Exam may provide content and interface support in multiple languages, including Hindi and English.
Translations may occasionally contain linguistic, contextual, or formatting errors.
The availability of a particular language may vary depending on the App version, question, category, or feature.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "11. Acceptable Use",
                body = """
You agree to use Quiz4Exam only for lawful and legitimate educational purposes.
You must not:
• Attempt to bypass, manipulate, or exploit the App's scoring or level system.
• Attempt to unlock restricted levels through unauthorized methods.
• Modify, reverse engineer, decompile, or tamper with the App except where expressly permitted by applicable law.
• Use automated bots, scripts, or unauthorized tools to interfere with the App.
• Attempt to gain unauthorized access to App data or systems.
• Distribute modified or unauthorized versions of Quiz4Exam.
• Extract, copy, reproduce, or commercially redistribute substantial portions of Quiz4Exam's question bank or proprietary content without permission.
• Introduce malware, viruses, or other harmful code.
• Use the App for unlawful, fraudulent, or abusive purposes.
• Attempt to interfere with the experience, security, or functionality of other users.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "12. Intellectual Property",
                body = """
The Quiz4Exam name, logo, application design, user interface, graphics, original question content, explanations, solutions, software, features, and other proprietary materials are owned by or licensed to the developer and may be protected by applicable intellectual-property laws.
Unless expressly permitted by the developer or applicable law, you may not reproduce, distribute, publish, sell, modify, or commercially exploit proprietary Quiz4Exam content.
Your permitted use of the App does not transfer ownership of the App or its intellectual property to you.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "13. User-Submitted Feedback and Error Reports",
                body = """
If you voluntarily submit feedback, suggestions, bug reports, or question-error reports, you understand that the developer may use that information to investigate problems, correct content, improve the App, and develop future versions.
You should ensure that information submitted through these features does not contain unnecessary personal or confidential information.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "14. Third-Party Services and Advertisements",
                body = """
Quiz4Exam may use third-party services for optional functionality such as advertisements, analytics, hosting, crash reporting, or other services.
Third-party services may have their own terms and privacy policies.
Where advertisements are displayed, Quiz4Exam does not necessarily endorse the products, services, or claims presented in those advertisements.
The availability and operation of third-party services may depend on an internet connection and may change independently of Quiz4Exam.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "15. Updates and Changes to the App",
                body = """
The developer may update Quiz4Exam at any time.
Updates may:
• Add new examination categories.
• Add or remove questions.
• Change difficulty levels.
• Modify scoring rules.
• Change level requirements.
• Improve or redesign the interface.
• Add or remove features.
• Fix errors.
• Change offline or online functionality.
• Add additional language support.
Some changes may affect previously stored progress, scores, or levels.
The developer does not guarantee that every feature will remain available permanently.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "16. App Availability and Technical Issues",
                body = """
We aim to keep Quiz4Exam functional and reliable, but we do not guarantee that the App will always be:
• Available without interruption.
• Free from bugs or technical errors.
• Compatible with every device.
• Compatible with every operating-system version.
• Free from data loss or unexpected behavior.
• Available with every feature in every future version.
Technical issues may arise from the App, device hardware, operating-system changes, insufficient storage, permissions, updates, or other factors outside the developer's control.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "17. User Data and Privacy",
                body = """
Quiz4Exam's collection and handling of information are described in the Quiz4Exam Privacy Policy.
Because Quiz4Exam is designed as an offline-first application, many core quiz-related activities may be stored locally on the user's device rather than continuously transmitted to a server.
Users should review the Privacy Policy to understand what information may be processed when optional online features are used.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "18. Disclaimer of Warranties",
                body = """
To the maximum extent permitted by applicable law, Quiz4Exam is provided on an "AS IS" and "AS AVAILABLE" basis.
We do not guarantee that:
• Every question or answer will be correct.
• Every explanation will be error-free.
• The App will accurately predict actual examination performance.
• The App will reproduce the exact format or difficulty of any official examination.
• The App will always be available or uninterrupted.
• All information will always be current.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "19. No Guarantee of Examination Success",
                body = """
Quiz4Exam is a practice and preparation tool.
Your performance in Quiz4Exam does not guarantee performance in any actual competitive examination.
Results in the App may differ substantially from results in an actual examination due to differences in syllabus, question difficulty, competition, marking schemes, time limits, examination conditions, and individual preparation.
Users remain responsible for their overall preparation and for checking official examination information from the relevant authorities.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "20. Limitation of Liability",
                body = """
To the maximum extent permitted by applicable law, the developer shall not be liable for indirect, incidental, special, consequential, or other losses arising from the use of, or inability to use, Quiz4Exam.
This may include losses arising from inaccurate questions or explanations, incorrect scores, loss of locally stored progress, technical problems, interruptions, device-related issues, or reliance on information provided through the App.
Nothing in these Terms is intended to exclude or limit any liability that cannot legally be excluded or limited under applicable law.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "21. Suspension or Termination",
                body = """
The developer may restrict, suspend, or terminate access to Quiz4Exam or particular features if necessary to address misuse, security concerns, unlawful activity, technical issues, or violations of these Terms.
The developer may also discontinue the App or any individual feature at any time.
Where information is stored locally on a user's device, termination or discontinuation of the App may affect the user's ability to access that information through the App.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "22. Governing Law",
                body = """
These Terms shall be governed by and interpreted in accordance with the laws of India, subject to applicable law.
Any dispute arising from or relating to these Terms shall be subject to the jurisdiction of the courts having appropriate jurisdiction over the developer's location, unless applicable law requires otherwise.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "23. Changes to These Terms",
                body = """
We may modify these Terms from time to time to reflect changes in Quiz4Exam, its features, applicable laws, or our practices.
When changes are made, we may update the "Last Updated" date and, where appropriate, provide notice through the App.
Your continued use of Quiz4Exam after updated Terms become effective constitutes acceptance of the revised Terms, to the extent permitted by applicable law.
                """.trimIndent()
            )
        )
        add(
            LegalSection(
                heading = "24. Acceptance of Terms",
                body = """
By installing, accessing, or using Quiz4Exam, you acknowledge that you have read, understood, and agreed to these Terms & Conditions.
If you do not agree with these Terms, please discontinue use of the App.
Thank you for using Quiz4Exam.
                """.trimIndent()
            )
        )
    }
}
