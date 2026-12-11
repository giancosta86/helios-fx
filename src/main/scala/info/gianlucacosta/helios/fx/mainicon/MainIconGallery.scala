package info.gianlucacosta.helios.fx.mainicon

import javafx.scene.image.Image

import java.io.InputStream

/**
 * Provides "mainIcon" images, at the requested sizes.
 */
trait MainIconGallery {
  def getInputStream(size: Int): InputStream

  def getImage(size: Int): Image =
    new Image(getInputStream(size))
}
