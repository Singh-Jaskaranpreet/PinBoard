package pobj.pinboard.editor.tools;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import pobj.pinboard.document.ClipRect;
import pobj.pinboard.editor.EditorInterface;

public class ToolRect implements Tool {

	private double x;
	private double y;
	
	private double xf;
	private double yf;
	
	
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
		double left = Math.min(x,xf);
		double right = Math.max(x,xf);
		double top = Math.min(y,yf);
		double bottom = Math.max(y,yf);
		i.getBoard().addClip(new ClipRect(left,top,right,bottom,Color.RED));

	}

	@Override
	public void drawFeedback(EditorInterface i, GraphicsContext gc) {
		double left = Math.min(x,xf);
		double right = Math.max(x,xf);
		double top = Math.min(y,yf);
		double bottom = Math.max(y,yf);
		gc.setStroke(Color.BLACK);
		gc.setLineWidth(5);
		gc.strokeRect(left, top, right-left, bottom-top);
	}

	@Override
	public String getName(EditorInterface editor) {
		// TODO Auto-generated method stub
		return null;
	}

}
