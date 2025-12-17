package com.example.utamuapp

// Data class for a single school or institute
data class SchoolItem(val name: String)

// Data class for a category (like "Schools" or "Institutes")
data class SchoolCategory(val categoryTitle: String, val items: List<SchoolItem>)

// Object to hold all the school and institute data
object SchoolRepository {
    fun getSchoolData(): List<SchoolCategory> {
        return listOf(
            SchoolCategory(
                categoryTitle = "SCHOOLS",
                items = listOf(
                    SchoolItem("BUSINESS SCHOOL"),
                    SchoolItem("GRADUATE SCHOOL"),
                    SchoolItem("SCHOOL OF EDUCATION"),
                    SchoolItem("SCHOOL OF TECHNOLOGY, COMPUTING & ENGINEERING"),
                    SchoolItem("LAW SCHOOL")
                )
            ),
            SchoolCategory(
                categoryTitle = "INSTITUTES",
                items = listOf(
                    SchoolItem("INSTITUTE OF PUBLIC HEALTH & HEALTH SCIENCES"),
                    SchoolItem("INSTITUTE OF AFRICAN CULTURE, SCIENCE AND TECHNOLOGY (IACST)")
                )
            )
        )
    }
}


