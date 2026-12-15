package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DragIndicator
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.ui.theme.ChemEmerald
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

data class LabDraggableTool(
    val id: String,
    val labelEn: String,
    val labelAr: String,
    val badge: String,
    val icon: ImageVector,
    val accent: Color
)

/**
 * Interactive drag-and-drop bench container:
 * Users drag realistic lab tools/reagents directly from the dock onto the live apparatus canvas,
 * or tap them cleanly for accessible one-tap execution.
 */
@Composable
fun DragAndDropLabBench(
    tools: List<LabDraggableTool>,
    isArabic: Boolean,
    lastDropFeedback: String?,
    onToolDropped: (LabDraggableTool) -> Unit,
    modifier: Modifier = Modifier,
    apparatusContent: @Composable BoxScope.(isHoveringDropTarget: Boolean) -> Unit
) {
    var rootOrigin by remember { mutableStateOf(Offset.Zero) }
    var dropZoneRect by remember { mutableStateOf(Rect.Zero) }
    var activeTool by remember { mutableStateOf<LabDraggableTool?>(null) }
    var pointerRootPos by remember { mutableStateOf(Offset.Zero) }

    val isHoveringTarget = activeTool != null && dropZoneRect.contains(pointerRootPos)

    var visibleBanner by remember(lastDropFeedback) { mutableStateOf(lastDropFeedback) }
    LaunchedEffect(lastDropFeedback) {
        if (!lastDropFeedback.isNullOrBlank()) {
            visibleBanner = lastDropFeedback
            delay(2600L)
            visibleBanner = null
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .onGloballyPositioned { coords ->
                rootOrigin = coords.boundsInRoot().topLeft
            }
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            // Draggable Tool Dock
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DragIndicator,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (isArabic) {
                            "اسحب الأدوات والمواد وأفلتها داخل الجهاز (أو اضغط للتطبيق)"
                        } else {
                            "Drag tools & reagents onto the apparatus below (or tap to apply)"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    tools.forEach { tool ->
                        var chipOrigin by remember(tool.id) { mutableStateOf(Offset.Zero) }
                        Surface(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .border(
                                    width = if (activeTool?.id == tool.id) 2.dp else 1.dp,
                                    color = tool.accent.copy(alpha = if (activeTool?.id == tool.id) 1f else 0.55f),
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .onGloballyPositioned { coords ->
                                    chipOrigin = coords.boundsInRoot().topLeft
                                }
                                .pointerInput(tool.id) {
                                    detectDragGestures(
                                        onDragStart = { startOffset ->
                                            activeTool = tool
                                            pointerRootPos = chipOrigin + startOffset
                                        },
                                        onDrag = { change, dragAmount ->
                                            change.consume()
                                            pointerRootPos += dragAmount
                                        },
                                        onDragEnd = {
                                            val dropped = activeTool
                                            if (dropped != null && dropZoneRect.contains(pointerRootPos)) {
                                                onToolDropped(dropped)
                                            }
                                            activeTool = null
                                        },
                                        onDragCancel = {
                                            activeTool = null
                                        }
                                    )
                                }
                                .clickable { onToolDropped(tool) }
                                .testTag("drag_tool_${tool.id}"),
                            color = tool.accent.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(tool.accent.copy(alpha = 0.22f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = tool.icon,
                                        contentDescription = null,
                                        tint = tool.accent,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = if (isArabic) tool.labelAr else tool.labelEn,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = tool.badge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = tool.accent
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Target Drop Zone enclosing the Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .onGloballyPositioned { coords ->
                        dropZoneRect = coords.boundsInRoot()
                    }
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        width = if (isHoveringTarget) 3.dp else if (activeTool != null) 2.dp else 1.dp,
                        color = when {
                            isHoveringTarget -> ChemEmerald
                            activeTool != null -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                        },
                        shape = RoundedCornerShape(16.dp)
                    )
                    .testTag("lab_drop_zone")
            ) {
                apparatusContent(isHoveringTarget)

                // Drop target active cue
                this@Column.AnimatedVisibility(
                    visible = activeTool != null,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp)
                ) {
                    Surface(
                        color = if (isHoveringTarget) ChemEmerald else MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.TouchApp,
                                contentDescription = null,
                                tint = if (isHoveringTarget) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (isHoveringTarget) {
                                    if (isArabic) "أفلت الآن للتطبيق!" else "Release to apply!"
                                } else {
                                    if (isArabic) "اسحب إلى داخل الوعاء المخبري" else "Drop inside the lab apparatus"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isHoveringTarget) Color.White else MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }

                // Applied confirmation pill
                this@Column.AnimatedVisibility(
                    visible = !visibleBanner.isNullOrBlank() && activeTool == null,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp)
                ) {
                    Surface(
                        color = ChemEmerald.copy(alpha = 0.94f),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            text = visibleBanner.orEmpty(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }

        // Floating dragged tool token under user's finger
        val dragged = activeTool
        if (dragged != null) {
            val localOffset = pointerRootPos - rootOrigin
            Surface(
                modifier = Modifier
                    .zIndex(25f)
                    .offset {
                        IntOffset(
                            (localOffset.x - 110f).roundToInt(),
                            (localOffset.y - 68f).roundToInt()
                        )
                    }
                    .shadow(10.dp, RoundedCornerShape(14.dp)),
                color = dragged.accent,
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(dragged.icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    Text(
                        text = if (isArabic) dragged.labelAr else dragged.labelEn,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}
