package gui;

import javafx.application.Application;
import javafx.stage.Stage;

public class GuiMain extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        ProgramSelectionController controller = new ProgramSelectionController();
        controller.show(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
