package com.liquidlauncher.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import android.widget.ImageView
import android.graphics.drawable.Drawable
import com.liquidlauncher.data.model.AppInfo
import com.liquidlauncher.data.repository.AppRepository
import com.liquidlauncher.ui.animation.pressDepth
import com.liquidlauncher.ui.components.GlassCard
import dev.chrisbanes.haze.HazeState

@Composable
fun HomeScreen(repository: AppRepository) {
    var allApps by remember { mutableStateOf<List<AppInfo>>(emptyList()) }
    val hazeState = remember { HazeState() }

    LaunchedEffect(Unit) {
        try {
            allApps = repository.loadInstalledApps()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF1A1B2E),
                        Color(0xFF2D1B3D),
                        Color(0xFF0F0F1E)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            if (allApps.isEmpty()) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text("Loading apps...", color = Color.White)
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    val gridApps = if (allApps.size > 4) allApps.dropLast(4) else allApps
                    items(gridApps, key = { it.packageName }) { app ->
                        AppIcon(app) { repository.launchApp(app.packageName) }
                    }
                }
            }

            if (allApps.isNotEmpty()) {
                Dock(
                    apps = allApps.takeLast(4),
                    hazeState = hazeState,
                    onAppClick = { repository.launchApp(it.packageName) }
                )
            }
        }
    }
}

@Composable
private fun AppIcon(app: AppInfo, onClick: () -> Unit) {
    var pressed by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .pressDepth(pressed = pressed)
            .pointerInput(app.packageName) {
                detectTapGestures(
                    onPress = {
                        pressed = true
                        tryAwaitRelease()
                        pressed = false
                    },
                    onTap = { onClick() }
                )
            }
    ) {
        // CRASH FIX: AndroidView use kiya hai AsyncImage ki jagah
        AndroidView(
            factory = { context ->
                ImageView(context).apply {
                    setImageDrawable(app.icon)
                    scaleType = ImageView.ScaleType.FIT_CENTER
                }
            },
            modifier = Modifier.size(56.dp)
        )
        
        Spacer(Modifier.height(4.dp))
        Text(
            text = app.label,
            color = Color.White,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun Dock(
    apps: List<AppInfo>,
    hazeState: HazeState,
    onAppClick: (AppInfo) -> Unit
) {
    GlassCard(
        hazeState = hazeState,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .height(88.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            apps.forEach { app ->
                AndroidView(
                    factory = { context ->
                        ImageView(context).apply {
                            setImageDrawable(app.icon)
                            scaleType = ImageView.ScaleType.FIT_CENTER
                        }
                    },
                    modifier = Modifier
                        .size(52.dp)
                        .pointerInput(app.packageName) {
                            detectTapGestures { onAppClick(app) }
                        }
                )
            }
        }
    }
}
