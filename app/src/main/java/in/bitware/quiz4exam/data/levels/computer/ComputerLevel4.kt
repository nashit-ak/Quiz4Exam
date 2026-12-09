package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 4: Operating Systems & System Software
 */
object ComputerLevel4 {
    const val TOPIC_EN = "Operating Systems & System Software"
    const val TOPIC_HI = "ऑपरेटिंग सिस्टम एवं सिस्टम सॉफ्टवेयर"

    val questions: List<Question> = listOf(
        Question(
            id = 731,
            questionText = "What core component of an Operating System acts as the bridge between software applications and hardware resources?",
            options = listOf("Kernel", "Shell", "Compiler", "Assembler"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "The kernel resides continuously in memory, managing CPU scheduling, memory allocation, and hardware device interrupts."
        ),
        Question(
            id = 732,
            questionText = "Which of the following is an open-source, monolithic-kernel operating system?",
            options = listOf("Linux", "Windows 11", "macOS", "MS-DOS"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Released by Linus Torvalds in 1991, Linux is distributed under free open-source software (FOSS) licenses."
        ),
        Question(
            id = 733,
            questionText = "What program translates high-level source code into machine-executable binary code all at once before runtime?",
            options = listOf("Compiler", "Interpreter", "Linker", "Loader"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A compiler converts an entire high-level program into target machine code, whereas an interpreter translates and runs line-by-line."
        ),
        Question(
            id = 734,
            questionText = "What software translates assembly language mnemonics into low-level machine code?",
            options = listOf("Assembler", "Interpreter", "Debugger", "Decompiler"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "An assembler maps symbolic assembly code (e.g., MOV, ADD, JMP) into corresponding numeric machine language opcodes."
        ),
        Question(
            id = 735,
            questionText = "What mechanism allows an operating system to simulate multiple processes executing concurrently on a single CPU core?",
            options = listOf("Time-Sharing / Multitasking", "Multiprocessing", "Spooling", "Paging"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Preemptive multitasking allocates CPU execution slices (quantums) across running threads to provide smooth concurrency."
        ),
        Question(
            id = 736,
            questionText = "What startup process initializes system hardware and loads the OS kernel into memory during boot?",
            options = listOf("Bootstrapping", "Spooling", "Swapping", "Defragmenting"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Bootstrapping is the automated execution chain where the BIOS/UEFI loads boot sector records to launch the operating system."
        ),
        Question(
            id = 737,
            questionText = "What file system format was introduced with modern enterprise editions of Microsoft Windows?",
            options = listOf("NTFS", "FAT32", "ext4", "FAT16"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "New Technology File System (NTFS) provides journaling, access control lists (ACLs), file compression, and encryption."
        ),
        Question(
            id = 738,
            questionText = "What condition occurs when two or more concurrent processes wait indefinitely for resources held by each other?",
            options = listOf("Deadlock", "Starvation", "Race Condition", "Paging Fault"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Deadlock happens when mutual exclusion, hold-and-wait, no-preemption, and circular wait conditions freeze execution."
        ),
        Question(
            id = 739,
            questionText = "What utility rearranges fragmented file clusters on a mechanical hard drive to improve contiguous read speeds?",
            options = listOf("Disk Defragmenter", "Disk Cleanup", "System Restore", "Registry Cleaner"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Defragmentation places fragmented file sectors into adjacent physical tracks, minimizing drive read-head movement."
        ),
        Question(
            id = 740,
            questionText = "Which operating system command displays the active IP configuration in Windows Command Prompt?",
            options = listOf("ipconfig", "ifconfig", "ping", "traceroute"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "'ipconfig' prints network interface subnet masks, gateway addresses, and DHCP assignments in Windows (Linux uses 'ifconfig' or 'ip addr')."
        )
    )
}
