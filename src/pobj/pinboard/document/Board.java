package pobj.pinboard.document;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Board {

	private List<Clip> list; 
	
	public Board()
	{
		this.list= new ArrayList<>();
	}
	

	public List<Clip> getContents()
	{
		return this.list;
		
	}

	public void addClip(Clip clip)
	{
		this.list.add(clip);
	}
	
	public void addClip(List<Clip> clip)
	{
		this.list.addAll(clip);
	}
	
	public void removeClip(Clip clip)
	{
		 this.list.remove(clip);
	}
	
	
	public void removeClip(List<Clip> clip)
	{
		this.list.removeAll(clip);
	}
	
	public void draw(GraphicsContext gc)
	{
		 gc.setFill(Color.WHITE);
		 gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
		 for(Clip c : list) {
			 c.draw(gc);
		 }
	}
	
}
