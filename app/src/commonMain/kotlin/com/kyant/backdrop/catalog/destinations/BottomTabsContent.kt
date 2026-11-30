package com.kyant.backdrop.catalog.destinations

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.catalog.AppsTabIcon
import com.kyant.backdrop.catalog.BackdropDemoScaffold
import com.kyant.backdrop.catalog.HomeTabIcon
import com.kyant.backdrop.catalog.SearchTabIcon
import com.kyant.backdrop.catalog.UpdatesTabIcon
import com.kyant.backdrop.catalog.components.LiquidBottomTab
import com.kyant.backdrop.catalog.components.LiquidBottomTabs

private class StoreTab(val title: String, val icon: ImageVector)

private val storeTabs = listOf(
    StoreTab("Trang chủ", HomeTabIcon),
    StoreTab("Ứng dụng", AppsTabIcon),
    StoreTab("Cập nhật", UpdatesTabIcon),
    StoreTab("Tìm kiếm", SearchTabIcon)
)

@Composable
fun BottomTabsContent() {
    val isLightTheme = !isSystemInDarkTheme()
    val contentColor = if (isLightTheme) Color.Black else Color.White
    val iconColorFilter = ColorFilter.tint(contentColor)

    BackdropDemoScaffold { backdrop ->
        var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }

        // Large page title (changes with the selected tab)
        BasicText(
            storeTabs[selectedTabIndex].title,
            Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(start = 20f.dp, top = 16f.dp),
            style = TextStyle(contentColor, 34f.sp, FontWeight.Bold)
        )

        LiquidBottomTabs(
            selectedTabIndex = { selectedTabIndex },
            onTabSelected = { selectedTabIndex = it },
            backdrop = backdrop,
            tabsCount = storeTabs.size,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(start = 36f.dp, end = 36f.dp, bottom = 24f.dp)
        ) {
            storeTabs.forEachIndexed { index, tab ->
                val painter = rememberVectorPainter(tab.icon)
                LiquidBottomTab({ selectedTabIndex = index }) {
                    Box(
                        Modifier
                            .size(28f.dp)
                            .paint(painter, colorFilter = iconColorFilter)
                    )
                    BasicText(
                        tab.title,
                        style = TextStyle(contentColor, 12f.sp)
                    )
                }
            }
        }
    }
}
