package pobj.pinboard.editor;

import java.util.ArrayList;
import java.util.List;

import pobj.pinboard.editor.commands.Command;

public class CommandStack {

	private List<Command> undo = new ArrayList<>();
	private List<Command> redo = new ArrayList<>();
	
	public void addCommand(Command cmd) {
		undo.add(cmd);
		redo.clear();
	}
	
	public void undo() {
		undo.getLast().undo();
		redo.add(undo.getLast());
		undo.removeLast();
	}
	
	public void redo() {
		redo.getLast().execute();
		undo.add(redo.getLast());
		redo.removeLast();
	}
	
	public boolean isUndoEmpty() {
		return undo.isEmpty();
	}
	
	public boolean isRedoEmpty() {
		return redo.isEmpty();
	}
}
