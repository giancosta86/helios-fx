package info.gianlucacosta.helios.fx.geometry.bottomright

import scalafx.geometry.Point2D

/**
 * Construct internally used by [[BottomRightGroup]] to track a right fringe and a bottom fringe.
 */
private class Fringe(
                      coordinateExtractor:
                        (Point2D) => Double,
                      onEmpty:
                        () => Unit
                    ) {
  private var _coordinate: Double =
    0

  def coordinate: Double =
    _coordinate

  /**
   * These are the items actually on the fringe - only a subset of all the items
   * stored in [[BottomRightGroup]].
   */
  private var itemsAtCoordinate: Set[HasBottomRight] =
    Set()

  def notify(item: HasBottomRight): Unit = {
    val itemCoordinate =
      coordinateExtractor(item.bottomRight)

    Math.signum(itemCoordinate - _coordinate) match {
      //If the item appears after the fringe, move the fringe, to contain just that item.
      case 1 =>
        itemsAtCoordinate =
          Set(item)

        _coordinate =
          itemCoordinate

      //If the item appears at the coordinate of the fringe, just add it to the fringe items.
      case 0 =>
        itemsAtCoordinate +=
          item

      //If the item appears before the fringe, be sure to remove it from the fringe.
      case -1 =>
        remove(item)
    }
  }

  def remove(item: HasBottomRight): Unit = {
    itemsAtCoordinate -=
      item

    if (itemsAtCoordinate.isEmpty) {
      _coordinate =
        0

      onEmpty()
    }
  }
}

