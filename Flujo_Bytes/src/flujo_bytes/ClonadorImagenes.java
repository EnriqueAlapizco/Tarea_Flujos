package flujo_bytes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;

import java.io.*;

public class ClonadorImagenes {

    private Label labelArchivo;

    private ProgressBar progressBar;

    private Label labelProgreso;

    public VBox getView() {

        // TITULO

        Label titulo =
                new Label("Clonador de Imágenes");

        titulo.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        // LABEL ARCHIVO

        labelArchivo = new Label("Ninguna imagen seleccionada");

        // BOTON

        Button btnSeleccionar = new Button("Seleccionar Imagen");

        btnSeleccionar.setPrefWidth(180);

        btnSeleccionar.setStyle(
                "-fx-background-color: #3498db;" +
                "-fx-text-fill: white;"
        );

        // PROGRESS BAR

        progressBar = new ProgressBar(0);

        progressBar.setPrefWidth(400);

        labelProgreso =new Label("0%");

        // EVENTO BOTON

        btnSeleccionar.setOnAction(
                e -> copiarImagen()
        );

        // LAYOUT

        VBox root = new VBox(20);

        root.setPadding(new Insets(20));

        root.setAlignment(Pos.TOP_CENTER);

        root.getChildren().addAll(
                titulo,
                btnSeleccionar,
                labelArchivo,
                progressBar,
                labelProgreso
        );

        return root;
    }

    // COPIAR IMAGEN

    private void copiarImagen() {

        // FILE CHOOSER

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Seleccionar Imagen");

        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter(
                        "Imagenes","*.png","*.jpg",
                        "*.jpeg","*.gif"
                )
        );

        File archivoOrigen = fileChooser.showOpenDialog(null);

        if (archivoOrigen != null) {

            labelArchivo.setText("Archivo: "+ archivoOrigen.getName());

            // CARPETA DESTINO

            DirectoryChooser directoryChooser = new DirectoryChooser();

            directoryChooser.setTitle("Seleccionar carpeta destino");

            File carpetaDestino = directoryChooser.showDialog(null);

            if (carpetaDestino != null) {

                File archivoDestino = new File(carpetaDestino,
                                "copia_"+ archivoOrigen.getName());

                copiarArchivo(archivoOrigen,archivoDestino);
            }
        }
    }

    // COPIA BINARIA

    private void copiarArchivo(File origen,File destino) {

        try (FileInputStream fis = new FileInputStream(origen);
                FileOutputStream fos = new FileOutputStream(destino)) 
        {

            byte[] buffer = new byte[1024];

            int bytesLeidos;

            long totalBytes = origen.length();

            long bytesCopiados = 0;

            while ((bytesLeidos =
                    fis.read(buffer)) != -1) {

                fos.write(buffer,0,bytesLeidos);

                bytesCopiados += bytesLeidos;

                // PROGRESO

                double progreso =(double) bytesCopiados / totalBytes;

                progressBar.setProgress(progreso);

                int porcentaje = (int) (progreso * 100);

                labelProgreso.setText(porcentaje + "%");
            }

            // ALERTA

            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Completado");

            alert.setHeaderText(null);

            alert.setContentText("Imagen clonada correctamente");

            alert.showAndWait();

        } catch (IOException ex) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");

            alert.setHeaderText(null);

            alert.setContentText("Error al copiar imagen");

            alert.showAndWait();
        }
    }
}