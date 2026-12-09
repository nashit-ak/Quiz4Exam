package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 9: Database Systems & SQL Basics
 */
object ComputerLevel9 {
    const val TOPIC_EN = "Database Systems & SQL Basics"
    const val TOPIC_HI = "डेटाबेस सिस्टम एवं SQL"

    val questions: List<Question> = listOf(
        Question(
            id = 781,
            questionText = "What does DBMS stand for in data administration terminology?",
            options = listOf("Database Management System", "Digital Backup Managing Software", "Data Binary Module Setup", "Distributed Base Memory System"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A DBMS is system software that enables users to create, query, update, and manage structured databases."
        ),
        Question(
            id = 782,
            questionText = "In a relational database table, what is a single horizontal row representing an individual record called?",
            options = listOf("Tuple / Record", "Attribute", "Domain", "Relation"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "In relational models (RDBMS), a row is called a tuple or record, while a vertical column is called an attribute."
        ),
        Question(
            id = 783,
            questionText = "Which database key uniquely identifies each record in a relational database table?",
            options = listOf("Primary Key", "Foreign Key", "Candidate Key", "Alternate Key"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A Primary Key column contains unique values for every row and cannot contain null entries."
        ),
        Question(
            id = 784,
            questionText = "What field in an RDBMS table links to the Primary Key of another table to establish relationships?",
            options = listOf("Foreign Key", "Composite Key", "Surrogate Key", "Super Key"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A Foreign Key references the Primary Key of another table, maintaining referential integrity across related data."
        ),
        Question(
            id = 785,
            questionText = "What does SQL stand for in database architecture?",
            options = listOf("Structured Query Language", "Standard Quota Language", "Sequential Query Logic", "System Query Link"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "SQL is the standard ANSI domain-specific language used for managing data held in relational databases."
        ),
        Question(
            id = 786,
            questionText = "Which SQL command is used to retrieve data records from one or more database tables?",
            options = listOf("SELECT", "EXTRACT", "PULL", "FETCH"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "The SELECT statement retrieves specific data columns and rows from database tables based on query criteria."
        ),
        Question(
            id = 787,
            questionText = "Which SQL command removes all rows from a table while preserving the table structure in memory?",
            options = listOf("TRUNCATE", "DROP", "REMOVE", "CLEAR"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "TRUNCATE TABLE empties all record rows from a table rapidly, while DROP TABLE deletes the entire table schema."
        ),
        Question(
            id = 788,
            questionText = "Which SQL Data Definition Language (DDL) command alters existing table schemas and column definitions?",
            options = listOf("ALTER", "UPDATE", "MODIFY", "CHANGE"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "ALTER TABLE adds, drops, or modifies columns in an existing table structure (UPDATE is a DML command for modifying data values)."
        ),
        Question(
            id = 789,
            questionText = "In database transactions, what does the acronym ACID stand for?",
            options = listOf("Atomicity, Consistency, Isolation, Durability", "Accuracy, Control, Integrity, Data", "Automated, Concurrent, Indexed, Distributed", "Access, Security, Index, Delivery"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "ACID principles ensure reliable database transaction processing even during system failures."
        ),
        Question(
            id = 790,
            questionText = "Which SQL clause is used to filter records returned by an aggregate function like COUNT() or SUM()?",
            options = listOf("HAVING", "WHERE", "ORDER BY", "GROUP BY"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "The WHERE clause filters individual rows before grouping; the HAVING clause filters groups created by GROUP BY."
        )
    )
}
