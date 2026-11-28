package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumRepository
import com.example.data.CustomWord
import com.example.data.GermanTtsManager
import com.example.data.UserProgress
import com.example.data.VocabWord
import com.example.ui.components.CleanSegmentedBar
import com.example.ui.components.DuolingoButton
import com.example.ui.components.GermanWordHeading
import com.example.ui.components.PronunciationStrip
import com.example.ui.components.articleColor
import com.example.ui.theme.BeeGold
import com.example.ui.theme.CardinalRed
import com.example.ui.theme.FeatherGreen
import com.example.ui.theme.FeatherGreenDark
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.extendedColors

private enum class VocabFilter(val label: String) {
    ALL("Tümü"),
    FAVORITES("Favoriler"),
    CUSTOM("Kartlarım"),
    UNIT_1("Ünite 1"),
    UNIT_2("Ünite 2"),
    UNIT_3("Ünite 3"),
    UNIT_4("Ünite 4"),
    UNIT_5("Ünite 5"),
    UNIT_6("Ünite 6"),
    UNIT_7("Ünite 7"),
    UNIT_8("Ünite 8")
}

private enum class VocabViewMode(val label: String) {
    LIST("Liste"),
    FLASHCARDS("Kartlar")
}

private data class FlashcardItem(
    val id: String,
    val german: String,
    val article: String,
    val fullGerman: String,
    val turkish: String,
    val turkishPronunciation: String,
    val exampleGerman: String,
    val examplePronunciation: String,
    val exampleTurkish: String,
    val pronunciationTip: String,
    val unitNumber: Int,
    val canFavorite: Boolean
)

