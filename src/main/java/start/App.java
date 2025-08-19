package start;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * JavaFX App
 */
public class App extends Application {
    
   
    private static Scene scene;
    private static String caminho = "/view/";

    @Override
    public void start(Stage stage) throws IOException {
        
        URL imageUrl = getClass().getResource("/view/styles/602694.png");

      
        scene = new Scene(loadFXML("LoginProfessor"), 830, 500);
        

        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    

   private static Parent loadFXML(String fxml) throws IOException {
    URL url = App.class.getResource(caminho + fxml + ".fxml");
    System.out.println("URL do FXML: " + url);  // Aqui você vê no console se o arquivo foi encontrado

    if (url == null) {
        throw new IOException("Arquivo FXML não encontrado: " + caminho + fxml + ".fxml");
    }

    FXMLLoader fxmlLoader = new FXMLLoader(url);
    return fxmlLoader.load();
}



    public static void main(String[] args) {
        launch();
    }

}