package `in`.bitware.quiz4exam.data.levels.computer

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 6: Networking Concepts & Topologies
 */
object ComputerLevel6 {
    const val TOPIC_EN = "Networking Concepts & Topologies"
    const val TOPIC_HI = "नेटवर्किंग अवधारणाएं एवं टोपोलॉजी"

    val questions: List<Question> = listOf(
        Question(
            id = 751,
            questionText = "How many functional layers make up the Open Systems Interconnection (OSI) reference model?",
            options = listOf("7 Layers", "4 Layers", "5 Layers", "6 Layers"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "The 7 OSI layers are: 1. Physical, 2. Data Link, 3. Network, 4. Transport, 5. Session, 6. Presentation, and 7. Application."
        ),
        Question(
            id = 752,
            questionText = "What hardware networking device forwards data packets between separate computer networks using IP addresses?",
            options = listOf("Router", "Switch", "Hub", "Repeater"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Routers operate at Layer 3 (Network Layer) of the OSI model, using routing tables to route packets across subnets."
        ),
        Question(
            id = 753,
            questionText = "Which network topology connects all client nodes directly to a central networking device like a switch?",
            options = listOf("Star Topology", "Bus Topology", "Ring Topology", "Mesh Topology"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "In a star topology, each computer connects to a central switch or hub; failure of a single cable does not bring down the entire network."
        ),
        Question(
            id = 754,
            questionText = "In which topology does each network node connect to every other node, providing maximum fault tolerance?",
            options = listOf("Mesh Topology", "Star Topology", "Tree Topology", "Bus Topology"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Full mesh topologies connect all node pairs, offering alternative routing paths if any single link fails."
        ),
        Question(
            id = 755,
            questionText = "What is the primary difference between a network Hub and a network Switch?",
            options = listOf("A Hub broadcasts to all ports, while a Switch forwards frames to specific MAC addresses", "A Hub is Layer 3 while a Switch is Layer 1", "A Hub operates faster than a Switch", "A Switch lacks power supplies"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Hubs are Layer 1 repeaters that retransmit incoming frames to every port, whereas Switches learn MAC addresses to filter and direct unicast traffic."
        ),
        Question(
            id = 756,
            questionText = "What is the physical layer hardware address burned into every network interface card (NIC) called?",
            options = listOf("MAC Address", "IP Address", "Port Number", "Host Identifier"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "A Media Access Control (MAC) address is a permanent 48-bit hex address (e.g., 00:1A:2B:3C:4D:5E) burned into the NIC."
        ),
        Question(
            id = 757,
            questionText = "How many bits comprise a standard IPv4 (Internet Protocol Version 4) address?",
            options = listOf("32 bits", "64 bits", "128 bits", "16 bits"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "An IPv4 address is a 32-bit binary number expressed as four decimal octets separated by dots (e.g., 192.168.1.1)."
        ),
        Question(
            id = 758,
            questionText = "How many bits make up an IPv6 (Internet Protocol Version 6) address?",
            options = listOf("128 bits", "64 bits", "32 bits", "256 bits"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "IPv6 uses 128-bit addresses written in hexadecimal notation to expand the global address pool beyond IPv4 limits."
        ),
        Question(
            id = 759,
            questionText = "What network category spans a broad geographic scale across states or international boundaries?",
            options = listOf("WAN (Wide Area Network)", "LAN (Local Area Network)", "PAN (Personal Area Network)", "MAN (Metropolitan Area Network)"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "WANs connect multiple local area networks across cities, countries, or continents; the Internet is the largest example of a WAN."
        ),
        Question(
            id = 760,
            questionText = "Which transmission medium transfers data via pulses of light through thin silica glass strands?",
            options = listOf("Fiber-Optic Cable", "Coaxial Cable", "Shielded Twisted Pair", "Unshielded Twisted Pair"),
            correctOptionIndex = 0,
            category = "Computer Knowledge",
            explanation = "Optical fibers guide modulated light pulses using total internal reflection, providing high bandwidth and immunity to electromagnetic interference."
        )
    )
}
