package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumRepository
import com.example.data.GermanTtsManager
import com.example.data.PronunciationRule
import com.example.ui.theme.ArticleDasColor
import com.example.ui.theme.ArticleDerColor
import com.example.ui.theme.ArticleDieColor
import com.example.ui.theme.FeatherGreenDark
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark

/**
 * Direct-to-content typographic Pronunciation Reference Sheet (zero marketing hero banner,
 * zero nested card cages, pure Swiss editorial hierarchy with 1dp hairlines).
 */
@Composable
fun PronunciationGuideScreen(
    tts: GermanTtsManager,
    modifier: Modifier = Modifier
) {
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
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Direct typographic masthead opening immediately into live reference
            item(key = "pron_header") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Text(
                        text = "Almanca telaffuz rehberi",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Örnek satırlara dokun, kelimelerin yavaş Almanca seslendirmesini dinle.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            }

            // Clean 3-column interactive Article Reference Strip separated by 1dp vertical hairlines
            item(key = "article_strip") {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Artikeller ve renk kodu",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 12.dp)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        ArticleColumnItem(
                            article = "der",
                            desc = "Eril · dea",
                            sample = "der Vater",
                            color = ArticleDerColor,
                            onClick = { tts.speak("der Vater") },
                            modifier = Modifier.weight(1f)
                        )
                        VerticalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                        ArticleColumnItem(
                            article = "die",
                            desc = "Dişil · di",
                            sample = "die Mutter",
                            color = ArticleDieColor,
                            onClick = { tts.speak("die Mutter") },
                            modifier = Modifier.weight(1f)
                        )
                        VerticalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                        ArticleColumnItem(
                            article = "das",
                            desc = "Nötr · das",
                            sample = "das Buch",
                            color = ArticleDasColor,
                            onClick = { tts.speak("das Buch") },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
                }
            }

            item(key = "rules_heading") {
                Text(
                    text = "Temel okunuş kuralları",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 8.dp)
                )
            }

            // 9 Editorial Phonetic Rule Sections separated by 1dp hairlines (zero card-in-card cages)
            items(
                items = CurriculumRepository.pronunciationRules,
                key = { it.id }
            ) { rule ->
                PronunciationRuleSection(
                    rule = rule,
                    onSpeakExample = { germanText -> tts.speak(germanText, slow = true) }
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outline, thickness = 1.dp)
            }
        }
    }
}

@Composable
private fun ArticleColumnItem(
    article: String,
    desc: String,
    sample: String,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(color)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = article,
                style = MaterialTheme.typography.headlineMedium,
                color = color
            )
            Text(
                text = desc,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = sample,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun PronunciationRuleSection(
    rule: PronunciationRule,
    onSpeakExample: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Bold typographic specimen on the left (pure typography, no decorative box)
            Column(
                modifier = Modifier.width(84.dp)
            ) {
                Text(
                    text = rule.pattern,
                    style = MaterialTheme.typography.headlineLarge,
                    color = FeatherGreenDark
                )
                Text(
                    text = rule.turkishSound,
                    style = MaterialTheme.typography.titleSmall,
                    color = SkyBlueDark
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = rule.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = rule.explanation,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Clean borderless interactive audio rows with subtle surface tint
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f))
        ) {
            rule.examples.forEachIndexed { idx, ex ->
                if (idx > 0) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f),
                        thickness = 1.dp,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .clickable { onSpeakExample(ex.german) }
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = stringResource(R.string.cd_speak_slow),
                        tint = SkyBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = ex.german,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = ex.turkishPronunciation,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = SkyBlueDark
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = ex.turkishMeaning,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
