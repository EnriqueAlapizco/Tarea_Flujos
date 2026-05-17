package flujo_caracteres;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Flujo_Caracteres extends Application {

    @Override
    public void start(Stage stage) {

        // TABS

        TabPane tabPane = new TabPane();

        // TAB 1
        Tab tabEditor = new Tab("Editor de Notas");

        tabEditor.setClosable(false);

        tabEditor.setContent(new EditorNotas().getView());

        // TAB 2
        Tab tabEstadisticas = new Tab("Estadísticas");

        tabEstadisticas.setClosable(false);

        tabEstadisticas.setContent(new EstadisticasTexto().getView());

        // TAB 3
        Tab tabCSV = new Tab("Visualizador CSV");

        tabCSV.setClosable(false);

        tabCSV.setContent(new VisualizadorCSV().getView());

        // AGREGAR TABS
        tabPane.getTabs().addAll(
                tabEditor,
                tabEstadisticas,
                tabCSV
        );

        // LAYOUT

        VBox root = new VBox();

        root.setPadding(new Insets(10));

        root.getChildren().add(tabPane);

        // SCENE

        Scene scene = new Scene(root, 900, 600);

        stage.setTitle("Flujos de Caracteres");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
