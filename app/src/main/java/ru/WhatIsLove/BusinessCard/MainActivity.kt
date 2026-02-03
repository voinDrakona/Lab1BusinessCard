package ru.WhatIsLove.BusinessCard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import ru.WhatIsLove.BusinessCard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        verticalArrangement = Arrangement.Center
                    ) {
                        NameInformation(
                            painterResource(R.drawable.avatar),
                            stringResource(R.string.name),
                            stringResource(R.string.group)
                        )
                        ContactInformation(
                            stringResource(R.string.phone),
                            stringResource(R.string.tg),
                            stringResource(R.string.email)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NameInformation(avatar: Painter, name: String, group: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {
        Image(
            painter = avatar,
            contentDescription = null
        )
        Text(
            text = name
        )
        Text(
            text = group
        )
    }
}

@Composable
fun ContactInformation(phone: String, tg: String, email: String, modifier: Modifier = Modifier) {
    Column (
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        Text(
            text = phone,
            fontSize = 10.sp,
            lineHeight = 12.sp
        )
        Text(
            text = tg,
            fontSize = 10.sp
        )
        Text(
            text = email,
            fontSize = 10.sp
        )
    }
}

@Preview(showBackground = true, locale = "ru")
@Composable
fun BusinessCardPreview(modifier: Modifier = Modifier) {
    BusinessCardTheme {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = modifier
        ) {
            NameInformation(
                painterResource(R.drawable.avatar),
                stringResource(R.string.name),
                stringResource(R.string.group)
            )
            ContactInformation(
                stringResource(R.string.phone),
                stringResource(R.string.tg),
                stringResource(R.string.email)
            )
        }
    }
}