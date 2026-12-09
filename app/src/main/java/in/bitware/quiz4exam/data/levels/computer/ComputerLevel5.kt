package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 5: MS Office & Productivity Software
 */
object ComputerLevel5 {
    const val TOPIC_EN = "MS Office & Productivity Software"
    const val TOPIC_HI = "एमएस ऑफिस एवं उत्पादकता सॉफ्टवेयर"

    val questions: List<Question> = listOf(
        Question(
            id = 741,
            questionText = "What is the default file extension for documents saved in Microsoft Word (2007 and newer)?",
            options = listOf(".docx", ".doc", ".txt", ".rtf"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Modern Office XML open formats append an 'x' to extensions, making Word documents save as .docx files."
        ),
        Question(
            id = 742,
            questionText = "Which keyboard shortcut executes the 'Undo' command across MS Office applications?",
            options = listOf("Ctrl + Z", "Ctrl + Y", "Ctrl + U", "Ctrl + X"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Ctrl + Z reverts the most recent action, while Ctrl + Y performs a Redo operation."
        ),
        Question(
            id = 743,
            questionText = "In Microsoft Excel, all formulas and functions must begin with which character?",
            options = listOf("=", "+", "@", "#"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "The equal sign (=) instructs Excel's engine to parse the cell contents as an active mathematical formula rather than static text."
        ),
        Question(
            id = 744,
            questionText = "What keyboard shortcut switches an active cell reference to an absolute reference (e.g., \$A\$1) in MS Excel?",
            options = listOf("F4", "F2", "F9", "F12"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Pressing F4 cycles through reference states: relative (A1), absolute (\$A\$1), and mixed (\$A1, A\$1)."
        ),
        Question(
            id = 745,
            questionText = "Which Excel function counts the number of numeric cells within an evaluated range?",
            options = listOf("COUNT()", "COUNTA()", "SUM()", "COUNTBLANK()"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "COUNT() tabulates cells containing valid numeric values, while COUNTA() counts all non-empty cells."
        ),
        Question(
            id = 746,
            questionText = "What is the intersection of a vertical column and a horizontal row in a spreadsheet called?",
            options = listOf("Cell", "Block", "Segment", "Coordinate"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A cell is the basic functional data container in a spreadsheet, identified by column-letter and row-number coordinates (e.g., C5)."
        ),
        Question(
            id = 747,
            questionText = "Which keyboard shortcut initiates a slideshow from the first slide in Microsoft PowerPoint?",
            options = listOf("F5", "Shift + F5", "Ctrl + F5", "F7"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "F5 starts slide presentations from Slide 1, while Shift + F5 launches the slideshow from the currently selected slide."
        ),
        Question(
            id = 748,
            questionText = "Which MS Word feature automates creating personalized letters, certificates, and address labels for a list of recipients?",
            options = listOf("Mail Merge", "Macro Scripting", "AutoCorrect", "Track Changes"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Mail Merge links a master template document to a tabular data source (like Excel or Access) to generate bulk customized output."
        ),
        Question(
            id = 749,
            questionText = "Which function key triggers Spell Check and Grammar review in Microsoft Office programs?",
            options = listOf("F7", "F1", "F3", "F11"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "F7 opens the Spelling & Grammar verification pane across Microsoft Word, Excel, and PowerPoint."
        ),
        Question(
            id = 750,
            questionText = "What keyboard shortcut inserts an active hyperlink into selected text in MS Office?",
            options = listOf("Ctrl + K", "Ctrl + H", "Ctrl + L", "Ctrl + P"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Ctrl + K opens the Insert Hyperlink dialog box to connect text to URLs or target files."
        )
    )
}
