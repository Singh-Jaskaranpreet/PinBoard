package pobj.pinboard.editor;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import pobj.pinboard.document.Board;
import pobj.pinboard.document.Clip;
import pobj.pinboard.document.ClipRect;

public class Selection {
	
	private List<Clip> list = new ArrayList<Clip>();
	
	public void select(Board board, double x, double y) {
		this.clear();
		for(Clip c : board.getContents()) {
			if(c.isSelected(x, y)) {
				list.add(c);
				return;
			}
		}
	}
	
	public void toggleSelect(Board board, double x, double y) {
		for(Clip c : board.getContents()) {
			if(c.isSelected(x, y)) {
				if(list.contains(c)) {
					list.remove(c);
				} else {
					list.add(c);
				}
			}
		}
	}
	
	public void clear() {
		list.clear();
	}
	
	public List<Clip> getContents(){
		return list;
	}
	
	public void drawFeedback(GraphicsContext gc) {
		double left=0, right=0, bottom=0, top=0;
		boolean premier = true;
		for(Clip c : list) {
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

		gc.setStroke(Color.BLACK);
		gc.strokeRect(left, top, right-left, bottom-top);
	}
	
}
