package com.example.nearbyconnectionstest.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nearbyconnectionstest.R
import com.example.nearbyconnectionstest.ui.theme.NearbyConnectionsTestTheme

@Composable
fun RoundedIcon(
    iconResId: Int,
    contentDescription: String = "",
) {
    val colors = MaterialTheme.colorScheme

    Image(
        painter = painterResource(id = iconResId),
        contentDescription = contentDescription,
        modifier = Modifier
            .size(32.dp)
            .border(2.dp, colors.primary, CircleShape)
            .padding(6.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Fit,
        colorFilter = ColorFilter.tint(colors.primary)
    )
}

@Preview(showBackground = true)
@Composable
fun RoundedIconPreview() {
    NearbyConnectionsTestTheme {
        RoundedIcon(
            iconResId = R.drawable.outline_android_wifi_3_bar_24,
            contentDescription = "Connectivity icon"
        )
    }
}