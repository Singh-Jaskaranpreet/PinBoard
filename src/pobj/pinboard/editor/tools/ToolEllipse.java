package pobj.pinboard.editor.tools;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import pobj.pinboard.document.ClipEllipse;
import pobj.pinboard.editor.EditorInterface;

public class ToolEllipse implements Tool {

	private double x;
	private double y;
	
	private double xf;
	private double yf;
	
	private double left;
	private double right;
	private double top;
	private double bottom;
	
	@Override
	public void press(EditorInterface i, MouseEvent e) {	
		x = e.getX();
		y = e.getY();
		xf = x;
		yf = y;
	}

	@Override
	public void drag(EditorInterface i, MouseEvent e) {
		xf = e.getX();
		yf = e.getY();

	}

	@Override
	public void release(EditorInterface i, MouseEvent e) {
		left = Math.min(x,xf);
		right = Math.max(x,xf);
		top = Math.min(y,yf);
		bottom = Math.max(y,yf);
		i.getBoard().addClip(new ClipEllipse(left,top,right,bottom,Color.GREEN));

	}

	@Override
	public void drawFeedback(EditorInterface i, GraphicsContext gc) {		
		left = Math.min(x,xf);
		right = Math.max(x,xf);
		top = Math.min(y,yf);
		bottom = Math.max(y,yf);
		
		
		gc.setStroke(Color.BLACK);
		gc.strokeOval(left, top, right-left, bottom-top);

	}

	@Override
	public String getName(EditorInterface editor) {
		// TODO Auto-generated method stub
		return null;
	}

}
