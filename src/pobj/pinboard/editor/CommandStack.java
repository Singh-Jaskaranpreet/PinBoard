package pobj.pinboard.editor;

import java.util.ArrayList;
import java.util.List;

import pobj.pinboard.editor.commands.Command;

public class CommandStack {

	private List<Command> un = new ArrayList<>();
	private List<Command> re = new ArrayList<>();
	
	public void addCommand(Command cmd) {
		un.add(cmd);
		re.clear();
	}
	
	public void undo() {
		un.getLast().undo();
		re.add(un.getLast());
		un.removeLast();
	}
	
	public void redo() {
		re.getLast().execute();
		un.add(re.getLast());
		re.removeLast();
	}
	
	public boolean isUndoEmpty() {
		return un.isEmpty();
	}
	
	public boolean isRedoEmpty() {
		return re.isEmpty();
	}
}
