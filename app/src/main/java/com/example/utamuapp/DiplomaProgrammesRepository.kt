package com.example.utamuapp

object DiplomaProgrammesRepository {

    private val allProgrammes = listOf(
        ProgrammeDetails(
            id = "dpscm",
            title = "Diploma in Procurement and Supply Chain Management",
            description = "This programme is designed to offer professional training in various aspects of procurement and supply chain management.",
            duration = "2 years",
            tuition = "600,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year One Semester One", listOf(
                        Course("BEC 1100", "Microeconomics I", 3),
                        Course("BHR 1100", "Principles of Human Resource Management", 4),
                        Course("CSC 1101", "Computer Application and Systems", 3),
                        Course(
                            "BPS 1103",
                            "Fundamentals of Procurement and Supply Chain Management",
                            3
                        ),
                        Course("BBA 1106", "Communication Skills", 3)
                    )
                ),
                Semester(
                    "Year One Semester Two", listOf(
                        Course("BPS 1200", "Supply Chain Management Principles & Practices", 3),
                        Course("BPS 1201", "Inventory and Warehouse management", 3),
                        Course("RMS 2201", "Research Methods", 3),
                        Course("BPS 1203", "Principles of Resource Mobilisation", 3),
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("BEC 1202", "Macroeconomics I", 3)
                    )
                ),
                Semester(
                    "Year One: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year Two Semester One", listOf(
                        Course("BPS 2100", "International Procurement", 3),
                        Course("BPS 2101", "Logistics Management", 3),
                        Course("BPS 2102", "Supply Chain Records Management", 3),
                        Course("BPS 2103", "Procurement & Supplies Law", 4),
                        Course("BBA 2103", "Financial Management", 3)
                    )
                ),
                Semester(
                    "Year Two Semester Two", listOf(
                        Course("BPS 2200", "E-Procurement Applications", 4),
                        Course("BPS 1202", "Risk Management in Supply Chains", 3),
                        Course("BBA 2201", "Entrepreneurship Development", 4),
                        Course("DPR 2201", "Diploma Project (Research Paper)", 4),
                        Course("BPS 2201", "Procurement Audits and Investigations", 4),
                        Course("BPS 2202", "Managing supply chain Relationships", 4),
                        Course("BPS 2203", "Procurement Business Negotiation & Asset Disposal", 4)
                    )
                )
            )
        ),
        ProgrammeDetails(
            id = "dppm",
            title = "Diploma in Project Planning and Management",
            description = "Deals with all aspects of a project from its inception to the closure and enables learners to carry engage in successful planning, development and delivery of projects.",
            duration = "2 years",
            tuition = "600,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year One Semester One", listOf(
                        Course("HPP 1100", "Introduction to Project Management", 3),
                        Course("BBA 1104", "Principles and practices of management", 4),
                        Course("BBA 1105", "Fundamentals of Business Accounting", 3),
                        Course("BHR 1100", "Principles of Human Resource Management", 4),
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("HPM 1100", "Supply Chain Management", 3)
                    )
                ),
                Semester(
                    "Year One Semester Two", listOf(
                        Course("HPP 1203", "Planning & Managing Development", 3),
                        Course("HPP 1202", "Communication in Project Management", 3),
                        Course("HPP 1200", "Project Management Implementation", 3),
                        Course("RMS 2201", "Research Methods", 3),
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("HPP 3200", "Project Resource Mobilization and Management", 4)
                    )
                ),
                Semester(
                    "Year 1: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year Two Semester One", listOf(
                        Course("HPA 2102", "NGO Management & Administration", 4),
                        Course("HPA 2103", "Public Infrastructure Planning & Management", 3),
                        Course("HMJ 2104", "Reading and Critical Writing", 3),
                        Course("BBA 3101", "Strategic Management", 3),
                        Course("BBA 1102", "Introduction to Financial Management", 4),
                        Course("HME 2103", "Project Monitoring and Evaluation", 3)
                    )
                ),
                Semester(
                    "Year Two Semester Two", listOf(
                        Course("HPA 2202", "Gender & Development", 3),
                        Course("BBA 3200", "Organizational Change & Development", 4),
                        Course("HPA 2207", "Rural Development Administration", 3),
                        Course("BBA 2201", "Entrepreneurship Development", 4),
                        Course("DPR 2201", "Diploma Project", 4)
                    )
                )
            )
        ),
        ProgrammeDetails(
            id = "dba",
            title = "Diploma in Business Administration",
            description = "Aims at providing students with knowledge and skills necessary for effective performance in the role of Business Manager.",
            duration = "2 years",
            tuition = "600,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year One Semester One", listOf(
                        Course("BAF 1100", "Fundamentals of Accounting I", 4),
                        Course("BBA 1104", "Principles and Practices of Management", 4),
                        Course("BBA 1106", "Communication Skills", 3),
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("BEC 1100", "Microeconomics I", 3),
                        Course("BBA 1103", "Introduction to Business Administration", 3)
                    )
                ),
                Semester(
                    "Year One Semester Two", listOf(
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("BBA 2203", "Taxation & Tax Management", 4),
                        Course("BBA 2207", "Money and Banking", 3),
                        Course("BEC 1204", "Macroeconomics I", 3),
                        Course("RMS 2201", "Research Methods", 3),
                        Course("QMT 1200", "Quantitative Methods I", 3)
                    )
                ),
                Semester(
                    "Year One: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year Two Semester One", listOf(
                        Course("BBA 2104", "Business Statistics", 4),
                        Course("BBA 2106", "Business Financial Management", 4),
                        Course("BBA 2109", "Intermediate Accounting", 4),
                        Course("BBA 3101", "Strategic Management", 3),
                        Course("BHR 1100", "Principles of Human Resource Management", 4),
                        Course("LWS 2107", "Business Law", 4)
                    )
                ),
                Semester(
                    "Year Two Semester Two", listOf(
                        Course("BAF 3212", "Auditing and Investigations", 4),
                        Course("BBA 2201", "Entrepreneurship Development", 4),
                        Course("BBA 3202", "Ethics and Governance", 3),
                        Course("BBA 3203", "Production and Operations Management", 3),
                        Course("DPR 2201", "Diploma Project", 4)
                    )
                )
            )
        ),
        ProgrammeDetails(
            id = "dc",
            title = "Diploma in Computing",
            description = "Aims at producing high quality graduates that will be used to manage, maintain, trouble shoot, upgrade and tune computer systems.",
            duration = "2 years",
            tuition = "700,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("BBA 1104", "Principles and Practices of Management", 4),
                        Course("BBA 1106", "Communication Skills", 3),
                        Course("CIT 1100", "Internet Technologies & Website Design", 4),
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("MMT 1104", "Mathematics for Computing", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("CIS 1200", "ICT in Organizations", 3),
                        Course("CIS 1201", "Management Information Systems", 3),
                        Course("CSC 1202", "Computer Architecture", 3),
                        Course("CSC 1207", "Principles of Programming", 3),
                        Course("CSC 1206", "Hardware Maintenance & Repair", 4),
                        Course("CNW 1201", "Networking & Cabling I", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("BBA 2108", "Entrepreneurship Theory & Principles", 3),
                        Course("CIS 2101", "Databases Management Systems", 4),
                        Course("CSC 2102", "Object Oriented Programming", 4),
                        Course("CSE 2102", "Software Development Principles", 4),
                        Course("CSE 2103", "Survey of Operating Systems", 4)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("CSC 2200", "Event Driven Programming", 4),
                        Course("CIT 3200", "System Administration", 4),
                        Course("CNW 2200", "Networking & Cabling II", 3),
                        Course("CRM 2201", "Research Methods", 3)
                    )
                ),
                Semester("Year 2: Recess Term", listOf(Course("DPR 2201", "Diploma Project", 4)))
            )
        )
    )
    // Add this function to DiplomaProgrammesRepository.kt

    fun getProgrammes(): List<Programme> {
        return allProgrammes.map {
            Programme(            id = it.id,
                title = it.title,
                description = it.description
            )
        }
    }

    // In DiplomaProgrammesRepository.kt

    // In DiplomaProgrammesRepository.kt

    fun getProgrammeById(id: String): ProgrammeDetails? {
        // 1. Search in this repository (Diplomas).
        val programme = allProgrammes.find { it.id == id }
        if (programme != null) {
            return programme
        }
        // 2. If not found, continue the search to the Postgraduate Diploma repository.
        return PostgraduateDiplomaProgrammesRepository.getProgrammeById(id)
    }
}



