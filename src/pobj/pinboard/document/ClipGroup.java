package pobj.pinboard.document;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ClipGroup extends AbstractClip implements Composite {

	private List<Clip> clips = new ArrayList<>();
	
	public ClipGroup(double left, double top, double right, double bottom, Color color) {
		super(left, top, right, bottom, color);
		// TODO Auto-generated constructor stub
	}
	
	public ClipGroup() {
		super(0, 0, 0, 0, Color.BLACK);
	}
	
	@Override
	public void draw(GraphicsContext ctx) {
		for(Clip c : clips) {
			c.draw(ctx);
		}
	}

	@Override
	public void move(double x, double y) {
		super.move(x, y);
		for(Clip c : clips) {
			c.move(x, y);
		}
	}

	@Override
	public boolean isSelected(double x, double y) {
		return getLeft()<=x && x<=getRight() && getTop()<=y && getBottom()>=y;
	}

	@Override
	public void setColor(Color c) {
		for(Clip cc : clips) {
			cc.setColor(c);
		}
	}

	@Override
	public Color getColor() {
		return clips.get(0).getColor();
	}

	@Override
	public Clip copy() {
		ClipGroup c = new ClipGroup(getLeft(),getTop(),getRight(),getBottom(),getColor());
		for(Clip cc : clips) {
			c.addClip(cc.copy());
		}
		return c;
	}

	@Override
	public List<Clip> getClips() {
		return clips;
	}

	@Override
	public void addClip(Clip toAdd) {
		clips.add(toAdd);
		resize();
	}

	@Override
	public void removeClip(Clip toRemove) {
		clips.remove(toRemove);
		resize();
		
	}

	private void resize() {
		double left=0, right=0, bottom=0, top=0;
		boolean premier = true;
		for(Clip c : clips) {
			if(premier) {
				left = c.getLeft();
				right = c.getRight();
				top = c.getTop();
				bottom = c.getBottom();
				premier = false;
			}
			if(c.getLeft()<left) {
				left = c.getLeft();
			}
			if(c.getRight()>right) {
				right = c.getRight();
			}
			if(c.getTop()<top) {
				top = c.getTop();
			}
			if(c.getBottom()>bottom) {
				 bottom = c.getBottom();
			}
		}
		super.setGeometry(left, top, right, bottom);
	}
	
	@Override
	public void setGeometry(double left, double top, double right, double bottom) {
		move(left,top);
	}
}
