package com.zirakusa.sms.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.zirakusa.familia.ui.FamiliaFieldError
import com.zirakusa.sms.R
import com.zirakusa.sms.data.NumberProblem
import com.zirakusa.sms.ui.SmsState

/** «Nuevo mensaje»: the number (its error right under it), then the conversation opens to write. */
@Composable fun NewScreen(state: SmsState) = Sheet(stringResource(R.string.new_message), onClose = state::back) {
    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        val problem = state.toProblem
        Column {
            OutlinedTextField(state.to, { state.to = it.take(20) }, Modifier.fillMaxWidth(), singleLine = true, label = { Text(stringResource(R.string.to)) },
                isError = problem != null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Go),
                keyboardActions = KeyboardActions(onGo = { state.startNew() }))
            FamiliaFieldError(problem?.let { stringResource(problemText.getValue(it)) })
        }
        if (state.to.isNotBlank()) Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { MainButton(stringResource(R.string.next), onClick = state::startNew) }
    }
}

private val problemText = mapOf(
    NumberProblem.NOT_A_NUMBER to R.string.to_not_a_number,
    NumberProblem.TOO_SHORT to R.string.to_too_short,
    NumberProblem.TOO_LONG to R.string.to_too_long,
)
