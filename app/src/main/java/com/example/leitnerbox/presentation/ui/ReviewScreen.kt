package com.example.leitnerbox.presentation.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.with
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.leitnerbox.data.Card
import com.example.leitnerbox.presentation.tts.TtsManager
import com.example.leitnerbox.presentation.viewmodel.ReviewViewModel
import com.example.leitnerbox.presentation.viewmodel.SettingsViewModel
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun ReviewScreen(
    viewModel: ReviewViewModel,
    settingsViewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val currentCard = uiState.currentCard
    val isLanguageMissing by viewModel.isLanguageMissing.collectAsState()
    val userSettings by settingsViewModel.userSettings.collectAsState()

    if (isLanguageMissing) {
        TtsDownloadPrompt()
    }

    if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else if (currentCard != null) {
        var isFront by remember { mutableStateOf(true) }

        // When the current card changes, reset the view to the front.
        LaunchedEffect(currentCard) {
            isFront = true
            if (userSettings.autoPlayTts) {
                currentCard?.germanWord?.let { viewModel.onSpeakWord(it) }
            }
        }

        AnimatedContent(targetState = isFront, transitionSpec = {
            fadeIn(animationSpec = tween(220)) with fadeOut(animationSpec = tween(220))
        }) { cardIsFront ->
            if (cardIsFront) {
                FrontCardView(
                    card = currentCard,
                    onSpeakerClick = { viewModel.onSpeakWord(currentCard.germanWord) },
                    onCardClick = { isFront = false }
                )
            } else {
                BackCardView(
                    card = currentCard,
                    onKnewIt = { viewModel.onAnswer(currentCard, knewIt = true) },
                    onForgot = { viewModel.onAnswer(currentCard, knewIt = false) }
                )
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("You're all done for today!")
        }
    }
}

@Composable
fun TtsDownloadPrompt() {
    val context = LocalContext.current
    AlertDialog(
        onDismissRequest = { },
        title = { Text("Missing Language Pack") },
        text = { Text("To use the text-to-speech feature, please download the German language pack from the system settings.") },
        confirmButton = {
            Button(onClick = {
                val intent = TtsManager.createTtsDownloadIntent()
                context.startActivity(intent)
            }) {
                Text("Download")
            }
        }
    )
}

@Composable
fun FrontCardView(card: Card, onSpeakerClick: () -> Unit, onCardClick: () -> Unit) {
    Card(modifier = Modifier
        .fillMaxSize()
        .clickable(onClick = onCardClick)) {
        Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = card.germanWord, style = MaterialTheme.typography.h3)
                Spacer(Modifier.height(16.dp))
                IconButton(onClick = onSpeakerClick) {
                    Icon(Icons.Default.VolumeUp, contentDescription = "Pronounce")
                }
            }
            Text(
                text = card.lessonTag,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                style = MaterialTheme.typography.caption
            )
        }
    }
}

@Composable
fun BackCardView(card: Card, onKnewIt: () -> Unit, onForgot: () -> Unit) {
    Card(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.End // For RTL
        ) {
            Text(card.persianPronunciation, textAlign = TextAlign.Right)
            Text(card.persianMeaning, style = MaterialTheme.typography.h5, textAlign = TextAlign.Right)
            Spacer(Modifier.height(24.dp))
            Text(card.germanExample, style = MaterialTheme.typography.body1, textAlign = TextAlign.Left)
            Text(card.persianSentenceMeaning, style = MaterialTheme.typography.body2, textAlign = TextAlign.Right)

            Spacer(Modifier.weight(1f))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Button(onClick = onForgot, colors = ButtonDefaults.buttonColors(backgroundColor = Color.Red)) {
                    Text("یادم نیست")
                }
                Button(onClick = onKnewIt, colors = ButtonDefaults.buttonColors(backgroundColor = Color.Green)) {
                    Text("بلدم")
                }
            }
        }
    }
}
