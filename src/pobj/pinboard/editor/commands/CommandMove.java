package pobj.pinboard.editor.commands;

import java.util.ArrayList;
import java.util.List;

import pobj.pinboard.document.Clip;
import pobj.pinboard.editor.EditorInterface;

public class CommandMove implements Command {

	private EditorInterface edit;
	private List<Clip> list = new ArrayList<>();
	double x, y;
	
	public CommandMove(EditorInterface editor, Clip toMove, double x, double y) {
		edit = editor;
		list.add(toMove);	
		this.x = x;
		this.y = y;
	}
	
	public CommandMove(EditorInterface editor, List<Clip> toMove, double x, double y) {
		edit = editor; 
		list.addAll(toMove);
		this.x = x;
		this.y = y;
	}
	
	@Override
	public void execute() {
		for(Clip c : list) {
			c.move(x, y);
		}
	}

	@Override
	public void undo() {
		for(Clip c : list) {
			c.move(-x, -y);
		}
	}

}
