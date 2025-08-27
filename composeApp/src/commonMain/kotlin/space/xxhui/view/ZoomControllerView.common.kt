package space.xxhui.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import space.xxhui.model.ScalableState

@Composable
expect fun ZoomControllerView(modifier: Modifier, scalableState: ScalableState)
