package com.example.mobile_app_for_photo_sharing.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import com.example.mobile_app_for_photo_sharing.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.AddAPhoto
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Done
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobile_app_for_photo_sharing.ui.theme.AppColors

@Composable
fun EditProfile(
    onSaveClick: () -> Unit = {},
    onCancelClick: () -> Unit = {}
){
    var email by remember { mutableStateOf("") }
    var userName by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .widthIn(350.dp)
            .height(600.dp)
            .shadow(10.dp, shape = RoundedCornerShape(25.dp))
            .clip(RoundedCornerShape(25.dp))
            .background(AppColors.SkyBlue)
            .padding(horizontal = 0.dp, vertical = 20.dp),
        contentAlignment = Alignment.TopCenter

    ) {
        Column(
            //verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Row(
                modifier = Modifier.widthIn(350.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                IconButton(onClick = onSaveClick){
                    Icon(
                        imageVector = Icons.Outlined.Done,
                        contentDescription = stringResource(R.string.textSave),
                        tint = AppColors.Text
                    )
                }
                IconButton(onClick = onCancelClick){
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.textCancel),
                        tint = AppColors.Text
                    )
                }
            }
            Box(//картинка профиля с нажатием ( добавить нажатие )
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .size(250.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = ColorPainter(Color.Gray),
                    modifier = Modifier
                        .fillMaxSize()
                        .shadow(10.dp, shape = CircleShape)
                        .clip(CircleShape),
                    contentDescription = stringResource(R.string.textChoosePhoto)
                )
                Image(
                    painter = ColorPainter(Color.White),
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .alpha(0.5f),
                    contentDescription = stringResource(R.string.textChoosePhoto)
                )
                IconButton(onClick = { }){
                    Icon(
                        modifier = Modifier.size(50.dp).clip(CircleShape),
                        imageVector = Icons.Outlined.AddAPhoto,
                        contentDescription = stringResource(R.string.textChoosePhoto),
                        tint = AppColors.Text
                    )
                }
            }
            TextField(
                value = userName,
                onValueChange = { userName = it },
                modifier = Modifier
                    .widthIn(300.dp)
                    .padding(vertical = 5.dp),
                placeholder = {
                    Text(
                        text = stringResource(R.string.textUserName),
                        color = AppColors.Text
                    )
                },
                //keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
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
            TextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier
                    .widthIn(300.dp)
                    .padding(vertical = 5.dp),
                placeholder = {
                    Text(
                        text = stringResource(R.string.textEmail),
                        color = AppColors.Text
                    )
                },
                //keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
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

        }
    }
}