@Composable
fun VocabularyScreen(
    progress: UserProgress,
    customWords: List<CustomWord>,
    tts: GermanTtsManager,
    onToggleFavorite: (String) -> Unit,
    onAddCustomWord: (german: String, article: String, turkish: String, pron: String, example: String, unit: Int, onDone: () -> Unit) -> Unit,
    onToggleCustomMastered: (wordId: String, current: Boolean) -> Unit,
    onDeleteCustomWord: (wordId: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(VocabFilter.ALL) }
    var viewMode by remember { mutableStateOf(VocabViewMode.LIST) }
    var showAddDialog by remember { mutableStateOf(false) }

    val favoriteSet = remember(progress.favoriteWordIds) { progress.favoriteWordIds.toSet() }
    val masteredSet = remember(progress.masteredWordIds) { progress.masteredWordIds.toSet() }

    val filteredCurriculumWords = remember(searchQuery, selectedFilter, favoriteSet) {
        val base = when (selectedFilter) {
            VocabFilter.ALL -> CurriculumRepository.allWords
            VocabFilter.FAVORITES -> CurriculumRepository.allWords.filter { it.id in favoriteSet }
            VocabFilter.CUSTOM -> emptyList()
            VocabFilter.UNIT_1 -> CurriculumRepository.allWords.filter { it.unitNumber == 1 }
            VocabFilter.UNIT_2 -> CurriculumRepository.allWords.filter { it.unitNumber == 2 }
            VocabFilter.UNIT_3 -> CurriculumRepository.allWords.filter { it.unitNumber == 3 }
            VocabFilter.UNIT_4 -> CurriculumRepository.allWords.filter { it.unitNumber == 4 }
            VocabFilter.UNIT_5 -> CurriculumRepository.allWords.filter { it.unitNumber == 5 }
            VocabFilter.UNIT_6 -> CurriculumRepository.allWords.filter { it.unitNumber == 6 }
            VocabFilter.UNIT_7 -> CurriculumRepository.allWords.filter { it.unitNumber == 7 }
            VocabFilter.UNIT_8 -> CurriculumRepository.allWords.filter { it.unitNumber == 8 }
        }
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) base else base.filter {
            it.fullGerman.lowercase().contains(q) ||
                it.turkish.lowercase().contains(q) ||
                it.turkishPronunciation.lowercase().contains(q)
        }
    }

    val filteredCustomWords = remember(searchQuery, selectedFilter, customWords) {
        if (selectedFilter != VocabFilter.ALL && selectedFilter != VocabFilter.CUSTOM) {
            emptyList()
        } else {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) customWords else customWords.filter {
                it.german.lowercase().contains(q) ||
                    it.turkish.lowercase().contains(q) ||
                    it.turkishPronunciation.lowercase().contains(q)
            }
        }
    }

    val flashcardItems = remember(filteredCurriculumWords, filteredCustomWords) {
        val customCards = filteredCustomWords.map { cw ->
            FlashcardItem(
                id = "custom_${cw.id}",
                german = cw.german,
                article = cw.article,
                fullGerman = if (cw.article.isNotBlank()) "${cw.article} ${cw.german}" else cw.german,
                turkish = cw.turkish,
                turkishPronunciation = cw.turkishPronunciation,
                exampleGerman = cw.exampleGerman,
                examplePronunciation = "",
                exampleTurkish = "",
                pronunciationTip = "Kendi eklediğin kelime kartı.",
                unitNumber = cw.unitNumber.toInt(),
                canFavorite = false
            )
        }
        val curriculumCards = filteredCurriculumWords.map { w ->
            FlashcardItem(
                id = w.id,
                german = w.german,
                article = w.article,
                fullGerman = w.fullGerman,
                turkish = w.turkish,
                turkishPronunciation = w.turkishPronunciation,
                exampleGerman = w.exampleGerman,
                examplePronunciation = w.examplePronunciation,
                exampleTurkish = w.exampleTurkish,
                pronunciationTip = w.pronunciationTip,
                unitNumber = w.unitNumber,
                canFavorite = true
            )
        }
        customCards + curriculumCards
    }

    val ext = MaterialTheme.extendedColors

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 620.dp)
                .fillMaxSize()
        ) {
            // Direct-to-content Search & Connected Segmented View Switcher
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Almanca, Türkçe veya okunuş ara…") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = if (searchQuery.isNotEmpty()) {
                        {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Aramayı temizle"
                                )
                            }
                        }
                    } else null,
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("vocab_search_input")
                )

                CleanSegmentedBar(
                    items = VocabViewMode.entries,
                    selectedItem = viewMode,
                    labelProvider = { it.label },
                    onSelect = { viewMode = it },
                    activeColor = FeatherGreen,
                    modifier = Modifier.testTag("vocab_mode_toggle")
                )
            }

            // Crisp Underlined Horizontal Filter Tab Strip
            Column(modifier = Modifier.fillMaxWidth()) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    items(VocabFilter.entries) { filter ->
                        val selected = selectedFilter == filter
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .heightIn(min = 44.dp)
                                .clickable(role = Role.Tab) { selectedFilter = filter }
                                .padding(top = 4.dp)
                        ) {
                            Text(
                                text = filter.label,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = if (selected) ext.emeraldText else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                            Box(
                                modifier = Modifier
                                    .width(36.dp)
                                    .height(2.5.dp)
                                    .background(if (selected) FeatherGreen else Color.Transparent)
                            )
                        }
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            }

            if (viewMode == VocabViewMode.FLASHCARDS && flashcardItems.isNotEmpty()) {
                FlashcardDeckView(
                    items = flashcardItems,
                    favoriteSet = favoriteSet,
                    tts = tts,
                    onToggleFavorite = onToggleFavorite
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 96.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    if (filteredCustomWords.isNotEmpty()) {
                        item(key = "custom_header") {
                            Text(
                                text = "Kendi eklediğin kelimeler (${filteredCustomWords.size})",
                                style = MaterialTheme.typography.titleLarge,
                                color = ext.emeraldText,
                                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 6.dp)
                            )
                        }
                        items(filteredCustomWords, key = { "custom_${it.id}" }) { cw ->
                            CustomWordRow(
                                word = cw,
                                tts = tts,
                                onToggleMastered = { onToggleCustomMastered(cw.id, cw.mastered) },
                                onDelete = { onDeleteCustomWord(cw.id) }
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                        }
                    }

                    if (filteredCurriculumWords.isNotEmpty()) {
                        item(key = "curriculum_header") {
                            Text(
                                text = "9. sınıf A1.1 sözlüğü (${filteredCurriculumWords.size})",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 6.dp)
                            )
                        }
                        items(filteredCurriculumWords, key = { it.id }) { word ->
                            CurriculumWordRow(
                                word = word,
                                isFavorite = word.id in favoriteSet,
                                isMastered = word.id in masteredSet,
                                tts = tts,
                                onToggleFavorite = { onToggleFavorite(word.id) }
                            )
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                        }
                    }

                    if (filteredCurriculumWords.isEmpty() && filteredCustomWords.isEmpty()) {
                        item(key = "empty_vocab") {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 28.dp, vertical = 48.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "Bu kategoride henüz kelime yok",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Sağ alttaki + butonundan kendi Almanca kelime kartını ve Türkçe okunuşunu ekleyebilirsin.",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            containerColor = FeatherGreen,
            contentColor = Color.White,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(20.dp)
                .testTag("add_custom_word_fab")
        ) {
            Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = stringResource(R.string.cd_add_word)
            )
        }
    }

    if (showAddDialog) {
        AddCustomWordDialog(
            onDismiss = { showAddDialog = false },
            onSave = { german, article, turkish, pron, example, unit ->
                onAddCustomWord(german, article, turkish, pron, example, unit) {
                    showAddDialog = false
                }
            }
        )
    }
}

