package com.th557.noor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkGreen = Color(0xFF123D32)
private val Gold = Color(0xFFD5B477)
private val Background = Color(0xFFF7F5EF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NoorApp()
        }
    }
}

@Composable
fun NoorApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    val tabs = listOf("الرئيسية", "القرآن", "الأذكار", "الصلاة", "المزيد")
    val symbols = listOf("⌂", "۞", "◉", "☾", "⋯")

    MaterialTheme {
        CompositionLocalProvider(
            LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Rtl
        ) {
            Scaffold(
                containerColor = Background,
                bottomBar = {
                    NavigationBar(containerColor = Color.White) {
                        tabs.forEachIndexed { index, title ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = {
                                    Text(symbols[index], fontSize = 21.sp)
                                },
                                label = {
                                    Text(title, fontSize = 10.sp)
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = DarkGreen,
                                    selectedTextColor = DarkGreen,
                                    indicatorColor = Color(0xFFE8EFEA)
                                )
                            )
                        }
                    }
                }
            ) { padding ->
                when (selectedTab) {
                    0 -> HomeScreen(Modifier.padding(padding))
                    else -> SectionScreen(
                        tabs[selectedTab],
                        Modifier.padding(padding)
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Text(
                "NOOR  نور",
                color = DarkGreen,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "رفيقك في طريق الخير",
                color = Color.Gray,
                fontSize = 14.sp
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = DarkGreen
                )
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "السلام عليكم ورحمة الله",
                        color = Gold,
                        fontSize = 15.sp
                    )
                    Text(
                        "واذكر ربك كثيراً",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "ابدأ يومك بذكر الله",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp
                    )
                }
            }
        }

        item {
            Text(
                "أقسام نور",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen
            )
        }

        item {
            val sections = listOf(
                "📖 القرآن الكريم" to "قراءة وتدبر",
                "🤲 حصن المسلم" to "أذكار الصباح والمساء",
                "🕌 الصلاة" to "مواقيت الصلاة والقبلة",
                "📚 الحديث الشريف" to "السنة النبوية",
                "🌙 السيرة النبوية" to "حياة الرسول ﷺ",
                "⭐ المفضلة" to "ما حفظته من محتوى"
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                sections.forEach { (title, subtitle) ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(Modifier.padding(17.dp)) {
                            Text(
                                title,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DarkGreen
                            )
                            Text(
                                subtitle,
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                "نورٌ لحياتك، وذكرٌ لآخرتك",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                textAlign = TextAlign.Center,
                color = DarkGreen,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun SectionScreen(title: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Background),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                title,
                color = DarkGreen,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "هذا القسم قيد التطوير",
                color = Color.Gray,
                fontSize = 15.sp
            )
        }
    }
}
