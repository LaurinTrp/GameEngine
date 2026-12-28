package lwjgui.scene.control;

import lwjgui.scene.Node;
import lwjgui.scene.layout.floating.FloatingPane;

public class Label extends Labeled {
	private FloatingPane pane;
	public Label() {
		this("");
	}
	
	public Label(String text) {
		this(text, null);
	}
	
	public Label(String text, Node graphic) {
		super();
		this.setText(text);
		this.setGraphic(graphic);
		

		pane = new FloatingPane();
		
		this.setLocalPosition(pane, 0, 0);
		this.setFillToParentWidth(true);
		this.setFillToParentHeight(true);
		pane.getChildren().add(this);
	}

	@Override
	public String getElementType() {
		return "label";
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