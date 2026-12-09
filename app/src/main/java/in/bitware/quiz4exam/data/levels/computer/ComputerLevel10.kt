package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 10: Mixed Revision, Emerging Tech & IT Abbreviations
 */
object ComputerLevel10 {
    const val TOPIC_EN = "Mixed Revision, Emerging Tech & IT Abbreviations"
    const val TOPIC_HI = "मिश्रित पुनरावलोकन एवं उभरती प्रौद्योगिकी"

    val questions: List<Question> = listOf(
        Question(
            id = 791,
            questionText = "In cloud computing, what does the service acronym 'SaaS' stand for?",
            options = listOf("Software as a Service", "Storage as a Server", "System as a Service", "Security and Software Support"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "SaaS delivers fully hosted software applications to end-users over the web (e.g., Google Workspace, Microsoft 365)."
        ),
        Question(
            id = 792,
            questionText = "What decentralized, distributed ledger technology underpins cryptocurrencies like Bitcoin?",
            options = listOf("Blockchain", "Data Warehousing", "Neural Clustering", "Quantum Tunneling"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A blockchain is a distributed cryptographic ledger of time-stamped transaction records grouped into cryptographically secured blocks."
        ),
        Question(
            id = 793,
            questionText = "Which computing paradigm distributes data processing closer to the data source or device edge?",
            options = listOf("Edge Computing", "Mainframe Computing", "Batch Computing", "Virtual Machine Hosting"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Edge computing processes time-critical telemetry near the client sensors or devices, minimizing round-trip network latency."
        ),
        Question(
            id = 794,
            questionText = "What is the fundamental unit of information in quantum computing, equivalent to a classical bit?",
            options = listOf("Qubit", "Quantum Byte", "Q-Dot", "Quantum Node"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A Qubit (quantum bit) uses superposition and entanglement principles, representing states of 0, 1, or both simultaneously."
        ),
        Question(
            id = 795,
            questionText = "What does the abbreviation 'PDF' stand for in digital document publishing?",
            options = listOf("Portable Document Format", "Printable Digital File", "Public Data Framework", "Private Document Format"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Created by Adobe, Portable Document Format (PDF) presents documents consistently regardless of hardware, software, or operating systems."
        ),
        Question(
            id = 796,
            questionText = "What wireless radio technology exchanges data over short ranges (around 10 meters) between paired devices?",
            options = listOf("Bluetooth", "Wi-Fi", "WiMAX", "LTE"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Operating in the 2.4 GHz ISM radio band, Bluetooth facilitates short-range Personal Area Networks (PANs)."
        ),
        Question(
            id = 797,
            questionText = "In digital graphics, what does GUI stand for?",
            options = listOf("Graphical User Interface", "Global User Interaction", "General User Integration", "Graphics Utility Interface"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A GUI lets users interact with operating systems using visual elements like windows, icons, and menus instead of command-line text."
        ),
        Question(
            id = 798,
            questionText = "What computer architecture model distributes workloads between service requestors (clients) and centralized providers (servers)?",
            options = listOf("Client-Server Architecture", "Peer-to-Peer", "Master-Slave Grid", "Monolithic Monad"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "In client-server networks, client devices make requests to dedicated central servers that process queries and return data."
        ),
        Question(
            id = 799,
            questionText = "What is the high-level language translation layer in the Java programming environment called?",
            options = listOf("JVM (Java Virtual Machine)", "JIT Linker", "Java Engine", "Java SDK"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "The JVM interprets and runs compiled Java Bytecode (.class files), making Java code platform-independent (\"Write Once, Run Anywhere\")."
        ),
        Question(
            id = 800,
            questionText = "What is the name of India's indigenously developed supercomputer series built by C-DAC?",
            options = listOf("PARAM Series", "Prithvi Series", "Aryabhata Series", "Shakti Series"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Built by C-DAC (starting with PARAM 8000 in 1991), the PARAM series represents India's indigenous supercomputing line."
        )
    )
}
