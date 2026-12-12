package info.gianlucacosta.helios.fx.contexts

import info.gianlucacosta.helios.fx.geometry.Delta2D
import javafx.beans.property.SimpleBooleanProperty
import scalafx.Includes._
import scalafx.beans.property.ReadOnlyBooleanProperty
import scalafx.scene.Node
import scalafx.scene.input.{MouseButton, MouseEvent}

/**
 * Simplifies the handling of drag-and-drop on the Node implementing it.
 */
trait DragContext extends Node {
  private var startEvent: MouseEvent = _
  private var latestSnapshot: MouseEvent = _

  private val _dragging =
    new SimpleBooleanProperty(false)

  /**
   * Returns whether a drag motion is being performed by the user.
   */
  def dragging: ReadOnlyBooleanProperty =
    _dragging

  /**
   * Called precisely when the drag motion starts.
   *
   * @param event The current mouse event.
   */
  protected def handleDragStart(event: MouseEvent): Unit = {}

  private def handlePrimaryDragged(event: MouseEvent): Unit = {
    val deltaFromSnapshot =
      Delta2D(
        event.screenX - latestSnapshot.screenX,
        event.screenY - latestSnapshot.screenY
      )

    handleDrag(deltaFromSnapshot, event, startEvent)

    latestSnapshot =
      event
  }

  /**
   * Periodically called during the drag motion
   *
   * @param deltaFromLatest The [[Delta2D]] from the last time this function was invoked - or the start.
   * @param event The current event.
   * @param startEvent The event that started the drag-and-drop.
   */
  protected def handleDrag(deltaFromLatest: Delta2D, event: MouseEvent, startEvent: MouseEvent): Unit

  /**
   * Called at the end of the drag motion
   *
   * @param event The current mouse event.
   */
  protected def handleDragEnd(event: MouseEvent): Unit = {}

  filterEvent(MouseEvent.MousePressed) {
    (mouseEvent: MouseEvent) => {
      mouseEvent.button match {
        case MouseButton.Primary =>
          mouseEvent.clickCount match {
            case 1 =>
              _dragging() =
                true

              startEvent =
                mouseEvent

              latestSnapshot =
                startEvent

              handleDragStart(mouseEvent)

            case _ =>
          }

        case _ =>
      }
    }
  }

  filterEvent(MouseEvent.MouseDragged) {
    (mouseEvent: MouseEvent) => {
      mouseEvent.button match {
        case MouseButton.Primary =>
          handlePrimaryDragged(mouseEvent)

        case _ =>
      }
    }
  }

  filterEvent(MouseEvent.MouseReleased) {
    (event: MouseEvent) => {
      try {
        handleDragEnd(event)
      } finally {
        _dragging() =
          false
      }
    }
  }
}
