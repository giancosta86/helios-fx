package info.gianlucacosta.helios.fx.geometry

import scalafx.geometry.Point2D

package object bottomright {
  implicit class Point2DExtension(self: Point2D) {
    /**
     * Returns a point expressing the right-most coordinate and the bottom-most coordinate,
     * possibly taking one from each point.
     */
    def mergeToBottomRight(other: Point2D): Point2D =
      new Point2D(
        Math.max(self.x, other.x),
        Math.max(self.y, other.y)
      )
  }
}
