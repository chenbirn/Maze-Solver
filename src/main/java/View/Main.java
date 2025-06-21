package View;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import Server.*;
import Model.*;
import ViewModel.*;
import View.Controllers.*;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        Server mazeGeneratingServer = new Server(5400, 1000, new ServerStrategyGenerateMaze());
        Server mazeSolvingServer = new Server(5401, 1000, new ServerStrategySolveSearchProblem());

        mazeGeneratingServer.start();
        mazeSolvingServer.start();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("FXMLs/MainMenu.fxml"));
        Parent root = fxmlLoader.load();
        primaryStage.setTitle("Maze Game");
        primaryStage.setScene(new Scene(root, 800, 800));
        primaryStage.show();
        View.MusicPlayer.startMusic();
    }

    public static void main(String[] args) {
        launch();
    }
}
