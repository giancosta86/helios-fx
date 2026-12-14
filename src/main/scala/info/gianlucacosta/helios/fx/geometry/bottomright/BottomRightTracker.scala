package info.gianlucacosta.helios.fx.geometry.bottomright

import javafx.beans.property.SimpleObjectProperty
import scalafx.beans.property.ReadOnlyObjectProperty
import scalafx.geometry.Point2D
import scalafx.Includes._
import scalafx.event.subscriptions.Subscription

class BottomRightTracker extends HasBottomRight {
  private var subscriptionsByItem: Map[HasBottomRight, Subscription] =
    Map()

  private val rightFringe =
    new Fringe(
      valueExtractor =
        _.x,
      onEmpty =
        recomputeRight
    )

  private val bottomFringe =
    new Fringe(
      valueExtractor =
        _.y,
      onEmpty =
        recomputeBottom
    )

  private val _bottomRight =
    new SimpleObjectProperty[Point2D](
      new Point2D(
        rightFringe.value,
        bottomFringe.value
      )
    )

  override val bottomRight: ReadOnlyObjectProperty[Point2D] =
    _bottomRight

  def register(item: HasBottomRight): Unit = {
    if (!subscriptionsByItem.contains(item)) {
      val subscription =
        item.bottomRight.onInvalidate {
          notifyFringes(item)
        }

      subscriptionsByItem +=
        item -> subscription

      notifyFringes(item)
    }
  }

  private def notifyFringes(item: HasBottomRight): Unit = {
    rightFringe.notify(item)

    bottomFringe.notify(item)
  }

  def unregister(item: HasBottomRight): Unit = {
    subscriptionsByItem
      .get(item)
      .foreach(subscription => {
        subscription.cancel()

        subscriptionsByItem -=
          item

        rightFringe.remove(item)

        bottomFringe.remove(item)
      })
  }

  private def recomputeRight(): Unit = {
    subscriptionsByItem
      .keys
      .foreach(rightFringe.notify)

    _bottomRight() =
      new Point2D(
        rightFringe.value,
        _bottomRight().y
      )
  }

  private def recomputeBottom(): Unit = {
    subscriptionsByItem
      .keys
      .foreach(bottomFringe.notify)

    _bottomRight() =
      new Point2D(
        _bottomRight().x,
        bottomFringe.value
      )
  }
}
