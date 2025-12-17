package com.example.utamuapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.utamuapp.ui.theme.UTAMUAppTheme
import com.google.firebase.auth.FirebaseAuth
// MainActivity remains the same
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UTAMUAppTheme {
                AppNavigation()
            }
        }
    }
}

// --- APP NAVIGATION (Built for your original structure) ---
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        NavHost(navController = navController, startDestination = "login") {
            // Existing routes
            composable("login") { LoginScreen(navController = navController) }
            composable("programmes") { ProgrammesScreen(navController = navController) }

            // New Information Routes
            composable("registration") { RegistrationScreen(navController = navController) }
            composable("about_us") { AboutUsScreen(navController = navController) }
            composable("schools") { SchoolsScreen(navController = navController) }
            composable("staff") { StaffScreen(navController = navController) }

            // Programme List Routes
            composable("masters_list") { MastersListScreen(navController = navController) }
            composable("bachelors_list") { BachelorsListScreen(navController = navController) }
            composable("diploma_list") { DiplomaListScreen(navController = navController) }
            composable("postgraduate_diploma_list") { PostgraduateDiplomaListScreen(navController = navController) }
            composable("certificate_list") { CertificateListScreen(navController = navController) }

            // Detail Route
            composable(
                route = "programme_detail/{programmeId}",
                arguments = listOf(navArgument("programmeId") { type = NavType.StringType })
            ) { backStackEntry ->
                val programmeId = backStackEntry.arguments?.getString("programmeId")
                // This find function is compatible with your original setup
                val programme = findProgrammeDetailsById(programmeId)
                if (programme != null) {
                    ProgrammeDetailScreen(programme = programme, navController = navController)
                } else {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Programme with ID $programmeId not found.")
                    }
                }
            }
        }
    }
}

