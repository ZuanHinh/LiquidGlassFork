package com.kyant.backdrop.catalog

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val UpdatesTabIcon: ImageVector
  get() {
    if (_place_item != null) {
      return _place_item!!
    }
    _place_item =
      ImageVector.Builder(
          name = "UpdatesTabIcon",
          defaultWidth = 48.dp,
          defaultHeight = 48.dp,
          viewportWidth = 48f,
          viewportHeight = 48f,
        )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(9f, 42f)
            quadTo(7.76f, 42f, 6.88f, 41.12f)
            reflectiveQuadTo(6f, 39f)
            verticalLineTo(17f)
            quadTo(6f, 15.76f, 6.88f, 14.88f)
            reflectiveQuadTo(9f, 14f)
            horizontalLineToRelative(9f)
            quadToRelative(0.64f, 0f, 1.07f, 0.43f)
            reflectiveQuadToRelative(0.43f, 1.07f)
            reflectiveQuadToRelative(-0.43f, 1.07f)
            reflectiveQuadTo(18f, 17f)
            horizontalLineTo(9f)
            verticalLineTo(39f)
            horizontalLineTo(39f)
            verticalLineTo(17f)
            horizontalLineTo(30f)
            quadToRelative(-0.64f, 0f, -1.07f, -0.43f)
            reflectiveQuadTo(28.5f, 15.49f)
            reflectiveQuadToRelative(0.43f, -1.07f)
            reflectiveQuadTo(30f, 14f)
            horizontalLineToRelative(9f)
            quadToRelative(1.24f, 0f, 2.12f, 0.88f)
            reflectiveQuadTo(42f, 17f)
            verticalLineTo(39f)
            quadToRelative(0f, 1.24f, -0.88f, 2.12f)
            reflectiveQuadTo(39f, 42f)
            horizontalLineTo(9f)
            close()
            moveTo(25.5f, 26.05f)
            lineToRelative(3.4f, -3.4f)
            quadTo(29.33f, 22.2f, 29.96f, 22.2f)
            reflectiveQuadToRelative(1.09f, 0.45f)
            reflectiveQuadToRelative(0.45f, 1.07f)
            reflectiveQuadTo(31.05f, 24.8f)
            lineToRelative(-6f, 6f)
            quadTo(24.6f, 31.25f, 24f, 31.25f)
            reflectiveQuadTo(22.95f, 30.8f)
            lineToRelative(-6f, -6f)
            quadTo(16.5f, 24.35f, 16.53f, 23.73f)
            reflectiveQuadTo(17f, 22.65f)
            reflectiveQuadTo(18.08f, 22.2f)
            reflectiveQuadToRelative(1.08f, 0.45f)
            lineToRelative(3.35f, 3.4f)
            verticalLineTo(1.5f)
            quadToRelative(0f, -0.64f, 0.43f, -1.07f)
            reflectiveQuadTo(24.01f, 0f)
            reflectiveQuadToRelative(1.07f, 0.43f)
            reflectiveQuadTo(25.5f, 1.5f)
            verticalLineTo(26.05f)
            close()
          }
        }
        .build()
    return _place_item!!
  }

private var _place_item: ImageVector? = null
