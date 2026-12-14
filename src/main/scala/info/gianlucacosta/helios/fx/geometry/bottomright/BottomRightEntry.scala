package info.gianlucacosta.helios.fx.geometry.bottomright

import scalafx.geometry.Point2D

/**
 * Caches an item implementing HasBottomRight, so that equals() and hashcode() are provided by the item itself,
 * whereas the bottomRight property is computed just once.
 */
private case class BottomRightEntry(item: HasBottomRight)
  extends HasBottomRight {
  override val bottomRight: Point2D =
    item.bottomRight

  override def toString: String =
    s"<${item}: (${bottomRight.x}; ${bottomRight.y})>"
}