@Composable
private fun FlashcardDeckView(
    items: List<FlashcardItem>,
    favoriteSet: Set<String>,
    tts: GermanTtsManager,
    onToggleFavorite: (String) -> Unit
) {
    var index by remember(items) { mutableIntStateOf(0) }
    val safeIndex = index.coerceIn(0, (items.size - 1).coerceAtLeast(0))
    val item = items[safeIndex]
    var flipped by remember(item.id) { mutableStateOf(false) }

    val flipRotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing),
        label = "flashcardFlipY"
    )
    val showBack = flipRotation > 90f
    val cameraDist = with(LocalDensity.current) { 14.dp.toPx() * density }

    val ext = MaterialTheme.extendedColors
    val topRuleColor = if (showBack) FeatherGreen else (articleColor(item.article) ?: SkyBlue)
    val cardShape = RoundedCornerShape(14.dp)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Kart ${safeIndex + 1} / ${items.size}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Ünite ${item.unitNumber}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // 3D rotatable architectural flashcard
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    rotationY = flipRotation
                    cameraDistance = cameraDist
                }
                .clip(cardShape)
                .background(MaterialTheme.colorScheme.outline)
                .padding(bottom = 3.dp)
                .testTag("flashcard_flip_surface")
                .clickable(role = Role.Button) { flipped = !flipped }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        if (showBack) rotationY = 180f
                    }
                    .clip(cardShape)
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, MaterialTheme.colorScheme.outline, cardShape)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(topRuleColor)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 8.dp, top = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (showBack) "Türkçe anlam ve örnek" else "Almanca",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (item.canFavorite) {
                        IconButton(onClick = { onToggleFavorite(item.id) }) {
                            Icon(
                                imageVector = if (item.id in favoriteSet) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = stringResource(R.string.cd_favorite),
                                tint = if (item.id in favoriteSet) BeeGold else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.height(48.dp))
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (!showBack) {
                        GermanWordHeading(
                            article = item.article,
                            german = item.german,
                            style = MaterialTheme.typography.headlineLarge
                        )
                        Spacer(modifier = Modifier.height(22.dp))
                        PronunciationStrip(
                            turkishPronunciation = item.turkishPronunciation,
                            onSpeakNormal = { tts.speak(item.fullGerman, slow = false) },
                            onSpeakSlow = { tts.speak(item.fullGerman, slow = true) }
                        )
                    } else {
                        Text(
                            text = item.turkish,
                            style = MaterialTheme.typography.headlineLarge,
                            color = ext.emeraldText,
                            textAlign = TextAlign.Center
                        )
                        if (item.exampleGerman.isNotBlank()) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = item.exampleGerman,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                        }
                        if (item.examplePronunciation.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.examplePronunciation,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = ext.cobaltText,
                                textAlign = TextAlign.Center
                            )
                        }
                        if (item.exampleTurkish.isNotBlank()) {
                            Text(
                                text = item.exampleTurkish,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = item.pronunciationTip,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(22.dp))
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Flip,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (showBack) "Ön yüzü gör" else "Anlamı görmek için dokun",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DuolingoButton(
                text = "Önceki",
                enabled = safeIndex > 0,
                containerColor = SkyBlue,
                shadowColor = SkyBlueDark,
                onClick = { index = (safeIndex - 1).coerceAtLeast(0) },
                modifier = Modifier.weight(1f),
                leadingContent = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null,
                        tint = if (safeIndex > 0) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                }
            )
            DuolingoButton(
                text = "Sonraki",
                enabled = safeIndex < items.lastIndex,
                containerColor = FeatherGreen,
                shadowColor = FeatherGreenDark,
                onClick = { index = (safeIndex + 1).coerceAtMost(items.lastIndex) },
                modifier = Modifier.weight(1f),
                leadingContent = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = if (safeIndex < items.lastIndex) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                }
            )
        }
    }
}

