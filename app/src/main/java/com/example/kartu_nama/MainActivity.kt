package com.example.kartu_nama

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFDDE6D5)
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    val backgroundColor = Color(0xFFDDE6D5)
    val primaryTextColor = Color(0xFF000000)
    val secondaryTextColor = Color(0xFF006E3C)
    val logoBackground = Color(0xFF073042)
    val iconColor = Color(0xFF006E3C)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        // Bagian Tengah
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "John Smith",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = primaryTextColor, // 🖤 Nama hitam
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "Graphic Designer",
                fontSize = 20.sp,
                color = secondaryTextColor, // 💚 Hijau Android
                fontWeight = FontWeight.SemiBold
            )

        }

        // Bagian Kontak di Bawah
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 50.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactItem(
                icon = Icons.Default.Phone,
                text = "+123 456 7890",
                iconColor = iconColor,
                textColor = Color.Black
            )
            ContactItem(
                icon = Icons.Default.Share,
                text = "@ThinkCompany",
                iconColor = iconColor,
                textColor = Color.Black
            )
            ContactItem(
                icon = Icons.Default.Email,
                text = "JohnSmithGD@gmail.com",
                iconColor = iconColor,
                textColor = Color.Black
            )
        }
    }
}

@Composable
fun ContactItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    iconColor: Color,
    textColor: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = iconColor)
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = text, fontSize = 14.sp, color = textColor)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBusinessCard() {
    MaterialTheme {
        BusinessCard()
    }
}
