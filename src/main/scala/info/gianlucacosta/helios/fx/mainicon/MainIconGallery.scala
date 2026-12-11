package info.gianlucacosta.helios.fx.mainicon

import javafx.scene.image.Image

import java.io.InputStream

/**
 * Provides "mainIcon" images, at the requested sizes.
 */
trait MainIconGallery {
  def getMainIconStream(size: Int): InputStream

  def getMainIconImage(size: Int): Image =
    new Image(getMainIconStream(size))
}
