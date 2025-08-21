package com.example.nearbyconnectionstest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nearbyconnectionstest.ui.components.ActionButton
import com.example.nearbyconnectionstest.ui.components.RoundedIcon
import com.example.nearbyconnectionstest.ui.theme.NearbyConnectionsTestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NearbyConnectionsTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainContent(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Title()
        Spacer(Modifier.height(32.dp))
        ConnectivityButtons()
    }
}

@Composable
fun Title() {
    RoundedIcon(
        iconResId = R.drawable.outline_android_wifi_3_bar_24,
        contentDescription = "Connectivity icon"
    )
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = "Nearby Connections Test",
        style = MaterialTheme.typography.titleLarge
    )
}

@Composable
fun ConnectivityButtons() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth(0.5f)
    ) {
        Text(
            "Advertising",
            style = MaterialTheme.typography.titleMedium
        )
        ActionButton(
            text = "Start Advertising",
            icon = Icons.Default.PlayArrow,
            onClick = {}
        )
        ActionButton(
            text = "Stop Advertising",
            icon = Icons.Default.PlayArrow,
            onClick = {},
            isDisabled = true
        )
        Spacer(
            modifier = Modifier.height(24.dp)
        )
        Text(
            "Discovery",
            style = MaterialTheme.typography.titleMedium
        )
        ActionButton(
            text = "Start Discovery",
            icon = Icons.Default.PlayArrow,
            onClick = {}
        )
        ActionButton(
            text = "Stop Discovery",
            icon = Icons.Default.PlayArrow,
            onClick = {},
            isDisabled = true
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainContentPreview() {
    NearbyConnectionsTestTheme {
        MainContent()
    }
}