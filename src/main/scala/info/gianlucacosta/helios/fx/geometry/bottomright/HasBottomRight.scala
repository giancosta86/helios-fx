package info.gianlucacosta.helios.fx.geometry.bottomright

import info.gianlucacosta.helios.facets.Facet
import scalafx.geometry.Point2D

trait HasBottomRight extends Facet {
  def bottomRight: Point2D
}
