package com.example.utamuapp

// This object acts as a database for our masters programmes.
object MastersProgrammesRepository {

    private val allProgrammes = listOf(
        // NEWLY ADDED PROGRAMME
        ProgrammeDetails(
            id = "emba",
            title = "Executive Master of Business Administration",
            description = "The programme aims at equipping corporate level executives and managers with skills necessary to provide leadership, management and policy direction.",
            duration = "2 years",
            tuition = "1,700,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BBA 7107", "Organizational Change and Development", 3),
                    Course("BBA 7101", "Enterprise Management", 3),
                    Course("HPA 7102", "Public Financial Management", 3),
                    Course("HPA 7103", "Public Administration Theory & Practice", 3),
                    Course("BEC 7100", "Managerial Economics", 3),
                    Course("RMS 7101", "Research Methods", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("CIS 7200", "Management Information Systems", 3),
                    Course("BBA 7210", "Managerial Finance", 3),
                    Course("BBA 7213", "Strategic Management", 3),
                    Course("BBA 7214", "Marketing Management", 3),
                    Course("HPA 7202", "Public Policy Design and Management", 3),
                    Course("BBA 7212", "Strategic Human Resource Management", 3)
                )),
                Semester("Year Two Semester One", listOf(
                    Course("BBA 8100", "Entrepreneurship Development", 3),
                    Course("RMS 8100", "Research Methodology Seminars", 3),
                    Course("SLE 8102", "Legal and Ethical Issues", 3),
                    Course("HME 8100", "Consultancy Skills Development", 3)
                )),
                Semester("Year Two Semester Two", listOf(
                    Course("RDS 8201", "Dissertation", 5)
                ))
            )
        ),
        // EXISTING PROGRAMMES UPDATED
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
                    // Note: Electives can be added here if needed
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
        ProgrammeDetails(
            id = "mpam",
            title = "Master of Public Administration and Management",
            description = "The programme is designed to raise analysis of public management and to develop more efficient and resourceful public sector managers/administrators.",
            duration = "2 years",
            tuition = "1,700,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("RMS 7101", "Research Methods", 3),
                    Course("BBA 7111", "Institutional Governance & Leadership: Models, Theories & Concepts", 3),
                    Course("BBA 7112", "Institutional Policy, Planning, Design and Implementation", 3),
                    Course("HPA 7103", "Public Administration Theory & Practice", 3),
                    Course("BHR 7101", "Human Resource Planning & Development", 3),
                    Course("HME 7100", "Monitoring & Evaluation: Paradigms, Principles & Concepts", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("HPA 7209", "Corporate Governance & Decision Making", 3),
                    Course("CIS 7200", "Management Information Systems", 3),
                    Course("BBA 7213", "Strategic Management and Leadership", 3),
                    Course("HPA 7104", "Public Service Management", 3),
                    Course("HPM 7204", "Project Planning & Management", 3),
                    Course("BBA 7206", "Financial Management and Administration", 3)
                )),
                Semester("Year Two Semester One", listOf(
                    Course("SLE 8102", "Legal & Ethical Issues", 3),
                    Course("BBA 8100", "Entrepreneurship Development", 3),
                    Course("RMS 8100", "Research Methodology Seminars", 3),
                    Course("HME 8100", "Consulting Skills Development", 3)
                )),
                Semester("Year Two Semester Two", listOf(
                    Course("RDS 8201", "Dissertation", 5)
                ))
            )
        ),
        ProgrammeDetails(
            id = "m_me",
            title = "Masters in Monitoring and Evaluation",
            description = "The Masters in monitoring and evaluation is global and gives generally accepted knowledge and skills across different countries.",
            duration = "2 years",
            tuition = "1,700,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("HME 7100", "Monitoring and Evaluation: Paradigms, Theories, Concepts and Principles", 3),
                    Course("HME 7102", "Evaluation Capacity Development & Change", 3),
                    Course("HME 7103", "Evaluation of Development Policies, Programs & Projects", 3),
                    Course("HME 7104", "Designing, conducting and Managing Evaluations", 3),
                    Course("RMS 7101", "Research Methods", 3),
                    Course("HPM 7100", "Project Management Theory & Practice", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("HME 7200", "Results-Oriented Monitoring & Evaluation", 3),
                    Course("HME 7202", "Data Collection Methods in the field of Evaluation", 3),
                    Course("HME 7205", "Data Analysis Methods in the field of Evaluation", 3),
                    Course("HME 7203", "Communication Skills for Evaluation", 3)
                )),
                Semester("Year Two Semester One", listOf(
                    Course("BBA 8100", "Entrepreneurship Development", 3),
                    Course("RMS 8100", "Research Methodology Seminars", 3),
                    Course("SLE 8102", "Legal and Ethical Issues", 3),
                    Course("HME 8100", "Consultancy Skills Development", 3)
                )),
                Semester("Year Two Semester Two", listOf(
                    Course("RDS 8201", "Dissertation", 5)
                ))
            )
        ),
        ProgrammeDetails(
            id = "mis",
            title = "Master of Information Systems",
            description = "This programme is intended to develop professionals with theoretical and practical skills in the ICT sector.",
            duration = "2 years",
            tuition = "1,700,000 UGX per Semester",
            semesters = listOf(
                Semester("Year 1 Semester 1", listOf(
                    Course("CSC 7101", "Information Security", 3),
                    Course("CIS 7102", "Project & Organization Change Management", 3),
                    Course("CIS 7100", "Data Warehousing", 3),
                    Course("CIT 7104", "IT Strategic Planning & Management", 3),
                    Course("CRM 7100", "Research Methods", 3),
                    Course("CIT 7105", "XML & Web Services", 3)
                )),
                Semester("Year 1 Semester 2", listOf(
                    Course("CIS 7205", "Advanced Database Systems", 4),
                    Course("CIS 7207", "Systems Analysis & Design", 3),
                    Course("CIS 7201", "Modelling & Simulation", 4),
                    Course("CIS 7206", "Data Communication & Networking", 3),
                    Course("CIT 7201", "Electronic Commerce Technologies", 3)
                )),
                Semester("Year 2 Semester 1", listOf(
                    Course("CIS 8100", "Geographic Information Systems & Remote Sensing", 3),
                    Course("RMS 8100", "Research Methodology Seminars", 3),
                    Course("SLE 8102", "Legal & Ethical Issues", 3)
                )),
                Semester("Year 2 Semester 2", listOf(
                    Course("RDS 8201", "Dissertation", 5)
                ))
            )
        )
    )
    // Add this function to MastersProgrammesRepository.kt

    fun getProgrammes(): List<Programme> {
        return allProgrammes.map {
            Programme(
                id = it.id,
                title = it.title,
                description = it.description
            )
        }
    }

    // In MastersProgrammesRepository.kt

    fun getProgrammeById(id: String): ProgrammeDetails? {
        // 1. Search in this repository (Masters).
        val programme = allProgrammes.find { it.id == id }
        if (programme != null) {
            return programme
        }
        // 2. If not found, continue the search to the Diplomas repository.
        return DiplomaProgrammesRepository.getProgrammeById(id)
    }
}

