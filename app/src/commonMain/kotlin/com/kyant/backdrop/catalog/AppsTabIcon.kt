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
public val AppsTabIcon: ImageVector
  get() {
    if (_grid_view != null) {
      return _grid_view!!
    }
    _grid_view =
      ImageVector.Builder(
          name = "AppsTabIcon",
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
            moveTo(9f, 22.5f)
            quadToRelative(-1.24f, 0f, -2.12f, -0.88f)
            reflectiveQuadTo(6f, 19.5f)
            verticalLineTo(9f)
            quadTo(6f, 7.76f, 6.88f, 6.88f)
            reflectiveQuadTo(9f, 6f)
            horizontalLineTo(19.5f)
            quadToRelative(1.24f, 0f, 2.12f, 0.88f)
            reflectiveQuadTo(22.5f, 9f)
            verticalLineTo(19.5f)
            quadToRelative(0f, 1.24f, -0.88f, 2.12f)
            reflectiveQuadTo(19.5f, 22.5f)
            horizontalLineTo(9f)
            close()
            moveTo(9f, 42f)
            quadTo(7.76f, 42f, 6.88f, 41.12f)
            reflectiveQuadTo(6f, 39f)
            verticalLineTo(28.5f)
            quadTo(6f, 27.26f, 6.88f, 26.38f)
            reflectiveQuadTo(9f, 25.5f)
            horizontalLineTo(19.5f)
            quadToRelative(1.24f, 0f, 2.12f, 0.88f)
            reflectiveQuadTo(22.5f, 28.5f)
            verticalLineTo(39f)
            quadToRelative(0f, 1.24f, -0.88f, 2.12f)
            reflectiveQuadTo(19.5f, 42f)
            horizontalLineTo(9f)
            close()
            moveTo(28.5f, 22.5f)
            quadToRelative(-1.24f, 0f, -2.12f, -0.88f)
            reflectiveQuadTo(25.5f, 19.5f)
            verticalLineTo(9f)
            quadToRelative(0f, -1.24f, 0.88f, -2.12f)
            reflectiveQuadTo(28.5f, 6f)
            horizontalLineTo(39f)
            quadToRelative(1.24f, 0f, 2.12f, 0.88f)
            reflectiveQuadTo(42f, 9f)
            verticalLineTo(19.5f)
            quadToRelative(0f, 1.24f, -0.88f, 2.12f)
            reflectiveQuadTo(39f, 22.5f)
            horizontalLineTo(28.5f)
            close()
            moveToRelative(0f, 19.5f)
            quadToRelative(-1.24f, 0f, -2.12f, -0.88f)
            reflectiveQuadTo(25.5f, 39f)
            verticalLineTo(28.5f)
            quadToRelative(0f, -1.24f, 0.88f, -2.12f)
            reflectiveQuadTo(28.5f, 25.5f)
            horizontalLineTo(39f)
            quadToRelative(1.24f, 0f, 2.12f, 0.88f)
            reflectiveQuadTo(42f, 28.5f)
            verticalLineTo(39f)
            quadToRelative(0f, 1.24f, -0.88f, 2.12f)
            reflectiveQuadTo(39f, 42f)
            horizontalLineTo(28.5f)
            close()
            moveTo(9f, 19.5f)
            horizontalLineTo(19.5f)
            verticalLineTo(9f)
            horizontalLineTo(9f)
            verticalLineTo(19.5f)
            close()
            moveToRelative(19.5f, 0f)
            horizontalLineTo(39f)
            verticalLineTo(9f)
            horizontalLineTo(28.5f)
            verticalLineTo(19.5f)
            close()
            moveToRelative(0f, 19.5f)
            horizontalLineTo(39f)
            verticalLineTo(28.5f)
            horizontalLineTo(28.5f)
            verticalLineTo(39f)
            close()
            moveTo(9f, 39f)
            horizontalLineTo(19.5f)
            verticalLineTo(28.5f)
            horizontalLineTo(9f)
            verticalLineTo(39f)
            close()
            moveTo(28.5f, 19.5f)
            close()
            moveToRelative(0f, 9f)
            close()
            moveToRelative(-9f, 0f)
            close()
            moveToRelative(0f, -9f)
            close()
          }
        }
        .build()
    return _grid_view!!
  }

private var _grid_view: ImageVector? = null
