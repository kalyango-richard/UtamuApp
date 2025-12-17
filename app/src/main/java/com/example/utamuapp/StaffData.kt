package com.example.utamuapp

// Data classes to structure the staff information
data class StaffMember(val name: String, val position: String)
data class StaffCategory(val categoryTitle: String, val members: List<StaffMember>)

// Object to hold all staff data
object StaffRepository {
    fun getStaffData(): List<StaffCategory> {
        return listOf(
            StaffCategory(
                categoryTitle = "Administrative Staff",
                members = listOf(
                    StaffMember("Flora Rukundo Ddamba", "Director, Human Resources and Administration"),
                    StaffMember("Esther Lubega", "Acting Deputy Vice Chancellor for Strategy and QA"),
                    StaffMember("Eng. Kasagga Usama", "Academic Registrar"),
                    StaffMember("Musinguzi Godfrey", "Senior Registrar"),
                    StaffMember("Excelsa Tumuramye", "Accountant"),
                    StaffMember("Mirembe Florence", "University Librarian"),
                    StaffMember("Elizabeth Nannozi", "Ass. Librarian"),
                    StaffMember("Atusasiire Moses", "Principal Registrar, Business School"),
                    StaffMember("Namara Blessing", "Senior Administrator and Admissions Officer"),
                    StaffMember("Michael Kwesiga", "Senior Marketing and Public Relations Officer"),
                    StaffMember("Musunguzi Godfrey", "Senior Registrar, School of Computing & Engineering"),
                    StaffMember("Kinyera Pius", "Senior Registrar, Law School"),
                    StaffMember("Kato Deogratius", "Deputy Head of IT Department & E-Learning Officer"),
                    StaffMember("Mwebaze Shieldson", "ICT Officer and Networks & Systems Admin"),
                    StaffMember("Pao Geoffrey", "Web Admin & E-Learning Support Officer"),
                    StaffMember("Luzze Calvin", "Student Affairs Officer"),
                    StaffMember("Kakuru Daniel", "Senior Accountant"),
                    StaffMember("Mwesigwa Allan", "Technical Support Assistant & Social Media Manager"),
                    StaffMember("Calvin Mbadwe", "Assistant ICT Officer"),
                    StaffMember("Rita Samayita", "ICT Intern"),
                    StaffMember("Namaganda Veronica", "Receptionist"),
                    StaffMember("Nakiyinga Catherine", "University Administrator/Front Desk")
                )
            ),
            StaffCategory(
                categoryTitle = "The Graduate School / School of Humanities & Social Sciences",
                members = listOf(
                    StaffMember("Dr. Okwadi Joseph Micheal Tukei", "PhD, MM&E, MMS, MPA-HRM, PGD-M&E, PGD-PPM, PBD-DLT, BPA-HRM, Public Health Dentistry, GIS Cert."),
                    StaffMember("Dr. Donald Mark Omong", "PhD System Dynamics, MPubPolicy, MBA")
                )
            ),
            StaffCategory(
                categoryTitle = "School of Computing and Engineering",
                members = listOf(
                    StaffMember("Prof. Peter Jegrace Jehopio", "PhD (Computing), MEd, MSc, PGDE, BSc"),
                    StaffMember("Dr. Stuart D. Semujju", "BSc, MSc, PhD"),
                    StaffMember("Adeke Virginia", "B.Eng , MSc"),
                    StaffMember("Dr. Ahamya William Bwambata", "PhD, CISM, CISA, CompTIA, ITIL, DA"),
                    StaffMember("Beriisa Andrew", "BIT, MBA"),
                    StaffMember("Dr. Philip Ouma Ayoo", "PhD (Info Sys), MPhil (Info Sci), BSc (Info Sci)"),
                    StaffMember("Prof. Fred Paul Mark Jjunju, PhD", "PhD (Elec Eng), MSc (Elec Eng), BIT"),
                    StaffMember("Prof. JWF Muwanga-Zake, PhD", "BSc, Bed, MSc, Med, PhD, PGCE, PGDE"),
                    StaffMember("Kabiito Simon Peter", "BSc, MSc"),
                    StaffMember("Kiganda Isaah", "BSc, MBA"),
                    StaffMember("Kivumbi Timothy", "BSc, MSc"),
                    StaffMember("Komunte Mary", "BA. Edu, PGD Sc, MIT"),
                    StaffMember("Mbabazi Isaac", "MSc, BSc"),
                    StaffMember("Mukonyezi Isaac", "BSc, MSc"),
                    StaffMember("Ninyesiga Allan", "BSc, MSc"),
                    StaffMember("Sseguya Asad", "MSc, BSE"),
                    StaffMember("Ssekiwere Bruno", "BSc, MSc"),
                    StaffMember("Alex Mukama", "Assistant Lecturer")
                )
            ),
            StaffCategory(
                categoryTitle = "Business School",
                members = listOf(
                    StaffMember("Ainebyoona Thomas", "EMBA (Oil & Gas), BCOM"),
                    StaffMember("Allex Tumuhimbise", "MPAM, PGDPAM, BA Social Sci"),
                    StaffMember("Andrew Songa", "MBA, MBA-F&A, DOM, DTSE"),
                    StaffMember("Asiimwe Godfrey", "PhD candidate, MBA, BBA, PGDCIT"),
                    StaffMember("Dr. Benedict Okech Benson", "PhD (Fin Mngmt), MBA, BCOM"),
                    StaffMember("Byarugaba Benjamin", "PhD candidate, MBA, B.Microfinance"),
                    StaffMember("Besweri Mubende", "PhD candidate, MMS, PGD PPM, PGDE"),
                    StaffMember("Bro Mark Kizza", "PhD candidate, MA Edu & Dev, B.Ed"),
                    StaffMember("Byenkya Joshua", "MME, PGDME, BIB"),
                    StaffMember("Charles Oleja", "MBA, ACCA"),
                    StaffMember("Dr. Zziwa Getrude", "PhD Edu Mngmt, MEMP, B.Ed"),
                    StaffMember("Dr. Monicah Rullonga Kanyesigye", "PhD Pub Admin, MSc HRM"),
                    StaffMember("Edgar Tusingwire", "M.Oil & Gas Eng, MBA, B.Eng Auto & Power"),
                    StaffMember("Faith Charlotte Kyomuhendo", "M.Bus Info Sys Mngmt"),
                    StaffMember("Fredrick Mwesigye", "CIPS L5, MBA, PGDMM, BPLM"),
                    StaffMember("Gloria Amagaragariho", "MBA, BBA"),
                    StaffMember("Gloria Mutuwa", "EMBA (Oil & Gas), PGD Legal Practice, LLB"),
                    StaffMember("Gwamba Gerald", "MSc.MIS, PGD e-Teaching, Dip. Petroleum Eng"),
                    StaffMember("Kasozi Ibrahim", "MPAM, PGD Pub Procurement, B.Procurement"),
                    StaffMember("Jennifer Ayebazibwe", "MME (ongoing), PGDME, BES"),
                    StaffMember("John Bosco Kavuma PMP", "MBA-IB, PGD ICT Policy, MA Econ Policy"),
                    StaffMember("Katushabe Jennifer Mugisha", "MSc Supply Chain, B.Procurement"),
                    StaffMember("Lubega Patrick", "EMBA (PPM), PGD PPM, B.Env Mngmt"),
                    StaffMember("Mugisa Maureen", "MBA, PGDHRM, BIOD"),
                    StaffMember("Peter Rwabutomize", "MBA, PGDME, B.Statistics"),
                    StaffMember("Prever Mukasa", "M.Media Studies, BA Mass Comm"),
                    StaffMember("Robert Frank Kyagaba", "PhD candidate, MMS (HRM&D), B.Ed"),
                    StaffMember("Saidat Nampijja", "M.Project Mngmt, PGD PPM, B.Industrial Art"),
                    StaffMember("Sheeba Asiimwe", "PhD candidate, MBA, BBA")
                )
            ),
            StaffCategory(
                categoryTitle = "Adjunct and Law School Staff",
                members = listOf(
                    StaffMember("Prof. Venansius Baryamureeba", "Adjunct Professor"),
                    StaffMember("Dr. Johnson Mwebaze", "Adjunct Professor"),
                    StaffMember("Prof. Zubeir Izaruku", "Adjunct Professor"),
                    StaffMember("Prof. Victor W. Mbarika", "Adjunct Professor"),
                    StaffMember("Prof. Joseph M. Kizza", "Adjunct Professor"),
                    StaffMember("Prof. Tushabe Busingye Florence", "Adjunct Associate Professor"),
                    StaffMember("Dr. Washington Okori", "Adjunct Senior Lecturer"),
                    StaffMember("Dr. Peter Patrick Waiswa Wakabi", "Adjunct Senior Lecturer"),
                    StaffMember("Dr. Denis Mutiibwa", "Adjunct Senior Lecturer"),
                    StaffMember("Prof. FM Lucky Mathebula", "Adjunct Professor"),
                    StaffMember("Prof. Fulufhelo Godfrey Netswera", "Adjunct Professor"),
                    StaffMember("Prof. Betty Claire Mubangizi", "Adjunct Professor"),
                    StaffMember("Prof. Kedibone Phago", "Adjunct Professor"),
                    StaffMember("Prof. Johnson Wagona Makoba", "Adjunct Professor"),
                    StaffMember("Prof. Tidings P. Ndhlovu", "Adjunct Professor"),
                    StaffMember("Prof. Oliver Mtapuri", "Adjunct Professor"),
                    StaffMember("Prof. Victor Mbulaheni Mmbengwa", "Adjunct Professor"),
                    StaffMember("Prof. Meyer Wolfgang", "Adjunct Professor"),
                    StaffMember("Prof. Mornay Roberts-Lombard", "Adjunct Professor"),
                    StaffMember("Prof. Chris Frances De Meyer-Heydenrych", "Adjunct Professor"),
                    StaffMember("Prof. Christelle J. Auriacombe", "Adjunct Professor"),
                    StaffMember("Prof. Godswill Makombe", "Adjunct Associate Professor"),
                    StaffMember("Prof. Mercy Mpinganjira Mwambakulu", "Adjunct Associate Professor"),
                    StaffMember("Prof. Lukamba-Muhiya Tshombe", "Adjunct Senior Lecturer"),
                    StaffMember("Prof. Mankolo Xaverine Lethoko", "Adjunct Senior Lecturer"),
                    StaffMember("Prof. Theresa Moyo", "Adjunct Senior Lecturer"),
                    StaffMember("Dr. Rosern .K. Rwampororo", "Adjunct Lecturer"),
                    StaffMember("Dr. Danielle Nel", "Adjunct Lecturer"),
                    StaffMember("Mersian Tulyahebwa", "School of Education, Vocational & Technical Education"),
                    StaffMember("Zedekiah Muzzha", "School of Education, Vocational & Technical Education"),
                    StaffMember("Dr. Erasma Demeris Rutechura", "Dean, Law School"),
                    StaffMember("Dr. Ernest Katwesigye", "Law School")
                )
            )
        )
    }
}


