package info.gianlucacosta.helios.fx.geometry.bottomright

import scalafx.geometry.Point2D

/**
 * Construct internally used by [[BottomRightTracker]] to handle a right fringe and a bottom fringe.
 */
private class Fringe(
                      valueExtractor: (Point2D) => Double,
                      onEmpty: () => Unit
                    ) {
  private var _value: Double =
    0

  def value: Double =
    _value

  /**
   * These are the items actually on the fringe - only a subset of all the items
   * stored in [[BottomRightTracker]].
   */
  private var items: Set[HasBottomRight] =
    Set()

  def notify(item: HasBottomRight): Unit = {
    val itemValue =
      valueExtractor(item.bottomRight())

    Math.signum(itemValue - _value) match {
      //If the item appears after the fringe, move the fringe, to contain just that item.
      case 1 =>
        items =
          Set(item)

        _value =
          itemValue

      //If the item appears on the fringe, just add it to the fringe items.
      case 0 =>
        items +=
          item

      //If the item appears before the fringe, be sure to remove it from the fringe.
      case -1 =>
        remove(item)
    }
  }

  def remove(item: HasBottomRight): Unit = {
    items -=
      item

    if (items.isEmpty) {
      _value =
        0

      onEmpty()
    }
  }
}

