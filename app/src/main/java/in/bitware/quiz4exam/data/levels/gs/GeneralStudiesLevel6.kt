package `in`.bitware.quiz4exam.data.levels.gs

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 6: General Science - Physics
 */
object GeneralStudiesLevel6 {
    const val TOPIC_EN = "General Science - Physics"
    const val TOPIC_HI = "सामान्य विज्ञान - भौतिक विज्ञान"

    val questionsEn: List<Question> = listOf(
        Question(
            id = 251,
            questionText = "What is the SI unit of electric current?",
            options = listOf("Volt", "Ampere", "Ohm", "Watt"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The Ampere (A) is the base SI unit used to quantify the flow rate of electric charge in a conductor."
        ),
        Question(
            id = 252,
            questionText = "What is the rate of acceleration due to gravity (g) near the surface of Earth?",
            options = listOf("8.9 m/s²", "9.8 m/s²", "10.5 m/s²", "11.2 m/s²"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "The standard average value of acceleration due to gravity near the Earth's surface is approximately 9.8 m/s² (or 32.2 ft/s²)."
        ),
        Question(
            id = 253,
            questionText = "The phenomenon of total internal reflection is the operating principle behind which technology?",
            options = listOf("Optical Fibre", "Microscope Lenses", "LED Bulbs", "Radar Antennas"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "Optical fibers transmit light signals over long distances with minimal loss through continuous total internal reflection inside the glass core."
        ),
        Question(
            id = 254,
            questionText = "A concave lens always forms what type of image?",
            options = listOf("Virtual and erect", "Real and inverted", "Real and magnified", "Inverted and enlarged"),
            correctOptionIndex = 0,
            category = "General Studies",
            explanation = "A diverging (concave) lens always diverges refracted rays, producing a virtual, erect, and diminished image in front of the lens."
        ),
        Question(
            id = 255,
            questionText = "Which color of visible white light has the highest frequency and shortest wavelength?",
            options = listOf("Red", "Violet", "Green", "Yellow"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "In the visible spectrum (VIBGYOR), violet light possesses the highest frequency and shortest wavelength (~400 nm), whereas red has the longest (~700 nm)."
        ),
        Question(
            id = 256,
            questionText = "Sound waves cannot travel through which of the following media?",
            options = listOf("Water", "Steel", "Air", "Vacuum"),
            correctOptionIndex = 3,
            category = "General Studies",
            explanation = "Sound is a mechanical longitudinal wave that requires a material physical medium to propagate; it cannot travel through a vacuum."
        ),
        Question(
            id = 257,
            questionText = "Newton's First Law of Motion is also commonly known as the:",
            options = listOf("Law of Force", "Law of Inertia", "Law of Momentum", "Law of Action-Reaction"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Newton's First Law states that an object remains at rest or in uniform straight motion unless acted upon by an external net force (the property of inertia)."
        ),
        Question(
            id = 258,
            questionText = "What device is used to measure electric potential difference between two points in a circuit?",
            options = listOf("Ammeter", "Voltmeter", "Galvanometer", "Rheostat"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "A voltmeter is connected in parallel with a circuit element to measure the electric potential difference (voltage) across it."
        ),
        Question(
            id = 259,
            questionText = "The escape velocity required for an object to break free from Earth's gravitational pull is approximately:",
            options = listOf("7.9 km/s", "9.8 km/s", "11.2 km/s", "15.0 km/s"),
            correctOptionIndex = 2,
            category = "General Studies",
            explanation = "Earth's gravitational escape velocity at the surface is roughly 11.2 km/s (approx. 40,320 km/h)."
        ),
        Question(
            id = 260,
            questionText = "Which physical principle explains why a hydraulic lift or hydraulic brake system functions?",
            options = listOf("Archimedes' Principle", "Pascal's Law", "Bernoulli's Principle", "Boyle's Law"),
            correctOptionIndex = 1,
            category = "General Studies",
            explanation = "Pascal's Law states that pressure applied to an enclosed fluid is transmitted undiminished in all directions to all portions of the fluid and container walls."
        )
    )

    val questionsHi: List<Question> = listOf(
        Question(
            id = 251,
            questionText = "विद्युत धारा (Electric Current) का SI मात्रक क्या है?",
            options = listOf("वोल्ट", "एम्पीयर (Ampere)", "ओम", "वाट"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "एम्पीयर (A) किसी चालक में विद्युत आवेश के प्रवाह की दर को मापने का मूल SI मात्रक है।"
        ),
        Question(
            id = 252,
            questionText = "पृथ्वी की सतह के निकट गुरुत्वीय त्वरण (g) का मान क्या है?",
            options = listOf("8.9 m/s²", "9.8 m/s²", "10.5 m/s²", "11.2 m/s²"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "पृथ्वी की सतह पर गुरुत्वाकर्षण के कारण त्वरण का मानक औसत मान लगभग 9.8 m/s² होता है।"
        ),
        Question(
            id = 253,
            questionText = "पूर्ण आंतरिक परावर्तन (Total Internal Reflection) किस तकनीक का कार्य सिद्धांत है?",
            options = listOf("ऑप्टिकल फाइबर (प्रकाशीय तंतु)", "माइक्रोस्कोप लेंस", "एलईडी बल्ब", "रडार एंटीना"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "ऑप्टिकल फाइबर कोर के अंदर प्रकाश तरंगों के पूर्ण आंतरिक परावर्तन के माध्यम से डेटा को न्यूनतम हानि के साथ संचरित करता है।"
        ),
        Question(
            id = 254,
            questionText = "अवतल लेंस (Concave Lens) द्वारा सदैव किस प्रकार का प्रतिबिंब बनता है?",
            options = listOf("आभासी और सीधा", "वास्तविक और उल्टा", "वास्तविक और बड़ा", "उल्टा और आवर्धित"),
            correctOptionIndex = 0,
            category = "सामान्य अध्ययन",
            explanation = "अपसारी (अवतल) लेंस अपवर्तित किरणों को फैलाता है, जिससे सदैव आभासी, सीधा और छोटा प्रतिबिंब बनता है।"
        ),
        Question(
            id = 255,
            questionText = "दृश्य प्रकाश के किस रंग की आवृत्ति सर्वाधिक और तरंगदैर्ध्य सबसे कम होती है?",
            options = listOf("लाल", "बैंगनी (Violet)", "हरा", "पीला"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "दृश्य स्पेक्ट्रम (VIBGYOR) में बैंगनी प्रकाश की आवृत्ति सबसे अधिक (~400 nm तरंगदैर्ध्य) होती है, जबकि लाल प्रकाश की तरंगदैर्ध्य सबसे लंबी होती है।"
        ),
        Question(
            id = 256,
            questionText = "ध्वनि तरंगें निम्नलिखित में से किस माध्यम में यात्रा नहीं कर सकती हैं?",
            options = listOf("जल", "इस्पात (स्टील)", "वायु", "निर्वात (Vacuum)"),
            correctOptionIndex = 3,
            category = "सामान्य अध्ययन",
            explanation = "ध्वनि एक यांत्रिक अनुदैर्ध्य तरंग है जिसे संचरण के लिए भौतिक माध्यम की आवश्यकता होती है; यह निर्वात में नहीं चल सकती।"
        ),
        Question(
            id = 257,
            questionText = "न्यूटन के गति के प्रथम नियम को सामान्यतः किस नाम से भी जाना जाता है?",
            options = listOf("बल का नियम", "जड़त्व का नियम (Law of Inertia)", "संवेग का नियम", "क्रिया-प्रतिक्रिया का नियम"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "न्यूटन का पहला नियम कहता है कि कोई वस्तु तब तक अपनी विराम या गति की अवस्था में रहती है जब तक उस पर बाह्य बल न लगाया जाए (जड़त्व का गुण)।"
        ),
        Question(
            id = 258,
            questionText = "परिपथ में किन्हीं दो बिंदुओं के बीच विद्युत विभवांतर मापने के लिए किस उपकरण का उपयोग किया जाता है?",
            options = listOf("अमीटर", "वोल्टमीटर (Voltmeter)", "गैल्वेनोमीटर", "रियोस्टेट"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "वोल्टमीटर को विभवांतर मापने के लिए परिपथ के समानांतर क्रम (Parallel) में जोड़ा जाता है।"
        ),
        Question(
            id = 259,
            questionText = "पृथ्वी के गुरुत्वाकर्षण खिंचाव से मुक्त होने के लिए किसी वस्तु का पलायन वेग (Escape Velocity) लगभग कितना होना चाहिए?",
            options = listOf("7.9 km/s", "9.8 km/s", "11.2 km/s", "15.0 km/s"),
            correctOptionIndex = 2,
            category = "सामान्य अध्ययन",
            explanation = "पृथ्वी की सतह पर पलायन वेग लगभग 11.2 किमी/सेकंड (लगभग 40,320 किमी/घंटा) होता है।"
        ),
        Question(
            id = 260,
            questionText = "कौन सा भौतिक सिद्धांत बताता है कि हाइड्रोलिक लिफ्ट या हाइड्रोलिक ब्रेक प्रणाली कैसे कार्य करती है?",
            options = listOf("आर्किमिडीज का सिद्धांत", "पास्कल का नियम (Pascal's Law)", "बरनौली का सिद्धांत", "बॉयल का नियम"),
            correctOptionIndex = 1,
            category = "सामान्य अध्ययन",
            explanation = "पास्कल का नियम कहता है कि किसी बंद तरल पर लगाया गया दाब सभी दिशाओं में समान रूप से संचरित होता है।"
        )
    )
}
