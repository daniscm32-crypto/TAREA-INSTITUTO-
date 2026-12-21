package ec.edu.esfot.instituto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    private static Stage stage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        mostrar("login-view.fxml", "Sistema académico - ESFOT");
    }

    public static void mostrar(String archivo, String titulo) throws Exception {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(archivo));
        Scene scene = new Scene(loader.load(), 900, 600);
        stage.setTitle(titulo);
        stage.setScene(scene);
        stage.setMinWidth(760);
        stage.setMinHeight(520);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}