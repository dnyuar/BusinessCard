package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCard(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun NameAndImage(name: String, modifier: Modifier = Modifier) {
    val image = painterResource(id = R.drawable.android_logo)
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = image,
            contentDescription = "An android logo",
            modifier = modifier.size(200.dp)
        )

        Text(
            text = name,
            modifier = Modifier,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )

        Text(
            text = "Android Developer",
            modifier = Modifier
        )
    }
}

@Composable
fun ContactDetails(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.baseline_email_24),
                contentDescription = "Email icon"
            )

            Spacer(modifier = modifier.width(16.dp))

            Text(
                text = "dnyuar22@gmail.com"
            )
        }

        Row(
            horizontalArrangement = Arrangement.Center
        ) {

            Icon(
                painter = painterResource(id = R.drawable.outline_call_24),
                contentDescription = "Phone icon"
            )

            Spacer(modifier = modifier.width(20.dp))

            Text(
                text = "123-456-7890"
            )
        }

        Row(horizontalArrangement = Arrangement.Center) {

            Icon(
                painter = painterResource(id = R.drawable.share_24dp_e3e3e3_fill0_wght400_grad0_opsz24),
                contentDescription = "Share icon"
            )

            Spacer(modifier = modifier.width(20.dp))

            Text(
                text = "@dnyuar"
            )
        }
    }
}

@Composable
fun BusinessCard(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFE57373))
            .padding(16.dp)
    ) {
        NameAndImage(
            name = name,
            modifier = modifier
                .align(Alignment.Center)
        )
        ContactDetails(
            modifier = modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        BusinessCard(name = "Deng Nyuar", modifier = Modifier)
    }
}