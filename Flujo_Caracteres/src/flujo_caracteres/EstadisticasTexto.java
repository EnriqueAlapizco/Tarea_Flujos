package flujo_caracteres;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class EstadisticasTexto {

    private TableView<Estadistica> tabla;

    public VBox getView() {

        // TITULO

        Label titulo = new Label("Estadísticas de Texto");

        titulo.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        // BOTON

        Button btnCargar = new Button("Cargar TXT");

        btnCargar.setPrefWidth(140);

        btnCargar.setStyle(
                "-fx-background-color: #9b59b6;" +
                "-fx-text-fill: white;"
        );

        // TABLA

        tabla = new TableView<>();

        TableColumn<Estadistica, String>columnaDato = new TableColumn<>("Dato");

        columnaDato.setCellValueFactory(new PropertyValueFactory<>("dato"));

        columnaDato.setPrefWidth(250);

        TableColumn<Estadistica, String>columnaCantidad = new TableColumn<>("Cantidad");

        columnaCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

        columnaCantidad.setPrefWidth(250);

        tabla.getColumns().addAll(columnaDato,columnaCantidad);

        // EVENTO BOTON

        btnCargar.setOnAction(e -> cargarArchivo());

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

    // CARGAR TXT Y ANALIZAR
    private void cargarArchivo() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Seleccionar TXT");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(
                        "TXT","*.txt"));

        File archivo = fileChooser.showOpenDialog(null);

        if (archivo != null) {

            int lineas = 0;
            int palabras = 0;
            int caracteres = 0;

            try (BufferedReader reader = new BufferedReader(
                                         new FileReader(archivo))) 
            {

                String linea;

                while ((linea =reader.readLine()) != null) {

                    // CONTAR LINEAS
                    lineas++;

                    // CONTAR CARACTERES
                    caracteres += linea.length();

                    // CONTAR PALABRAS
                    String[] palabrasLinea =linea.trim().split("\\s+");

                    if (!linea.trim().isEmpty()) {

                        palabras +=palabrasLinea.length;
                    }
                }

                // DATOS TABLA

                ObservableList<Estadistica>datos =FXCollections.observableArrayList();

                datos.add(new Estadistica("Líneas",String.valueOf(lineas)));

                datos.add(new Estadistica("Palabras",String.valueOf(palabras)));

                datos.add(new Estadistica("Caracteres",String.valueOf(caracteres)));

                tabla.setItems(datos);

            } catch (IOException ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Error");

                alert.setHeaderText(null);

                alert.setContentText("Error al leer archivo");

                alert.showAndWait();
            }
        }
    }

    // CLASE PARA TABLA

    public static class Estadistica {

        private final SimpleStringProperty dato;

        private final SimpleStringProperty cantidad;

        public Estadistica(String dato,String cantidad) {
            this.dato = new SimpleStringProperty(dato);

            this.cantidad = new SimpleStringProperty(cantidad);
        }

        public String getDato() {
            return dato.get();
        }

        public String getCantidad() {
            return cantidad.get();
        }
    }
}