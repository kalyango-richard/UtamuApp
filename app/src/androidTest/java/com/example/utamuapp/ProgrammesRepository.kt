package com.example.utamuapp

// This object acts as a database for our masters programmes.
object MastersProgrammesRepository {

    private val allProgrammes = listOf(
        ProgrammeDetails(
            id = "mba",
            title = "Master of Business Administration",
            description = "This programme is integrated with both ICT and Management courses aimed at producing graduates with strong knowledge in ICT and its application.",
            duration = "2 years",
            tuition = "1,700,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BBA 7101", "Enterprise Management", 3),
                    Course("BBA 7102", "Financial Accounting", 3),
                    Course("BBA 7104", "International Marketing", 3),
                    Course("BBA 7108", "Organizational Theory & Management", 3),
                    Course("BBA 7109", "Risk Management & Insurance", 3),
                    Course("RMS 7101", "Research Methods", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("BBA 7208", "International Financial Management", 3),
                    Course("BBA 7209", "Logistics & Distribution Management", 3),
                    Course("BBA 7211", "Operations Research", 3),
                    Course("BBA 7214", "Marketing Management", 3),
                    Course("HPP 7207", "Supply Chain Management", 3),
                    Course("CIS 7200", "Management Information Systems", 3)
                )),
                Semester("Year Two Semester One", listOf(
                    Course("BBA 8100", "Entrepreneurship Development", 3),
                    Course("RMS 8100", "Research Methodology Seminars", 3),
                    Course("HME 8100", "Consultancy Skills Development", 3),
                    Course("SLE 8102", "Legal & Ethical Issues", 3)
                )),
                Semester("Year Two Semester Two", listOf(
                    Course("RDS 8201", "Dissertation", 5)
                ))
            )
        ),
        ProgrammeDetails(
            id = "msc_comp",
            title = "Master of Science in Computing",
            description = "This programme aims at equipping students with advanced skills in computer security, mobile computing computer networks and information systems.",
            duration = "2 years",
            tuition = "1,700,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One, Semester One", listOf(
                    Course("CSC 7100", "Advanced Programming", 3),
                    Course("CSC 7107", "Contemporary Issues in Computing", 3),
                    Course("CSC 7101", "Information Security", 3),
                    Course("CRM 7100", "Research Methods", 3),
                    Course("CIS 7101", "IT Projects Planning & Management", 3)
                )),
                Semester("Year One, Semester Two", listOf(
                    Course("CIT 7201", "Electronic Commerce Technologies", 3),
                    Course("CIS 7207", "Systems Analysis & Design", 3),
                    Course("CIS 7203", "E-Services", 3)
                    // Note: Electives are complex to model simply, omitting for now
                )),
                Semester("Year Two, Semester One", listOf(
                    Course("SLE 8102", "Legal & Ethical Issues", 3),
                    Course("CIS 8101", "Interactive Technologies", 3)
                )),
                Semester("Year Two, Semester Two", listOf(
                    Course("RDS 8201", "Dissertation", 5),
                    Course("BBA 7202", "Financial Management", 3),
                    Course("BBA 7212", "Strategic Human Resource Management", 3)
                ))
            )
        ),
        // Add other masters programmes here in the same format
    )

    fun getProgrammes(): List<ProgrammeDetails> {
        return allProgrammes
    }

    fun getProgrammeById(id: String): ProgrammeDetails? {
        return allProgrammes.find { it.id == id }
    }
}

