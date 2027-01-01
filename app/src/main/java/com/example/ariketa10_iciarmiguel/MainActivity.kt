package com.example.ariketa10_iciarmiguel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ariketa10_iciarmiguel.ui.theme.Ariketa10_IciarMiguelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ariketa10_IciarMiguelTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { Goiburua() }
                ) { innerPadding ->
                    BidaiakAPP(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Goiburua() {
    TopAppBar(
        title = {
            Text(text = stringResource(R.string.app_name))
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
        )
    )
}

@Composable
fun Body(modifier: Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Welcome
        Image(
            painter = painterResource(R.drawable.welcome_travel),
            contentDescription = "welcome",
            modifier = Modifier
                .size(250.dp)
                .padding(top = 16.dp)
        )

        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.hasiera_izenburua),
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Gehitu Bidaia
            Button(
                onClick = {}
            ) {
                Text(text = stringResource(R.string.btn_gehitu_bidaia))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Ezabatu Bidaia
            Button(
                onClick = {}
            ) {
                Text(text = stringResource(R.string.btn_ezabatu_bidaia))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Ikusi Bidaiak
            Button(
                onClick = {}
            ) {
                Text(text = stringResource(R.string.btn_ikusi_bidaiak))
            }
        }
    }
}

@Composable
fun BidaiakAPP(modifier: Modifier = Modifier) {
    Body(modifier)
}

@Preview(showBackground = true)
@Composable
fun BidaiakAPPPreview() {
    Ariketa10_IciarMiguelTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { Goiburua() }
        ) { innerPadding ->
            BidaiakAPP(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}