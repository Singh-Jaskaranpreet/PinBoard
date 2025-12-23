package pobj.pinboard.editor.commands;

import pobj.pinboard.document.ClipGroup;
import pobj.pinboard.editor.EditorInterface;

public class CommandUngroup implements Command {

	private EditorInterface edit;
	private ClipGroup cg;
	
	public CommandUngroup(EditorInterface editor, ClipGroup toUnGroup) {
		edit = editor;
		cg = toUnGroup;
	}
	
	
	@Override
	public void execute() {
		edit.getBoard().removeClip(cg);
		edit.getBoard().addClip(cg.getClips());
	}

	@Override
	public void undo() {
		edit.getBoard().removeClip(cg.getClips());
		edit.getBoard().addClip(cg);
	}

}
