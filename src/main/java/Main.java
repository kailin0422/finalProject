import zero.ui.Label;
import javafx.stage.Stage;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;

public class Main extends App {
    final int MAIN_MENU_WIDTH = 800;
    final int MAIN_MENU_HEIGHT = 600;
    
    @Override 
    public void settings() { 
        size(MAIN_MENU_WIDTH , MAIN_MENU_HEIGHT);
        padding(20); 
    }
    
   

    public void setup() {
        var greeting = new Label("SSSSnake");
        Button startButton = new Button("Start");
        Button exitButton = new Button("Exit");
        exitButton.onClick(() -> System.exit(0));
        //import column to position each button or label
        Column menuColumn = new Column(greeting, startButton, exitButton);
        show(menuColumn);
    }
    public static void main(String[] args) { launch(args); }
}
