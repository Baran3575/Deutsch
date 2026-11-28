package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Exercise
import com.example.data.GermanTtsManager
import com.example.ui.components.DuolingoButton
import com.example.ui.components.GermanWordHeading
import com.example.ui.components.PronunciationStrip
import com.example.ui.theme.BeeGold
import com.example.ui.theme.BeeGoldDark
import com.example.ui.theme.CardinalRed
import com.example.ui.theme.CardinalRedDark
import com.example.ui.theme.CardinalRedLight
import com.example.ui.theme.FeatherGreen
import com.example.ui.theme.FeatherGreenDark
import com.example.ui.theme.FeatherGreenLight
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SkyBlueLight
import com.example.viewmodel.AnswerFeedback
import com.example.viewmodel.LessonSessionState

@Composable
fun LessonExerciseScreen(
    session: LessonSessionState,
    tts: GermanTtsManager,
    onSubmitAnswer: (isCorrect: Boolean, correctLabel: String, pronunciation: String, tip: String) -> Unit,
    onAdvance: () -> Unit,
    onRefillHearts: () -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    if (session.completed) {
        LessonCompletedCelebration(
            session = session,
            onDone = onExit
        )
        return
    }

    if (session.outOfHearts && session.feedback == AnswerFeedback.NONE) {
        OutOfHeartsView(
            onRefillAndExit = {
                onRefillHearts()
                onExit()
            },
            onExit = onExit
        )
        return
    }

    val exercise = session.currentExercise ?: run {
        onExit()
        return
    }

    val stateKey = "${session.currentIndex}_${exercise.id}"
    var selectedMcOption by remember(stateKey) { mutableStateOf<String?>(null) }
    var selectedPronWordId by remember(stateKey) { mutableStateOf<String?>(null) }

    var selectedLeftId by remember(stateKey) { mutableStateOf<String?>(null) }
    var selectedRightId by remember(stateKey) { mutableStateOf<String?>(null) }
    val matchedIds = remember(stateKey) { mutableStateListOf<String>() }
    var pairMistakeFlash by remember(stateKey) { mutableStateOf(false) }

    val chosenTokenIndices = remember(stateKey) { mutableStateListOf<Int>() }
    var showPronHint by remember(stateKey) { mutableStateOf(false) }

    LaunchedEffect(stateKey) {
        when (exercise) {
            is Exercise.MultipleChoiceDeToTr -> tts.speak(exercise.word.fullGerman)
            is Exercise.PronunciationMatch -> tts.speak(exercise.word.fullGerman, slow = true)
            else -> Unit
        }
    }

    val animatedProgress by animateFloatAsState(
        targetValue = session.progressFraction.coerceAtLeast(0.06f),
        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
        label = "lessonProgress"
    )

    val canCheck = when (exercise) {
        is Exercise.MultipleChoiceDeToTr -> selectedMcOption != null
        is Exercise.PronunciationMatch -> selectedPronWordId != null
        is Exercise.PairMatching -> matchedIds.size == exercise.pairs.size
        is Exercise.WordBankBuild -> chosenTokenIndices.isNotEmpty()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 620.dp)
                .fillMaxSize()
        ) {
            // Crisp single-line Top Bar: Close + Sleek Progress Track + Hearts
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                IconButton(
                    onClick = onExit,
                    modifier = Modifier.testTag("lesson_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.cd_close_lesson),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedProgress)
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(FeatherGreen)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = "Kalan canlar",
                        tint = CardinalRed,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = session.hearts.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = CardinalRed
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)

            // Distraction-free Exercise Stage
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                when (exercise) {
                    is Exercise.MultipleChoiceDeToTr -> MultipleChoiceContent(
                        exercise = exercise,
                        selectedOption = selectedMcOption,
                        locked = session.feedback != AnswerFeedback.NONE,
                        tts = tts,
                        onSelect = { selectedMcOption = it }
                    )

                    is Exercise.PronunciationMatch -> PronunciationMatchContent(
                        exercise = exercise,
                        selectedWordId = selectedPronWordId,
                        locked = session.feedback != AnswerFeedback.NONE,
                        tts = tts,
                        onSelect = {
                            selectedPronWordId = it.id
                            tts.speak(it.fullGerman)
                        }
                    )

                    is Exercise.PairMatching -> PairMatchingContent(
                        exercise = exercise,
                        selectedLeftId = selectedLeftId,
                        selectedRightId = selectedRightId,
                        matchedIds = matchedIds,
                        mistakeFlash = pairMistakeFlash,
                        onPickLeft = { word ->
                            if (word.id !in matchedIds) {
                                tts.speak(word.fullGerman)
                                pairMistakeFlash = false
                                selectedLeftId = word.id
                                val right = selectedRightId
                                if (right != null) {
                                    if (right == word.id) {
                                        matchedIds.add(word.id)
                                        selectedLeftId = null
                                        selectedRightId = null
                                    } else {
                                        pairMistakeFlash = true
                                        selectedLeftId = null
                                        selectedRightId = null
                                    }
                                }
                            }
                        },
                        onPickRight = { word ->
                            if (word.id !in matchedIds) {
                                pairMistakeFlash = false
                                selectedRightId = word.id
                                val left = selectedLeftId
                                if (left != null) {
                                    if (left == word.id) {
                                        matchedIds.add(word.id)
                                        selectedLeftId = null
                                        selectedRightId = null
                                    } else {
                                        pairMistakeFlash = true
                                        selectedLeftId = null
                                        selectedRightId = null
                                    }
                                }
                            }
                        }
                    )

                    is Exercise.WordBankBuild -> WordBankContent(
                        exercise = exercise,
                        chosenIndices = chosenTokenIndices,
                        showPronHint = showPronHint,
                        locked = session.feedback != AnswerFeedback.NONE,
                        tts = tts,
                        onToggleHint = { showPronHint = !showPronHint },
                        onAddToken = { idx ->
                            if (idx !in chosenTokenIndices) {
                                chosenTokenIndices.add(idx)
                                tts.speak(exercise.availableTokens[idx])
                            }
                        },
                        onRemoveToken = { idx ->
                            chosenTokenIndices.remove(idx)
                        }
                    )
                }
            }

            if (session.feedback == AnswerFeedback.NONE) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                    ) {
                        DuolingoButton(
                            text = stringResource(R.string.btn_check),
                            enabled = canCheck,
                            onClick = {
                                when (exercise) {
                                    is Exercise.MultipleChoiceDeToTr -> {
                                        val ok = selectedMcOption == exercise.correctOption
                                        onSubmitAnswer(
                                            ok,
                                            "${exercise.word.fullGerman} = ${exercise.word.turkish}",
                                            exercise.word.turkishPronunciation,
                                            exercise.word.pronunciationTip
                                        )
                                    }

                                    is Exercise.PronunciationMatch -> {
                                        val ok = selectedPronWordId == exercise.correctWordId
                                        onSubmitAnswer(
                                            ok,
                                            "${exercise.word.fullGerman} (${exercise.word.turkish})",
                                            exercise.word.turkishPronunciation,
                                            exercise.word.pronunciationTip
                                        )
                                    }

                                    is Exercise.PairMatching -> {
                                        onSubmitAnswer(
                                            true,
                                            "Tüm eşleştirmeler doğru.",
                                            exercise.word.turkishPronunciation,
                                            "Kelimeleri sesli dinleyerek tekrar etmek kalıcılığı artırır."
                                        )
                                    }

                                    is Exercise.WordBankBuild -> {
                                        val built = chosenTokenIndices.map { exercise.availableTokens[it] }
                                        val ok = built == exercise.targetTokens
                                        onSubmitAnswer(
                                            ok,
                                            exercise.word.exampleGerman,
                                            exercise.word.examplePronunciation,
                                            exercise.word.pronunciationTip
                                        )
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("lesson_check_button")
                        )
                    }
                }
            }
        }

        // Brisk 180ms Ease-Out Feedback Drawer
        AnimatedVisibility(
            visible = session.feedback != AnswerFeedback.NONE,
            enter = slideInVertically(
                animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                initialOffsetY = { it }
            ),
            exit = slideOutVertically(
                animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                targetOffsetY = { it }
            ),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .widthIn(max = 620.dp)
        ) {
            val isCorrect = session.feedback == AnswerFeedback.CORRECT
            val bannerBg = if (isCorrect) FeatherGreenLight else CardinalRedLight
            val titleColor = if (isCorrect) FeatherGreenDark else CardinalRedDark
            val btnColor = if (isCorrect) FeatherGreen else CardinalRed
            val btnShadow = if (isCorrect) FeatherGreenDark else CardinalRedDark

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(bannerBg)
            ) {
                HorizontalDivider(color = btnColor.copy(alpha = 0.35f), thickness = 1.5.dp)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                            contentDescription = null,
                            tint = titleColor,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = if (isCorrect) "Harika, doğru!" else "Doğru cevap",
                            style = MaterialTheme.typography.headlineSmall,
                            color = titleColor
                        )
                    }

                    Text(
                        text = session.feedbackCorrectAnswer,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFF0F171A)
                    )

                    if (session.feedbackPronunciation.isNotBlank()) {
                        Text(
                            text = "Okunuşu: ${session.feedbackPronunciation}",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = SkyBlueDark
                        )
                    }

                    if (session.feedbackTip.isNotBlank()) {
                        Text(
                            text = session.feedbackTip,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF334147)
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    DuolingoButton(
                        text = if (session.outOfHearts) "Canlar bitti" else stringResource(R.string.btn_continue),
                        onClick = onAdvance,
                        containerColor = btnColor,
                        shadowColor = btnShadow,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("lesson_continue_button")
                    )
                }
            }
        }
    }
}

