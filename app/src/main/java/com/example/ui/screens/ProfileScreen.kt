package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumRepository
import com.example.data.UserProgress
import com.example.ui.components.CleanSegmentedBar
import com.example.ui.components.DuolingoButton
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.CardinalRed
import com.example.ui.theme.CardinalRedDark
import com.example.ui.theme.FeatherGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.extendedColors

/**
 * Direct-to-content Profile & Progress Sheet with 1dp hairline metric grid, inline segmented
 * daily goal & theme controls, and theme-safe high-contrast metrics.
 */
@Composable
fun ProfileScreen(
    progress: UserProgress,
    userEmail: String?,
    customWordCount: Int,
    themeMode: AppThemeMode,
    onChangeThemeMode: (AppThemeMode) -> Unit,
    onUpdateSettings: (displayName: String, dailyGoalXp: Long) -> Unit,
    onRefillHearts: () -> Unit,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = MaterialTheme.extendedColors
    var showEditDialog by remember { mutableStateOf(false) }

    val totalLessons = CurriculumRepository.allLessons.size
    val totalVocab = CurriculumRepository.allWords.size

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 620.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 36.dp)
        ) {
            // Borderless Learner Identity Header
            item(key = "profile_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = ext.mascotSurface,
                        border = BorderStroke(2.5.dp, FeatherGreen),
                        modifier = Modifier.size(64.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_mascot_owl_1795849053913),
                            contentDescription = stringResource(R.string.cd_mascot_owl),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = progress.displayName,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "9. sınıf Almanca · Seviye A1.1",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.emeraldText
                        )
                        if (!userEmail.isNullOrBlank()) {
                            Text(
                                text = userEmail,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    IconButton(
                        onClick = { showEditDialog = true },
                        modifier = Modifier.testTag("edit_profile_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Profili düzenle",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            }

            // 2x2 Architectural Hairline Metric Grid
            item(key = "stats_grid") {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        MetricCell(
                            value = "${progress.streakDays}",
                            label = "Günlük seri",
                            accentColor = ext.flameText,
                            modifier = Modifier.weight(1f)
                        )
                        VerticalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                        MetricCell(
                            value = "${progress.totalXp}",
                            label = "Toplam XP",
                            accentColor = ext.amberText,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        MetricCell(
                            value = "${progress.completedLessons.size}/$totalLessons",
                            label = "Tamamlanan ders",
                            accentColor = ext.emeraldText,
                            modifier = Modifier.weight(1f)
                        )
                        VerticalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                        MetricCell(
                            value = "${progress.masteredWordIds.size + customWordCount}/$totalVocab",
                            label = "Öğrenilen kelime",
                            accentColor = ext.cobaltText,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                }
            }

            // Inline Daily Goal Selector, Theme Mode Selector & Hearts Refill
            item(key = "daily_goal_settings") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "Günlük hedef",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Bugün ${progress.dailyXp} / ${progress.dailyGoalXp} XP",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    CleanSegmentedBar(
                        items = listOf(20L, 50L, 100L, 150L),
                        selectedItem = progress.dailyGoalXp,
                        labelProvider = { "$it XP" },
                        onSelect = { newGoal ->
                            if (newGoal != progress.dailyGoalXp) {
                                onUpdateSettings(progress.displayName, newGoal)
                            }
                        },
                        activeColor = FeatherGreen
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Görünüm teması",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    CleanSegmentedBar(
                        items = AppThemeMode.entries,
                        selectedItem = themeMode,
                        labelProvider = { it.label },
                        onSelect = onChangeThemeMode,
                        activeColor = SkyBlue,
                        modifier = Modifier.testTag("theme_mode_toggle")
                    )

                    if (progress.hearts < 5L) {
                        Spacer(modifier = Modifier.height(4.dp))
                        DuolingoButton(
                            text = "Canları yenile (${progress.hearts}/5)",
                            onClick = onRefillHearts,
                            containerColor = SkyBlue,
                            shadowColor = SkyBlueDark,
                            modifier = Modifier.fillMaxWidth(),
                            leadingContent = {
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            }

            // 8-Unit Curriculum Mastery Breakdown
            item(key = "curriculum_mastery") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "9. sınıf A1.1 müfredat ilerlemesi",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    val completedSet = progress.completedLessons.toSet()
                    CurriculumRepository.units.forEach { unit ->
                        val unitTotal = unit.lessons.size.coerceAtLeast(1)
                        val unitDone = unit.lessons.count { it.id in completedSet }
                        val ratio = unitDone.toFloat() / unitTotal.toFloat()

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${unit.number}. ${unit.titleGerman}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "$unitDone/$unitTotal",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = unit.primaryColor
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                            ) {
                                if (ratio > 0f) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(ratio)
                                            .height(6.dp)
                                            .clip(RoundedCornerShape(3.dp))
                                            .background(unit.primaryColor)
                                    )
                                }
                            }
                        }
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            }

            item(key = "sign_out_btn") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    DuolingoButton(
                        text = stringResource(R.string.btn_sign_out),
                        onClick = onSignOut,
                        containerColor = CardinalRed,
                        shadowColor = CardinalRedDark,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("sign_out_button"),
                        leadingContent = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Logout,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(19.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                    )
                }
            }
        }
    }

    if (showEditDialog) {
        EditProfileDialog(
            initialName = progress.displayName,
            initialGoal = progress.dailyGoalXp,
            onDismiss = { showEditDialog = false },
            onSave = { name, goal ->
                onUpdateSettings(name, goal)
                showEditDialog = false
            }
        )
    }
}

@Composable
private fun MetricCell(
    value: String,
    label: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineLarge,
            color = accentColor
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun EditProfileDialog(
    initialName: String,
    initialGoal: Long,
    onDismiss: () -> Unit,
    onSave: (String, Long) -> Unit
) {
    val ext = MaterialTheme.extendedColors
    var name by remember { mutableStateOf(initialName) }
    var goal by remember { mutableLongStateOf(initialGoal) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Profili düzenle", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(60) },
                    label = { Text("Görünen isim") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Günlük XP hedefi", style = MaterialTheme.typography.titleSmall)
                CleanSegmentedBar(
                    items = listOf(20L, 50L, 100L, 150L),
                    selectedItem = goal,
                    labelProvider = { "$it XP" },
                    onSelect = { goal = it },
                    activeColor = FeatherGreen
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank(),
                onClick = { onSave(name.trim(), goal) }
            ) {
                Text("Kaydet", color = ext.emeraldText)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Vazgeç")
            }
        }
    )
}
