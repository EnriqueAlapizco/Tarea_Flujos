package flujo_bytes;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Flujo_Bytes extends Application {

    @Override
    public void start(Stage stage) {

        // TABS

        TabPane tabPane = new TabPane();

        // TAB 1
        Tab tabClonador = new Tab("Clonador");

        tabClonador.setClosable(false);

        tabClonador.setContent(new ClonadorImagenes().getView());

        // TAB 2
        Tab tabXOR = new Tab("Encriptador XOR");

        tabXOR.setClosable(false);

        tabXOR.setContent(new EncriptadorXOR().getView());

        // TAB 3
        Tab tabTipos = new Tab("Identificador");

        tabTipos.setClosable(false);

        tabTipos.setContent(new IdentificadorDocumentos().getView());

        // AGREGAR TABS
        tabPane.getTabs().addAll(
                tabClonador,
                tabXOR,
                tabTipos
        );

        // ROOT

        VBox root = new VBox();

        root.setPadding(new Insets(10));

        root.getChildren().add(tabPane);

        // SCENE
        Scene scene = new Scene(root, 950, 600);

        stage.setTitle("Flujos de Bytes");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}