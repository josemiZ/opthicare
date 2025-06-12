package com.crombie.opthicare.presentation.ui.testselection.vrcalibration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crombie.opthicare.R

@Composable
fun InstructionStepsUI(
    currentStep: InstructionStep,
    onPrevious: (InstructionStep) -> Unit,
    onNext: (InstructionStep) -> Unit,
    modifier: Modifier = Modifier,
) {
    val steps = listOf(InstructionStep.Step1, InstructionStep.Step2, InstructionStep.Step3)
    val buttonText = if (currentStep == InstructionStep.Step3) {
        stringResource(R.string.continue_label)
    } else {
        stringResource(R.string.next)
    }

    Column(
        modifier = modifier
            .padding(24.dp)
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.instructions), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            steps.forEach { step ->
                StepIndicator(
                    step = step,
                    currentStep = currentStep
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF4F8FC))
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    stringResource(R.string.step_number, currentStep.number),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                when (currentStep) {
                    InstructionStep.Step1 -> Step1Content()
                    InstructionStep.Step2 -> Step2Content()
                    else -> Step3SuccessContent()
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            TextButton(
                onClick = { onPrevious(currentStep) },
                enabled = currentStep.number > 1
            ) {
                Text(stringResource(R.string.previous))
            }

            Button(onClick = { onNext(currentStep) }) {
                Text(buttonText)
            }
        }
    }
}

@Composable
fun StepIndicator(step: InstructionStep, currentStep: InstructionStep) {
    val isCompleted = step.number < currentStep.number
    val isCurrent = step.number == currentStep.number

    val circleColor = when {
        isCompleted -> Color(0xFF0062C4)
        isCurrent -> Color(0xFF1A3B5D)
        else -> Color(0xFFE0E6ED)
    }

    val textColor = if (isCompleted || isCurrent) Color.White else Color.Gray
    val label = if (isCompleted) stringResource(R.string.check) else "${step.number}"

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(circleColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(label, color = textColor, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(4.dp))
        Text(stringResource(R.string.step_number, step.number), fontSize = 12.sp, color = Color.DarkGray)
    }
}

@Composable
private fun Step1Content() {
    Text(stringResource(R.string.vr_calibration_step_1_content))
}

@Composable
private fun Step2Content() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.vr_calibration_step_2_content))
        Spacer(Modifier.height(4.dp))
        Text(stringResource(R.string.calibrating), fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
private fun Step3SuccessContent() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(Color(0xFFA8DAB5), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = Color(0xFF1A3B5D),
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .height(120.dp)
                .background(Color(0xFFA8DAB5), RoundedCornerShape(8.dp))
                .padding(16.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = stringResource(R.string.ready_tablet_is_connected_successfully_to_vr),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A3B5D),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.you_can_continue_with_the_patient_s_evaluation),
                    color = Color(0xFF1A3B5D),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.in_the_next_screen_you_can_begin_the_process_of_testing),
            color = Color(0xFF5A7CA8),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(Color(0xFFA8DAB5), CircleShape)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(id = R.string.vr_device_connected),
                fontSize = 12.sp,
                color = Color(0xFF5A7CA8)
            )
        }
    }
}