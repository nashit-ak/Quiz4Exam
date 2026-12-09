package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 8: Cybersecurity, Malware & Cryptography
 */
object ComputerLevel8 {
    const val TOPIC_EN = "Cybersecurity, Malware & Cryptography"
    const val TOPIC_HI = "साइबर सुरक्षा, मैलवेयर एवं क्रिप्टोग्राफी"

    val questions: List<Question> = listOf(
        Question(
            id = 771,
            questionText = "What self-replicating malware spreads across network connections without needing user action or an infected host file?",
            options = listOf("Worm", "Virus", "Trojan Horse", "Spyware"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Unlike traditional file-infecting viruses that require host execution, network worms propagate independently by exploiting software vulnerabilities."
        ),
        Question(
            id = 772,
            questionText = "What malware disguises itself as legitimate or harmless software to trick users into installing it?",
            options = listOf("Trojan Horse", "Ransomware", "Adware", "Macro Virus"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Named after the Greek wooden horse, Trojans look like useful software while quietly granting unauthorized backdoor access."
        ),
        Question(
            id = 773,
            questionText = "What malicious extortion attack encrypts user files and demands payment in exchange for the decryption key?",
            options = listOf("Ransomware", "Spyware", "Phishing", "Keylogger"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Ransomware (e.g., WannaCry) uses strong asymmetric encryption on user data, demanding cryptocurrency ransoms to unlock it."
        ),
        Question(
            id = 774,
            questionText = "What social engineering scam uses deceptive emails or websites mimicking trusted brands to steal user passwords?",
            options = listOf("Phishing", "Spoofing", "DDoS", "Cross-site Scripting"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Phishing uses fraudulent messages and look-alike web pages to trick victims into providing credentials or financial information."
        ),
        Question(
            id = 775,
            questionText = "What hardware or software system inspects incoming and outgoing network traffic based on security rules?",
            options = listOf("Firewall", "Router", "Gateway", "Repeater"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A firewall acts as a protective barrier, filtering incoming and outgoing packets according to defined access control rules."
        ),
        Question(
            id = 776,
            questionText = "What type of cyber attack floods a server with illegitimate traffic from multiple sources to make it crash or become unresponsive?",
            options = listOf("DDoS (Distributed Denial of Service)", "Man-in-the-Middle", "SQL Injection", "Brute Force"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "DDoS attacks use botnets of compromised systems to flood target servers with bandwidth-exhausting traffic, denying service to real users."
        ),
        Question(
            id = 777,
            questionText = "What covert hardware or software tool records every keystroke entered by a user on their keyboard?",
            options = listOf("Keylogger", "Rootkit", "Ransomware", "Adware"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Keyloggers secretly capture keystrokes, intercepting passwords, credit card numbers, and private messages."
        ),
        Question(
            id = 778,
            questionText = "In asymmetric cryptography (public-key cryptography), how many mathematically linked keys are used?",
            options = listOf("Two keys (Public Key and Private Key)", "One shared symmetric key", "Three distinct keys", "Four rotating keys"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Asymmetric algorithms (like RSA) use a public key for encryption and a private key kept secret for decryption."
        ),
        Question(
            id = 779,
            questionText = "What is an unidentified, unpatched software vulnerability unknown to the software developer called?",
            options = listOf("Zero-Day Vulnerability", "Exploit Bug", "Patch Gap", "Buffer Void"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A Zero-Day flaw is a newly discovered vulnerability that has no existing vendor security patch, leaving systems exposed to exploits."
        ),
        Question(
            id = 780,
            questionText = "What authentication process requires two independent factors (e.g., password and an SMS/App OTP) to grant access?",
            options = listOf("2FA (Two-Factor Authentication)", "Single Sign-On (SSO)", "Biometric Salting", "Kerberos Hash"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "2FA combines two distinct credentials—something you know (password) and something you have (OTP or hardware token)—to verify identity."
        )
    )
}
