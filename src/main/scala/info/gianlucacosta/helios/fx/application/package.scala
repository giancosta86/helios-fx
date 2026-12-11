package info.gianlucacosta.helios.fx

import info.gianlucacosta.helios.artifact.ArtifactInfo
import info.gianlucacosta.helios.fx.mainicon.MainIconGallery
import javafx.stage.Stage

package object application {
  type AppInfo = ArtifactInfo
    with MainIconGallery

  private[application] type AppStartupCallback = (AppInfo, SplashStage, Stage) => Unit
}
