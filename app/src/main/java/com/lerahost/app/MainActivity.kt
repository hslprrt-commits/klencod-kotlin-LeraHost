
package com.lerahost.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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

private val Background = Color(0xFF09090D)
private val Panel = Color(0xFF171720)
private val Accent = Color(0xFF9875FF)

class MainActivity : ComponentActivity() {

    private val prefs by lazy {
        getSharedPreferences("lerahost_settings", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var accepted by remember {
                mutableStateOf(prefs.getBoolean("hosting_warning_accepted", false))
            }

            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Background,
                    surface = Panel,
                    primary = Accent
                )
            ) {
                if (!accepted) {
                    WarningScreen(
                        onAccept = {
                            prefs.edit()
                                .putBoolean("hosting_warning_accepted", true)
                                .apply()
                            accepted = true
                        }
                    )
                } else {
                    DashboardScreen()
                }
            }
        }
    }
}

@Composable
private fun WarningScreen(onAccept: () -> Unit) {
    var checked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(22.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "LeraHost",
            color = Accent,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(28.dp))

        Text(
            "YOUR DEVICE IS THE SERVER",
            color = Color.White,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "جهازك هو السيرفر المستضيف فعلياً",
            color = Accent,
            fontSize = 17.sp
        )

        Spacer(Modifier.height(22.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = Panel),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    "تنبيه مهم قبل المتابعة",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(Modifier.height(14.dp))

                val warnings = listOf(
                    "سيتم استخدام موارد جهازك مثل CPU وRAM.",
                    "الاستضافة تحتاج اتصال إنترنت مستمراً.",
                    "قد يرتفع استهلاك البطارية وحرارة الجهاز.",
                    "إيقاف الجهاز أو انقطاع الاتصال يؤثر على السيرفر.",
                    "أنت تتحكم بالسيرفرات التي تنشئها."
                )

                warnings.forEach {
                    Text(
                        "• $it",
                        color = Color.LightGray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(vertical = 5.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Accent
                )
            )

            Text(
                "قرأت التحذير وأوافق على استخدام جهازي للاستضافة.",
                color = Color.White,
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(14.dp))

        Button(
            onClick = onAccept,
            enabled = checked,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Accent,
                disabledContainerColor = Color.DarkGray
            )
        ) {
            Text("موافقة ومتابعة", color = Color.White)
        }

        Spacer(Modifier.height(12.dp))

        Text(
            "الموافقة لا تشغّل الاستضافة تلقائياً.",
            color = Color.Gray,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            "LeraHost",
            color = Accent,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "HOST CONTROL CENTER",
            color = Color.Gray,
            fontSize = 12.sp
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = Panel)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("Host Status", color = Color.Gray)
                Text(
                    "INACTIVE",
                    color = Color(0xFFFFC66D),
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "لم يتم تشغيل محرك الاستضافة بعد.",
                    color = Color.LightGray
                )
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = Panel)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("My Servers", color = Color.White)
                Spacer(Modifier.height(8.dp))
                Text("لا توجد سيرفرات حالياً", color = Color.Gray)
            }
        }
    }
}
