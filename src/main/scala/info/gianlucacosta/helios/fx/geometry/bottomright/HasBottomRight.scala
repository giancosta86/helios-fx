package info.gianlucacosta.helios.fx.geometry.bottomright

import info.gianlucacosta.helios.facets.Facet
import scalafx.geometry.Point2D

/**
 * Facet describing the bottom-right point of a Node.
 */
trait HasBottomRight extends Facet {
  def bottomRight: Point2D
}
