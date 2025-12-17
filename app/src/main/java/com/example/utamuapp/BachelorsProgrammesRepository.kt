package com.example.utamuapp

// This object acts as a database for our bachelors programmes.
object BachelorsProgrammesRepository {

    private val allProgrammes = listOf(
        ProgrammeDetails(
            id = "bsc_cs",
            title = "Bachelor of Science in Computer Science",
            description = "The Bachelor of Science in Computer Science offers students a rich learning experience that blends theoretical, practical and industrial skills.",
            duration = "3 years",
            tuition = "1,200,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("CIT 1100", "Internet Technologies & Website Design", 4),
                        Course("BBA 1104", "Principles and Practices of Management", 4),
                        Course("BBA 1106", "Communication Skills", 3),
                        Course("MMT 1101", "Discrete Mathematics", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("CSC 1207", "Principles of Programming", 3),
                        Course("CSC 1202", "Computer Architecture", 3),
                        Course("CIS 1201", "Management Information Systems", 3),
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("MMT 1201", "Probability & Statistics", 4)
                    )
                ),
                Semester(
                    "Year 1: Recess Term", listOf(
                        Course("COE 1300", "Community Engagement I", 5)
                    )
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("BBA 2108", "Entrepreneurship Theory and Principles", 3),
                        Course("CSC 2100", "Data Structures & Algorithms", 3),
                        Course("CSC 2103", "Artificial Intelligence", 3),
                        Course("CSC 2101", "Operating Systems", 4),
                        Course("CNW 2100", "Computer Networks & Data Communications", 4),
                        Course("CIS 2101", "Database Management Systems", 4)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("CSC 2202", "Practicum: Data Science", 4),
                        Course("CSC 2204", "Systems Programming & Embedded Systems", 4),
                        Course("CSC 2201", "Cryptology & Coding Theory", 4),
                        Course("CIS 2204", "Systems Analysis & Design", 3),
                        Course("CRM 2201", "Research Methods", 3),
                        Course("CNW 2201", "Mobile Applications Programming", 3)
                    )
                ),
                Semester(
                    "Year 2: Recess Term", listOf(
                        Course("COE 2300", "Community Engagement II", 5)
                    )
                ),
                Semester(
                    "Year 3 Semester 1", listOf(
                        Course("CIT 3100", "Practicum: Multimedia Application Development", 3),
                        Course("CIT 3101", "Operations Research", 4),
                        Course("CSC 3102", "Computer Systems Security", 3),
                        Course("CSE 3102", "Software Construction", 3),
                        Course("CSC 3200", "Emerging Trends in Computing", 3),
                        Course("CSC 3103", "Image Processing", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 2", listOf(
                        Course("CSF 3200", "Computer Forensics", 3),
                        Course("CIT 3200", "System Administration", 4),
                        Course("CNW 2203", "Cloud Computing", 3),
                        Course("CIT 3201", "Legal & Professional Issues in Computing", 3),
                        Course("RPR 3201", "Project", 4)
                    )
                ),
                Semester(
                    "Year 3: Recess Term", listOf(
                        Course("COE 3300", "Community Engagement III", 5)
                    )
                )
            )
        ),
        ProgrammeDetails(
            id = "bsc_ist",
            title = "Bachelor of Information Systems and Technology",
            description = "The Bachelor of Information Systems & Technology programme seeks to develop high quality human resources for the public and private sectors so as to maximize the utility of ICTs in organizations.",
            duration = "3 years",
            tuition = "1,200,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("CIT 1100", "Internet Technology & Website Design", 4),
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("MMT 1102", "Computational Mathematics", 4),
                        Course("BBA 1104", "Principles and Practices of Management", 4),
                        Course("BBA 1106", "Communication Skills", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("CIS 1200", "Electronic Services", 3),
                        Course("CIS 1201", "Management Information Systems", 3),
                        Course("MMT 1201", "Probability & Statistics", 4),
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("CSC 1207", "Principles of Programming", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term", listOf(
                        Course("COE 1300", "Community Engagement I", 5)
                    )
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("CNW 2100", "Computer Networks & Data Communications", 4),
                        Course("CIS 2100", "Business Process Modelling", 4),
                        Course("CSC 2101", "Operating Systems", 4),
                        Course("CIS 2101", "Database Management Systems", 4),
                        Course("BBA 2108", "Entrepreneurship Theory & Practices", 3),
                        Course("CIS 2102", "Information and Knowledge Management", 3)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("CIT 2200", "IT Risk Management & Control", 3),
                        Course("CRM 2201", "Research Methods", 3),
                        Course("CIT 2201", "Distributed systems design & development", 3),
                        Course("CIS 2201", "Human Computer Interaction", 3),
                        Course("CSC 22O2", "Practicum: Data science", 4),
                        Course("CIS 2204", "Systems Analysis & Design", 3)
                    )
                ),
                Semester(
                    "Year 2: Recess Term", listOf(
                        Course("COE 2300", "Community Engagement II", 5)
                    )
                ),
                Semester(
                    "Year 3 Semester 1", listOf(
                        Course("CNW 2201", "Mobile Applications Programming", 3),
                        Course("HPP 2102", "Project Planning & Management", 3),
                        Course("CIT 3100", "Practicum: Multimedia application Development", 3),
                        Course("CIS 3100", "Modeling & Simulation", 4),
                        Course("CIS 3101", "Enterprise Architecture", 4),
                        Course("CSC 3102", "Computer Systems Security", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 2", listOf(
                        Course("CSF 3200", "Computer Forensics", 3),
                        Course("CIS 3200", "Systems Administration", 4),
                        Course("CIT 3201", "Legal and Professional Issues in Computing", 3),
                        Course("RPR 3201", "Project", 4)
                    )
                ),
                Semester(
                    "Year 3: Recess Term", listOf(
                        Course("COE 3300", "Community Engagement III", 5)
                    )
                )
            )
        ),
        ProgrammeDetails(
            id = "bsc_csf",
            title = "Bachelor of Science in Computer Security and Forensics",
            description = "This program is designed to offer a unique learning experience particularly in the field of computer security.",
            duration = "3 years",
            tuition = "1,200,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("CIT 1100", "Internet Technologies & Website Design", 4),
                        Course("BBA 1104", "Principles and Practices of Management", 4),
                        Course("BBA 1106", "Communication Skills", 3),
                        Course("CSC 1104", "Computer Hardware & Assembly", 3),
                        Course("MMT 1104", "Mathematics for Computing", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("CSC 1207", "Principles of Programming", 3),
                        Course("CSC 1203", "Fundamentals of UNIX Operating Systems", 3),
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("HPS 1200", "Human Psychology", 3),
                        Course("CSC 1204", "Computer Crimes", 4),
                        Course("CIT 1200", "Information Security", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term", listOf(
                        Course("COE 1300", "Community Engagement I", 5)
                    )
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("BBA 2108", "Entrepreneurship Theory and Principles", 3),
                        Course("CSC 2101", "Operating Systems", 4),
                        Course("CSC 2103", "Artificial Intelligence", 3),
                        Course("CSF 2100", "Computer Forensic Tools", 4),
                        Course("CNW 2100", "Computer Networks & Data Communication", 4),
                        Course("CIS 2101", "Database Management Systems", 4)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("CSF 2200", "Operating Systems Forensics", 4),
                        Course("CSC 2201", "Cryptology & Coding Theory", 4),
                        Course("CIS 2200", "Data Mining & Business Intelligence", 4),
                        Course("CRM 2201", "Research Methods", 3),
                        Course("CSC 2203", "Security Modeling", 3),
                        Course("LWS 2200", "Physical Investigations", 4)
                    )
                ),
                Semester(
                    "Year 2: Recess Term", listOf(
                        Course("COE 2300", "Community Engagement II", 5)
                    )
                ),
                Semester(
                    "Year 3 Semester 1", listOf(
                        Course("LWS 3100", "Criminal Profiling", 4),
                        Course("CNW 3102", "Network Security", 4),
                        Course("CSF 3101", "Ethical Hacking & Penetration Testing", 3),
                        Course("CSC 3102", "Computer Systems Security", 3),
                        Course("CSF 3100", "Network & Data Forensics", 3),
                        Course("LWS 3101", "Evidence Handling and Presentation", 4)
                    )
                ),
                Semester(
                    "Year 3 Semester 2", listOf(
                        Course("CIT 2202", "Systems Administration", 4),
                        Course("HPS 3200", "Psychology of Abnormal Behavior", 3),
                        Course("CSF 3202", "Mobile Device Forensics", 3),
                        Course("CIT 3201", "Legal & Professional Issues in Computing", 3),
                        Course("LWS 3200", "The Criminal Justice System", 3),
                        Course("RPR3201", "Project", 4)
                    )
                ),
                Semester(
                    "Year 3: Recess Term", listOf(
                        Course("COE 3300", "Community Engagement III", 5)
                    )
                )
            )
        ),
        ProgrammeDetails(
            id = "bsc_ce",
            title = "Bachelor of Science in Computer Engineering",
            description = "Bachelor of Science in Computer Engineering focuses on areas of hardware, data communications and software engineering.",
            duration = "4 years",
            tuition = "1,200,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("CE 100", "Physics of Electricity and Magnetism", 3),
                        Course("CE 101", "Engineering Drawing", 3),
                        Course("CS101", "Computer Applications and Systems", 4),
                        Course("BA 104", "Business Communication", 3),
                        Course("MT 109", "Analytical Techniques I", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("CE 102", "Circuit Theory", 3),
                        Course("CE 103", "Communications Systems", 3),
                        Course("CE 104", "Electronic Devises", 3),
                        Course("CS 100", "Structured Programming", 4),
                        Course("MT 101", "Discrete Mathematics", 3),
                        Course("MT 110", "Analytical Techniques II", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term", listOf(
                        Course("TM 100", "Community Engagement I", 5)
                    )
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("CE 200", "Engineering Systems Analysis With Numerical Methods", 3),
                        Course("CE 201", "Microelectronics Applications", 3),
                        Course("CE 202", "Electronic Circuits", 3),
                        Course("CS 200", "Object Oriented Programming", 4),
                        Course("SE 206", "Introduction to Software Engineering", 4)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("CE 203", "Digital Electronics", 4),
                        Course("CE 204", "Continuous Time Linear Systems", 3),
                        Course("MT 105", "Probability & Statistics", 4),
                        Course("NW 200", "Computer Networks & Data Communications", 4),
                        Course("TM 201", "Research Methods", 3)
                    )
                ),
                Semester(
                    "Year 2: Recess Term", listOf(
                        Course("TM 200", "Community Engagement II", 5)
                    )
                ),
                Semester(
                    "Year 3 Semester 1", listOf(
                        Course("CE 300", "Discrete Time Linear Systems", 4),
                        Course("CE 301", "Communications Systems Engineering", 2),
                        Course("CS 102", "Computer Architecture", 3),
                        Course("IS 300", "Database Management Systems", 4),
                        Course("NW 204", "Distributed Real-Time Systems", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 2", listOf(
                        Course("CE 302", "Digital Signal Processing", 4),
                        Course("CE 303", "Instrumentation and Measurements", 4),
                        Course("CE 304", "Microprocessors", 3),
                        Course("CE 305", "Digital Systems Design & VLSI Technology", 3),
                        Course("CS 201", "Operating Systems", 4)
                    )
                ),
                Semester(
                    "Year 3: Recess Term", listOf(
                        Course("TM 300", "Community Engagement III", 5)
                    )
                ),
                Semester(
                    "Year 4 Semester 1", listOf(
                        Course("CE 205", "Control Systems", 3),
                        Course("CE 206", "Embedded Systems Software", 3),
                        Course("CS 203", "Artificial Intelligence", 3),
                        Course("PP 305", "Project Planning & Management", 3),
                        Course("NW 206", "Mobile Application Development", 4)
                    )
                ),
                Semester(
                    "Year 4 Semester 2", listOf(
                        Course("SE 308", "Software Quality Assurance", 3),
                        Course("BA 108", "Entrepreneurship Theory & Principles", 3),
                        Course("BA 323", "Professional Ethics", 3),
                        Course("TM 301", "Project", 4)
                    )
                )
            )
        ),
        ProgrammeDetails(
            id = "bajmc",
            title = "Bachelor of Mass Communication and Journalism",
            description = "A comprehensive programme covering media writing, broadcasting, public relations, and specialized reporting to prepare students for a dynamic career in media.",
            duration = "3 years",
            tuition = "1,100,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("HMJ 1100", "Introduction to Mass Communication & Journalism", 4),
                        Course("HMJ 1102", "Journalism & Media Writing Skills", 3),
                        Course("HMJ 1101", "Introduction to Public Relations", 3),
                        Course("BEC 1100", "Microeconomics I", 3),
                        Course("CSC 1101", "Computer Applications & Systems", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("HMJ 1200", "Introduction to Broadcasting", 3),
                        Course("HMJ 1201", "East African Media History", 3),
                        Course(
                            "HMJ 1202",
                            "Introduction to Photojournalism & Visual Communication",
                            4
                        ),
                        Course("HMJ 1203", "Media Management", 3),
                        Course("BEC 1202", "Macroeconomics I", 3),
                        Course("BBA 1204", "Principles of Marketing", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term", listOf(
                        Course("COE 1300", "Community Engagement I", 5)
                    )
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("HMJ 2102", "News Reporting & Writing", 4),
                        Course("LWS 2111", "Communication Law & Policy", 4),
                        Course("HMJ 2101", "Media Ethics &Professionalism", 3),
                        Course("HMJ 2107", "The Art of Public Speaking", 3),
                        Course("HMJ 2105", "Specialised Writing", 3),
                        Course("BEC 2100", "Micro economics II", 3)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("HMJ 2200", "Development Communication", 3),
                        Course("HMJ 2203", "Newspaper & Magazine Editing & Design", 4),
                        Course("HMJ 2201", "Media Democracy", 3),
                        Course("BEC 3200", "The Ugandan Economy", 3),
                        Course("RMS 2201", "Research Methods", 3)
                    )
                ),
                Semester(
                    "Year 2: Recess Term", listOf(
                        Course("COE 2300", "Community Engagement II", 5)
                    )
                ),
                Semester(
                    "Year 3 Semester 1 (Journalism Specialisation)", listOf(
                        Course("CIT 1100", "Internet Technology & Website Design", 4),
                        Course(
                            "HMJ 3103",
                            "Contemporary Issues in Mass Communication &Journalism",
                            4
                        ),
                        Course("HMJ 3108", "Radio Production Techniques", 4),
                        Course("HMJ 3106", "Public Relations Programmes", 3),
                        Course("HMJ 3101", "Advanced Photojournalism & Visual Communication", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 1 (Strategic Communication & PR Specialisation)", listOf(
                        Course(
                            "HMJ 3103",
                            "Contemporary Issues in Mass Communication &Journalism",
                            4
                        ),
                        Course("HMJ 3106", "Public Relations Programmes", 3),
                        Course("HMJ 3101", "Advanced Photojournalism & Visual Communication", 3),
                        Course("HMJ 3109", "Strategic Communication", 4),
                        Course("HMJ 3107", "Public Relations Writing & Production", 4)
                    )
                ),
                Semester(
                    "Year 3 Semester 2 (Journalism Specialisation)", listOf(
                        Course("HMJ 3204", "Multi-Media Production", 3),
                        Course("HMJ 3201", "Business Journalism II", 3),
                        Course("HMJ 3207", "TV Production Techniques", 4),
                        Course("HMJ 3203", "Public Affairs Reporting", 4),
                        Course("RPR 3201", "Project", 4)
                    )
                ),
                Semester(
                    "Year 3 Semester 2 (Strategic Communication & PR Specialisation)", listOf(
                        Course("HMJ 3204", "Multi-Media Production", 4),
                        Course("HMJ 1203", "Media Management", 3),
                        Course("HMJ 3202", "Integrated Marketing Communications", 3),
                        Course("HMJ 3205", "Public Relations Strategies", 4),
                        Course("RPR 3201", "Project", 4)
                    )
                ),
                Semester(
                    "Year 3: Recess Term", listOf(
                        Course("COE 3300", "Community Engagement III", 5)
                    )
                )
            )
        ),
        // --- NEW PROGRAMMES ADDED BELOW ---
        ProgrammeDetails(
            id = "bhm",
            title = "Bachelor of Human Resource Management",
            description = "This program is intended to prepare 21st century graduates with exceptional, knowledge, skills and competencies in human resource management.",
            duration = "3 years",
            tuition = "1,100,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("BHR 1100", "Principles of Human Resource Management", 4),
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("BBA 1103", "Introduction to Business Administration", 3),
                        Course("BEC 1103", "Business Economics", 3),
                        Course("BBA 1104", "Principles and Practices of Management", 4),
                        Course("BBA 1106", "Communication Skills", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("BHR 1200", "Human Resource Leadership & Team Dynamics", 4),
                        Course("BBA 1200", "Organizational Behaviour", 3),
                        Course("BBA 2201", "Entrepreneurship Development", 4),
                        Course("BHR 1201", "Human Resource Planning", 3),
                        Course("BHR 1202", "Human Resources Information System", 3),
                        Course("BHR 2203", "Industrial and Organizational Psychology", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("BHR 2102", "Occupational Health and Safety", 3),
                        Course("BBA 2103", "Financial Management", 3),
                        Course("BBA 2104", "Business Statistics", 4),
                        Course("BHR 2101", "Organizational Change & Development", 4),
                        Course("LWS 2100", "Company Law", 3)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("BHR 2201", "Human Resource Training & Development", 3),
                        Course("RMS 2201", "Research Methods", 3),
                        Course("BHR 2202", "HR Diversity Management", 3),
                        Course("BHR 2203", "Industrial and Organizational Psychology", 3),
                        Course("BBA 2205", "Performance Management", 4)
                    )
                ),
                Semester(
                    "Year 2: Recess Term",
                    listOf(Course("COE 2300", "Community Engagement II", 5))
                ),
                Semester(
                    "Year 3 Semester 1", listOf(
                        Course("BHR 3100", "Employment Relations", 4),
                        Course("HPP 2102", "Project Planning & Management", 3),
                        Course("BBA 3101", "Strategic Management", 3),
                        Course("BHR 3102", "Human Resource Professional Ethics", 3),
                        Course("LWS 3110", "Labor and Employment Law", 3),
                        Course("LWS 2107", "Business Law", 4)
                    )
                ),
                Semester(
                    "Year 3 Semester 2", listOf(
                        Course("BHR 3201", "Human Resource Policy", 3),
                        Course("RPR 3201", "Project", 4),
                        Course("BHR 3202", "International Human Resource Management", 4),
                        Course("BHR 3203", "Salaries and Benefits Management", 4),
                        Course("BHR 3204", "Career Guidance and Counseling", 3)
                    )
                ),
                Semester(
                    "Year 3: Recess Term",
                    listOf(Course("COE 3300", "Community Engagement III", 5))
                )
            )
        ),
        ProgrammeDetails(
            id = "bba",
            title = "Bachelor of Business Administration",
            description = "A unique blend of disciplines from which a student can select one of four specialized options.",
            duration = "3 years",
            tuition = "1,100,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("BAF 1100", "Fundamentals of Accounting I", 4),
                        Course("BBA 1104", "Principles and Practices of Management", 4),
                        Course("BBA 1106", "Communication Skills", 3),
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("BEC 1100", "Microeconomics I", 3),
                        Course("BBA 1103", "Introduction to Business Administration", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("BBA 1204", "Principles of Marketing", 3),
                        Course("BBA 2203", "Taxation & Tax Management", 4),
                        Course("BPS 1205", "Principles of Procurement", 3),
                        Course("BEC 1202", "Macroeconomics I", 3),
                        Course("RMS 2201", "Research Methods", 3),
                        Course("QMT 1200", "Quantitative Methods I", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("BBA 2104", "Business Statistics", 4),
                        Course("BBA 2106", "Business Financial Management", 4),
                        Course("BBA 2109", "Intermediate Accounting", 4),
                        Course("BBA 2108", "Entrepreneurship Theory & Principles", 3),
                        Course("BHR 1100", "Principles of Human Resource Management", 4),
                        Course("LWS 2107", "Business Law", 4)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("BBA 2105", "Business Environment & Trends", 3),
                        Course("BBA 2201", "Entrepreneurship Development", 4),
                        Course("BBA 3202", "Ethics and Governance", 3),
                        Course("CIS 1201", "Management Information Systems", 3),
                        Course("BBA 3203", "Production and Operations Management", 3),
                        Course("BEC 3213", "Managerial Economics", 3)
                    )
                ),
                Semester(
                    "Year 2: Recess Term",
                    listOf(Course("COE 2300", "Community Engagement II", 5))
                ),
                Semester(
                    "Year 3 Semester 1 (Finance & Accounting)", listOf(
                        Course("LWS 2100", "Company Law", 3),
                        Course("BBA 3101", "Strategic Management", 3),
                        Course("BAF 3201", "Computerized Accounting", 3),
                        Course("BBA 2211", "Cost & Management Accounting", 4),
                        Course("BBA 3103", "Corporate Finance", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 1 (Entrepreneurship & Bus Prom)", listOf(
                        Course("LWS 2100", "Company Law", 3),
                        Course("BBA 3101", "Strategic Management", 3),
                        Course("BBA 3100", "Advertising &Sales Promotion", 3),
                        Course("BBA 3108", "Social Entrepreneurship", 3),
                        Course("BBA 3104", "Creativity & Business Innovation", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 1 (HR & Org Dev)", listOf(
                        Course("LWS 2100", "Company Law", 3),
                        Course("BBA 3101", "Strategic Management", 3),
                        Course("BBA 1200", "Organisational Behaviour", 3),
                        Course("BHR 2101", "Organisational Change & Development", 4),
                        Course("BHR 3105", "Performance & Rewards Management", 4)
                    )
                ),
                Semester(
                    "Year 3 Semester 2 (Finance & Accounting)", listOf(
                        Course("RPR 3201", "Project", 4),
                        Course("BBA 2207", "Money and Banking", 3),
                        Course("BAF 3211", "Financial Reporting", 3),
                        Course("BAF 3212", "Auditing and Investigations", 4),
                        Course("BAF 3213", "Financial Markets & Institutions", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 2 (Entrepreneurship & Bus Pro)", listOf(
                        Course("RPR 3201", "Project", 4),
                        Course("BBA 2207", "Money and Banking", 3),
                        Course("BBA 3206", "Business Development Services", 3),
                        Course("BBA 3207", "Services Marketing", 3),
                        Course("BBA 3205", "International Marketing", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 2 (HR & Org Dev)", listOf(
                        Course("RPR 3201", "Project", 4),
                        Course("BBA 2207", "Money and Banking", 3),
                        Course("BHR 3200", "Employment Relations & Labour Policies", 3),
                        Course("BHR 3205", "Strategic Human Resources Management", 3),
                        Course("BHR 1201", "Human Resource Planning & Development", 3)
                    )
                ),
                Semester(
                    "Year 3: Recess Term",
                    listOf(Course("COE 3300", "Community Engagement III", 5))
                )
            )
        ),
        ProgrammeDetails(
            id = "bogm",
            title = "Bachelor of Oil and Gas Management",
            description = "This programme is intended to offer students appropriate business and leadership knowledge, skills and competencies required for the efficient functioning of the oil and gas industry.",
            duration = "3 years",
            tuition = "1,100,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("BOG 1100", "Oil & Gas Supply Chain Management", 4),
                        Course("BOG 1101", "Oil & Gas Economics", 4),
                        Course("BOG 1102", "Comparative Management of oil and gas", 4),
                        Course("BPA 1100", "Introduction to Public Administration", 3),
                        Course("BOG 1103", "Political Economy of Oil and Gas and Minerals", 3),
                        Course("BBA 1101", "Organizational Theory & Management", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("BOG 1200", "The impact of Oil and Gas in the Eco System", 4),
                        Course("LWS 1200", "National Oil and Gas Laws and Institutions", 3),
                        Course("HPA 1201", "Public Financial Management", 4),
                        Course("BPA 1200", "Public Infrastructure Planning & Management", 3),
                        Course("BBA 1210", "Environmental Impact Assessment", 4),
                        Course("BBA 1209", "Business Policy & Strategic Management", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("BOG 2100", "Financial Accounting for Oil & Gas", 3),
                        Course("BOG 2101", "ICT Application in Oil & Gas Management", 3),
                        Course("BOG 2102", "Quantitative Methods for Oil & Gas", 3),
                        Course("BHR 1100", "Principles of Human Resource Management", 4),
                        Course("BBA 2108", "Entrepreneurship Theory & principles", 3),
                        Course("BOG 2103", "Globalization & the Oil & Gas Industry", 3)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("BOG 2203", "Guided study", 3),
                        Course("RMS 2201", "Research Methods", 3),
                        Course("BPS 1204", "Public Procurement Management", 3),
                        Course("BOG 2204", "Risk Management in Oil Supply Chain", 3),
                        Course("BPS 3205", "Managing Supply Relationships & Negotiation", 3),
                        Course("BBA 3202", "Ethics & Governance", 3)
                    )
                ),
                Semester(
                    "Year 2: Recess Term",
                    listOf(Course("COE 2300", "Community Engagement II", 5))
                ),
                Semester(
                    "Year 3 Semester 1", listOf(
                        Course("BOG 3100", "Oil & Gas International Accounting", 3),
                        Course("BOG 3101", "Oil & Gas Marketing Management", 3),
                        Course("BOG 3102", "Oil & Gas Records Management", 3),
                        Course("BOG 3103", "Oil & Gas Public Transportation systems", 3),
                        Course("BPM 3100", "Land Management & Administration", 3),
                        Course("HPP 2102", "Project Planning & Management", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 2", listOf(
                        Course("BEC 2203", "Natural Resource & Environmental Economics", 4),
                        Course("LWS 3208", "International Oil and gas Laws and Institutions.", 4),
                        Course("BBA 3203", "Production & Operations Management", 3),
                        Course("BEC 3201", "Regional Economics & Integration", 3),
                        Course("BHR 2101", "Organizational Change & Development", 4),
                        Course("RPR 3201", "Project", 4)
                    )
                ),
                Semester(
                    "Year 3: Recess Term",
                    listOf(Course("COE 3300", "Community Engagement III", 5))
                )
            )
        ),
        ProgrammeDetails(
            id = "bsqe",
            title = "Bachelor of Science in Quantitative Economics",
            description = "Designed for students who want to acquire knowledge about tools and techniques of Economic variables, how to collect and analyse economic data and apply it.",
            duration = "3 years",
            tuition = "1,150,000 UGX per Semester",
            semesters = listOf(
                Semester(
                    "Year 1 Semester 1", listOf(
                        Course("BEC 1100", "Microeconomics I", 3),
                        Course("MMT 1106", "Calculus", 3),
                        Course("CSC 1101", "Computer Applications & Systems", 3),
                        Course("BAF 1100", "Fundamentals of Accounting I", 4),
                        Course("BBA 1106", "Communication Skills", 3),
                        Course("MMT 1103", "Statistical Methods in Economics", 3)
                    )
                ),
                Semester(
                    "Year 1 Semester 2", listOf(
                        Course("CSC 1207", "Principles of Programming", 3),
                        Course("MMT 1203", "Linear Algebra", 3),
                        Course("MMT 2200", "Statistical Inference", 3),
                        Course("BEC 1203", "Rural Economics", 3),
                        Course("BEC 1202", "Macroeconomics I", 3),
                        Course("BDE 1201", "Principles of Development Economics", 3)
                    )
                ),
                Semester(
                    "Year 1: Recess Term",
                    listOf(Course("COE 1300", "Community Engagement I", 5))
                ),
                Semester(
                    "Year 2 Semester 1", listOf(
                        Course("MMT 1105", "Mathematical Economics", 3),
                        Course("BEC 2100", "Microeconomics II", 3),
                        Course("BDE 2100", "Agricultural Production and Farm Management", 3),
                        Course("BEC 2102", "Econometrics I", 4),
                        Course("MMT 2101", "Differential Equations", 4),
                        Course("BEC 2103", "Monetary Economics", 3)
                    )
                ),
                Semester(
                    "Year 2 Semester 2", listOf(
                        Course("RMS 2201", "Research Methods", 3),
                        Course("BEC 2205", "Economic Planning & Policy", 3),
                        Course("CIS 1201", "Management Information Systems", 3),
                        Course("HME 2200", "Monitoring & Evaluation", 3),
                        Course("BEC 2206", "Economic Modeling", 4)
                    )
                ),
                Semester(
                    "Year 2: Recess Term",
                    listOf(Course("COE 2300", "Community Engagement II", 5))
                ),
                Semester(
                    "Year 3 Semester 1", listOf(
                        Course("MMT 3105", "Stochastic Processes", 4),
                        Course("BEC 3109", "Industrial Economics", 3),
                        Course("BBA 3103", "Corporate Finance", 3),
                        Course("BEC 2101", "Macroeconomics II", 3),
                        Course("HPP 2102", "Project Planning & Management", 3)
                    )
                ),
                Semester(
                    "Year 3 Semester 2", listOf(
                        Course("RPR 3201", "Project", 4),
                        Course("BBA 2206", "Public Finance & Fiscal Policy", 3),
                        Course("BBA 2103", "Financial Management", 3)
                    )
                ),
                Semester(
                    "Year 3: Recess Term",
                    listOf(Course("COE 3300", "Community Engagement III", 5))
                )
            )
        )
    )

    fun getProgrammes(): List<ProgrammeDetails> {
        return allProgrammes
    }

    /**
     * This function is smart. It first searches for a programme ID in this repository (Bachelors).
     * If it can't find it, it then asks the MastersProgrammesRepository to search for it.
     * This allows us to use the same ProgrammeDetailScreen for all programme types.
     */
    // In BachelorsProgrammesRepository.kt

    // In BachelorsProgrammesRepository.kt

    fun getProgrammeById(id: String): ProgrammeDetails? {
        // 1. Search in this repository (Bachelors) first.
        var programme = allProgrammes.find { it.id == id }
        if (programme != null) return programme

        // 2. If not found, continue the search in the Masters repository.
        programme = MastersProgrammesRepository.getProgrammeById(id)
        if (programme != null) return programme

        // 3. If still not found, return null (the chain will continue from Masters).
        return null
    }
}


