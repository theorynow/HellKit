package com.dadadadev.hellkit.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.dadadadev.hellkit.ui.theme.AppTheme

@Composable
private fun AnimatedTopBar(
    title: String,
    modifier: Modifier = Modifier,
) {
    val shapes = AppTheme.shapes
    val colors = AppTheme.colors

    Box(
        modifier = modifier
            .fillMaxWidth()
    ) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shapes.medium)
            .background(colors.surface.copy(alpha = 0.75f))
            .statusBarsPadding()
            .padding(horizontal = 16.dp),
    ) {
        Spacer(Modifier.height(12.dp))

//        if (topContent != null) {
//            topContent()
//            Spacer(Modifier.height(12.dp))
//        }

//        if (hasMetaCardContent) {
//            HeaderMetaCard(
//                title = HtmlStyle.title,
//                description = resolvedSubtitle,
//                metaTitle = resolvedMetaTitle,
//                progress = if (showProgressCard) progress else 0f,
//                expandedProgress = expandedProgress,
//                animateMetaCardOnScroll = animateMetaCardOnScroll,
//                collapseBodyOnScroll = collapseBodyOnScroll,
//                titleAction = titleAction,
//            )
//        }
//
//        if (bottomContent != null) {
//            val bottomContentExpandedProgress = if (collapseBottomContentOnScroll) {
//                expandedProgress
//            } else {
//                1f
//            }
//
//            CollapsingMetaBody(
//                expandedProgress = bottomContentExpandedProgress,
//            ) {
//                Column(modifier = Modifier.fillMaxWidth()) {
//                    Spacer(Modifier.height(10.dp))
//                    bottomContent()
//                }
//            }
//        }
//
//        if (persistentBottomContent != null) {
//            Spacer(Modifier.height(10.dp))
//            persistentBottomContent()
//        } else if (bottomContent == null) {
//            Spacer(Modifier.height(12.dp))
//        }

        }
    }
}