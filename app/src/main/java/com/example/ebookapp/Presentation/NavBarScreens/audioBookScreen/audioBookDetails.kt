package com.example.ebookapp.Presentation.NavBarScreens.audioBookScreen

import android.annotation.SuppressLint
import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.PrimaryColour
import kotlinx.coroutines.delay

@Composable
fun AudioBookDetailsScreen(audioFile: String, navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())

    ) {
        AudioPlayerTopBar(navController = navController)
        AudioPlayerContent(audioFile = audioFile)
        AdditionalChapters()
    }
}

@Composable
fun AdditionalChapters() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            modifier = Modifier.padding(start = 16.dp, top = 16.dp),
            text = "All Chapters",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )

        val chapters = listOf(
            "Chapter 1" to "10:41",
            "Chapter 2" to "15:51",
            "Chapter 3" to "8:67",
            "Chapter 4" to "3:41",
            "Chapter 5" to "50:41"
        )

        chapters.forEach { (title, duration) ->
            ChapterCard(
                chapterTitle = title,
                duration = duration,
                onPlayClick = { /* handle play */ },
                onDownloadClick = { /* handle download */ }
            )
        }
    }
}

@Composable
fun ChapterCard(
    chapterTitle: String,
    duration: String,
    onPlayClick: () -> Unit,
    onDownloadClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(0.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFE9EDEF),
                            Color(0xFF48CBEC).copy(alpha = .3f)
                        )
                    )
                )
                .padding(start = 8.dp, top = 12.dp, bottom = 6.dp, end = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(0.6f),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = chapterTitle,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(text = duration, fontSize = 14.sp, color = Color.Black)
                }

                Icon(
                    painter = painterResource(id = R.drawable.icon_play),
                    contentDescription = "Play",
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { onPlayClick() },
                    tint = Color.Black
                )

                Spacer(modifier = Modifier.width(16.dp))

                Icon(
                    imageVector = Icons.Default.Download,
                    contentDescription = "Download",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { onDownloadClick() },
                    tint = Color.Black
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AudioPlayerContent(audioFile: String) {
    val context = LocalContext.current
    var sliderPosition by remember { mutableStateOf(0f) }
    val totalDuration = remember { mutableStateOf(0f) }
    var isPlaying by remember { mutableStateOf(false) }
    var isStopped by remember { mutableStateOf(false) }

    val mediaPlayer = remember {
        MediaPlayer()
    }

    LaunchedEffect(Unit) {
        // Load audio file from assets
        val afd = context.assets.openFd("a1.mp3")
        mediaPlayer.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
        mediaPlayer.prepare()
        totalDuration.value = mediaPlayer.duration.toFloat() / 1000f

    }
    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer.release()
        }
    }

    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            sliderPosition = mediaPlayer.currentPosition.toFloat() / 1000f
            delay(500)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF48CBEC).copy(alpha = .3f),
                            Color(0xFFE9EDEF),
                            Color.Cyan.copy(alpha = .1f)
                        )
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    modifier = Modifier
                        .size(100.dp)
                        .padding(start = 40.dp),
                    painter = painterResource(id = R.drawable.t2),
                    contentDescription = "Book"
                )
                Column(
                    modifier = Modifier
                        .padding(2.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "Atomic Habits",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "James Clear",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                }
                Text(
                    modifier = Modifier
                        .padding(end = 16.dp),
                    text = "Chapter 1",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
            Spacer(Modifier.height(16.dp))

            // SeekBar
            Slider(
                value = sliderPosition,
                onValueChange = {
                    sliderPosition = it
                    mediaPlayer.seekTo((it * 1000).toInt()) // Convert seconds to ms
                },
                valueRange = 0f..totalDuration.value.toFloat(),
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .padding(horizontal = 16.dp),
                colors = SliderDefaults.colors(
                    thumbColor = PrimaryColour.copy(alpha = .7f),
                    activeTrackColor = Color(0xFF48CBEC).copy(alpha = .5f),
                    inactiveTrackColor = Color(0xFFD1DCE8)
                ), thumb = {
                    Box(
                        modifier = Modifier
                            .size(18.dp) // your desired size
                            .background(
                                color = PrimaryColour.copy(alpha = 0.9f),
                                shape = CircleShape
                            )
                    )
                }
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    formatTime(totalDuration.value),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Thin,
                    color = Color.Black
                )
                Text(
                    " ${formatTime(sliderPosition)}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Thin,
                    color = Color.Black
                )
            }

            // Play and Pause buttons in parallel
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                // Play/Pause Button
                IconButton(
                    onClick = {
                        if (isStopped) {
                            isStopped = false
                            mediaPlayer.seekTo(0)
                            mediaPlayer.start()
                            isPlaying = true
                        } else {
                            if (isPlaying) {
                                mediaPlayer.pause()
                            } else {
                                mediaPlayer.start()
                            }
                            isPlaying = !isPlaying
                        }
                    }
                ) {
                    Icon(
                        tint = Color.Black,
                        modifier = Modifier.size(28.dp),
                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (isPlaying) "Pause" else "Play"
                    )
                }

                // Stop Button
                IconButton(
                    onClick = {
                        mediaPlayer.pause()
                        mediaPlayer.seekTo(0)
                        isPlaying = false
                        isStopped = true
                        sliderPosition = 0f
                    }
                ) {
                    Icon(
                        modifier = Modifier.size(28.dp),
                        tint = Color.Black,
                        imageVector = Icons.Default.Stop,
                        contentDescription = "Stop"
                    )
                }
            }
        }
    }
}


@SuppressLint("DefaultLocale")
fun formatTime(seconds: Float): String {
    val minutes = (seconds / 60).toInt()
    val secs = (seconds % 60).toInt()
    return String.format("%d:%02d", minutes, secs)
}

@Composable
fun AudioPlayerTopBar(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(PrimaryColour)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 16.dp)
                .size(28.dp)
                .clickable {
                    navController.popBackStack()
                }, tint = Color.White
        )
        Text(
            text = "Media Player",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
