package ru.WhatIsLove.BusinessCard

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import ru.WhatIsLove.BusinessCard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier) { innerPadding ->
                    BusinessCardScreen(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .background(color = colorResource(R.color.grey))
                    )
                }
            }
        }
    }
}


@Composable
fun BusinessCardScreen(modifier: Modifier = Modifier) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    if (isLandscape) {
        BusinessCardLandscape(modifier)
    } else {
        BusinessCardPortrait(modifier)
    }
}

@Composable
fun BusinessCardPortrait(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceAround,
        horizontalAlignment = Alignment.CenterHorizontally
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

@Composable
fun BusinessCardLandscape(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NameInformation(
            painterResource(R.drawable.avatar),
            stringResource(R.string.name),
            stringResource(R.string.group),
            modifier = Modifier.weight(1f)
        )
        ContactInformation(
            stringResource(R.string.phone),
            stringResource(R.string.tg),
            stringResource(R.string.email),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun NameInformation(
    avatar: Painter,
    name: String,
    group: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = avatar,
            contentDescription = "Аватар",
            modifier = Modifier.size(dimensionResource(R.dimen.image_size))
        )
        Text(
            text = name,
            fontSize = dimensionResource(R.dimen.text_large).value.sp,
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
        )
        Text(
            text = group,
            fontSize = dimensionResource(R.dimen.text_medium).value.sp,
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
        )
    }
}

data class ContactInfo(
    val icon: Int,
    val text: String,
    val desc: String
)

@Composable
fun ContactRow(
    iconResId: Int,
    text: String,
    contentDescription: String? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = iconResId),
            contentDescription = contentDescription,
            modifier = Modifier.size(dimensionResource(R.dimen.icon_size))
        )

        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.padding_icon)))

        Text(
            text = text,
            fontSize = dimensionResource(R.dimen.text_medium).value.sp,
            color = Color.Black
        )
    }
}
@Composable
fun ContactInformation(
    phone: String,
    tg: String,
    email: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val contacts = listOf(
            ContactInfo(icon = R.drawable.phone, text = phone, desc = "Phone"),
            ContactInfo(icon = R.drawable.telegram, text = tg, desc = "Telegram"),
            ContactInfo(icon = R.drawable.mail, text = email, desc = "Email")
        )

        contacts.forEach { contact ->
            ContactRow(
                iconResId = contact.icon,
                text = contact.text,
                contentDescription = contact.desc,
                modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_small_2))
            )
        }
    }
}

@Preview(showBackground = true, locale = "ru")
@Composable
fun BusinessCardPreview(modifier: Modifier = Modifier) {
    BusinessCardTheme {
        Column(
            modifier = modifier.background(colorResource(R.color.grey)),
            verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.CenterHorizontally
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