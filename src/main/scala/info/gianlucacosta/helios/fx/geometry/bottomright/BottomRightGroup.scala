package info.gianlucacosta.helios.fx.geometry.bottomright

import scalafx.geometry.Point2D

class BottomRightGroup extends HasBottomRight {
  private var items: Set[HasBottomRight] =
    Set()

  private val rightFringe =
    new Fringe(
      coordinateExtractor =
        _.x,
      onEmpty =
        recomputeRight
    )

  private val bottomFringe =
    new Fringe(
      coordinateExtractor =
        _.y,
      onEmpty =
        recomputeBottom
    )

  override def bottomRight: Point2D =
    new Point2D(
      rightFringe.coordinate,
      bottomFringe.coordinate
    )

  def set(item: HasBottomRight): Unit = {
    items =
      items - item + item

    rightFringe.notify(item)

    bottomFringe.notify(item)
  }

  def remove(item: HasBottomRight): Unit = {
    items -=
      item

    rightFringe.remove(item)

    bottomFringe.remove(item)
  }

  private def recomputeRight(): Unit = {
    items
      .foreach(rightFringe.notify)
  }

  private def recomputeBottom(): Unit = {
    items
      .foreach(bottomFringe.notify)
  }
}
