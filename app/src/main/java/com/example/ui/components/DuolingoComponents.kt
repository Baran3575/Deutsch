package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.BeeGold
import com.example.ui.theme.CardinalRed
import com.example.ui.theme.FeatherGreen
import com.example.ui.theme.FeatherGreenDark
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.extendedColors

@Composable
fun articleColor(article: String): Color? {
    val ext = MaterialTheme.extendedColors
    return when (article.lowercase()) {
        "der" -> ext.articleDer
        "die" -> ext.articleDie
        "das" -> ext.articleDas
        else -> null
    }
}

/**
 * Tactile 3D Duolingo push-button with brisk 150ms ease-out press motion and sentence-case label.
 */
@Composable
fun DuolingoButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = FeatherGreen,
    shadowColor: Color = FeatherGreenDark,
    contentColor: Color = Color.White,
    leadingContent: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val lipHeight = 3.dp
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) lipHeight else 0.dp,
        animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing),
        label = "btnPressOffset"
    )

    val actualBg = if (enabled) containerColor else MaterialTheme.colorScheme.surfaceVariant
    val actualShadow = if (enabled) shadowColor else MaterialTheme.colorScheme.outline
    val actualText = if (enabled) contentColor else MaterialTheme.colorScheme.onSurfaceVariant
    val shape = RoundedCornerShape(12.dp)

    Box(
        modifier = modifier
            .heightIn(min = 52.dp)
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick
            )
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = lipHeight)
                .clip(shape)
                .background(actualShadow)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 49.dp)
                .offset(y = pressOffset)
                .clip(shape)
                .background(actualBg)
                .padding(horizontal = 20.dp, vertical = 13.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                leadingContent?.invoke()
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    color = actualText,
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Inline color-coded German word heading (e.g. colored "der " + noun) with zero decorative badges.
 */
@Composable
fun GermanWordHeading(
    article: String,
    german: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.titleLarge
) {
    val artColor = articleColor(article)
    val baseColor = MaterialTheme.colorScheme.onSurface
    val text = buildAnnotatedString {
        if (article.isNotBlank() && artColor != null) {
            withStyle(SpanStyle(color = artColor, fontWeight = FontWeight.ExtraBold)) {
                append("$article ")
            }
        }
        withStyle(SpanStyle(color = baseColor)) {
            append(german)
        }
    }
    Text(
        text = text,
        style = style,
        modifier = modifier
    )
}

/**
 * Borderless inline Turkish phonetic pronunciation & German TTS row (zero nested card cages,
 * zero ALL-CAPS eyebrow labels) with theme-safe cobalt contrast in light and dark modes.
 */
@Composable
fun PronunciationStrip(
    turkishPronunciation: String,
    onSpeakNormal: () -> Unit,
    onSpeakSlow: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val ext = MaterialTheme.extendedColors
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(SkyBlue)
                .clickable(role = Role.Button, onClick = onSpeakNormal),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = stringResource(R.string.cd_speak_normal),
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }

        if (onSpeakSlow != null) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .clickable(role = Role.Button, onClick = onSpeakSlow),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.SlowMotionVideo,
                    contentDescription = stringResource(R.string.cd_speak_slow),
                    tint = ext.cobaltText,
                    modifier = Modifier.size(19.dp)
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Okunuşu",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = turkishPronunciation,
                style = MaterialTheme.typography.titleMedium,
                color = ext.cobaltText
            )
        }
    }
}

/**
 * Single compact architectural top bar: bold HalloDeutsch wordmark + tricolore mark on the left,
 * crisp tabular-numeral Streak, XP, and Hearts on the right, 1dp bottom hairline.
 */
@Composable
fun TopGamificationBar(
    streakDays: Long,
    totalXp: Long,
    hearts: Long,
    onHeartsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = MaterialTheme.extendedColors
    Surface(
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .size(width = 6.dp, height = 22.dp)
                            .clip(RoundedCornerShape(2.dp))
                    ) {
                        Box(Modifier.weight(1f).fillMaxWidth().background(Color(0xFF141414)))
                        Box(Modifier.weight(1f).fillMaxWidth().background(Color(0xFFDC2626)))
                        Box(Modifier.weight(1f).fillMaxWidth().background(Color(0xFFF59E0B)))
                    }
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = "Günlük seri",
                            tint = if (streakDays > 0) FlameOrange else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = streakDays.toString(),
                            style = MaterialTheme.typography.titleMedium,
                            color = if (streakDays > 0) ext.flameText else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bolt,
                            contentDescription = "Toplam XP",
                            tint = BeeGold,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "$totalXp",
                            style = MaterialTheme.typography.titleMedium,
                            color = ext.amberText
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (hearts < 5L) ext.crimsonContainer else Color.Transparent)
                            .clickable(role = Role.Button, onClick = onHeartsClick)
                            .padding(horizontal = 6.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = "Canlar",
                            tint = CardinalRed,
                            modifier = Modifier.size(19.dp)
                        )
                        Text(
                            text = hearts.toString(),
                            style = MaterialTheme.typography.titleMedium,
                            color = ext.crimsonText
                        )
                    }
                }
            }
            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline,
                thickness = 1.dp
            )
        }
    }
}

/**
 * Connected non-button segmented selection control with crisp 1dp border, animated pill fill,
 * and sentence-case labels.
 */
@Composable
fun <T> CleanSegmentedBar(
    items: List<T>,
    selectedItem: T,
    labelProvider: (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    activeColor: Color = FeatherGreen
) {
    val shape = RoundedCornerShape(10.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .border(1.dp, MaterialTheme.colorScheme.outline, shape)
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        items.forEach { item ->
            val selected = item == selectedItem
            val bg by animateColorAsState(
                targetValue = if (selected) activeColor else Color.Transparent,
                animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                label = "segBg"
            )
            val fg by animateColorAsState(
                targetValue = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                animationSpec = tween(durationMillis = 160, easing = FastOutSlowInEasing),
                label = "segFg"
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 40.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(bg)
                    .clickable(role = Role.Tab) { onSelect(item) }
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = labelProvider(item),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    color = fg,
                    maxLines = 1
                )
            }
        }
    }
}
