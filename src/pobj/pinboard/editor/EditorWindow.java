package pobj.pinboard.editor;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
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
	private Tool tool = new ToolRect();
	private Selection select = new Selection();
	
	public EditorWindow(Stage stage){
	
		stage.setTitle("PinBoard de Shakti");
		
		Canvas can = new Canvas(800, 600);
		board = new Board();		
		MenuBar menu = new MenuBar();
		
		
		
		Menu menuFile = new Menu("File");
        
		MenuItem newItem = new MenuItem("New");
		newItem.setOnAction(
		    new EventHandler<ActionEvent>() {
		        public void handle(ActionEvent e) {
		            new EditorWindow(new Stage());
		        }
		    }
		);
        
		MenuItem closeItem = new MenuItem("Close");
		closeItem.setOnAction(
		    new EventHandler<ActionEvent>() {
		        public void handle(ActionEvent e) {
		            stage.close();
		        }
		    }
		);
        
        menuFile.getItems().add(newItem);
        menuFile.getItems().add(closeItem);
        menu.getMenus().add(menuFile);
        
        
        Menu menuEdit = new Menu("Edit");
        
        
        Menu menuImage = new Menu("Tools");
        menu.getMenus().add(menuImage);
        
        MenuItem rectItem = new MenuItem("Rectangle");
        rectItem.setOnAction(
            new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    tool = new ToolRect();
                }
            }
        );

        MenuItem ellItem = new MenuItem("Ellipse");
        ellItem.setOnAction(
            new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    tool = new ToolEllipse();
                }
            }
        );

        menu.getMenus().add(menuEdit);
        
        menuImage.getItems().add(rectItem);
        menuImage.getItems().add(ellItem);
        
        Button rectButton = new Button("Box");
        rectButton.setOnAction(
            new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    tool = new ToolRect();
                }
            }
        );
        
        Button elliButton = new Button("Ellipse");
        elliButton.setOnAction(
            new EventHandler<ActionEvent>() {
                public void handle(ActionEvent e) {
                    tool = new ToolEllipse();
                }
            }
        );
        
        ToolBar toolBar = new ToolBar(rectButton, elliButton, new Button("Image"));
        
        can.setOnMousePressed(
                new EventHandler<MouseEvent>() {
                    public void handle(MouseEvent e) {
                        tool.press(EditorWindow.this, e);
                        //draw(can.getGraphicsContext2D());
                    }
                }
        );
        
        can.setOnMouseDragged(
                new EventHandler<MouseEvent>() {
                    public void handle(MouseEvent e) {
                        tool.drag(EditorWindow.this, e);
                        draw(can.getGraphicsContext2D());
                    }
                }
        	);
        
        can.setOnMouseReleased(
                new EventHandler<MouseEvent>() {
                    public void handle(MouseEvent e) {
                        tool.release(EditorWindow.this, e);
                        draw(can.getGraphicsContext2D());
                        tool = null;
                    }
                }
            );
        
        Label statusBar = new Label("Filled rectangle tool");
        Separator sep = new Separator();

        VBox vbox= new VBox();
        vbox.getChildren().addAll(menu, toolBar, can, sep, statusBar);

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        board.draw(can.getGraphicsContext2D());
        stage.show();
        
	}

	@Override
	public Board getBoard() {
		return board;
	}

	@Override
	public Selection getSelection() {
		return select;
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
	
	public void draw(GraphicsContext gc) {
		board.draw(gc);
		tool.drawFeedback(this, gc);
	}
}
