package com.example.utamuapp

object CertificateProgrammesRepository {
    private val allProgrammes = listOf(
        ProgrammeDetails(
            id = "pgcai",
            title = "Postgraduate Certificate in Artificial Intelligence",
            description = "This programme is designed to equip legal professionals with the knowledge, practical skills, and ethical frameworks necessary to harness AI effectively and responsibly in legal practice.",
            duration = "4 months",
            tuition = "1,200,000 UGX",
            semesters = listOf(
                Semester("Program Structure", listOf(
                    Course("PGCAI 5101", "Foundations of AI and Law", 2),
                    Course("PGCAI 5102", "AI Applications in General Legal Drafting, Documents, Agreements, MoUs, and Letters", 2),
                    Course("PGCAI 5103", "AI Applications in Drafting Pleadings", 2),
                    Course("PGCAI 5104", "Predictive Analytics and Litigation Forecasting", 2),
                    Course("PGCAI 5105", "Case Management, Practice Operations, and Client Services", 2),
                    Course("PGCAI 5106", "AI Governance, Ethics, and Regulation", 2),
                    Course("PGCAI 5107", "Generative AI, Deepfakes, Fake Legal Precedents and Digital Evidence", 2),
                    Course("PGCAI 5108", "Capstone Project in AI and Law", 2)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgcdl",
            title = "Postgraduate Certificate in Digital Literacy",
            description = "The legal profession is increasingly shaped by digital transformation, with technology playing a central role in the way legal services are delivered, managed, and accessed.",
            duration = "4 months",
            tuition = "1,000,000 UGX",
            semesters = listOf(
                Semester("Program Structure", listOf(
                    Course("PGCDL 5101", "DIGITAL LITERACY FOUNDATIONS FOR LAWYERS", 2),
                    Course("PGCDL 5102", "PRODUCTIVITY TOOLS FOR LEGAL PRACTICE", 2),
                    Course("PGCDL 5103", "DIGITAL COMMUNICATION & COLLABORATION", 2),
                    Course("PGCDL 5104", "CYBERSECURITY IN LEGAL PRACTICE", 2),
                    Course("PGCDL 5105", "DIGITAL CONTENT CREATION & LEGAL ADVOCACY", 2),
                    Course("PGCDL 5106", "EMERGING DIGITAL TECHNOLOGIES FOR LEGAL PRACTICE", 2),
                    Course("PGCDL 5107", "CAPSTONE – DIGITAL LAW INNOVATION SHOWCASE", 4)
                ))
            )
        ),
        ProgrammeDetails(
            id = "clwd",
            title = "Certificate in Legal Writing and Drafting",
            description = "Legal writing is merely the language of the law, where the working language of the law, English, is used as a medium to communicate, transmit, record and inform readers and audiences of the law.",
            duration = "3 months",
            tuition = "500,000 UGX",
            semesters = listOf(
                Semester("Program Structure", listOf(
                    Course("CLWD 1100", "BASIC LEGAL RESEARCH", 2),
                    Course("CLWD 1101", "LANGUAGE AND STYLE", 2),
                    Course("CLWD 1102", "LEGAL WRITING AND EDITING", 2),
                    Course("CLWD 1103", "LETTER AND MEMORANDA WRITING", 2),
                    Course("CLWD 1104", "DRAFTING LEGAL OPINIONS", 2),
                    Course("CLWD 1105", "DRAFTING BETTER PLEADINGS", 2),
                    Course("CLWD 1106", "DRAFTING TRANSACTIONAL DOCUMENTS", 2),
                    Course("CLWD 1107", "LEGISLATIVE DRAFTING", 2)
                ))
            )
        ),
        ProgrammeDetails(
            id = "cal",
            title = "Certificate in Administrative Law",
            description = "The Certificate in Administrative Law is an administrative officers law course that targets administrative officers at all levels of central and local governments.",
            duration = "3 months",
            tuition = "500,000 UGX",
            semesters = listOf(
                Semester("Program Structure", listOf(
                    Course("CAL 1100", "Introduction to Law", 3),
                    Course("CAL 1101", "Administrative Authorities", 3),
                    Course("CAL 1102", "Constitutional Law", 3),
                    Course("CAL 1103", "Criminal Law and Procedure", 3),
                    Course("CAL 1104", "Civil Law and Procedure", 4)
                ))
            )
        ),
        ProgrammeDetails(
            id = "hec",
            title = "Higher Education Certificate",
            description = "Students who will successfully complete this Higher Education Certificate shall be enrolled on different programmes in Business, IT and social sciences.",
            duration = "1 year",
            tuition = "600,000 UGX per Semester",
            semesters = listOf(
                Semester("Year 1 Semester 1", listOf(
                    Course("HEC 1100", "Foundational Mathematics", 4),
                    Course("HEC 1101", "English Language", 4),
                    Course("CSC 1101", "Computer Applications and Systems", 3),
                    Course("BEC 1100", "Microeconomics I", 3),
                    Course("BBA 1106", "Communication Skills", 3)
                )),
                Semester("Year 1 Semester 2", listOf(
                    Course("HEC 1200", "Globalization", 4),
                    Course("HEC 1204", "Introduction to Development Studies", 4),
                    Course("HEC 1201", "Life Skills Education", 4),
                    Course("BEC 1202", "Macroeconomics I", 3),
                    Course("HEC 1202", "Foundation Statistics", 4),
                    Course("HEC 1203", "Business/Computing Project", 4)
                ))
            )
        )
    )

    fun getProgrammes(): List<ProgrammeDetails> {
        return allProgrammes
    }

    // In CertificateProgrammesRepository.kt

    fun getProgrammeById(id: String): ProgrammeDetails? {
        // This is the end of the line for searching.
        return allProgrammes.find { it.id == id }
    }

}
