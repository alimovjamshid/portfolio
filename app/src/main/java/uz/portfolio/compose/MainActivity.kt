package uz.portfolio.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101828)
private val Blue = Color(0xFF4169E1)
private val Background = Color(0xFFF5F7FB)
private val Muted = Color(0xFF667085)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PortfolioApp() }
    }
}

data class Project(
    val title: String,
    val category: String,
    val description: String,
    val technologies: List<String>
)

private val projects = listOf(
    Project("MebelBor", "Marketplace", "Mebel va interyer mahsulotlarini ko‘rish hamda AR orqali joylashtirish imkonini beruvchi ilova.", listOf("Kotlin", "Jetpack Compose", "Firebase")),
    Project("Sulton Market", "Delivery", "Oziq-ovqat buyurtma qilish va yetkazib berish uchun mobil ilova.", listOf("Compose", "REST API", "Maps")),
    Project("Kvadratik", "Education", "Matematika darslari, testlar va o‘quv jarayonini boshqarish platformasi.", listOf("Kotlin", "Room", "MVVM"))
)

@Composable
fun PortfolioApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Bosh sahifa", "Loyihalar", "Men haqimda", "Aloqa")

    Scaffold(
        containerColor = Background,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                val icons = listOf(Icons.Default.Home, Icons.Default.Work, Icons.Default.Person, Icons.Default.Email)
                tabs.forEachIndexed { index, title ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icons[index], contentDescription = title) },
                        label = { Text(title, fontSize = 10.sp) }
                    )
                }
            }
        }
    ) { padding ->
        when (selectedTab) {
            0 -> HomeScreen(Modifier.padding(padding), onProjects = { selectedTab = 1 })
            1 -> ProjectsScreen(Modifier.padding(padding))
            2 -> AboutScreen(Modifier.padding(padding))
            else -> ContactScreen(Modifier.padding(padding))
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onProjects: () -> Unit) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(52.dp).clip(CircleShape).background(Blue),
                    contentAlignment = Alignment.Center
                ) { Text("JA", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp) }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("JAMSHID ALIMOV", fontWeight = FontWeight.Bold, color = Navy, letterSpacing = 1.sp)
                    Text("Android Developer", color = Muted, fontSize = 13.sp)
                }
            }
        }
        item {
            Column(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                    .background(Navy).padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("SALOM! MEN", color = Color(0xFFB9C7FF), fontWeight = FontWeight.SemiBold)
                Text("G‘oyalarni mobil ilovalarga aylantiraman.", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.Bold, lineHeight = 36.sp)
                Text("Kotlin va Jetpack Compose yordamida zamonaviy, qulay va tezkor Android ilovalar yarataman.", color = Color(0xFFD0D5DD), lineHeight = 23.sp)
                Button(onClick = onProjects, colors = ButtonDefaults.buttonColors(containerColor = Blue)) {
                    Text("Loyihalarimni ko‘rish")
                }
            }
        }
        item { SectionTitle("Qisqacha") }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("5+", "Yil tajriba", Modifier.weight(1f))
                StatCard("10+", "Loyiha", Modifier.weight(1f))
                StatCard("3", "Asosiy stack", Modifier.weight(1f))
            }
        }
        item { SectionTitle("Asosiy ko‘nikmalar") }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SkillBar("Kotlin", 0.90f)
                SkillBar("Jetpack Compose", 0.85f)
                SkillBar("Firebase", 0.78f)
                SkillBar("REST API", 0.82f)
            }
        }
        item { Text("Tanlangan loyihalar", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Navy) }
        items(projects.take(2)) { ProjectCard(it) }
    }
}

@Composable
fun ProjectsScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { ScreenHeading("Loyihalar", "Amalga oshirilgan ishlarim bilan tanishing.") }
        items(projects) { ProjectCard(it) }
    }
}

@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ScreenHeading("Men haqimda", "Dasturlashga qiziqish va tajriba.")
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Assalomu alaykum!", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Navy)
                Text(
                    "Men Jamshidman — mobil ilovalar ishlab chiquvchisiman. Android platformasida Kotlin, Jetpack Compose va zamonaviy arxitektura yondashuvlaridan foydalanib ishlayman.",
                    color = Muted, lineHeight = 24.sp
                )
                Divider()
                InfoLine("Yo‘nalish", "Android Development")
                InfoLine("Til", "Kotlin")
                InfoLine("UI", "Jetpack Compose")
                InfoLine("Arxitektura", "MVVM / Clean Architecture")
            }
        }
        SectionTitle("Texnologiyalar")
        FlowChips(listOf("Kotlin", "Jetpack Compose", "Coroutines", "Flow", "Room", "Retrofit", "Firebase", "Git"))
    }
}

@Composable
fun ContactScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ScreenHeading("Aloqa", "Hamkorlik yoki yangi loyiha haqida gaplashamiz.")
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                InfoLine("Email", "hello@example.com")
                InfoLine("Telegram", "@username")
                InfoLine("GitHub", "github.com/username")
                Text("Eslatma: ushbu ma’lumotlarni o‘zingizning haqiqiy kontaktlaringiz bilan almashtiring.", color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun ProjectCard(project: Project) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(project.category.uppercase(), color = Blue, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(project.title, color = Navy, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text(project.description, color = Muted, lineHeight = 22.sp)
            FlowChips(project.technologies)
        }
    }
}

@Composable
fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(vertical = 16.dp, horizontal = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Blue)
            Text(label, fontSize = 11.sp, color = Muted, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun SkillBar(name: String, progress: Float) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(name, color = Navy, fontWeight = FontWeight.Medium)
            Text("${(progress * 100).toInt()}%", color = Muted, fontSize = 12.sp)
        }
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(7.dp).clip(CircleShape),
            color = Blue,
            trackColor = Color(0xFFE4E7EC)
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(title, color = Navy, fontSize = 20.sp, fontWeight = FontWeight.Bold)
}

@Composable
fun ScreenHeading(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, color = Navy, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted)
    }
}

@Composable
fun InfoLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted)
        Text(value, color = Navy, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun FlowChips(items: List<String>) {
    // Simple responsive wrapping without an additional layout dependency.
    Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
        items.chunked(3).forEach { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                rowItems.forEach { item ->
                    Surface(color = Color(0xFFEEF2FF), shape = RoundedCornerShape(50)) {
                        Text(item, modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp), color = Blue, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