@Composable
private fun MultipleChoiceContent(
    exercise: Exercise.MultipleChoiceDeToTr,
    selectedOption: String?,
    locked: Boolean,
    tts: GermanTtsManager,
    onSelect: (String) -> Unit
) {
    Text(
        text = "Bu Almanca ifadenin Türkçesi nedir?",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    // Single clean surface-tint prompt block (zero nested card-in-card)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        GermanWordHeading(
            article = exercise.word.article,
            german = exercise.word.german,
            style = MaterialTheme.typography.headlineLarge
        )
        PronunciationStrip(
            turkishPronunciation = exercise.word.turkishPronunciation,
            onSpeakNormal = { tts.speak(exercise.word.fullGerman, slow = false) },
            onSpeakSlow = { tts.speak(exercise.word.fullGerman, slow = true) }
        )
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        exercise.options.forEachIndexed { idx, option ->
            ChoiceOptionCard(
                text = option,
                isSelected = selectedOption == option,
                enabled = !locked,
                onClick = { onSelect(option) },
                modifier = Modifier.testTag("mc_option_$idx")
            )
        }
    }
}

@Composable
private fun PronunciationMatchContent(
    exercise: Exercise.PronunciationMatch,
    selectedWordId: String?,
    locked: Boolean,
    tts: GermanTtsManager,
    onSelect: (com.example.data.VocabWord) -> Unit
) {
    Text(
        text = "Türkçe okunuşuna göre doğru Almanca kelimeyi seç",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SkyBlue)
                .clickable { tts.speak(exercise.word.fullGerman, slow = true) },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = stringResource(R.string.cd_speak_normal),
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = exercise.word.turkishPronunciation,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Anlamı: ${exercise.word.turkish}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        exercise.options.forEachIndexed { idx, optionWord ->
            ChoiceOptionCard(
                text = optionWord.fullGerman,
                isSelected = selectedWordId == optionWord.id,
                enabled = !locked,
                onClick = { onSelect(optionWord) },
                modifier = Modifier.testTag("pron_option_$idx")
            )
        }
    }
}

