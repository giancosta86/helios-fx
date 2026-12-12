package info.gianlucacosta.helios.fx.geometry.bottomright

import scalafx.geometry.Point2D

/**
 * Keeps track of the bottom-right coordinates of a set of [[HasBottomRight]] items,
 * returning the overall bottom-right point - which can change as the [[set]] and [[remove]] methods are called.
 */
class BottomRightGroup extends HasBottomRight {
  private var bottomRightByItem: Map[HasBottomRight, Point2D] =
    Map()

  private val rightFringe =
    new Fringe(recomputeRight)

  private val bottomFringe =
    new Fringe(recomputeBottom)

  /**
   * Adds or updates the bottom-right coordinates of the given item.
   */
  def set(item: HasBottomRight): Unit = {
    val bottomRight =
      item.bottomRight

    bottomRightByItem +=
      (item -> bottomRight)

    rightFringe.notifyItemValue(item, bottomRight.x)

    bottomFringe.notifyItemValue(item, bottomRight.y)
  }

  /**
   * Removes the bottom-right coordinates fo the given item,
   * thus recomputing the overall bottom-right.
   */
  def remove(item: HasBottomRight): Unit = {
    bottomRightByItem -=
      item

    rightFringe.remove(item)

    bottomFringe.remove(item)
  }

  private def recomputeRight(): Unit = {
    bottomRightByItem.foreach { case (item, bottomRight) =>
      rightFringe.notifyItemValue(item, bottomRight.x)
    }
  }

  private def recomputeBottom(): Unit = {
    bottomRightByItem.foreach { case (item, bottomRight) =>
      bottomFringe.notifyItemValue(item, bottomRight.y)
    }
  }

  /**
   * The overall bottom-right point, taking into account
   * the bottom-right point of each item added to the group.
   */
  override def bottomRight: Point2D =
    new Point2D(
      rightFringe.value,
      bottomFringe.value
    )
}
