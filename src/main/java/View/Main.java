package View;

import Model.IModel;
import Model.MyModel;
import ViewModel.MyViewModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import Server.*;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Server server = new Server(5400, 1000, new ServerStrategyGenerateMaze());
        server.start();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("MyView.fxml"));
        Parent root = fxmlLoader.load();
        primaryStage.setTitle("Maze Game");
        primaryStage.setScene(new Scene(root, 800, 800));
        primaryStage.show();

        IModel model = new MyModel();
        MyViewModel viewModel = new MyViewModel(model);
        MyViewController viewController = fxmlLoader.getController();
        viewController.setViewModel(viewModel);
    }

    public static void main(String[] args) {
        launch();
    }
}
