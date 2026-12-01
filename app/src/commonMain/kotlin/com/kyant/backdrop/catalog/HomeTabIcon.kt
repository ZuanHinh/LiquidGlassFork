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
public val HomeTabIcon: ImageVector
  get() {
    if (_home != null) {
      return _home!!
    }
    _home =
      ImageVector.Builder(
          name = "HomeTabIcon",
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
            moveTo(11f, 39f)
            horizontalLineToRelative(7.5f)
            verticalLineTo(28f)
            quadToRelative(0f, -0.64f, 0.43f, -1.07f)
            reflectiveQuadTo(20f, 26.5f)
            horizontalLineToRelative(8f)
            quadToRelative(0.64f, 0f, 1.07f, 0.43f)
            reflectiveQuadTo(29.5f, 28f)
            verticalLineTo(39f)
            horizontalLineTo(37f)
            verticalLineTo(19.5f)
            lineTo(24f, 9.75f)
            lineTo(11f, 19.5f)
            verticalLineTo(39f)
            close()
            moveTo(8f, 39f)
            verticalLineTo(19.5f)
            quadTo(8f, 18.79f, 8.32f, 18.15f)
            reflectiveQuadTo(9.2f, 17.1f)
            lineToRelative(13f, -9.75f)
            quadToRelative(0.78f, -0.6f, 1.79f, -0.6f)
            reflectiveQuadToRelative(1.81f, 0.6f)
            lineToRelative(13f, 9.75f)
            quadToRelative(0.56f, 0.41f, 0.88f, 1.05f)
            reflectiveQuadTo(40f, 19.5f)
            verticalLineTo(39f)
            quadToRelative(0f, 1.24f, -0.88f, 2.12f)
            reflectiveQuadTo(37f, 42f)
            horizontalLineTo(28f)
            quadToRelative(-0.64f, 0f, -1.07f, -0.43f)
            reflectiveQuadTo(26.5f, 40.5f)
            verticalLineToRelative(-11f)
            horizontalLineToRelative(-5f)
            verticalLineToRelative(11f)
            quadToRelative(0f, 0.64f, -0.43f, 1.07f)
            reflectiveQuadTo(20f, 42f)
            horizontalLineTo(11f)
            quadTo(9.76f, 42f, 8.88f, 41.12f)
            reflectiveQuadTo(8f, 39f)
            close()
            moveTo(24f, 24.35f)
            close()
          }
        }
        .build()
    return _home!!
  }

private var _home: ImageVector? = null
