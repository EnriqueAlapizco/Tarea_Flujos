package flujo_bytes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.*;

public class EncriptadorXOR {

    private Label labelArchivo;

    private TextField campoClave;

    public VBox getView() {

        // TITULO

        Label titulo =
                new Label("Encriptador XOR");

        titulo.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        // LABEL ARCHIVO

        labelArchivo = new Label("Ningún archivo seleccionado");

        // CAMPO CLAVE

        campoClave = new TextField();

        campoClave.setPromptText("Ingrese clave XOR (ejemplo: 123)");

        campoClave.setMaxWidth(250);

        // BOTON

        Button btnProcesar = new Button("Seleccionar y Procesar");

        btnProcesar.setPrefWidth(220);

        btnProcesar.setStyle(
                "-fx-background-color: #e74c3c;" +
                "-fx-text-fill: white;"
        );

        // EVENTO
        btnProcesar.setOnAction(
                e -> procesarArchivo()
        );

        // LAYOUT

        VBox root = new VBox(20);

        root.setPadding(new Insets(20));

        root.setAlignment(Pos.TOP_CENTER);

        root.getChildren().addAll(
                titulo,
                campoClave,
                btnProcesar,
                labelArchivo
        );

        return root;
    }

    // PROCESAR ARCHIVO XOR

    private void procesarArchivo() {

        // VALIDAR CLAVE

        if (campoClave.getText().isEmpty()) {

            mostrarError("Ingrese una clave XOR");

            return;
        }

        int clave;

        try {

            clave =Integer.parseInt(campoClave.getText());

        } catch (NumberFormatException ex) {

            mostrarError("La clave debe ser numérica");

            return;
        }

        // SELECCIONAR ARCHIVO

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Seleccionar archivo");

        File archivoOriginal = fileChooser.showOpenDialog(null);

        if (archivoOriginal != null) {

            labelArchivo.setText("Archivo: "+ archivoOriginal.getName());

            // ARCHIVO DESTINO

            File archivoProcesado =new File(archivoOriginal.getParent(),
                            "xor_"+ archivoOriginal.getName());

            aplicarXOR(archivoOriginal,archivoProcesado,clave);
        }
    }

    // APLICAR XOR

    private void aplicarXOR(File origen,File destino,int clave) {

        try (FileInputStream fis = new FileInputStream(origen);
                FileOutputStream fos = new FileOutputStream(destino)) 
        {

            int byteLeido;

            while ((byteLeido = fis.read()) != -1) {

                // XOR
                int byteProcesado = byteLeido ^ clave;

                fos.write(byteProcesado);
            }

            // ALERTA EXITO

            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Completado");

            alert.setHeaderText(null);

            alert.setContentText("Archivo procesado correctamente");

            alert.showAndWait();

        } catch (IOException ex) {

            mostrarError("Error al procesar archivo");
        }
    }

    // ERROR

    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");

        alert.setHeaderText(null);

        alert.setContentText(mensaje);

        alert.showAndWait();
    }
}