package kishmereshkin;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
public class Main extends Application {
    @Override
    public void start(Stage stage){

        try {
            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("/kishmereshkin/Start.fxml"));

            Parent root = fxmlLoader.load();

            Scene scene = new Scene(root);

            stage.setTitle("Гороскоп для гения");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.setOnCloseRequest(event->{
                Platform.exit();
                System.exit(0);//Прекращает работу программы
            });
            stage.show();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }

    static void main1(String[] args) {
        launch(args);
   }
}
