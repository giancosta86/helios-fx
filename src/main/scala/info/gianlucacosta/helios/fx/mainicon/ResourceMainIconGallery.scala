package info.gianlucacosta.helios.fx.mainicon

import java.io.InputStream

/**
 * MainIcon gallery reading "mainIcon&gt;size&lt;.png"
 * from the package of the concrete class.
 */
trait ResourceMainIconGallery extends MainIconGallery {
  override def getMainIconStream(size: Int): InputStream =
    getClass.getResourceAsStream(s"icons/mainIcon${size}.png")
}
