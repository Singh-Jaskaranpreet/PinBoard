package pobj.pinboard.editor;

import java.util.ArrayList;
import java.util.List;

import pobj.pinboard.editor.commands.Command;

public class CommandStack {

	private List<Command> un;
	private List<Command> re;
	
	public CommandStack() {
		un = new ArrayList<>();
		re = new ArrayList<>();
	}
	public void addCommand(Command cmd) {
		un.add(cmd);
		re.clear();
	}
	
	public void undo() {
		un.get(un.size()-1).undo();
		re.add(un.get(un.size()-1));
		un.remove(un.size()-1);
	}
	
	public void redo() {
		re.get(re.size()-1).execute();
		un.add(re.get(re.size()-1));
		re.remove(re.size()-1);
	}
	
	public boolean isUndoEmpty() {
		return un.isEmpty();
	}
	
	public boolean isRedoEmpty() {
		return re.isEmpty();
	}
}
