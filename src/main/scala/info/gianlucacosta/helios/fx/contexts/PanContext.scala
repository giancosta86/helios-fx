package info.gianlucacosta.helios.fx.contexts

import info.gianlucacosta.helios.fx.geometry.Delta2D
import javafx.beans.property.SimpleBooleanProperty
import scalafx.Includes._
import scalafx.beans.property.ReadOnlyBooleanProperty
import scalafx.scene.Node
import scalafx.scene.input.MouseEvent

/**
 * DragContext extension that puts in place panning when the user presses Shift at the beginning of the drag motion.
 */
trait PanContext extends Node with DragContext {
  /**
   * Panning can be enabled or disabled via this property.
   */
  val panEnabled =
    new SimpleBooleanProperty(true)

  private val _panning =
    new SimpleBooleanProperty(false)

  /**
   * Returns whether a panning motion is being performed.
   */
  def panning: ReadOnlyBooleanProperty =
    _panning

  override protected def handleDragStart(event: MouseEvent): Unit = {
    if (event.isShiftDown && panEnabled()) {
      _panning() =
        true

      event.consume()
    }
  }

  override protected def handleDrag(deltaFromLatest: Delta2D, event: MouseEvent, startEvent: MouseEvent): Unit = {
    if (_panning()) {
      translateX() +=
        deltaFromLatest.x

      translateY() +=
        deltaFromLatest.y

      event.consume()
    }
  }

  override protected def handleDragEnd(event: MouseEvent): Unit = {
    if (_panning()) {
      _panning() =
        false

      event.consume()
    }
  }
}
