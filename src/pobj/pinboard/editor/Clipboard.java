package pobj.pinboard.editor;

import java.util.ArrayList;
import java.util.List;

import pobj.pinboard.document.Clip;

public class Clipboard {

	private static Clipboard clip = new Clipboard();
	private List<Clip> list; 
	private List<ClipboardListener> listeners;
	
	private Clipboard() {
		list = new ArrayList<>();
		listeners = new ArrayList<>();
	}
	
	public static Clipboard getInstance() {
		return clip;
	}
	
	  public void copyToClipboard(List<Clip> clips) {
	        list.clear();
	        for (Clip c : clips) {
	            list.add(c.copy());  
	        }
	        for (ClipboardListener listener : listeners) {
	            listener.clipboardChanged();
	        }
	    }

	public List<Clip> copyFromClipboard(){
		List<Clip> l = new ArrayList<Clip>();
		for(Clip c : list) {
			l.add(c.copy());
		}
		return l;
	}
	
	public void clear() {
		list.clear();
		for (ClipboardListener listener : listeners) {
            listener.clipboardChanged();
        }
	}
	
	public boolean isEmpty() {
		return list.isEmpty();
	}
	
    public void addListener(ClipboardListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ClipboardListener listener) {
        listeners.remove(listener);
    }
}
	

