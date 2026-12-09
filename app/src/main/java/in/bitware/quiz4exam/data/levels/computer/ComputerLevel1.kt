package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 1: Computer Fundamentals & Generations
 */
object ComputerLevel1 {
    const val TOPIC_EN = "Computer Fundamentals & Generations"
    const val TOPIC_HI = "कंप्यूटर परिचय एवं पीढ़ियां"

    val questions: List<Question> = listOf(
        Question(
            id = 701,
            questionText = "Who is widely acknowledged as the 'Father of the Computer'?",
            options = listOf("Charles Babbage", "Alan Turing", "John von Neumann", "Blaise Pascal"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Charles Babbage designed the Analytical Engine in 1837, establishing the core architectural concept of input, processing, and output."
        ),
        Question(
            id = 702,
            questionText = "Which electronic component was used in First Generation computers (1940-1956)?",
            options = listOf("Vacuum Tubes", "Transistors", "Integrated Circuits (ICs)", "Microprocessors"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "First-generation systems relied heavily on thermionic vacuum tubes for circuitry and magnetic drums for internal memory."
        ),
        Question(
            id = 703,
            questionText = "Transistors replaced vacuum tubes in which computer generation?",
            options = listOf("Second Generation", "Third Generation", "Fourth Generation", "Fifth Generation"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Second-generation computers (1956–1963) utilized solid-state transistors, making systems significantly smaller, faster, and more energy-efficient."
        ),
        Question(
            id = 704,
            questionText = "Integrated Circuits (ICs) were introduced during which computer generation?",
            options = listOf("Third Generation", "Second Generation", "Fourth Generation", "First Generation"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Third-generation computers (1964–1971) featured Jack Kilby and Robert Noyce's silicon Integrated Circuits."
        ),
        Question(
            id = 705,
            questionText = "Very Large Scale Integration (VLSI) and microprocessors are the hallmark of which generation?",
            options = listOf("Fourth Generation", "Third Generation", "Fifth Generation", "Second Generation"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Fourth-generation computers (1971–present) use VLSI and ULSI microprocessors containing millions of microscopic transistors on a single chip."
        ),
        Question(
            id = 706,
            questionText = "Who conceived the stored-program architecture used in almost all modern computers?",
            options = listOf("John von Neumann", "Charles Babbage", "Dennis Ritchie", "Bill Gates"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "The Von Neumann architecture formalizes holding both instruction data and program data in the same unified memory space."
        ),
        Question(
            id = 707,
            questionText = "The term 'Bit' is an abbreviation for which phrase?",
            options = listOf("Binary Digit", "Binaural Tracker", "Bifocal Integer", "Byte Iteration"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A bit is the basic irreducible unit of information in digital computation, holding a discrete value of 0 or 1."
        ),
        Question(
            id = 708,
            questionText = "How many bits make up one standard 'Nibble'?",
            options = listOf("4 bits", "8 bits", "2 bits", "16 bits"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A nibble is a four-bit aggregation, corresponding to half of an eight-bit byte (1 Byte = 2 Nibbles)."
        ),
        Question(
            id = 709,
            questionText = "One Gigabyte (1 GB) is precisely equivalent to how many Megabytes (MB) in standard binary computing?",
            options = listOf("1024 MB", "1000 MB", "512 MB", "2048 MB"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "In binary units: 1 GB = 2^10 MB = 1024 Megabytes."
        ),
        Question(
            id = 710,
            questionText = "Which machine is considered the world's first general-purpose electronic digital computer?",
            options = listOf("ENIAC", "UNIVAC I", "EDVAC", "Mark I"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "ENIAC (Electronic Numerical Integrator and Computer), built in 1945 by Eckert and Mauchly, was the earliest programmable general-purpose electronic computer."
        )
    )
}
