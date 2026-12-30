import zero.ui.Label;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;

public class Main extends App {
    @Override public void settings() { padding(20); }

    public void setup() {
        var greeting = new Label("SSSSnake");
        Button startButton = new Button("Start");
        Button exitButton = new Button("Exit");
        //import column to position each button or label
        Column menuColumn = new Column(greeting, startButton, exitButton);
        show(menuColumn);
    }
    public static void main(String[] args) { launch(args); }
}
