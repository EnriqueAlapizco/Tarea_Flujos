package flujo_caracteres;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class VisualizadorCSV {

    private TableView<ObservableList<String>> tabla;

    public VBox getView() {

        // TITULO

        Label titulo =new Label("Visualizador CSV");

        titulo.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        // BOTON

        Button btnCargar = new Button("Cargar CSV");

        btnCargar.setPrefWidth(140);

        btnCargar.setStyle(
                "-fx-background-color: #e67e22;" +
                "-fx-text-fill: white;"
        );

        // TABLA

        tabla = new TableView<>();

        // EVENTO BOTON

        btnCargar.setOnAction(e -> cargarCSV());

        // LAYOUT

        VBox root = new VBox(15);

        root.setPadding(new Insets(15));

        root.getChildren().addAll(
                titulo,
                btnCargar,
                tabla
        );

        return root;
    }

    // CARGAR CSV

    private void cargarCSV() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Seleccionar CSV");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(
                        "CSV","*.csv"));

        File archivo = fileChooser.showOpenDialog(null);

        if (archivo != null) {

            try (BufferedReader reader = new BufferedReader(
                                            new FileReader(archivo))) {

                // LIMPIAR TABLA
                tabla.getItems().clear();

                tabla.getColumns().clear();

                String linea;

                boolean primeraLinea = true;

                while ((linea = reader.readLine()) != null) {

                    // SPLIT CSV
                    String[] datos = linea.split(",");

                    // CREAR COLUMNAS

                    if (primeraLinea) {

                        for (int i = 0;i < datos.length;i++) {

                            final int columnaIndex = i;

                            TableColumn<ObservableList<String>,
                                    String> columna =new TableColumn<>(datos[i]);

                            columna.setCellValueFactory(
                                    param ->
                                            new javafx.beans.property.SimpleStringProperty(
                                                    param.getValue().get(columnaIndex)
                                            )
                            );

                            columna.setPrefWidth(150);

                            tabla.getColumns().add(columna);
                        }

                        primeraLinea = false;

                    } else {

                        // AGREGAR FILAS

                        ObservableList<String>fila =
                                            FXCollections.observableArrayList();

                        fila.addAll(datos);

                        tabla.getItems().add(fila);
                    }
                }

            } catch (IOException ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Error");

                alert.setHeaderText(null);

                alert.setContentText("Error al leer CSV");

                alert.showAndWait();
            }
        }
    }
}