package com.example.nearbyconnectionstest.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nearbyconnectionstest.ui.theme.NearbyConnectionsTestTheme

@Composable
fun ActionButton(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
    isDisabled: Boolean = false
) {
    val colors = MaterialTheme.colorScheme

    Button(
        onClick = onClick,
        enabled = !isDisabled,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.primary,
            contentColor = colors.onPrimary
        ),
        elevation = null,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = "Button icon",
            tint = colors.onPrimary
        )
        Spacer(
            modifier = Modifier.width(6.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ActionButtonPreview() {
    NearbyConnectionsTestTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(
                8.dp,
                Alignment.CenterVertically
            ),
        ) {
            ActionButton(
                text = "Send",
                icon = Icons.AutoMirrored.Filled.Send,
                onClick = {},
                isDisabled = false
            )
            ActionButton(
                text = "Send",
                icon = Icons.AutoMirrored.Filled.Send,
                onClick = {},
                isDisabled = true
            )
        }
    }
}