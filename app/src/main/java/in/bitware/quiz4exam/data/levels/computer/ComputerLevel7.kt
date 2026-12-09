package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 7: Internet Protocols, Web & Email
 */
object ComputerLevel7 {
    const val TOPIC_EN = "Internet Protocols, Web & Email"
    const val TOPIC_HI = "इंटरनेट प्रोटोकॉल, वेब एवं ईमेल"

    val questions: List<Question> = listOf(
        Question(
            id = 761,
            questionText = "What protocol translates human-readable domain names (e.g., www.google.com) into numerical IP addresses?",
            options = listOf("DNS (Domain Name System)", "DHCP", "FTP", "SNMP"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "DNS functions as the directory of the Internet, mapping hostnames to their corresponding network IP addresses."
        ),
        Question(
            id = 762,
            questionText = "What protocol automatically assigns dynamic IP addresses, subnet masks, and default gateways to client devices?",
            options = listOf("DHCP", "DNS", "ARP", "ICMP"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Dynamic Host Configuration Protocol (DHCP) automates network device configuration from a centralized IP pool."
        ),
        Question(
            id = 763,
            questionText = "Which internet protocol is used to transmit hypertext web pages over secure, encrypted SSL/TLS connections?",
            options = listOf("HTTPS", "HTTP", "FTP", "Telnet"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Hypertext Transfer Protocol Secure (HTTPS) encrypts communication between the browser and web server, typically over TCP port 443."
        ),
        Question(
            id = 764,
            questionText = "Which protocol is used by email clients to send outgoing email messages across mail servers?",
            options = listOf("SMTP", "POP3", "IMAP", "HTTP"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Simple Mail Transfer Protocol (SMTP) handles outgoing mail routing and delivery between mail transfer agents (MTAs)."
        ),
        Question(
            id = 765,
            questionText = "What is the main operational difference between email protocols POP3 and IMAP?",
            options = listOf("IMAP keeps emails synchronized on the server, while POP3 downloads and removes them from the server", "POP3 supports SSL encryption while IMAP does not", "IMAP sends mail while POP3 receives mail", "POP3 runs faster over cellular links"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "IMAP keeps mail synced across multiple devices on the mail host; POP3 traditionally downloads messages to local storage and removes them from the server."
        ),
        Question(
            id = 766,
            questionText = "What does URL stand for in internet terminology?",
            options = listOf("Uniform Resource Locator", "Universal Routing Link", "Unified Resource Link", "Universal Reference Locator"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A URL specifies the unique web address and protocol used to retrieve an online resource."
        ),
        Question(
            id = 767,
            questionText = "In email composition, what does the 'BCC' field do?",
            options = listOf("Hides the recipient email addresses from all other recipients", "Sends an encrypted carbon copy", "Bounces duplicate messages", "Delivers messages with top priority"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Blind Carbon Copy (BCC) delivers copies of an email without exposing those recipients' addresses to the To or CC recipients."
        ),
        Question(
            id = 768,
            questionText = "What client-side software application is used to request, parse, render, and display HTML web pages?",
            options = listOf("Web Browser", "Search Engine", "Web Server", "Compiler"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Web browsers (e.g., Chrome, Edge, Firefox) fetch and interpret HTML, CSS, and JavaScript into interactive web pages."
        ),
        Question(
            id = 769,
            questionText = "What standard network diagnostic protocol generates 'Echo Requests' used by the 'ping' command?",
            options = listOf("ICMP", "IGMP", "ARP", "RARP"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Internet Control Message Protocol (ICMP) manages network error reporting and diagnostic echo requests."
        ),
        Question(
            id = 770,
            questionText = "Which protocol resolves a known 32-bit Logical IP Address into a physical hardware MAC address?",
            options = listOf("ARP (Address Resolution Protocol)", "RARP", "DHCP", "DNS"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "ARP broadcasts across the local network segment to find which physical MAC address owns a specified IP address."
        )
    )
}
