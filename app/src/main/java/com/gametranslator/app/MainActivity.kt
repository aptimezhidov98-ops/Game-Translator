
package com.gametranslator.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                GameTranslatorScreen()
            }
        }
    }
}

@Composable
fun GameTranslatorScreen() {
    var sourceLanguage by remember { mutableStateOf("Автоопределение") }
    var targetLanguage by remember { mutableStateOf("Русский") }
    var isRunning by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "GAME TRANSLATOR",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Автоматический перевод игр",
                style = MaterialTheme.typography.bodyLarge
            )

            HorizontalDivider()

            Text(
                text = "Язык оригинала",
                style = MaterialTheme.typography.titleMedium
            )

            LanguageSelector(
                value = sourceLanguage,
                options = listOf(
                    "Автоопределение",
                    "Английский",
                    "Японский",
                    "Китайский",
                    "Корейский",
                    "Немецкий",
                    "Французский"
                ),
                onChange = { sourceLanguage = it }
            )

            Text(
                text = "Язык перевода",
                style = MaterialTheme.typography.titleMedium
            )

            LanguageSelector(
                value = targetLanguage,
                options = listOf(
                    "Русский",
                    "Английский"
                ),
                onChange = { targetLanguage = it }
            )

            HorizontalDivider()

            Text(
                text = "Режим отображения",
                style = MaterialTheme.typography.titleMedium
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Замена оригинального текста")
                    Text(
                        text = "Оригинал будет закрываться, а перевод размещаться на его месте.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Состояние переводчика")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isRunning) "Активен" else "Не запущен",
                        color = if (isRunning)
                            MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.secondary
                    )
                }
            }

            Button(
                onClick = { isRunning = !isRunning },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    if (isRunning) "Остановить" else "Настроить перевод"
                )
            }

            Text(
                text = "Game Translator • Версия 1.0",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun LanguageSelector(
    value: String,
    options: List<String>,
    onChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(value)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
