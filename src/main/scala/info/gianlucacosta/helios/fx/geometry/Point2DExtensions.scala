package info.gianlucacosta.helios.fx.geometry

import scalafx.geometry.{Dimension2D, Point2D}

import scala.language.implicitConversions

/**
  * Generic extensions for the Point2D class
  */
class Point2DExtensions private[fx](point: Point2D) extends Point2D(point.x, point.y) {
  def +(delta: Delta2D): Point2D = new Point2D(
    x + delta.x,
    y + delta.y
  )

  def -(other: Point2D): Delta2D = Delta2D(
    x - other.x,
    y - other.y
  )

  def -(delta: Delta2D): Point2D = new Point2D(
    x - delta.x,
    y - delta.y
  )

  def *(factor: Double): Point2D = new Point2D(
    x * factor,
    y * factor
  )

  def /(divisor: Double): Point2D = new Point2D(
    x / divisor,
    y / divisor
  )


  /**
    * Returns a new point: (max(0, min(X, width)), max(0, min(Y, height)))
    *
    * @param width  The max X coordinate for the point
    * @param height The max Y coordinate for the point
    * @return
    */
  def clip(width: Double, height: Double): Point2D = new Point2D(
    math.max(
      0,
      math.min(
        x,
        width
      )
    ),

    math.max(
      0,
      math.min(
        y,
        height
      )
    )
  )

  /**
    * Returns a new point, clipped to stay in the given dimension
    *
    * @param dimension
    * @return
    */
  def clip(dimension: Dimension2D): Point2D =
    clip(dimension.width, dimension.height)

  /**
   * Returns a new point, whose coordinates are non-negative.
   */
  def nonNegative: Point2D =
    new Point2D(
      math.max(point.x, 0),
      math.max(point.y, 0)
    )

  /**
   * Returns a point expressing the right-most coordinate and the bottom-most coordinate,
   * possibly taking one from each point.
   */
  def mergeToBottomRight(other: Point2D): Point2D =
    new Point2D(
      Math.max(point.x, other.x),
      Math.max(point.y, other.y)
    )
}
