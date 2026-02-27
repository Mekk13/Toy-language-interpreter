package gui;

import controller.Controller;
import exceptions.TypeCheckFailedException;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.state.*;
import model.statement.Statement;
import model.value.Value;
import repository.Repository;

import java.io.BufferedReader;
import java.util.Map;
import java.util.concurrent.Executors;


public class ProgramSelectionController{
    private ListView<String> programList;
    private Button openButton;

    private static Controller makeController(Statement program , String logfile){

        try{
            program.typecheck(new TypeDictionary<>());
        }catch (Exception e){
            throw new TypeCheckFailedException("Type check failed"+ program);
        }

        var exeStack = new StackExecutionStack<Statement>();
        var symTable = new MapSymbolTable<String, Value>();
        var out = new ListOut<Value>();
        var fileTable = new FileTable<String, BufferedReader>();
        var heap = new Heap<Integer, Value>();


        var prgState = new ProgramState(exeStack,symTable,out,program,fileTable,heap);

        prgState.getExecutionStack().push(program);

        var repo = new Repository(logfile);
        repo.addProgram(prgState);


        return new Controller(repo, Executors.newFixedThreadPool(2));
    }


    public void show(Stage stage) {
        Map<String,Statement> programMap = ProgramProvider.getAllPrograms();
        programList = new ListView<>();
        openButton = new Button("Open Program");

        //Populate
        programList.getItems().addAll(programMap.keySet());

        //LAyout
        VBox root = new VBox(10);


        Image img = new Image("file:D:/Java/Labs/Lab7/src/OIP-1502203823.jpg");
        ImageView imageView = new ImageView(img);
        imageView.setFitWidth(250);
        imageView.fitWidthProperty().bind(root.widthProperty());
        imageView.setPreserveRatio(true);

        root.getChildren().addAll(programList, openButton, imageView);

        root.setPadding(new Insets(10,10,10,10));
        root.setAlignment(javafx.geometry.Pos.CENTER);

        //Scene
        Scene scene = new Scene(root, 300, 400);
        stage.setScene(scene);
        stage.setTitle("Program Shrelektion");
        stage.show();

        //Events

        openButton.setOnAction(e -> {
            String selectedProgram = programList.getSelectionModel().getSelectedItem();

            if(selectedProgram != null){
                Statement selectedStatement = programMap.get(selectedProgram);

                Controller c = makeController(selectedStatement,selectedProgram+".txt");

                // launch main window
                InterpreterGUIController guiController = new InterpreterGUIController(c);
                guiController.show(new Stage());
            }
        });

    }
}