// --- ProgrammesScreen (Homepage with all info cards) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgrammesScreen(navController: NavController) {
    val programmeLevels = listOf(
        "Masters Degree Programmes", "Postgraduate Diploma Programmes", "Bachelors Degree Programmes",
        "Diploma Programmes", "Certificate Programmes"
    )

    var showMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("UTAMU App") },
                actions = {
                    // Sign Out Button
                    // ... inside ProgrammesScreen ... TopAppBar ... actions
                   // Sign Out Button
                    TextButton(
                        onClick = {
                            // --- ADD THIS LINE HERE ---
                            FirebaseAuth.getInstance().signOut()
                            // --------------------------

                            navController.navigate("login") {
                                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.onPrimary)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = "Sign Out Icon",
                            modifier = Modifier.size(ButtonDefaults.IconSize)
                        )
                        Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                        Text("Sign Out")
                    }

                    // "More" icon for the dropdown menu
                    IconButton(onClick = { showMenu = !showMenu }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More Options",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }

                    // Dropdown Menu
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("About Us") },
                            onClick = {
                                navController.navigate("about_us")
                                showMenu = false
                            },
                            leadingIcon = { Icon(Icons.Default.Info, contentDescription = "About Us") }
                        )
                        DropdownMenuItem(
                            text = { Text("Schools & Directorates") },
                            onClick = {
                                navController.navigate("schools")
                                showMenu = false
                            },
                            leadingIcon = { Icon(Icons.Default.School, contentDescription = "Schools") }
                        )
                        DropdownMenuItem(
                            text = { Text("University Staff") },
                            onClick = {
                                navController.navigate("staff")
                                showMenu = false
                            },
                            leadingIcon = { Icon(Icons.Default.Group, contentDescription = "Staff") }
                        )
                        // NEW: Registration link added to the menu
                        DropdownMenuItem(
                            text = { Text("Register") },
                            onClick = {
                                navController.navigate("registration")
                                showMenu = false
                            },
                            leadingIcon = { Icon(Icons.Default.PersonAdd, contentDescription = "Register") }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(programmeLevels) { programmeName ->
                ProgrammeCard(name = programmeName, navController = navController)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

// --- LoginScreen (With Firebase) ---
@Composable
fun LoginScreen(navController: NavController) {    var email by remember { mutableStateOf("") } // Firebase requires email, not just username
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) } // To show a loading spinner
    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance() // Get Firebase instance

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(id = R.drawable.utamulogo), contentDescription = "Utamu App Logo", modifier = Modifier.size(120.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Welcome to UTAMU", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(32.dp))

        // Email Field
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email Address") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(imageVector = Icons.Default.Email, contentDescription = "Email") }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Password Field
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "Password") },
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Login Button
        Button(
            onClick = {
                if (email.isNotBlank() && password.isNotBlank()) {
                    isLoading = true
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            isLoading = false
                            if (task.isSuccessful) {
                                // Login Success
                                Toast.makeText(context, "Login Successful!", Toast.LENGTH_SHORT).show()
                                navController.navigate("programmes") { popUpTo("login") { inclusive = true } }
                            } else {
                                // Login Failed
                                Toast.makeText(context, "Authentication Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                } else {
                    Toast.makeText(context, "Please enter email and password", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading // Disable button while loading
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
            } else {
                Text("Login")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        val annotatedString = buildAnnotatedString {
            append("Don't have an account? ")
            withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)) {
                append("Register here")
            }
        }
        ClickableText(text = annotatedString, onClick = { navController.navigate("registration") })
    }
}

// --- RegistrationScreen (With Firebase) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Account") },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary, navigationIconContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Email Field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(imageVector = Icons.Default.Email, contentDescription = "Email") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Password Field
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password (Min 6 chars)") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "Password") },
                visualTransformation = PasswordVisualTransformation()
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Register Button
            Button(
                onClick = {
                    if (email.isNotBlank() && password.length >= 6) {
                        isLoading = true
                        auth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener { task ->
                                isLoading = false
                                if (task.isSuccessful) {
                                    Toast.makeText(context, "Registration Successful!", Toast.LENGTH_SHORT).show()
                                    navController.navigate("programmes") { popUpTo("login") { inclusive = true } }
                                } else {
                                    Toast.makeText(context, "Registration Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                    } else {
                        Toast.makeText(context, "Please enter valid email and 6+ char password", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text("Register")
                }
            }
        }
    }
}


// --- AboutUsScreen ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutUsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("About UTAMU") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary, navigationIconContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)) {
            item {
                Image(
                    painter = painterResource(id = R.drawable.utamulogo),
                    contentDescription = "UTAMU Logo",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .padding(bottom = 16.dp)
                )
                Text(
                    text = "UTAMU seeks and creates opportunities in technology and management sciences through innovative research, partnerships, students and alumni engagement. It is the only university in Uganda that has successfully infused the teaching and learning processes with appropriate information and communications technologies.\n\n" +
                            "UTAMU uses ‘blended learning’ techniques: An education program that combines online digital media with traditional classroom methods and independent study to implement learning. All UTAMU academic programmes are fully developed as e-learning programmes. All teaching, learning and assessment are done through the online e-learning platform for both campus and distance students.\n\n" +
                            "The academic programmes are designed to be always evolving to meet market needs and the emphasis of each curriculum is on critical thinking, creativity problem-solving, communications, collaboration and leadership.\n\n" +
                            "UTAMU offers students a unique and exceptional educational opportunity through a multi-sector approach, quality education and innovative research in emerging fields of technology and management sciences. UTAMU’s performance and reputation is as excellent as its staff, students, researchers and alumni.\n\n" +
                            "I invite you to explore our website - as we fulfil our motto – “For an Open Mind”",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

// --- SchoolsScreen ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchoolsScreen(navController: NavController) {
    val schoolCategories = SchoolRepository.getSchoolData()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Schools & Directorates") },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary, navigationIconContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(schoolCategories) { category ->
                Column(modifier = Modifier.padding(bottom = 16.dp)) {
                    Text(
                        text = category.categoryTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    category.items.forEach { school ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Text(text = school.name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(16.dp))
                        }
                    }
                }
            }
        }
    }
}

// --- StaffScreen ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffScreen(navController: NavController) {
    val staffCategories = StaffRepository.getStaffData()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("University Staff") },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary, navigationIconContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(staffCategories) { category ->
                ExpandableStaffCard(category = category)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

// --- HELPER COMPOSABLES ---
@Composable
fun ExpandableStaffCard(category: StaffCategory) {
    var isExpanded by remember { mutableStateOf(false) }
    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = category.categoryTitle, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                Icon(imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = if (isExpanded) "Collapse" else "Expand")
            }
            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    category.members.forEach { member ->
                        Column(modifier = Modifier.padding(bottom = 12.dp)) {
                            Text(text = member.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                            Text(text = member.position, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp), onClick = onClick) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun ProgrammeCard(name: String, navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        onClick = {
            when (name) {
                "Masters Degree Programmes" -> navController.navigate("masters_list")
                "Postgraduate Diploma Programmes" -> navController.navigate("postgraduate_diploma_list")
                "Bachelors Degree Programmes" -> navController.navigate("bachelors_list")
                "Diploma Programmes" -> navController.navigate("diploma_list")
                "Certificate Programmes" -> navController.navigate("certificate_list")
            }
        }
    ) {
        Text(text = name, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    }
}

// --- Universal Data Class to hold programme details for display ---
data class ProgrammeDisplay(
    val id: String,
    val title: String,
    val description: String,
    val duration: String,
    val tuition: String,
    val semesters: List<SemesterDisplay>
)

data class SemesterDisplay(
    val title: String,
    val courses: List<CourseDisplay>
)

data class CourseDisplay(
    val code: String,
    val name: String,
    val cu: Int
)

// --- Search and Conversion Function ---
fun findProgrammeDetailsById(programmeId: String?): ProgrammeDisplay? {
    if (programmeId == null) return null

    BachelorsProgrammesRepository.getProgrammeById(programmeId)?.let { p ->
        return ProgrammeDisplay(
            id = p.id, title = p.title, description = p.description, duration = p.duration, tuition = p.tuition,
            semesters = p.semesters.map { s ->
                SemesterDisplay(title = s.title, courses = s.courses.map { c -> CourseDisplay(c.code, c.name, c.cu) })
            }
        )
    }

    MastersProgrammesRepository.getProgrammeById(programmeId)?.let { p ->
        return ProgrammeDisplay(
            id = p.id, title = p.title, description = p.description, duration = p.duration, tuition = p.tuition,
            semesters = p.semesters.map { s ->
                SemesterDisplay(title = s.title, courses = s.courses.map { c -> CourseDisplay(c.code, c.name, c.cu) })
            }
        )
    }

    DiplomaProgrammesRepository.getProgrammeById(programmeId)?.let { p ->
        return ProgrammeDisplay(
            id = p.id, title = p.title, description = p.description, duration = p.duration, tuition = p.tuition,
            semesters = p.semesters.map { s ->
                SemesterDisplay(title = s.title, courses = s.courses.map { c -> CourseDisplay(c.code, c.name, c.cu) })
            }
        )
    }

    PostgraduateDiplomaProgrammesRepository.getProgrammeById(programmeId)?.let { p ->
        return ProgrammeDisplay(
            id = p.id, title = p.title, description = p.description, duration = p.duration, tuition = p.tuition,
            semesters = p.semesters.map { s ->
                SemesterDisplay(title = s.title, courses = s.courses.map { c -> CourseDisplay(c.code, c.name, c.cu) })
            }
        )
    }

    CertificateProgrammesRepository.getProgrammeById(programmeId)?.let { p ->
        return ProgrammeDisplay(
            id = p.id, title = p.title, description = p.description, duration = p.duration, tuition = p.tuition,
            semesters = p.semesters.map { s ->
                SemesterDisplay(title = s.title, courses = s.courses.map { c -> CourseDisplay(c.code, c.name, c.cu) })
            }
        )
    }

    return null
}


// --- LIST SCREENS ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MastersListScreen(navController: NavController) {
    val programmes = MastersProgrammesRepository.getProgrammes().map { p ->
        ProgrammeDisplay(p.id, p.title, p.description, "", "", emptyList())
    }
    ProgrammeListScaffold(title = "Masters Programmes", programmes = programmes, navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BachelorsListScreen(navController: NavController) {
    val programmes = BachelorsProgrammesRepository.getProgrammes().map { p ->
        ProgrammeDisplay(p.id, p.title, p.description, "", "", emptyList())
    }
    ProgrammeListScaffold(title = "Bachelors Programmes", programmes = programmes, navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiplomaListScreen(navController: NavController) {
    val programmes = DiplomaProgrammesRepository.getProgrammes().map { p ->
        ProgrammeDisplay(p.id, p.title, p.description, "", "", emptyList())
    }
    ProgrammeListScaffold(title = "Diploma Programmes", programmes = programmes, navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostgraduateDiplomaListScreen(navController: NavController) {
    val programmes = PostgraduateDiplomaProgrammesRepository.getProgrammes().map { p ->
        ProgrammeDisplay(p.id, p.title, p.description, "", "", emptyList())
    }
    ProgrammeListScaffold(title = "Postgraduate Diplomas", programmes = programmes, navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CertificateListScreen(navController: NavController) {
    val programmes = CertificateProgrammesRepository.getProgrammes().map { p ->
        ProgrammeDisplay(p.id, p.title, p.description, "", "", emptyList())
    }
    ProgrammeListScaffold(title = "Certificate Programmes", programmes = programmes, navController = navController)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgrammeListScaffold(title: String, programmes: List<ProgrammeDisplay>, navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary, navigationIconContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier
            .padding(paddingValues)
            .padding(horizontal = 16.dp)) {
            items(programmes) { programme ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    onClick = { navController.navigate("programme_detail/${programme.id}") }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(programme.title, style = MaterialTheme.typography.titleLarge)
                        Text(programme.description, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgrammeDetailScreen(programme: ProgrammeDisplay, navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(programme.title) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary, navigationIconContentColor = MaterialTheme.colorScheme.onPrimary)
            )
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier
            .padding(paddingValues)
            .padding(16.dp)) {
            item {
                Text(programme.title, style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(programme.description, style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Duration: ${programme.duration}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                Text("Tuition: ${programme.tuition}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(24.dp))
            }
            items(programme.semesters) { semester ->
                Text(text = semester.title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)) {
                    Text("Code", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("Course Name", modifier = Modifier.weight(3f), fontWeight = FontWeight.Bold)
                    Text("CU", modifier = Modifier.weight(0.5f), fontWeight = FontWeight.Bold, textAlign = TextAlign.End)
                }
                semester.courses.forEach { course ->
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)) {
                        Text(course.code, modifier = Modifier.weight(1f))
                        Text(course.name, modifier = Modifier.weight(3f))
                        Text(course.cu.toString(), modifier = Modifier.weight(0.5f), textAlign = TextAlign.End)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    UTAMUAppTheme {
        AppNavigation()
    }
}
