package info.gianlucacosta.helios.fx.geometry

import scalafx.scene.layout.Region

import scala.collection.JavaConversions._

object RegionUtils {
  implicit class RegionExtensions(self: Region) {
    /**
     * Returns the border-radius of the region - even when it's set via CSS -
     * assuming it coincides with the top-left horizontal radius.
     */
    def basicBorderRadius: Double =
      Option(self.border.value)
        .flatMap(
          _.getStrokes
            .headOption
            .map(
              _
                .getRadii
                .getTopLeftHorizontalRadius
            )
        )
        .getOrElse(0)
  }
}
