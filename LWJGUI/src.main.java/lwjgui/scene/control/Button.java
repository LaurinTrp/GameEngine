package lwjgui.scene.control;

import org.joml.Vector2d;

import lwjgui.geometry.Insets;
import lwjgui.scene.Node;
import lwjgui.scene.layout.floating.FloatingPane;

public class Button extends ButtonBase {
	
	private FloatingPane pane;
	
	public Button(String name) {
		this( name, null );
	}
	
	public Button( String name, Node graphic ) {
		super(name);
		
		this.setPadding(new Insets(4,6,4,6));
		this.setText(name);
		this.setGraphic(graphic);

		pane = new FloatingPane();
		
		this.setLocalPosition(pane, 0, 0);
		this.setFillToParentWidth(true);
		this.setFillToParentHeight(true);
		pane.getChildren().add(this);
	}

	@Override
	public String getElementType() {
		return "button";
	}
	
	@Override
	public boolean isResizeable() {
		return false;
	}
	
	@Override
	public Vector2d getAvailableSize() {
		return new Vector2d(getMaxWidth(),getMaxHeight());
	}
	
	@Override
	public void setLocalPosition(Node parent, double x, double y) {
		setAbsolutePosition(parent.getX() + x, parent.getY() + y);
	}

	@Override
	public void setAbsolutePosition(double x, double y) {
		super.setAbsolutePosition(x, y);
		pane.setAbsolutePosition(x, y);
	}

	@Override
	public void setPrefSize(double width, double height) {
		super.setPrefSize(width, height);
		if (pane != null) {
			pane.setPrefSize(width, height);
		}
	}

	@Override
	public void setMinSize(double width, double height) {
		super.setMinSize(width, height);
		if (pane != null) {
			pane.setMinSize(width, height);
		}
	}

	@Override
	public void setMaxSize(double width, double height) {
		super.setMaxSize(width, height);
		if (pane != null) {
			pane.setMaxSize(width, height);
		}
	}

	public FloatingPane getInPane() {
		return pane;
	}
}
