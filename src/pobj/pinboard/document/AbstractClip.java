package pobj.pinboard.document;

import javafx.scene.paint.Color;

public abstract class AbstractClip implements Clip {

	private double left;
	private double right;
	private double bottom;
	private double top;
	private Color color;
	private double width, height;

	public AbstractClip(double left, double top, double right, double bottom, Color color) {
		this.left = left;
		this.right = right;
		this.bottom = bottom;
		this.top = top;
		this.color = color;
		width = right-left;
		height = bottom - top;
	}

	public double getLeft() {
		return left;
	}
	public double getRight() {
		return right;
	}
	public double getBottom() {
		return bottom;
	}
	public double getTop() {
		return top;
	}
	
	public double getWidth() {
		return width;
	}
	
	public double getHeight() {
		return height;
	}
	
	@Override
	public void setGeometry(double left, double top, double right, double bottom) {
		this.left = left;
		this.right = right;
		this.bottom = bottom;
		this.top = top;
	}

	@Override
	public void move(double x, double y) {
		this.left += x;
		this.right += x;
		this.bottom += y;
		this.top += y;
	}



	@Override
	public void setColor(Color c) {
		color = c;
		
	}
	@Override
	public Color getColor() {
		return color;
	}


}
