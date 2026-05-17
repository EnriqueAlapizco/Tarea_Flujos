package flujo_caracteres;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class EditorNotas {

    private TextArea textArea;

    public VBox getView() {

        // TITULO
        Label titulo = new Label("Editor de Notas");

        titulo.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        // TEXT AREA
        textArea = new TextArea();

        textArea.setWrapText(true);

        textArea.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-font-family: 'Consolas';"
        );

        // BOTONES
        Button btnAbrir = new Button("Abrir TXT");

        Button btnGuardar = new Button("Guardar TXT");

        btnAbrir.setPrefWidth(120);

        btnGuardar.setPrefWidth(120);

        // ESTILOS
        btnAbrir.setStyle(
                "-fx-background-color: #3498db;" +
                "-fx-text-fill: white;"
        );

        btnGuardar.setStyle(
                "-fx-background-color: #2ecc71;" +
                "-fx-text-fill: white;"
        );

        // EVENTOS
        btnAbrir.setOnAction(e -> abrirArchivo());

        btnGuardar.setOnAction(e -> guardarArchivo());

        // CONTENEDOR BOTONES
        HBox botones = new HBox(10);

        botones.getChildren().addAll(btnAbrir,btnGuardar);

        // LAYOUT PRINCIPAL
        VBox root = new VBox(15);

        root.setPadding(new Insets(15));

        root.getChildren().addAll(
                titulo,
                botones,
                textArea
        );

        VBox.setVgrow(textArea,Priority.ALWAYS);

        return root;
    }

    // ABRIR TXT

    private void abrirArchivo() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Abrir archivo TXT");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(
                        "TXT","*.txt"));

        File archivo =fileChooser.showOpenDialog(null);

        if (archivo != null) {

            try (FileReader reader =new FileReader(archivo)) {

                textArea.clear();

                int caracter;

                while ((caracter = reader.read()) != -1) {

                    textArea.appendText(String.valueOf((char) caracter));
                }

            } catch (IOException ex) {

                mostrarError("Error al abrir archivo");
            }
        }
    }

    // GUARDAR TXT

    private void guardarArchivo() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Guardar TXT");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(
                        "TXT","*.txt"));

        File archivo = fileChooser.showSaveDialog(null);

        if (archivo != null) {

            try (FileWriter writer = new FileWriter(archivo)) {

                writer.write(textArea.getText());

                Alert alert = new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Guardado");

                alert.setHeaderText(null);

                alert.setContentText("Archivo guardado correctamente");

                alert.showAndWait();

            } catch (IOException ex) {

                mostrarError("Error al guardar archivo");
            }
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