@Composable
private fun PairMatchingContent(
    exercise: Exercise.PairMatching,
    selectedLeftId: String?,
    selectedRightId: String?,
    matchedIds: List<String>,
    mistakeFlash: Boolean,
    onPickLeft: (com.example.data.VocabWord) -> Unit,
    onPickRight: (com.example.data.VocabWord) -> Unit
) {
    Text(
        text = "Almanca kelimeleri Türkçe anlamlarıyla eşleştir",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    if (mistakeFlash) {
        Text(
            text = "Tekrar dene, farklı bir çift seç.",
            style = MaterialTheme.typography.titleMedium,
            color = CardinalRed
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            exercise.shuffledGerman.forEach { word ->
                val matched = word.id in matchedIds
                val selected = selectedLeftId == word.id
                PairTile(
                    primaryText = word.fullGerman,
                    secondaryText = word.turkishPronunciation,
                    matched = matched,
                    selected = selected,
                    onClick = { onPickLeft(word) }
                )
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            exercise.shuffledTurkish.forEach { word ->
                val matched = word.id in matchedIds
                val selected = selectedRightId == word.id
                PairTile(
                    primaryText = word.turkish,
                    secondaryText = null,
                    matched = matched,
                    selected = selected,
                    onClick = { onPickRight(word) }
                )
            }
        }
    }

    if (matchedIds.size == exercise.pairs.size) {
        Text(
            text = "Tüm çiftler eşleşti. Kontrol et butonuna dokun.",
            style = MaterialTheme.typography.titleMedium,
            color = FeatherGreenDark,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun PairTile(
    primaryText: String,
    secondaryText: String?,
    matched: Boolean,
    selected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = when {
        matched -> FeatherGreen
        selected -> SkyBlue
        else -> MaterialTheme.colorScheme.outline
    }
    val bgColor = when {
        matched -> FeatherGreenLight
        selected -> SkyBlueLight
        else -> MaterialTheme.colorScheme.surface
    }
    val shape = RoundedCornerShape(10.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .clip(shape)
            .background(borderColor)
            .padding(bottom = 2.dp)
            .clickable(enabled = !matched, onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 62.dp)
                .clip(shape)
                .background(bgColor)
                .border(1.dp, borderColor, shape)
                .padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = primaryText,
                style = MaterialTheme.typography.titleMedium,
                color = if (matched) FeatherGreenDark else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            if (secondaryText != null) {
                Text(
                    text = secondaryText,
                    style = MaterialTheme.typography.bodySmall,
                    color = SkyBlueDark,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBankContent(
    exercise: Exercise.WordBankBuild,
    chosenIndices: List<Int>,
    showPronHint: Boolean,
    locked: Boolean,
    tts: GermanTtsManager,
    onToggleHint: () -> Unit,
    onAddToken: (Int) -> Unit,
    onRemoveToken: (Int) -> Unit
) {
    Text(
        text = "Cümleyi Almanca olarak kur",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    // Single clean surface-tint prompt block (zero nested boxes)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = exercise.promptTurkish,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TextButton(onClick = onToggleHint) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = BeeGoldDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (showPronHint) "İpucunu gizle" else "Telaffuz ipucu",
                    color = SkyBlueDark
                )
            }
            TextButton(onClick = { tts.speak(exercise.word.exampleGerman, slow = true) }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = stringResource(R.string.cd_speak_slow),
                    tint = SkyBlue,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Dinle", color = SkyBlueDark)
            }
        }
        if (showPronHint) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            Text(
                text = "Okunuşu: ${exercise.pronunciationHint}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = SkyBlueDark
            )
        }
    }

    // Clean hairline answer tray
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 84.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(12.dp),
        verticalArrangement = Arrangement.Center
    ) {
        if (chosenIndices.isEmpty()) {
            Text(
                text = "Aşağıdaki kelimelere dokunarak cümleyi oluştur…",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                chosenIndices.forEach { tokenIdx ->
                    WordTokenTile(
                        text = exercise.availableTokens[tokenIdx],
                        used = false,
                        highlighted = true,
                        enabled = !locked,
                        onClick = { onRemoveToken(tokenIdx) }
                    )
                }
            }
        }
    }

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        exercise.availableTokens.forEachIndexed { idx, token ->
            val isUsed = idx in chosenIndices
            WordTokenTile(
                text = token,
                used = isUsed,
                highlighted = false,
                enabled = !locked && !isUsed,
                onClick = { onAddToken(idx) }
            )
        }
    }
}

@Composable
private fun WordTokenTile(
    text: String,
    used: Boolean,
    highlighted: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val borderColor = when {
        used -> MaterialTheme.colorScheme.outline
        highlighted -> SkyBlue
        else -> MaterialTheme.colorScheme.outline
    }
    val bgColor = when {
        used -> MaterialTheme.colorScheme.surfaceVariant
        highlighted -> SkyBlueLight
        else -> MaterialTheme.colorScheme.surface
    }
    val shape = RoundedCornerShape(10.dp)
    Box(
        modifier = Modifier
            .heightIn(min = 48.dp)
            .clip(shape)
            .background(borderColor)
            .padding(bottom = if (used) 0.dp else 2.dp)
            .clickable(enabled = enabled, onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .heightIn(min = 46.dp)
                .clip(shape)
                .background(bgColor)
                .border(1.dp, borderColor, shape)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                color = if (used) Color.Transparent else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun ChoiceOptionCard(
    text: String,
    isSelected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (isSelected) SkyBlue else MaterialTheme.colorScheme.outline
    val bgColor = if (isSelected) SkyBlueLight else MaterialTheme.colorScheme.surface
    val shape = RoundedCornerShape(12.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .clip(shape)
            .background(borderColor)
            .padding(bottom = 2.dp)
            .clickable(enabled = enabled, onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 54.dp)
                .clip(shape)
                .background(bgColor)
                .border(1.dp, borderColor, shape)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                color = if (isSelected) SkyBlueDark else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun LessonCompletedCelebration(
    session: LessonSessionState,
    onDone: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 500.dp)
                .fillMaxSize()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFF2FBF5),
                    border = BorderStroke(3.dp, BeeGold),
                    modifier = Modifier.size(164.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_mascot_celebrate_1795849054729),
                        contentDescription = stringResource(R.string.cd_mascot_celebrate),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Ders tamamlandı",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${session.lesson.title} dersindeki kelimeleri tamamladın.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Borderless 2-column hairline celebration summary (zero card-in-card boxes)
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "+${session.earnedXp} XP",
                            style = MaterialTheme.typography.headlineLarge,
                            color = BeeGoldDark
                        )
                        Text(
                            text = "Kazanılan XP",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    VerticalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "%${session.accuracyPercent}",
                            style = MaterialTheme.typography.headlineLarge,
                            color = FeatherGreenDark
                        )
                        Text(
                            text = "Doğruluk",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            }

            DuolingoButton(
                text = "Devam et",
                onClick = onDone,
                containerColor = FeatherGreen,
                shadowColor = FeatherGreenDark,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lesson_complete_done_button")
            )
        }
    }
}

@Composable
private fun OutOfHeartsView(
    onRefillAndExit: () -> Unit,
    onExit: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 460.dp)
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Favorite,
                contentDescription = null,
                tint = CardinalRed,
                modifier = Modifier.size(60.dp)
            )
            Text(
                text = "Canların bitti",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Canlarını ücretsiz yenileyip derse hemen devam edebilirsin.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            DuolingoButton(
                text = "Canları yenile",
                onClick = onRefillAndExit,
                containerColor = FeatherGreen,
                shadowColor = FeatherGreenDark,
                modifier = Modifier.fillMaxWidth()
            )
            TextButton(onClick = onExit) {
                Text("Ana sayfaya dön", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
