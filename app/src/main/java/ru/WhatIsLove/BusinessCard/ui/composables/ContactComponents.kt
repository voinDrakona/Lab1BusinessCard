package ru.WhatIsLove.BusinessCard.ui.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import ru.WhatIsLove.BusinessCard.R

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
            contentDescription = stringResource(R.string.avatar_description),
            modifier = Modifier.size(dimensionResource(R.dimen.image_size))
        )
        Text(
            text = name,
            fontSize = dimensionResource(R.dimen.text_large).value.sp,
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_small)),
            color = MaterialTheme.colorScheme.onPrimary
        )
        Text(
            text = group,
            fontSize = dimensionResource(R.dimen.text_medium).value.sp,
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_small)),
            color = MaterialTheme.colorScheme.onPrimary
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
            color = MaterialTheme.colorScheme.onPrimary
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
            ContactInfo(icon = R.drawable.phone, text = phone, desc = stringResource(R.string.phone_icon_description)),
            ContactInfo(icon = R.drawable.telegram, text = tg, desc = stringResource(R.string.telegram_icon_description)),
            ContactInfo(icon = R.drawable.mail, text = email, desc = stringResource(R.string.email_icon_description))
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