package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun Login() {
    // Состояния для полей ввода
    var email by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }

    // Внешний контейнер (синий фон с закруглениями), как в макете
    Box(
        modifier = Modifier
            .widthIn(max = 350.dp) // Ограничиваем ширину
            .shadow(10.dp, shape = RoundedCornerShape(25.dp))
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.SkyBlue) // Цвет фона блока
            .padding(horizontal = 24.dp, vertical = 55.dp), // Внутренние отступы
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start, // Выравнивание по левому краю
            modifier = Modifier.fillMaxWidth()
        ) {
            // Заголовок "Вход"
            Text(
                text = stringResource(R.string.textLogin),
                color = AppColors.Text,
                fontSize = 32.sp, // Уменьшен размер, чтобы влезло
                fontWeight = FontWeight.Bold
            )

            // Поле ввода Email
            TextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)), // Скругление как в макете
                placeholder = {
                    Text(
                        text = stringResource(R.string.textEmail),
                        color = AppColors.GreyText
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent, // Убираем нижнюю линию
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = AppColors.Text,
                    unfocusedTextColor = AppColors.Text
                ),
                singleLine = true
            )

            // Текст "Отправить код повторно" с иконкой (в макете это текст с иконкой)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.textSendTheCode),
                    color = AppColors.PurpleButton, // Или другой цвет, если в теме
                    fontSize = 14.sp,
                    modifier = Modifier.clickable { /* TODO: Отправка кода */ }
                )
                Icon(
                    imageVector = Icons.Outlined.Replay,
                    contentDescription = stringResource(R.string.textSendTheCode),
                    tint = AppColors.Text
                )
            }

            // Поле ввода кода
            TextField(
                value = code,
                onValueChange = { code = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                placeholder = {
                    Text(
                        text = stringResource(R.string.textConfirmationCode),
                        color = AppColors.GreyText
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = AppColors.Text,
                    unfocusedTextColor = AppColors.Text
                ),
                singleLine = true
            )

            // Кнопка "Войти"
            Button(
                onClick = { /* TODO: Логика входа */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp) // Отступ сверху
                    .height(56.dp), // Стандартная высота кнопки
                shape = RoundedCornerShape(28.dp), // Очень круглые края
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Accent, // Желтый цвет
                    contentColor = Color.Black // Темный текст
                )
            ) {
                Text(
                    text = stringResource(R.string.textLogin).uppercase(), // "ВОЙТИ"
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}