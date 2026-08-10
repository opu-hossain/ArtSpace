package com.example.artspace

import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposeCompilerApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.tooling.preview.Devices


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                val windowSize = calculateWindowSizeClass(this)
                Surface(
                    modifier = Modifier
                        .fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceLayout(
                        windowSizeClass = windowSize.widthSizeClass
                    )
                }
            }
        }
    }
}

@Composable
fun ArtSpaceLayout(windowSizeClass: WindowWidthSizeClass, modifier: Modifier = Modifier) {
    var currentIndex by remember {
        mutableStateOf(0)
    }
    val currentArtwork = artworkList[currentIndex]

    val onPreviousClick = {
        if(currentIndex > 0) {
            currentIndex--
        }
    }

    val onNextClick = {
        if(currentIndex < artworkList.size -1) {
            currentIndex++
        }
    }

    when(windowSizeClass) {
        WindowWidthSizeClass.Compact -> {
            Column(
                modifier = modifier
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                ArtworkDisplay(currentArtwork, Modifier.padding(top = 24.dp))
                Spacer(modifier = Modifier.weight(1f))
                ArtworkDetails(currentArtwork, Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(24.dp))
                ArtworkButtons(onPreviousClick, onNextClick, modifier = Modifier.fillMaxWidth())
            }
        }

        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(
                modifier = modifier
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ArtworkDisplay(currentArtwork, Modifier.weight(1f))
                Spacer(modifier = Modifier.width(24.dp))

                Column(
                    modifier = Modifier
                        .weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    ArtworkDetails(currentArtwork, Modifier.fillMaxWidth())
                    Spacer(modifier = modifier.height(24.dp))
                    ArtworkButtons(onPreviousClick, onNextClick, Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Phone")
@Composable
fun ArtSpaceLayoutCompactPreview() {
    ArtSpaceTheme {
        ArtSpaceLayout(
            windowSizeClass = WindowWidthSizeClass.Compact
        )
    }
}

@Preview(showBackground = true, name = "Tablet")
@Composable
fun ArtSpaceLayoutExpandedPreview() {
    ArtSpaceTheme {
        ArtSpaceLayout(
            windowSizeClass = WindowWidthSizeClass.Expanded
        )
    }
}

@Composable
fun ArtworkDisplay(currentArtwork: Artwork, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Image(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            painter = painterResource(currentArtwork.imageResId),
            contentDescription = currentArtwork.title
        )
    }
}

@Composable
fun ArtworkDetails(currentArtwork: Artwork, modifier: Modifier = Modifier) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = currentArtwork.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(
                modifier = Modifier
                    .height(8.dp)
            )

            Row(
                modifier = Modifier
            ) {

                Text (
                    text = currentArtwork.artist,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text (
                    text = currentArtwork.year,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(start = 4.dp)
                )
            }
        }
    }
}

@Composable
fun ArtworkButtons(onPrevious: () -> Unit, onNext: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(modifier = Modifier.weight(1f), onClick = onPrevious) {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Previous")
            Spacer(modifier = Modifier.width(4.dp))
            Text("Previous")
        }
        Button(modifier = Modifier.weight(1f), onClick = onNext) {
            Text("Next")
            Spacer(modifier = Modifier.width(4.dp))
            Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "Next")
        }
    }
}