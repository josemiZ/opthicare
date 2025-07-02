package com.crombie.opthicare.presentation.ui.report

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.testselection.MaculaCode
import com.crombie.opthicare.presentation.ui.testselection.MaculaEye
import com.crombie.opthicare.presentation.ui.testselection.MaculaResult

@Composable
fun MacularVisionSection(result: MaculaResult) {
    Column(Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0073C4))
                .padding(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.macular_vision),
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            EyeResultColumn(stringResource(id = R.string.right_eye), result.rightEye)
            EyeResultColumn(stringResource(id = R.string.left_eye), result.leftEye)
        }

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun EyeResultColumn(title: String, maculaEye: MaculaEye) {
    val image = when (maculaEye.code) {
        MaculaCode.NO_DEFORMATION -> R.drawable.ic_sd00
        MaculaCode.DEFORMATION_FIRST_QUADRANT -> R.drawable.ic_cd01
        MaculaCode.DEFORMATION_SECOND_QUADRANT -> R.drawable.ic_cd02
        MaculaCode.DEFORMATION_THIRD_QUADRANT -> R.drawable.ic_cd03
        MaculaCode.DEFORMATION_FOURTH_QUADRANT -> R.drawable.ic_cd04
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C5C))
        Spacer(Modifier.height(4.dp))
        Text(maculaEye.description, color = Color(0xFF0F2C5C), textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Image(
            painter = painterResource(id = image),
            contentDescription = null,
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
    }
}