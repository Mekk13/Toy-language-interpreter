package gui;

import controller.Controller;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.state.ProgramState;
import model.value.Value;
import repository.Repository;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

public class InterpreterGUIController {
    private Controller controller;

    private TextField prgStates;
    private TableView<Map.Entry<Integer, Value>> heapTable;
    private TableColumn<Map.Entry<Integer, Value>, Integer> addressCol;
    private TableColumn<Map.Entry<Integer, Value>, String> valueCol;

    private ListView<Value> outList;
    private ListView<String> fileTableList;
    private ListView<Integer> prgStateIds;

    private TableView<Map.Entry<String,Value>> symTable;
    private TableColumn<Map.Entry<String,Value>, String> varNameCol;
    private TableColumn<Map.Entry<String,Value>, String> valCol;


    private ListView<String> exeStackList;
    private Button runOneStepBtn;


    public InterpreterGUIController(Controller c) {
        controller = c;
    }

    private void refreshUI() {
        var prgList = controller.getPrgList();
        prgStates.setText(String.valueOf(prgList.size()));

        if (prgList.isEmpty())
            return;

        ProgramState firstPrg = prgList.get(0);

        // Heap Table
        heapTable.getItems().setAll(firstPrg.getHeap().getContent().entrySet());

        // Output List
        outList.getItems().setAll(firstPrg.getOut().asList());

        // File Table
        fileTableList.getItems().setAll(firstPrg.getFileTable().getMap().keySet());

        // Program State IDs
        prgStateIds.getItems().setAll(prgList.stream().map(ProgramState::getId).toList());

        // Selected PrgState for SymTable & ExeStack
        final Integer selectedIdTemp = prgStateIds.getSelectionModel().getSelectedItem();
        final Integer selectedId = (selectedIdTemp != null) ? selectedIdTemp : prgList.get(0).getId();

        ProgramState selectedPrg = prgList.stream()
                .filter(p -> p.getId() == selectedId)
                .findFirst()
                .orElse(null);


        if (selectedPrg != null) {
            // SymTable
            symTable.getItems().setAll(selectedPrg.getSymbolTable().getMap().entrySet());

            // ExeStack (top first)
            var exeStack = selectedPrg.getExecutionStack().asList(); // assume returns List<Statement>
            var stackList = new ArrayList<>(exeStack);
            Collections.reverse(stackList); // top first
            exeStackList.getItems().setAll(stackList.stream()
                    .map(Object::toString)
                    .toList());
        }
    }


    public void show(Stage stage) {
        stage.setTitle("Program");

        prgStates = new TextField();
        prgStates.setEditable(false);

        heapTable = new TableView<>();
        addressCol = new TableColumn<>("Address");
        valueCol = new TableColumn<>("Value");
        addressCol.setCellValueFactory(e ->
                new SimpleIntegerProperty(e.getValue().getKey()).asObject());

        valueCol.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getValue().toString()));

        heapTable.getColumns().addAll(addressCol, valueCol);

        outList= new ListView<>();
        fileTableList= new ListView<>();
        prgStateIds = new ListView<>();

        symTable = new TableView<>();
        varNameCol = new TableColumn<>("Variable");
        valCol = new TableColumn<>("Value");

        varNameCol.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getKey()));

        valCol.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getValue().toString()));

        symTable.getColumns().addAll(varNameCol, valCol);

        exeStackList = new ListView<>();
        runOneStepBtn = new Button("Run one step");


        runOneStepBtn.setOnAction(e -> {
            try {
                controller.oneStepForAllPrg();
                refreshUI();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10);

// Top: number of programs and run button
        HBox topBox = new HBox(10, new Label("Nr PrgStates:"), prgStates, runOneStepBtn);

// Center: tables and lists
        GridPane centerGrid = new GridPane();
        centerGrid.setHgap(10);
        centerGrid.setVgap(10);

        centerGrid.add(new Label("Heap Table"), 0, 0);
        centerGrid.add(heapTable, 0, 1);

        centerGrid.add(new Label("Output"), 1, 0);
        centerGrid.add(outList, 1, 1);

        centerGrid.add(new Label("File Table"), 2, 0);
        centerGrid.add(fileTableList, 2, 1);

        centerGrid.add(new Label("PrgState IDs"), 0, 2);
        centerGrid.add(prgStateIds, 0, 3);

        centerGrid.add(new Label("Symbol Table"), 1, 2);
        centerGrid.add(symTable, 1, 3);

        centerGrid.add(new Label("ExeStack"), 2, 2);
        centerGrid.add(exeStackList, 2, 3);

// Combine top and center
        root.getChildren().addAll(topBox, centerGrid);

        Scene scene = new Scene(root, 1000, 600);
        stage.setScene(scene);
        stage.show();

        prgStateIds.getSelectionModel().selectedItemProperty().addListener((obs, oldId, newId) -> {
            refreshUI();
        });

    }
}
