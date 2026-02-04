package ru.WhatIsLove.BusinessCard.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import ru.WhatIsLove.BusinessCard.R
import ru.WhatIsLove.BusinessCard.ui.composables.NameInformation
import ru.WhatIsLove.BusinessCard.ui.composables.ContactInformation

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