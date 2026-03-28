package com.geet.android.allezbop

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

val presetColors = listOf(
    "#FF6B6B", "#FF8E53", "#FFC857", "#A8E063",
    "#56CCF2", "#6B8CFF", "#C77DFF", "#FF6EB4",
    "#B0B0B0", "#F5E6D3", "#FFC0CB", "#D4E8C2",
    "#1A1A2E", "#2C3E50", "#F8F9FA", "#E8D5B7"
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddRecSheet(
    onDismiss: () -> Unit,
    onAdd: (Rec) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var name by remember { mutableStateOf("") }
    var artist by remember { mutableStateOf("") }
    var score by remember { mutableFloatStateOf(5f) }
    var selectedHex by remember { mutableStateOf(presetColors[4]) }
    var hue by remember { mutableFloatStateOf(200f) }

    val customColor = Color.hsv(hue, 0.6f, 0.9f)
    val displayColor = selectedHex.toComposeColor()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
                .imePadding()
        ) {
            Text(
                "Log Album",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Album Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = artist,
                onValueChange = { artist = it },
                label = { Text("Artist") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                )
            )

            Spacer(Modifier.height(16.dp))

            // ── SCORE SLIDER ──
            Text(
                "Score: ${score.toInt()} / 10",
                style = MaterialTheme.typography.titleMedium
            )
            Slider(
                value = score,
                onValueChange = { score = it },
                valueRange = 0f..10f,
                steps = 9,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // ── COLOR PICKER ──
            Text("Vibe Color", style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(8.dp))

            // preview strip
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(displayColor)
            )

            Spacer(Modifier.height(12.dp))

            // preset swatches
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                presetColors.forEach { hex ->
                    val isSelected = hex == selectedHex
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(hex.toComposeColor())
                            .then(
                                if (isSelected) Modifier.border(
                                    3.dp,
                                    MaterialTheme.colorScheme.onBackground,
                                    CircleShape
                                ) else Modifier
                            )
                            .clickable { selectedHex = hex }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // custom hue slider
            Text(
                "Custom",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
            Slider(
                value = hue,
                onValueChange = {
                    hue = it
                    val hex = String.format(
                        "#%06X",
                        (0xFFFFFF and customColor.toArgb())
                    )
                    selectedHex = hex
                },
                valueRange = 0f..360f,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    if (name.isNotBlank() && artist.isNotBlank()) {
                        onAdd(Rec(name, artist, score.toInt(), selectedHex))
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Add to Collection")
            }
        }
    }
}