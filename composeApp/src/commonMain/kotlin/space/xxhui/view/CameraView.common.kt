package space.xxhui.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import space.xxhui.PlatformStorableImage
import space.xxhui.model.PictureData

@Composable
expect fun CameraView(
    modifier: Modifier,
    onCapture: (picture: PictureData.Camera, image: PlatformStorableImage) -> Unit
)
