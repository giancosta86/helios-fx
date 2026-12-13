package info.gianlucacosta.helios.fx.geometry.bottomright

import scalafx.geometry.Point2D

import scala.collection.{SortedMap, SortedSet}
import scala.collection.immutable.{TreeMap, TreeSet}

/**
 * Keeps a set of [[HasBottomRight]] items, returning the overall bottom-right point -
 * which can change as the [[set]] and [[remove]] methods are called.
 */
class BottomRightGroup extends HasBottomRight {
  private var itemsSortedByRight: SortedSet[BottomRightEntry] =
    TreeSet()(Ordering.by(_.bottomRight.x))

  private var itemsSortedByBottom: SortedSet[BottomRightEntry] =
    TreeSet()(Ordering.by(_.bottomRight.y))

  /**
   * Adds or updates the given item.
   */
  def set(item: HasBottomRight): Unit = {
    val entry =
      BottomRightEntry(item)

    itemsSortedByRight +=
      entry

    itemsSortedByBottom +=
      entry
  }

  /**
   * Removes the bottom-right coordinates fo the given item,
   * thus recomputing the overall bottom-right.
   */
  def remove(item: HasBottomRight): Unit = {
    val entry =
      BottomRightEntry(item)

    itemsSortedByRight -=
      entry

    itemsSortedByBottom -=
      entry
  }

  /**
   * The overall bottom-right point, taking into account
   * the bottom-right point of each item added to the group.
   */
  override def bottomRight: Point2D =
    new Point2D(
      itemsSortedByRight
        .lastOption
        .map(_.bottomRight.x)
        .getOrElse(0),

      itemsSortedByBottom
        .lastOption
        .map(_.bottomRight.y)
        .getOrElse(0)
    )
}
