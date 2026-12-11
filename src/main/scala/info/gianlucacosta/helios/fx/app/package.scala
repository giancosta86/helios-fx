package info.gianlucacosta.helios.fx

import info.gianlucacosta.helios.artifact.ArtifactInfo
import info.gianlucacosta.helios.fx.mainicon.MainIconGallery
import javafx.stage.Stage

package object app {
  type AppInfo = ArtifactInfo
    with MainIconGallery

  private[app] type AppStartupCallback = (AppInfo, SplashStage, Stage) => Unit
}
