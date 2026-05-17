package flujo_bytes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class IdentificadorDocumentos {

    private Label labelArchivo;

    private TextArea areaHex;

    private Label labelResultado;

    public VBox getView() {

        // TITULO

        Label titulo = new Label("Identificador de Archivos");

        titulo.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        // LABEL ARCHIVO

        labelArchivo = new Label("Ningún archivo seleccionado");

        // BOTON

        Button btnSeleccionar =  new Button("Seleccionar Archivo");

        btnSeleccionar.setPrefWidth(220);

        btnSeleccionar.setStyle(
                "-fx-background-color: #8e44ad;" +
                "-fx-text-fill: white;"
        );

        // AREA HEX

        areaHex = new TextArea();

        areaHex.setEditable(false);

        areaHex.setPrefHeight(120);

        areaHex.setWrapText(true);

        areaHex.setStyle(
                "-fx-font-family: 'Consolas';" +
                "-fx-font-size: 14px;"
        );

        // RESULTADO

        labelResultado = new Label("Tipo detectado: ");

        labelResultado.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;"
        );

        // EVENTO

        btnSeleccionar.setOnAction(
                e -> analizarArchivo()
        );

        // LAYOUT

        VBox root = new VBox(20);

        root.setPadding(new Insets(20));

        root.setAlignment(Pos.TOP_CENTER);

        root.getChildren().addAll(
                titulo,
                btnSeleccionar,
                labelArchivo,
                areaHex,
                labelResultado
        );

        return root;
    }

    // ANALIZAR ARCHIVO

    private void analizarArchivo() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Seleccionar archivo");

        File archivo = fileChooser.showOpenDialog(null);

        if (archivo != null) {

            labelArchivo.setText("Archivo: "+ archivo.getName());

            leerFirma(archivo);
        }
    }

    // LEER FIRMA HEX

    private void leerFirma(File archivo) {

        try (FileInputStream fis = new FileInputStream(archivo)) 
        {

            byte[] bytes = new byte[8];

            int leidos = fis.read(bytes);

            StringBuilder hex = new StringBuilder();

            for (int i = 0; i < leidos; i++) {

                hex.append(String.format("%02X ",bytes[i]));
            }

            String firma = hex.toString().trim();

            areaHex.setText(firma);

            identificarTipo(bytes);

        } catch (IOException ex) {

            mostrarError(
                    "Error al leer archivo"
            );
        }
    }

    // IDENTIFICAR TIPO

    private void identificarTipo(byte[] bytes) {

        String tipo = "Desconocido";

        // PDF
        if (
                bytes[0] == 0x25 &&
                bytes[1] == 0x50 &&
                bytes[2] == 0x44 &&
                bytes[3] == 0x46
        ) {

            tipo = "PDF";
        }

        // PNG
        else if (
                (bytes[0] & 0xFF) == 0x89 &&
                bytes[1] == 0x50 &&
                bytes[2] == 0x4E &&
                bytes[3] == 0x47
        ) {

            tipo = "PNG";
        }

        // ZIP / DOCX / XLSX / JAR
        else if (
                bytes[0] == 0x50 &&
                bytes[1] == 0x4B &&
                bytes[2] == 0x03 &&
                bytes[3] == 0x04
        ) {

            tipo = "ZIP / DOCX / XLSX / JAR";
        }

        // JPG
        else if (
                (bytes[0] & 0xFF) == 0xFF &&
                (bytes[1] & 0xFF) == 0xD8 &&
                (bytes[2] & 0xFF) == 0xFF
        ) {

            tipo = "JPEG";
        }

        // GIF
        else if (
                bytes[0] == 0x47 &&
                bytes[1] == 0x49 &&
                bytes[2] == 0x46 &&
                bytes[3] == 0x38
        ) {

            tipo = "GIF";
        }

        // MP4
        else if (
                bytes[4] == 0x66 &&
                bytes[5] == 0x74 &&
                bytes[6] == 0x79 &&
                bytes[7] == 0x70
        ) {

            tipo = "MP4";
        }

        labelResultado.setText( "Tipo detectado: " + tipo);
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