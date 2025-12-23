package pobj.pinboard.editor.tools;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import pobj.pinboard.document.Clip;
import pobj.pinboard.editor.EditorInterface;
import pobj.pinboard.editor.commands.CommandMove;

public class ToolSelection implements Tool {

	private double x,y;
	private double xd, yd;
	
	
	@Override
	public void press(EditorInterface i, MouseEvent e) {
		x=e.getX();
		y=e.getY();
		xd = x;
		yd = y;
		if(e.isShiftDown()) {
			i.getSelection().toggleSelect(i.getBoard(), x, y);
		} else {
			i.getSelection().select(i.getBoard(), x, y);
		}
	}

	@Override
	public void drag(EditorInterface i, MouseEvent e) {
		new CommandMove(i,i.getSelection().getContents(),e.getX()-x,e.getY()-y).execute();
		x = e.getX();
		y = e.getY();
	}

	@Override
	public void release(EditorInterface i, MouseEvent e) {
		if(x!=xd && y != yd) {
			i.getUndoStack().addCommand(new CommandMove(i, i.getSelection().getContents(), x-xd, y-yd));
		}
	}

	@Override
	public void drawFeedback(EditorInterface i, GraphicsContext gc) {
		i.getSelection().drawFeedback(gc);							
	}

	@Override
	public String getName(EditorInterface editor) {
		// TODO Auto-generated method stub
		return null;
	}

}
