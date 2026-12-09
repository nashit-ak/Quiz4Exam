package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 3: Computer Memory: Primary & Secondary Storage
 */
object ComputerLevel3 {
    const val TOPIC_EN = "Computer Memory: Primary & Secondary Storage"
    const val TOPIC_HI = "कंप्यूटर मेमोरी: प्राथमिक एवं द्वितीयक भंडारण"

    val questions: List<Question> = listOf(
        Question(
            id = 721,
            questionText = "Why is Random Access Memory (RAM) classified as volatile memory?",
            options = listOf("It loses stored information when power supply is interrupted", "It runs extremely hot", "It can only be written once", "It stores corruptible bits"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "RAM relies on active electrical refresh charges; switching off system electricity dissipates capacitor charges and erases memory contents."
        ),
        Question(
            id = 722,
            questionText = "Which semiconductor memory requires periodic dynamic electric refreshing cycles?",
            options = listOf("DRAM", "SRAM", "ROM", "Flash Memory"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Dynamic RAM uses tiny capacitor-transistor pairs that leak charge and must be read and rewritten hundreds of times per second."
        ),
        Question(
            id = 723,
            questionText = "Static RAM (SRAM) is most commonly used inside computers for which component?",
            options = listOf("CPU Cache Memory", "Main System Memory", "Hard Drive Buffers", "Optical Media"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "SRAM uses flip-flop circuits that need no refresh cycles, making it fast enough for L1/L2/L3 CPU cache architectures."
        ),
        Question(
            id = 724,
            questionText = "Which firmware chip contains the startup diagnostic instructions (POST) and initial bootloader?",
            options = listOf("ROM / BIOS", "RAM", "CMOS", "Virtual RAM"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Read-Only Memory (ROM) or flash EEPROM stores permanent system BIOS/UEFI firmware to run Power-On Self-Test (POST)."
        ),
        Question(
            id = 725,
            questionText = "What storage technology uses non-volatile NAND flash memory chips instead of spinning magnetic platters?",
            options = listOf("SSD (Solid State Drive)", "HDD (Hard Disk Drive)", "Floppy Disk", "Magnetic Tape"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Solid State Drives use integrated circuit flash assemblies, offering near-instant seek times and resistance to shock."
        ),
        Question(
            id = 726,
            questionText = "What is the typical storage capacity of a standard single-layer optical Compact Disc (CD-ROM)?",
            options = listOf("700 MB", "4.7 GB", "25 GB", "1.44 MB"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Standard CD-ROM media has a formatted binary storage limit of approximately 700 MB (or 80 minutes of audio)."
        ),
        Question(
            id = 727,
            questionText = "What is the data capacity limit of a single-layer standard DVD-ROM?",
            options = listOf("4.7 GB", "8.5 GB", "700 MB", "25 GB"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Standard single-layer DVDs hold approximately 4.7 GB, while dual-layer variants store around 8.5 GB."
        ),
        Question(
            id = 728,
            questionText = "When available physical RAM is fully saturated, the OS temporarily offloads pages to secondary disk space called:",
            options = listOf("Virtual Memory / Paging File", "Static ROM", "Shadow RAM", "Buffer Array"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Virtual memory allows contiguous addressing beyond physical RAM limits by swapping memory blocks (pages) to a disk swap file."
        ),
        Question(
            id = 729,
            questionText = "Which type of ROM can be erased by exposing it to strong ultraviolet (UV) radiation?",
            options = listOf("EPROM", "EEPROM", "PROM", "Mask ROM"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Erasable Programmable ROM (EPROM) features a quartz window through which ultraviolet light resets floating-gate transistors."
        ),
        Question(
            id = 730,
            questionText = "Which is the correct hierarchical order of memory speed from fastest to slowest?",
            options = listOf("CPU Registers > Cache > RAM > SSD / Hard Disk", "RAM > Cache > Registers > Hard Disk", "Cache > Registers > RAM > SSD", "Registers > RAM > Cache > Hard Disk"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Proximity to processor execution units dictates speed: internal registers are fastest, followed by SRAM cache, DRAM, and storage drives."
        )
    )
}
