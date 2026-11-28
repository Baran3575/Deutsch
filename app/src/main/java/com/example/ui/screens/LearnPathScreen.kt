package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumRepository
import com.example.data.CurriculumUnit
import com.example.data.GermanTtsManager
import com.example.data.Lesson
import com.example.data.UserProgress
import com.example.ui.components.GermanWordHeading
import com.example.ui.components.PronunciationStrip
import com.example.ui.theme.BeeGold
import com.example.ui.theme.BeeGoldDark
import com.example.ui.theme.FeatherGreen
import com.example.ui.theme.FeatherGreenDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnPathScreen(
    progress: UserProgress,
    tts: GermanTtsManager,
    onStartLesson: (Lesson) -> Unit,
    modifier: Modifier = Modifier
) {
    var guidebookUnit by remember { mutableStateOf<CurriculumUnit?>(null) }

    val completedSet = remember(progress.completedLessons) {
        progress.completedLessons.toSet()
    }
    val activeLessonId = remember(completedSet) {
        CurriculumRepository.allLessons.firstOrNull { it.id !in completedSet }?.id
            ?: CurriculumRepository.allLessons.first().id
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 620.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Direct borderless Daily Progress Strip (zero card cage, zero icon box)
            item(key = "daily_goal_strip") {
                DailyGoalStrip(progress = progress)
            }

            items(
                items = CurriculumRepository.units,
                key = { "unit_${it.number}" }
            ) { unit ->
                UnitPathSection(
                    unit = unit,
                    completedSet = completedSet,
                    activeLessonId = activeLessonId,
                    onOpenGuidebook = { guidebookUnit = unit },
                    onStartLesson = onStartLesson
                )
            }
        }
    }

    val selectedUnit = guidebookUnit
    if (selectedUnit != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { guidebookUnit = null },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            UnitGuidebookSheet(
                unit = selectedUnit,
                tts = tts
            )
        }
    }
}

@Composable
private fun DailyGoalStrip(progress: UserProgress) {
    val goalRatio = (progress.dailyXp.toFloat() / progress.dailyGoalXp.coerceAtLeast(10L).toFloat())
        .coerceIn(0f, 1f)
    val reachedGoal = progress.dailyXp >= progress.dailyGoalXp
    val accent = if (reachedGoal) FeatherGreen else BeeGold

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (reachedGoal) "Günlük hedef tamamlandı" else "Günlük hedef",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "9. sınıf A1.1 · ${progress.completedLessons.size}/${CurriculumRepository.allLessons.size} ders",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "${progress.dailyXp} / ${progress.dailyGoalXp} XP",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (reachedGoal) FeatherGreenDark else BeeGoldDark
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                if (goalRatio > 0f) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(goalRatio.coerceAtLeast(0.03f))
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(accent)
                    )
                }
            }
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
    }
}

