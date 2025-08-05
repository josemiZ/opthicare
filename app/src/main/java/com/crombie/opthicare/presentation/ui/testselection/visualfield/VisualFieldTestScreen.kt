package com.crombie.opthicare.presentation.ui.testselection.visualfield

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.VectorPainter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R

@Composable
fun VisualFieldTestScreen(
    onStartTest: (TestConfig) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme

    var examType by remember { mutableStateOf(ExamType.VISUAL_FIELD_SCREENING) }
    var selectedPattern by remember { mutableStateOf(PatternType.P_24_2) }
    var selectedStrategy by remember { mutableStateOf(Strategy.STANDARD) }
    var selectedStimulusSize by remember { mutableStateOf(StimulusSize.II) }
    var fovealThreshold by remember { mutableStateOf(true) }
    var selectedSpeed by remember { mutableStateOf(Speed.NORMAL) }
    var selectedFixationPoint by remember { mutableStateOf(FixationPoint.CROSS) }

    Column(
        modifier = Modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DropdownSelector(
            label = stringResource(R.string.exam_type),
            options = ExamType.entries,
            selectedOption = examType,
            onOptionSelected = { examType = it }
        )

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SquareButtonGroup(
                title = stringResource(R.string.pattern),
                options = PatternType.entries.map { it.label },
                selectedOption = selectedPattern.label,
                onOptionSelected = { selectedPattern = PatternType.fromLabel(it) },
                modifier = Modifier.weight(1f)
            )
            SquareButtonGroup(
                title = stringResource(R.string.strategy),
                options = Strategy.entries,
                selectedOption = selectedStrategy,
                onOptionSelected = { selectedStrategy = it },
                modifier = Modifier.weight(1f)
            )
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            DropdownSelector(
                label = stringResource(R.string.stimulus_size),
                options = StimulusSize.entries,
                selectedOption = selectedStimulusSize,
                onOptionSelected = { selectedStimulusSize = it },
                modifier = Modifier.weight(1f)
            )
            SquareButtonGroup(
                title = stringResource(R.string.stimulus_speed),
                options = Speed.entries,
                selectedOption = selectedSpeed,
                onOptionSelected = { selectedSpeed = it },
                modifier = Modifier.weight(1f)
            )
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            YesNoToggle(
                title = stringResource(R.string.foveal_threshold),
                selected = fovealThreshold,
                onValueChange = { fovealThreshold = it },
                modifier = Modifier.weight(1f)
            )
            FixationPointSelector(
                title = stringResource(R.string.fixation_point_design),
                selected = selectedFixationPoint,
                onSelectedChange = { selectedFixationPoint = it },
                modifier = Modifier.weight(1f)
            )
        }

        Button(
            onClick = {
                onStartTest(
                    TestConfig(
                        examType,
                        selectedPattern,
                        selectedStrategy,
                        selectedStimulusSize,
                        selectedSpeed,
                        fovealThreshold,
                        selectedFixationPoint
                    )
                )
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = colorScheme.primary,
                contentColor = Color.White
            )
        ) {
            Icon(Icons.Default.PlayArrow, contentDescription = null)
            Spacer(Modifier.width(4.dp))
            Text(stringResource(R.string.begin_test))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> DropdownSelector(
    label: String,
    options: List<T>,
    selectedOption: T,
    onOptionSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    optionLabel: (T) -> String = { it.toString() }
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            readOnly = true,
            value = optionLabel(selectedOption),
            onValueChange = {},
            label = { Text(label) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedLabelColor = MaterialTheme.colorScheme.primary,
                unfocusedLabelColor = MaterialTheme.colorScheme.secondary
            )
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { item ->
                DropdownMenuItem(
                    text = { Text(optionLabel(item)) },
                    onClick = {
                        onOptionSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun <T> SquareButtonGroup(
    title: String,
    options: List<T>,
    selectedOption: T,
    onOptionSelected: (T) -> Unit,
    modifier: Modifier = Modifier,
    optionLabel: (T) -> String = { it.toString() },
    iconProvider: ((T) -> ImageVector)? = null
) {
    Column(modifier = modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            options.forEach { option ->
                val isSelected = option == selectedOption
                val backgroundColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
                val contentColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                val borderColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline

                OutlinedButton(
                    onClick = { onOptionSelected(option) },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, borderColor),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = backgroundColor,
                        contentColor = contentColor
                    )
                ) {
                    if (iconProvider != null) {
                        Icon(
                            imageVector = iconProvider(option),
                            contentDescription = null,
                            tint = contentColor
                        )
                    } else {
                        Text(
                            text = optionLabel(option),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun YesNoToggle(
    title: String,
    selected: Boolean,
    onValueChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ToggleButtonItem(
                label = stringResource(R.string.yes_try_again).substringBefore(","),
                selected = selected,
                onClick = { onValueChange(true) }
            )

            ToggleButtonItem(
                label = stringResource(R.string.no),
                selected = !selected,
                onClick = { onValueChange(false) }
            )
        }
    }
}

@Composable
private fun ToggleButtonItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    val contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    val borderColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline

    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, borderColor),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = backgroundColor,
            contentColor = contentColor
        ),
        modifier = Modifier.size(72.dp)
    ) {
        Text(label, textAlign = TextAlign.Center)
    }
}

@Composable
fun FixationPointSelector(
    title: String,
    selected: FixationPoint,
    onSelectedChange: (FixationPoint) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FixationPoint.entries.forEach { option ->
                IconToggleButtonItem(
                    icon = when (option) {
                        FixationPoint.CROSS -> rememberVectorPainter(image = Icons.Default.Add)
                        FixationPoint.DOT -> painterResource(id = R.drawable.ic_circle)
                        FixationPoint.RING -> painterResource(id = R.drawable.ic_ring)
                    },
                    contentDescription = option.label,
                    selected = selected == option,
                    onClick = { onSelectedChange(option) }
                )
            }
        }
    }
}

@Composable
private fun IconToggleButtonItem(
    icon: Painter,
    contentDescription: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    val contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    val borderColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline

    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, borderColor),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = backgroundColor,
            contentColor = contentColor
        ),
        modifier = Modifier.size(72.dp)
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescription,
            tint = contentColor
        )
    }
}