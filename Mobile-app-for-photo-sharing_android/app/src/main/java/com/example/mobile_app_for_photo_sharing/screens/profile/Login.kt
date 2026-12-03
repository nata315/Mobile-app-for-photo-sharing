package com.example.mobile_app_for_photo_sharing.screens.profile

import android.R.id.message
import androidx.compose.foundation.background
import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

//надо проверить
@Composable
fun Ligin(){
    Box(
        modifier = Modifier.widthIn(350.dp).height(600.dp).background(AppColors.SkyBlue)
            .padding(horizontal = 0.dp, vertical = 20.dp)
            .shadow(10.dp, shape = RoundedCornerShape(25.dp))
            .clip(RoundedCornerShape(25.dp)),
        contentAlignment = Alignment.TopCenter
    ){
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.textLogin),
                color = AppColors.Text,
                fontSize = 45.sp
            )
            TextField(
                modifier = Modifier.size(300.dp),
                value = stringResource(R.string.textEmail),
                placeholder = { Text(stringResource(R.string.textEmail)) },
                onValueChange = {},//функцию обработки ввода текста
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = TextFieldDefaults.colors(
                    unfocusedTextColor = AppColors.GreyText,
                    focusedTextColor = AppColors.Text
                    //цвет фона?
                )
            )
            Text(
                text = stringResource(R.string.textSendTheCode),
                color = AppColors.Text,
                fontSize = 40.sp
                //нажатие и стрелочка
            )
            TextField(
                value = stringResource(R.string.textConfirmationCode),
                placeholder = { Text(stringResource(R.string.textConfirmationCode)) },
                onValueChange = {},//функцию обработки ввода текста
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = TextFieldDefaults.colors(
                    unfocusedTextColor = AppColors.GreyText,
                    focusedTextColor = AppColors.Text
                    //цвет фона?
                )
            )
            Button(
                onClick = {},
                modifier = Modifier.widthIn(250.dp).padding(vertical = 30.dp),
                shape = RoundedCornerShape(60.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = AppColors.Text,       // цвет текста
                    containerColor = AppColors.Accent)     // цвет фона

            ) { Text(stringResource(R.string.textLogin), fontSize = 35.sp) }
        }
    }
}