@Composable
private fun UnitPathSection(
    unit: CurriculumUnit,
    completedSet: Set<String>,
    activeLessonId: String,
    onOpenGuidebook: () -> Unit,
    onStartLesson: (Lesson) -> Unit
) {
    val curveOffsetsDp = listOf(0f, -54f, 46f, -32f)
    val trackColor = MaterialTheme.colorScheme.outline

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 22.dp, start = 16.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Bold Chromatic Color-Blocked Unit Banner (starts directly with heading, zero eyebrow above)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(unit.shadowColor)
                .padding(bottom = 3.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(unit.primaryColor)
                    .drawBehind {
                        val band = Path().apply {
                            moveTo(size.width * 0.62f, 0f)
                            lineTo(size.width * 0.80f, 0f)
                            lineTo(size.width * 0.66f, size.height)
                            lineTo(size.width * 0.48f, size.height)
                            close()
                        }
                        drawPath(band, color = Color.White.copy(alpha = 0.08f))
                    }
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = unit.titleGerman,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Ünite ${unit.number} · ${unit.titleTurkish}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.90f)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.White.copy(alpha = 0.14f))
                        .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                        .testTag("unit_guidebook_${unit.number}")
                        .clickable(onClick = onOpenGuidebook),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = stringResource(R.string.cd_guidebook),
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Winding S-Curve Lesson Path with crisp dashed Bezier route
        Box(modifier = Modifier.fillMaxWidth()) {
            if (unit.lessons.size > 1) {
                Canvas(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(vertical = 44.dp)
                ) {
                    val count = unit.lessons.size
                    val centerX = size.width / 2f
                    val stepY = size.height / (count - 1).coerceAtLeast(1)
                    val path = Path()
                    for (i in 0 until count) {
                        val x = centerX + curveOffsetsDp[i % curveOffsetsDp.size].dp.toPx()
                        val y = stepY * i
                        if (i == 0) {
                            path.moveTo(x, y)
                        } else {
                            val prevX = centerX + curveOffsetsDp[(i - 1) % curveOffsetsDp.size].dp.toPx()
                            val prevY = stepY * (i - 1)
                            val midY = (prevY + y) / 2f
                            path.cubicTo(prevX, midY, x, midY, x, y)
                        }
                    }
                    drawPath(
                        path = path,
                        color = trackColor,
                        style = Stroke(
                            width = 3.5.dp.toPx(),
                            cap = StrokeCap.Round,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 14f), 0f)
                        )
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                unit.lessons.forEachIndexed { idx, lesson ->
                    val isCompleted = lesson.id in completedSet
                    val isActive = lesson.id == activeLessonId
                    val horizontalOffset = curveOffsetsDp[idx % curveOffsetsDp.size].dp

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        if (isActive && horizontalOffset >= 0.dp) {
                            MascotPathCompanion()
                            Spacer(modifier = Modifier.width(16.dp))
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.offset(x = horizontalOffset)
                        ) {
                            LessonPathNode(
                                lesson = lesson,
                                unitColor = unit.primaryColor,
                                unitShadowColor = unit.shadowColor,
                                isCompleted = isCompleted,
                                isActive = isActive,
                                onClick = { onStartLesson(lesson) }
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = when {
                                    isActive -> "Sıradaki · +${lesson.xpReward} XP"
                                    isCompleted -> "Tamamlandı · Tekrar et"
                                    else -> "+${lesson.xpReward} XP"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                                color = when {
                                    isActive -> unit.primaryColor
                                    isCompleted -> BeeGoldDark
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }

                        if (isActive && horizontalOffset < 0.dp) {
                            Spacer(modifier = Modifier.width(16.dp))
                            MascotPathCompanion()
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MascotPathCompanion() {
    Surface(
        shape = CircleShape,
        color = Color(0xFFF2FBF5),
        border = BorderStroke(2.5.dp, FeatherGreen),
        modifier = Modifier.size(62.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_mascot_owl_1795849053913),
            contentDescription = stringResource(R.string.cd_mascot_owl),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun LessonPathNode(
    lesson: Lesson,
    unitColor: Color,
    unitShadowColor: Color,
    isCompleted: Boolean,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val faceColor = when {
        isCompleted -> BeeGold
        isActive -> unitColor
        else -> unitColor.copy(alpha = 0.88f)
    }
    val shadowColor = when {
        isCompleted -> BeeGoldDark
        else -> unitShadowColor
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(92.dp)
            .testTag("lesson_node_${lesson.id}")
            .clickable(onClick = onClick)
    ) {
        // Static high-contrast architectural focus ring on active node (zero idle bobbing loop)
        if (isActive) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .border(2.5.dp, unitColor.copy(alpha = 0.45f), CircleShape)
            )
        }
        // 3D depth lip
        Box(
            modifier = Modifier
                .size(74.dp)
                .offset(y = 4.dp)
                .clip(CircleShape)
                .background(shadowColor)
        )
        // Tactile circular face
        Box(
            modifier = Modifier
                .size(74.dp)
                .clip(CircleShape)
                .background(faceColor)
                .drawBehind {
                    drawCircle(
                        color = Color.White.copy(alpha = 0.14f),
                        radius = size.minDimension * 0.34f,
                        center = Offset(size.width * 0.35f, size.height * 0.28f)
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = when {
                    isCompleted -> Icons.Rounded.Check
                    isActive -> Icons.Rounded.Star
                    else -> Icons.Rounded.PlayArrow
                },
                contentDescription = "${lesson.title} dersini başlat",
                tint = Color.White,
                modifier = Modifier.size(34.dp)
            )
        }
    }
}

@Composable
private fun UnitGuidebookSheet(
    unit: CurriculumUnit,
    tts: GermanTtsManager
) {
    val unitWords = remember(unit.number) {
        CurriculumRepository.allWords.filter { it.unitNumber == unit.number }
    }

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        item {
            Text(
                text = unit.titleGerman,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Ünite ${unit.number} · ${unit.titleTurkish}",
                style = MaterialTheme.typography.bodyLarge,
                color = unit.primaryColor
            )

            Spacer(modifier = Modifier.height(18.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Dilbilgisi özeti",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = unit.grammarSummary,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Türkçe telaffuz ipucu",
                style = MaterialTheme.typography.titleMedium,
                color = FeatherGreenDark
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = unit.pronunciationFocus,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Ünite kelimeleri (${unitWords.size})",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(unitWords, key = { it.id }) { word ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp)
            ) {
                GermanWordHeading(
                    article = word.article,
                    german = word.german,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = word.turkish,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                PronunciationStrip(
                    turkishPronunciation = word.turkishPronunciation,
                    onSpeakNormal = { tts.speak(word.fullGerman, slow = false) },
                    onSpeakSlow = { tts.speak(word.fullGerman, slow = true) }
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = word.exampleGerman,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${word.examplePronunciation} · ${word.exampleTurkish}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
        }

        item { Spacer(modifier = Modifier.height(28.dp)) }
    }
}
