package cafeteria.cafeteria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.net.URL;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 600);

        //DEBUG: Verificar dónde está la imagen
        System.out.println("=== DEBUG ICONO ===");

        // Prueba diferentes rutas
        String[] rutas = {
                "/images/Snoopy café (1).png",
                "/cafeteria/cafeteria/images/Snoopy café (1).png",
                "images/Snoopy café (1).png",
                "/images/Snoopy%20caf%C3%A9%20(1).png"
        };

        boolean iconoCargado = false;
        for (String ruta : rutas) {
            try {
                URL url = getClass().getResource(ruta);
                System.out.println("Probando ruta: " + ruta);
                System.out.println("URL encontrada: " + url);

                if (url != null) {
                    Image icon = new Image(url.toString());
                    stage.getIcons().add(icon);
                    System.out.println("ICONO CARGADO: " + ruta);
                    iconoCargado = true;
                    break;
                }
            } catch (Exception e) {
                System.out.println("Error con ruta: " + ruta + " - " + e.getMessage());
            }
        }

        if (!iconoCargado) {
            System.out.println("NINGUNA RUTA FUNCIONÓ");
        }

        stage.setTitle("Café Snoopy");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}