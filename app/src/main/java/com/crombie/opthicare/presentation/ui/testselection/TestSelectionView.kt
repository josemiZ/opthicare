package com.crombie.opthicare.presentation.ui.testselection

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R

@Composable
fun TestSelectionView(
    selectedTypes: List<TestType>,
    onTestSelected: (TestType) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var selectedTest by remember { mutableStateOf<TestOption?>(null) }

    val options = TestType.entries.map { type ->
        TestOption(
            type = type,
            isSelected = selectedTypes.contains(type)
        )
    }

    Column(
        modifier = Modifier
            .padding(24.dp)
            .background(Color.White, shape = RoundedCornerShape(16.dp)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            stringResource(id = R.string.test_selection),
            style = MaterialTheme.typography.headlineSmall,
            color = Color(0xFF0F2C5C)
        )
        Text(
            stringResource(R.string.select_a_test),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.heightIn(max = 350.dp)
        ) {
            items(options) { test ->
                Card(
                    border = BorderStroke(
                        width = 4.dp,
                        color = if (test.isSelected) Color(0xFF32AA52) else Color.LightGray
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (test.isSelected) {
                                selectedTest = test
                                showDialog = true
                            } else {
                                onTestSelected(test.type)
                            }
                        }
                ) {
                    Column(
                        modifier = Modifier
                            .height(128.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(4.dp)) {
                            Icon(
                                painter = painterResource(id = test.type.iconRes),
                                contentDescription = null,
                                tint = Color(0xFF0F2C5C),
                                modifier = Modifier
                                    .size(32.dp)
                                    .align(Alignment.BottomCenter)
                            )
                            if (test.isSelected) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = stringResource(R.string.selected_text),
                                    tint = Color(0xFF32AA52),
                                    modifier = Modifier
                                        .size(16.dp)
                                        .align(Alignment.TopEnd)
                                )
                            }
                        }
                        Text(
                            text = stringResource(id = test.type.labelRes),
                            textAlign = TextAlign.Center,
                            color = Color(0xFF0F2C5C),
                            modifier = Modifier
                                .padding(vertical = 8.dp)
                                .padding(horizontal = 16.dp)
                                .weight(1f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }

    if (showDialog && selectedTest != null) {
        RepeatTestDialog(
            onDismiss = { showDialog = false },
            onConfirm = {
                showDialog = false
                selectedTest?.let { onTestSelected(it.type) }
            }
        )
    }
}