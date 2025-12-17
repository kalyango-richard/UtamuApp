
package com.example.utamuapp

object PostgraduateDiplomaProgrammesRepository {

    private val allProgrammes = listOf(
        ProgrammeDetails(
            id = "pgdc",
            title = "PGD in Computing",
            description = "This programme intends to provide theoretical and hands on skills in computing to support learners’ initial careers.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("CRM 7100", "Research Methods", 3),
                    Course("CSC 7103", "Principles of Computer Networking", 3),
                    Course("CSC 7104", "Principles of Information & Communication Technologies", 4),
                    Course("CSC 7105", "Advanced Programming Principles", 4),
                    Course("CSC 7106", "Computer Hardware & Hardware Troubleshooting", 3)
                )),
                Semester("Year one Semester Two", listOf(
                    Course("CIT 7200", "Systems Administration", 4),
                    Course("CSC 7200", "Mobile Applications Development", 3),
                    Course("CIS 7201", "Modeling & Simulation", 4),
                    Course("CIS 7205", "Advanced Database Systems", 4),
                    Course("CIS 7207", "Systems Analysis & Design", 3)
                )),
                Semester("Recess Term", listOf(
                    Course("HPM 7100", "Project Management Theory & Practice", 3),
                    Course("PDP 7201", "Project", 5)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdis",
            title = "PGD in Information Systems",
            description = "The programme focuses on information management, strategic management, business information systems, systems modeling and information systems technology among others disciplines.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year I Semester I", listOf(
                    Course("CSC 7101", "Information Security", 3),
                    Course("CIS 7102", "Project & Organization Change Management", 3),
                    Course("CIS 7100", "Data Warehousing", 3),
                    Course("CIT 7104", "IT Strategic Planning & Management", 3),
                    Course("CRM 7100", "Research Methods", 3),
                    Course("CIT 7105", "XML & Web Services", 3)
                )),
                Semester("Year I Semester II", listOf(
                    Course("CIS 7205", "Advanced Database Systems", 4),
                    Course("CIS 7207", "Systems Analysis & Design", 3),
                    Course("CIS 7201", "Modelling & Simulation", 4),
                    Course("CIS 7206", "Data Communication & Networking", 3),
                    Course("CIT 7201", "Electronic Commerce Technologies", 3)
                )),
                Semester("YEAR 1 RECESS TERM", listOf(
                    Course("PDP 7201", "Project", 5),
                    Course("HPM 7100", "Project Management Theory & Practice", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdit",
            title = "PGD in Information Technology",
            description = "This programme is aimed at equipping students with necessary skills through engaging them in rigorous intellectual analysis, critique and problem solving.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("YEAR I SEMESTER I", listOf(
                    Course("CSC 7101", "Information Security", 3),
                    Course("CIS 7102", "Project & Organization Change Management", 3),
                    Course("CIT 7103", "Contemporary Issues in Information Technology", 3),
                    Course("CIT 7104", "IT Strategic Planning & Management", 3),
                    Course("CRM 7100", "Research Methods", 3)
                )),
                Semester("YEAR I SEMESTER II", listOf(
                    Course("CIS 7205", "Advanced Database Systems", 4),
                    Course("CIS 7207", "Systems Analysis & Design", 3),
                    Course("CIT 7201", "Electronic Commerce Technologies", 3),
                    Course("CIT 7202", "Audit & Security Assurance Principles", 3),
                    Course("CIT 7203", "Web Design & Usability", 3)
                )),
                Semester("YEAR 1 RECESS TERM", listOf(
                    Course("HPM 7100", "Project Management Theory & Practice", 3),
                    Course("PDP 7201", "Project", 5)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdogm",
            title = "PGD in Oil Governance and Management",
            description = "The programme has been carefully designed to produce a crop of top managers and leaders with a wide range of knowledge, skills and competencies to steer the Oil & Gas sector.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BOG 7100", "Foundations of Oil and Gas Industry", 3),
                    Course("BOG 7102", "Oil and Gas Governance Frameworks", 3),
                    Course("BHR 7100", "Human Resource Management Theory & Practice", 3),
                    Course("BOG 7103", "Petroleum Policy and Economics", 3),
                    Course("HPA 7102", "Public Financial Management", 3),
                    Course("RMS 7100", "Research Methods", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("BOG 7204", "Oil and Gas Supply Chain Management", 3),
                    Course("BOG 7200", "Comparative management of oil & gas", 3),
                    Course("BOG 7203", "ICT Application in Oil & Gas Management", 3),
                    Course("HPM 7201", "Infrastructure Planning and Management", 3),
                    Course("HPA 7202", "Public Policy Design and Management", 3),
                    Course("HPA 7209", "Corporate Governance and Decision Making", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdpp",
            title = "PGD in Public Procurement",
            description = "The overall aim of this programme is to meet the needs of current and future procurement personnel in a changing environment but demanding a high degree of professionalism.",
            duration = "1 Year",
            tuition = "1,400,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("HPP 7100", "Principles of Public Procurement", 3),
                    Course("HPA 7100", "Society, Government & Politics in Africa", 3),
                    Course("HPA 7102", "Public Financial Management", 3),
                    Course("HPA 7103", "Public Administration Theory & Practice", 3),
                    Course("HPM 7100", "Project Management Theory & Practice", 3),
                    Course("RMS 7101", "Research Methods", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("HPP 7201", "Comparative Public Procurement Systems", 3),
                    Course("SLW 7201", "Ethics & Public Procurement Law", 3),
                    Course("HPP 7203", "Government Contracting Management", 3),
                    Course("HPP 7204", "Public Procurement Stakeholder Governance", 3),
                    Course("HPP 7205", "Project Procurement & Development", 3),
                    Course("HPP 7206", "Public Procurement Information Systems", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdhrmd",
            title = "PGD in Human Resource Management and Development",
            description = "This programme is intended to produce human resource professionals with the ability to lead people, lead business, and lead change by transforming human capital into opportunities.",
            duration = "1 Year",
            tuition = "1,400,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BHR 7100", "Human Resource Management Theory and Practice", 3),
                    Course("BHR 7101", "Human Resource Planning and Development", 3),
                    Course("BEC 7100", "Managerial Economics", 3),
                    Course("BBA 7106", "Organization Theory and Management", 3),
                    Course("BBA 7107", "Organizational Change and Development", 3),
                    Course("RMS 7101", "Research Methods", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("BHR 7200", "Training of Trainers", 3),
                    Course("BHR 7206", "Talent Management", 3),
                    Course("BHR 7201", "Communication Skills for HR professional", 3),
                    Course("BHR 7202", "Human Resource Information systems", 3),
                    Course("BHR 7203", "Compensation and Benefits Administration", 3),
                    Course("BBA 7200", "Accounting and Finance for Managers", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdppm",
            title = "PGD in Project Planning and Management",
            description = "The programme is recognized as the most appropriate form of management for the new generation of managers who are asked to handle multi-disciplinary projects in a rapidly changing business environment.",
            duration = "1 Year",
            tuition = "Not specified",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BBA 7106", "Organization Theory and Management", 3),
                    Course("BBA 7101", "Enterprise Management", 3),
                    Course("BBA 7105", "Managerial Accounting", 3),
                    Course("BBA 7110", "Total Quality Management", 3),
                    Course("RMS 7100", "Research Methods", 3),
                    Course("HPM 7101", "Project Leadership and Decision Making", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("HPM 7201", "Infrastructure Planning and Management", 3),
                    Course("HPM 7206", "Project Implementation Analysis & Management", 3),
                    Course("HPM 7203", "Risk Management in Projects and Programmes", 3),
                    Course("BBA 7202", "Financial Management", 3),
                    Course("HPP 7208", "Project Procurement Management", 3),
                    Course("BHR 7205", "Project Human Resource Management", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdme",
            title = "PGD in Monitoring and Evaluation",
            description = "The PGD in Monitoring and Evaluation is one-year course covering the basic paradigms, principles, concepts, approaches and methods used in M&E.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("HME 7100", "M&E: Paradigms, Theories, Concepts and Principles", 3),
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
                    Course("HME 7203", "Communication Skills for Evaluation", 3),
                    Course("HME 7201", "Project & Programme Evaluation Information Systems (Elective)", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdpa",
            title = "PGD in Public Administration",
            description = "This programme is blended with models and concepts from social sciences disciplines to raise more efficient and resourceful public managers/administrators.",
            duration = "1 Year",
            tuition = "1,400,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("HPA 7102", "Public Financial Management", 3),
                    Course("BHR 7101", "Human Resource Planning & Development", 3),
                    Course("RMS 7101", "Research Methods", 3),
                    Course("HPA 7103", "Public Administration Theory & Practice", 3),
                    Course("HME 7100", "M&E: Paradigms, Principles & Concepts", 3),
                    Course("HPA 7104", "Public Service Management", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("LWS 7200", "Administrative Law and Public Policy", 3),
                    Course("HPA 7209", "Corporate Governance & Decision Making", 3),
                    Course("HPA 7205", "Comparative Public Administration", 3),
                    Course("HPA 7206", "Decentralization & Local Governance", 3),
                    Course("HPP 7200", "Public Procurement Management & Administration", 3),
                    Course("HPA 7202", "Public Policy Design & Management", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdfm",
            title = "PGD in Financial Management",
            description = "This programme is designed to provide the knowledge and skills needed to become an effective financial leader and manager in any reputable organization.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BBA 7106", "Organization Theory and Management", 3),
                    Course("BBA 7101", "Enterprise Management", 3),
                    Course("BBA 7105", "Managerial Accounting", 3),
                    Course("BBA 7110", "Total Quality Management", 3),
                    Course("RMS 7101", "Research Methods", 3),
                    Course("BEC 7100", "Managerial Economics", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("CIS 7200", "Management Information Systems", 3),
                    Course("HPA 7209", "Corporate Governance and Decision Making", 3),
                    Course("BBA 7210", "Managerial Finance", 3),
                    Course("BBA 7208", "International Financial Management", 3),
                    Course("BBA 7207", "Financial Reporting", 3),
                    Course("BBA 7212", "Strategic Human Resource Management", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdigl",
            title = "PGD in Institutional Governance and Leadership",
            description = "The programme has the objective to enhance students’ theoretical, conceptual and practical understanding of responsible government, good governance and effective leadership.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("RMS 7101", "Research Methods", 3),
                    Course("BBA 7111", "Institutional Governance & Leadership: Models, Theories & Concepts", 3),
                    Course("BBA 7112", "Institutional Policy, Planning, Design and Implementation", 3),
                    Course("HPA 7103", "Public Administration Theory & Practice", 3),
                    Course("BHR 7101", "Human Resource Planning & Development", 3),
                    Course("HME 7100", "M&E: Paradigms, Principles & Concepts", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("HPA 7209", "Corporate Governance & Decision Making", 3),
                    Course("CIS 7200", "Management Information Systems", 3),
                    Course("BBA 7213", "Strategic Management and Leadership", 3),
                    Course("HPA 7104", "Public Service Management", 3),
                    Course("HPM 7204", "Project Planning & Management", 3),
                    Course("BBA 7206", "Financial Management and Administration", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdiml",
            title = "PGD in Institutional Management and Leadership",
            description = "The broad goal of the program is to provide students with the theoretical and practical foundations in content and competencies that will support their development as effective managers and organizational leaders in different contexts.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BBA 7101", "Enterprise Management", 3),
                    Course("BBA 7105", "Managerial Accounting", 3),
                    Course("BBA 7106", "Organization Theory and Management", 3),
                    Course("BBA 7110", "Total Quality Management", 3),
                    Course("BEC 7100", "Managerial Economics", 3),
                    Course("RMS 7101", "Research Methods", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("BBA 7212", "Strategic Human Resource Management", 3),
                    Course("BBA 7213", "Strategic Management", 3),
                    Course("HPA 7209", "Corporate Governance & Decision Making", 3),
                    Course("CIS 7200", "Management Information Systems", 3),
                    Course("HPP 7200", "Public Procurement Management & Administration", 3),
                    Course("HME 7200", "Education Measurement & Evaluation", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdaf",
            title = "PGD in Accounting and Finance",
            description = "The broad goal of the program is to provide students with the theoretical and practical foundations in content and competencies that will support their development as effective managers and organizational leaders in different contexts.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("BBA 7101", "Enterprise Management", 3),
                    Course("BBA 7102", "Financial Accounting", 3),
                    Course("BBA 7105", "Managerial Accounting", 3),
                    Course("BBA 7108", "Organizational Theory & Management", 3),
                    Course("BEC 7100", "Managerial Economics", 3),
                    Course("RMS 7101", "Research Methods", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("BBA 7201", "Accounting Information Systems", 3),
                    Course("BBA 7202", "Financial Management", 3),
                    Course("BBA 7203", "Banking & Financial Services", 3),
                    Course("BBA 7205", "Cost & Management Accounting", 3),
                    Course("BBA 7207", "Financial Reporting", 3),
                    Course("BBA 7210", "Managerial Finance", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdppolicy", // Changed ID to avoid conflict
            title = "PGD in Public Policy",
            description = "The programme has the objective to enhance students’ theoretical, conceptual and practical understanding of aspects of policy design in Government.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("HPA 7100", "Society, Government & Politics in Africa", 3),
                    Course("HME 7100", "M&E: Paradigms, Principles & Concepts", 3),
                    Course("HPA 7104", "Public Service Management", 3),
                    Course("RMS 7101", "Research Methods", 3),
                    Course("HPA 7103", "Public Administration Theory & Practice", 3),
                    Course("BHR 7101", "Human Resource Planning & Development", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("HPA 7202", "Public Policy Design & Management", 3),
                    Course("LWS 7200", "Administrative Law and Public Policy", 3),
                    Course("HPA 7207", "Public Leadership & Governance", 3),
                    Course("HPA 7208", "Finance & Public Policy", 3),
                    Course("HPM 7204", "Project Planning & Management", 3),
                    Course("HPA 7209", "Corporate Governance & Decision Making", 3)
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdib",
            title = "PGD in International Business",
            description = "International businesses have a growing need for senior personnel with high quality management skills and specialist regional knowledge.",
            duration = "1 Year",
            tuition = "1,500,000 UGX per Semester",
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
                ))
            )
        ),
        ProgrammeDetails(
            id = "pgdet",
            title = "PGD in Education with Technology",
            description = "Graduates of this programme shall qualify to earn an equivalent of Post Graduate Diploma in Education with Technology. They shall therefore be qualified to be admitted for further Masters’ Degree studies for programs in Education.",
            duration = "1 Year",
            tuition = "850,000 UGX per Semester",
            semesters = listOf(
                Semester("Year One Semester One", listOf(
                    Course("EEF 7100", "Foundations of Education", 4),
                    Course("EEF 7101", "ICT in Education", 3),
                    Course("EEF 7102", "Communication Skills in Education", 2),
                    Course("EEF 7103", "Educational Psychology", 3),
                    Course("EEF 7104", "Curriculum Design and Development", 3),
                    Course("EEF 7105", "Educational measurement and Evaluation", 3)
                )),
                Semester("Year One Semester Two", listOf(
                    Course("EEF 7200", "Professional Ethics for Teachers", 2),
                    Course("EEF 7201", "Educational Administration and Management", 3),
                    Course("EEF 7202", "Guidance, Counseling and Mentoring", 2),
                    Course("EEF 7203", "Life Skills Education", 2),
                    Course("EEF 7204", "Teaching and Learning methods with Digital Technologies", 2),
                    Course("EEF 7205", "Education Quality and Technology Management", 2)
                )),
                Semester("Recess Term", listOf(
                    Course("EEF 7206", "Digital and Face to Face Teaching Practice I", 4)
                ))
            )
        )
    )
    // Add this function to PostgraduateDiplomaProgrammesRepository.kt

    fun getProgrammes(): List<Programme> {
        return allProgrammes.map {
            Programme(
                id = it.id,
                title = it.title,
                description = it.description
            )    }
    }

    // In PostgraduateDiplomaProgrammesRepository.kt

    fun getProgrammeById(id: String): ProgrammeDetails? {
        // 1. Search in this repository (Postgraduate Diplomas).
        val programme = allProgrammes.find { it.id == id }
        if (programme != null) {
            return programme
        }
        // 2. If not found, continue the search to the Certificate repository.
        return CertificateProgrammesRepository.getProgrammeById(id)
    }
}
