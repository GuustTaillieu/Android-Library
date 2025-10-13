package be.howest.mobilesecurity.bookpedia.book.presentation.book_detail.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RadialGradient
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import be.howest.mobilesecurity.bookpedia.core.presentation.DarkBlue
import be.howest.mobilesecurity.bookpedia.core.presentation.DesertWhite
import coil3.compose.rememberAsyncImagePainter
import library.composeapp.generated.resources.Res
import library.composeapp.generated.resources.book_cover
import library.composeapp.generated.resources.book_error_2
import library.composeapp.generated.resources.go_back
import library.composeapp.generated.resources.mark_as_favorite
import library.composeapp.generated.resources.remove_favorite
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun BlurredImageBackground(
  modifier: Modifier = Modifier,
  imageUrl: String?,
  isFavorite: Boolean,
  onFavoriteClick: () -> Unit,
  onBackClick: () -> Unit,
  content: @Composable () -> Unit,
) {
  var imageLoadResult by remember {
    mutableStateOf<Result<Painter>?>(null)
  }
  val painter = rememberAsyncImagePainter(
    model = imageUrl,
    onSuccess = {
      val size = it.painter.intrinsicSize
      imageLoadResult = if (size.width > 1 && size.height > 1) {
        Result.success(it.painter)
      } else {
        Result.failure(Exception("Invalid image dimensions"))
      }
    },
    onError = {
      it.result.throwable.printStackTrace()
    },
  )

  Box {
    Column(
      modifier = Modifier
        .fillMaxSize()
    ) {
      Box(
        modifier = Modifier
          .weight(0.3f)
          .fillMaxWidth()
          .background(DarkBlue)
      ) {
        imageLoadResult?.getOrNull()?.let { painter ->
          Image(
            painter = painter,
            contentDescription = stringResource(Res.string.book_cover),
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .fillMaxSize()
              .blur(20.dp)
          )
        }
      }
      Box(
        modifier = Modifier
          .weight(0.7f)
          .fillMaxWidth()
          .background(DesertWhite)
      )
    }
    IconButton(
      onClick = onBackClick,
      modifier = Modifier
        .align(Alignment.TopStart)
        .padding(top = 16.dp, start = 16.dp)
        .statusBarsPadding()
    ) {
      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
        contentDescription = stringResource(Res.string.go_back),
        tint = Color.DarkGray,
        modifier = Modifier
          .background(Color.White.copy(alpha = 0.7f), shape = CircleShape)
      )
    }

    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = modifier
        .fillMaxWidth()
    ) {
      Spacer(
        modifier = Modifier
          .fillMaxHeight(.15f)
      )
      ElevatedCard(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
          containerColor = Color.Transparent,
        ),
        elevation = CardDefaults.elevatedCardElevation(
          defaultElevation = 15.dp
        ),
        modifier = Modifier
          .height(270.dp)
          .aspectRatio(2 / 3f),
      ) {
        AnimatedContent(
          targetState = imageLoadResult,
        ) { result ->
          when (result) {
            null -> CircularProgressIndicator()
            else -> {
              Box {
                Image(
                  painter = if (result.isSuccess) painter else {
                    painterResource(Res.drawable.book_error_2)
                  },
                  contentDescription = stringResource(Res.string.book_cover),
                  modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Transparent),
                  contentScale = if (result.isSuccess) ContentScale.Crop else ContentScale.Fit,
                )

                IconButton(
                  onClick = onFavoriteClick,
                  modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .background(
                      color = DesertWhite.copy(alpha = 0.7f),
                      shape = CircleShape
                    )
                ) {
                  Icon(
                    imageVector = if (isFavorite) {
                      Icons.Filled.Favorite
                    } else {
                        Icons.Outlined.Favorite
                    },
                    contentDescription = if (isFavorite) {
                      stringResource(Res.string.remove_favorite)
                    } else {
                      stringResource(Res.string.mark_as_favorite)
                    },
                    tint = if (isFavorite) Color.Red else DarkBlue,
                  )
                }
              }
            }
          }
        }
      }
      content()
    }
  }
}
