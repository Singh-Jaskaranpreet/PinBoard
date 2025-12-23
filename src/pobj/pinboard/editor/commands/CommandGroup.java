package pobj.pinboard.editor.commands;

import java.util.ArrayList;
import java.util.List;

import pobj.pinboard.document.Clip;
import pobj.pinboard.document.ClipGroup;
import pobj.pinboard.editor.EditorInterface;

public class CommandGroup implements Command {

	private EditorInterface edit;
	private ClipGroup cg = new ClipGroup();
	
	public CommandGroup(EditorInterface editor, List<Clip> toGroup) {
		edit = editor;
		for(Clip c : toGroup) {
			cg.addClip(c);
		}
	}
	
	@Override
	public void execute() {
		edit.getBoard().removeClip(cg.getClips());
		edit.getBoard().addClip(cg);
	}

	@Override
	public void undo() {
		edit.getBoard().removeClip(cg);
		edit.getBoard().addClip(cg.getClips());
	}

}
