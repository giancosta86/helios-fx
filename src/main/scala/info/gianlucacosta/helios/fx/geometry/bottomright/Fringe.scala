package info.gianlucacosta.helios.fx.geometry.bottomright

/**
 * Construct internally used to handle a right fringe and a bottom fringe.
 */
private class Fringe(onEmpty: () => Unit) {
  private var _value: Double =
    0

  def value: Double =
    _value

  private var items: Set[Any] =
    Set()

  def notifyItemValue(item: Any, itemValue: Double): Unit = {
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

      //If the fringe appears before the fringe, be sure to remove it from the fringe.
      case _ =>
        remove(item)
    }
  }

  def remove(item: Any): Unit = {
    items -=
      item

    if (items.isEmpty) {
      _value =
        0

      onEmpty()
    }
  }
}
