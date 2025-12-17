package com.example.utamuapp

/**
 * A simple data class holding only the information needed for list screens.
 */
data class Programme(
    val id: String,
    val title: String,
    val description: String
)

// Defines the structure for a single course (e.g., "Enterprise Management")
data class Course(
    val code: String,
    val name: String,
    val cu: Int // Credit Units
)

// Defines the structure for a semester (e.g., "Year One Semester One")
data class Semester(
    val title: String,
    val courses: List<Course>
)

// Defines the structure for a full programme (e.g., "Master of Business Administration")
data class ProgrammeDetails(
    val id: String, // A unique ID for navigation
    val title: String,
    val description: String,
    val duration: String,
    val tuition: String,
    val semesters: List<Semester>
)


