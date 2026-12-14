package com.yurial.abrakazyak.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.yurial.abrakazyak.R

/**
 * Заголовок экрана: текст названия, шапка текущего участника (R11.1–R11.3 —
 * только на экранах хода, на остальных [turnHeader] равна null), необязательная
 * стрелка возврата и кнопка `rules.open` — вызов правил с игрового экрана (ui R10.1).
 *
 * Стрелка возврата — декоративная (у неё нет текстового эквивалента в каталоге
 * строк спеки), поэтому contentDescription пуст.
 */
@Composable
fun ScreenHeader(
    title: String,
    modifier: Modifier = Modifier,
    turnHeader: String? = null,
    onBack: (() -> Unit)? = null,
    onRulesOpen: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.weight(1f),
            )
            if (onRulesOpen != null) {
                TextButton(onClick = onRulesOpen) {
                    Text(text = stringResource(R.string.rules_open))
                }
            }
        }
        if (turnHeader != null) {
            Text(
                text = turnHeader,
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}

/**
 * Итоговый текст шапки текущего участника (R11.2, R11.3): `turn.header` с именем
 * участника, выполняющего текущий ход; без имени — `turn.player-fallback` с его
 * порядковым номером в очереди, подставленным в `turn.header` вместо N.
 * null, когда шапка хода на экране не отображается (R11.1).
 */
@Composable
fun turnHeaderText(turnHeader: MatchViewModel.TurnHeader?): String? {
    val header: MatchViewModel.TurnHeader = turnHeader ?: return null
    val name: String? = header.playerName
    if (name != null) return stringResource(R.string.turn_header, name)
    return stringResource(
        R.string.turn_header,
        stringResource(R.string.turn_player_fallback, header.playerNumber),
    )
}
