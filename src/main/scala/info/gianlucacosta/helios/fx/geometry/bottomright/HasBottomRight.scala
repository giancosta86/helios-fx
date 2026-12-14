package info.gianlucacosta.helios.fx.geometry.bottomright

import scalafx.beans.property.ReadOnlyObjectProperty
import scalafx.geometry.Point2D

trait HasBottomRight {
  val bottomRight: ReadOnlyObjectProperty[Point2D]
}
