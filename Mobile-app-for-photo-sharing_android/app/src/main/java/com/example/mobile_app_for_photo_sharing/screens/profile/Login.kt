
package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobile_app_for_photo_sharing.R
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun Login(
    viewModel: LoginViewModel = viewModel(),
    onNavigate: (AuthDestination) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.destination) {
        uiState.destination?.let {
            onNavigate(it)
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().background(AppColors.FeedBackground),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 350.dp)
                .padding(horizontal = 24.dp)
                .shadow(
                    10.dp,
                    shape = RoundedCornerShape(25.dp)
                )
                .clip(RoundedCornerShape(25.dp))
                .background(AppColors.SkyBlue)
                .padding(
                    horizontal = 24.dp,
                    vertical = 40.dp
                ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = if (uiState.isRegistration) {
                    "Регистрация"
                } else {
                    stringResource(R.string.textLogin)
                },
                color = AppColors.Text,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            // Email
            TextField(
                value = uiState.email,
                onValueChange = viewModel::updateEmail,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                placeholder = {
                    Text(
                        text = stringResource(R.string.textEmail),
                        color = AppColors.GreyText
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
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

            // Пароль
            TextField(
                value = uiState.password,
                onValueChange = viewModel::updatePassword,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                placeholder = {
                    Text(
                        text = "Пароль",
                        color = AppColors.GreyText
                    )
                },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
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

            if (uiState.isRegistration) {
                Text(
                    text = "Пароль должен содержать не менее 8 символов",
                    color = AppColors.Text,
                    fontSize = 12.sp
                )
            }

            // Кнопка
            Button(
                onClick = {
                    if (uiState.isRegistration) {
                        viewModel.register()
                    } else {
                        viewModel.login()
                    }
                },
                enabled = !uiState.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Accent,
                    contentColor = Color.Black
                )
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.Black
                    )
                } else {
                    Text(
                        text = if (uiState.isRegistration) {
                            "ЗАРЕГИСТРИРОВАТЬСЯ"
                        } else {
                            stringResource(R.string.textLogin).uppercase()
                        },
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Переключение режима
            Text(
                text = if (uiState.isRegistration) {
                    "Уже есть аккаунт? Войти"
                } else {
                    "Нет аккаунта? Зарегистрироваться"
                },
                color = AppColors.PurpleButton,
                fontSize = 14.sp,
                modifier = Modifier
                    .clickable {
                        viewModel.toggleMode()
                    }
                    .padding(vertical = 8.dp)
            )

            // Ошибка
            uiState.error?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 14.sp
                )
            }
        }
    }
}
