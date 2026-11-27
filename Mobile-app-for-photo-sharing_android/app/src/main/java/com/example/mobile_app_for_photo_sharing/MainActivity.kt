package com.example.mobile_app_for_photo_sharing

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.example.mobile_app_for_photo_sharing.screens.feed.FeedScreen
import com.example.mobile_app_for_photo_sharing.ui.theme.MobileappforphotosharingTheme
import com.example.mobile_app_for_photo_sharing.app.PhotoSharingApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MobileappforphotosharingTheme {
                PhotoSharingApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun MobileappforphotosharingApp() {
    MobileappforphotosharingTheme {
        PhotoSharingApp()
    }
}