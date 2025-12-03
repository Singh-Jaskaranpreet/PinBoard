package pobj.pinboard.editor;

import pobj.pinboard.document.*;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.Separator;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import pobj.pinboard.document.Board;
import pobj.pinboard.document.ClipEllipse;
import pobj.pinboard.document.ClipRect;



public class EditorWindow extends javafx.application.Application {
	
	private Board board;
	private Canvas can; 
	private MenuBar menu;
	private ToolBar toolBar;
	private Label statusBar;
	private Separator sep;
	private VBox vbox;
	private Scene scene ;
	
	@Override
	public void start(Stage stage) throws Exception {
	
		can = new Canvas(800, 600);
		board = new Board();
		board.addClip(new ClipRect(100, 100, 300, 200, Color.BLUE));
		board.addClip(new ClipEllipse(200, 150, 400, 250, Color.RED));
		board.draw(can.getGraphicsContext2D());
		
		menu = new MenuBar();
		Menu menuFile = new Menu("File");
        menu.getMenus().add(menuFile);
        Menu menuEdit = new Menu("Edit");
        menu.getMenus().add(menuEdit);
        Menu menuImage = new Menu("Img");
        menu.getMenus().add(menuImage);
        
        toolBar = new ToolBar(new Button("Rectangle"),new Button("Ellipse"),new Button("Image"));
        
        statusBar = new Label("Filled rectangle tool");
        sep = new Separator();

        vbox= new VBox();
        vbox.getChildren().addAll(can);

        scene = new Scene(vbox);
        stage.setScene(scene);
        stage.show();
	}
	
	public static void main(String[] args) { launch(args); }

	


}
