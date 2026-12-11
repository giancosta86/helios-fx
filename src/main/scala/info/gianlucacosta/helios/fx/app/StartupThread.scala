package info.gianlucacosta.helios.fx.app

import info.gianlucacosta.helios.fx.dialogs.Alerts
import javafx.stage.Stage
import scalafx.application.Platform


private class StartupThread(
                             appInfo: AppInfo,
                             splashStage: SplashStage,
                             primaryStage: Stage,
                             startupCallback: AppStartupCallback
                           ) extends Thread {
  setDaemon(true)

  override def run(): Unit = {
    try {
      startupCallback(appInfo, splashStage, primaryStage)

      Platform.runLater {
        primaryStage.show()
        splashStage.close()
      }
    } catch {
      case ex: Exception =>
        Platform.runLater {
          Alerts.showException(ex, "Startup error")

          System.exit(1)
        }
    }
  }
}