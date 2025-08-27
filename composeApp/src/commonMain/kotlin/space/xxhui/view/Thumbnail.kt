package space.xxhui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import space.xxhui.icon.IconMoreVert
import space.xxhui.model.PictureData

@Composable
fun Thumbnail(
    picture: PictureData,
    onClickSelect: () -> Unit,
    onClickFullScreen: () -> Unit,
    onClickInfo: () -> Unit
) {
    Card(
        modifier = Modifier.padding(start = 10.dp, end = 10.dp).height(70.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(200.dp),
        border = BorderStroke(1.dp, Color.White)
    ) {
        Box(Modifier.clickable { onClickSelect() }) {
            Row(modifier = Modifier.padding(end = 30.dp)) {
                Tooltip(picture.name) {
                    ThumbnailImage(
                        modifier = Modifier.size(70.dp)
                            .clip(CircleShape)
                            .border(BorderStroke(1.dp, Color.White), CircleShape)
                            .clickable { onClickFullScreen() },
                        picture = picture,
                    )
                }
                Text(
                    text = picture.name,
                    modifier = Modifier.weight(1f).align(Alignment.CenterVertically)
                        .padding(start = 16.dp),
                    style = MaterialTheme.typography.titleSmall
                )

                Icon(
                    imageVector = IconMoreVert,
                    contentDescription = "more info",
                    modifier = Modifier.height(70.dp)
                        .width(30.dp)
                        .padding(start = 1.dp, top = 25.dp, end = 1.dp, bottom = 25.dp)
                        .clickable { onClickInfo() },
                    tint = Color.DarkGray
                )
            }
        }
    }
}