@Composable
private fun CurriculumWordRow(
    word: VocabWord,
    isFavorite: Boolean,
    isMastered: Boolean,
    tts: GermanTtsManager,
    onToggleFavorite: () -> Unit
) {
    val stripeColor = articleColor(word.article)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        if (stripeColor != null) {
            Box(
                modifier = Modifier
                    .width(3.5.dp)
                    .fillMaxHeight()
                    .background(stripeColor)
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = if (stripeColor != null) 16.5.dp else 20.dp, end = 12.dp, top = 16.dp, bottom = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    GermanWordHeading(
                        article = word.article,
                        german = word.german,
                        style = MaterialTheme.typography.titleLarge
                    )
                    if (isMastered) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Öğrenildi",
                            tint = FeatherGreen,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = stringResource(R.string.cd_favorite),
                        tint = if (isFavorite) BeeGold else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = "${word.turkish} · Ünite ${word.unitNumber}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            PronunciationStrip(
                turkishPronunciation = word.turkishPronunciation,
                onSpeakNormal = { tts.speak(word.fullGerman, slow = false) },
                onSpeakSlow = { tts.speak(word.fullGerman, slow = true) },
                modifier = Modifier.padding(end = 8.dp)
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
    }
}

@Composable
private fun CustomWordRow(
    word: CustomWord,
    tts: GermanTtsManager,
    onToggleMastered: () -> Unit,
    onDelete: () -> Unit
) {
    val ext = MaterialTheme.extendedColors
    val fullGerman = if (word.article.isNotBlank()) "${word.article} ${word.german}" else word.german
    val stripeColor = articleColor(word.article) ?: FeatherGreen
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .width(3.5.dp)
                .fillMaxHeight()
                .background(stripeColor)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.5.dp, end = 8.dp, top = 16.dp, bottom = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                GermanWordHeading(
                    article = word.article,
                    german = word.german,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f)
                )
                Row {
                    IconButton(onClick = onToggleMastered) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Öğrenildi işaretle",
                            tint = if (word.mastered) FeatherGreen else MaterialTheme.colorScheme.outline
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteOutline,
                            contentDescription = stringResource(R.string.cd_delete_word),
                            tint = ext.crimsonText
                        )
                    }
                }
            }

            Text(
                text = "${word.turkish} · Kendi kartım (Ünite ${word.unitNumber})",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            PronunciationStrip(
                turkishPronunciation = word.turkishPronunciation,
                onSpeakNormal = { tts.speak(fullGerman, slow = false) },
                onSpeakSlow = { tts.speak(fullGerman, slow = true) },
                modifier = Modifier.padding(end = 12.dp)
            )

            if (word.exampleGerman.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = word.exampleGerman,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun AddCustomWordDialog(
    onDismiss: () -> Unit,
    onSave: (german: String, article: String, turkish: String, pron: String, example: String, unit: Int) -> Unit
) {
    val ext = MaterialTheme.extendedColors
    var german by remember { mutableStateOf("") }
    var article by remember { mutableStateOf("") }
    var turkish by remember { mutableStateOf("") }
    var pron by remember { mutableStateOf("") }
    var example by remember { mutableStateOf("") }
    var unit by remember { mutableIntStateOf(1) }

    val canSave = german.isNotBlank() && turkish.isNotBlank() && pron.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Yeni Almanca kelime kartı",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Artikel (isteğe bağlı)", style = MaterialTheme.typography.titleSmall)
                CleanSegmentedBar(
                    items = listOf("", "der", "die", "das"),
                    selectedItem = article,
                    labelProvider = { if (it.isEmpty()) "Yok" else it },
                    onSelect = { article = it },
                    activeColor = articleColor(article) ?: FeatherGreen
                )
                OutlinedTextField(
                    value = german,
                    onValueChange = { german = it.take(80) },
                    label = { Text("Almanca kelime *") },
                    placeholder = { Text("Örn. Schmetterling") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("custom_word_german_input")
                )
                OutlinedTextField(
                    value = turkish,
                    onValueChange = { turkish = it.take(80) },
                    label = { Text("Türkçe anlamı *") },
                    placeholder = { Text("Örn. Kelebek") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("custom_word_turkish_input")
                )
                OutlinedTextField(
                    value = pron,
                    onValueChange = { pron = it.take(100) },
                    label = { Text("Türkçe telaffuz *") },
                    placeholder = { Text("Örn. Şme-ta-ling") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("custom_word_pron_input")
                )
                OutlinedTextField(
                    value = example,
                    onValueChange = { example = it.take(160) },
                    label = { Text("Örnek cümle (isteğe bağlı)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Ünite (1 ile 8 arası)", style = MaterialTheme.typography.titleSmall)
                CleanSegmentedBar(
                    items = listOf(1, 2, 3, 4),
                    selectedItem = unit,
                    labelProvider = { "Ü$it" },
                    onSelect = { unit = it },
                    activeColor = SkyBlue
                )
                CleanSegmentedBar(
                    items = listOf(5, 6, 7, 8),
                    selectedItem = unit,
                    labelProvider = { "Ü$it" },
                    onSelect = { unit = it },
                    activeColor = SkyBlue
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = canSave,
                onClick = { onSave(german, article, turkish, pron, example, unit) },
                modifier = Modifier.testTag("save_custom_word_button")
            ) {
                Text("Kaydet", color = if (canSave) ext.emeraldText else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Vazgeç")
            }
        }
    )
}
