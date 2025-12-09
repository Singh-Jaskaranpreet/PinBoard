package pobj.pinboard.editor;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Separator;
import javafx.scene.control.ToolBar;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pobj.pinboard.document.Board;
import pobj.pinboard.editor.tools.Tool;
import pobj.pinboard.editor.tools.ToolEllipse;
import pobj.pinboard.editor.tools.ToolRect;



public class EditorWindow implements EditorInterface{
	
	private Board board;
	private Tool tool;
	
	public EditorWindow(Stage stage){
	
		stage.setTitle("PinBoard de Shakti");
		
		Canvas can = new Canvas(800, 600);
		board = new Board();		
		MenuBar menu = new MenuBar();
		
		
		
		Menu menuFile = new Menu("File");
        menu.getMenus().add(menuFile);
        MenuItem newItem = new MenuItem("New");
        newItem.setOnAction(e -> { new EditorWindow(new Stage()); });
        MenuItem closeItem = new MenuItem("Close");
        closeItem.setOnAction(e -> { stage.close(); });
        
        menuFile.getItems().add(newItem);
        menuFile.getItems().add(closeItem);
        
        
        Menu menuEdit = new Menu("Edit");
        menu.getMenus().add(menuEdit);
        
        
        Menu menuImage = new Menu("Tools");
        menu.getMenus().add(menuImage);
        MenuItem rectItem = new MenuItem("Rectangle");
        newItem.setOnAction(e -> { tool = new ToolRect(); });
        MenuItem ellItem = new MenuItem("Ellipse");
        closeItem.setOnAction(e -> { tool = new ToolEllipse(); });
        
        menuImage.getItems().add(rectItem);
        menuImage.getItems().add(ellItem);
        
        Button rectButton = new Button("Box");
        rectButton.setOnAction(event -> { tool = new ToolRect(); });
        Button elliButton = new Button("Ellipse");
        elliButton.setOnAction(event -> { tool = new ToolEllipse(); });
        
        ToolBar toolBar = new ToolBar(rectButton, elliButton, new Button("Image"));
        
        Label statusBar = new Label("Filled rectangle tool");
        Separator sep = new Separator();

        VBox vbox= new VBox();
        vbox.getChildren().addAll(menu, toolBar, can, sep, statusBar);

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.show();
        
	}

	@Override
	public Board getBoard() {
		return board;
	}

	@Override
	public Selection getSelection() {
		return null;
	}

	@Override
	public CommandStack getUndoStack() {
		return null;
	}
	
	
	public void press(EditorInterface i, MouseEvent e) {
		tool.press(this,e);
	}

	
	public void drag(EditorInterface i, MouseEvent e) {
		tool.drag(this,e);
	}

	
	public void release(EditorInterface i, MouseEvent e) {
		tool.release(this,e);
	}
}
