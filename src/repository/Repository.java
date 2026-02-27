package repository;

import exceptions.LoggingException;
import model.state.ProgramState;
import model.statement.Statement;
import model.value.Value;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Repository implements IRepository {
    private final List<ProgramState> programs;
    private final String logFilePath;

    public Repository(String logFilePath) {
        this.programs = new ArrayList<>();
        this.logFilePath = logFilePath;
    }

    @Override
    public void addProgram(ProgramState program) {
        programs.add(program);
    }

    @Override
    public void logPrgStateExec(ProgramState state) throws Exception {
        if (state == null) return;

        try(PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath,true)))) {
            logFile.println("=== Program State ID: " + state.getId() + " ===");

            // Execution Stack
            logFile.println("ExeStack:");
            List<Statement> stack = state.getExecutionStack().asList();
            if (stack.isEmpty()) {
                logFile.println("<empty>");
            } else {
                for(int i = stack.size()-1; i >= 0; i--) {
                    logFile.println(stack.get(i).toString());
                }
            }

            // Symbol Table
            logFile.println("\nSymTable:");
            Map<String, Value> symTable = state.getSymbolTable().getMap();
            if (symTable.isEmpty()) {
                logFile.println("<empty>");
            } else {
                for(Map.Entry<String, Value> entry : symTable.entrySet()) {
                    logFile.println("  " + entry.getKey() + " -> " + entry.getValue().toString());
                }
            }

            // Heap
            logFile.println("\nHeap:");
            Map<Integer, Value> heap = state.getHeap().getContent();
            if (heap.isEmpty()) {
                logFile.println("<empty>");
            } else {
                for(Map.Entry<Integer, Value> entry : heap.entrySet()) {
                    logFile.println("  " + entry.getKey() + " -> " + entry.getValue().toString());
                }
            }

            // Output
            logFile.println("\nOut:");
            List<Value> outList = state.getOut().asList();
            if (outList.isEmpty()) {
                logFile.println("<empty>");
            } else {
                for(Value val : outList) {
                    logFile.println(val.toString());
                }
            }

            logFile.println("\n" + "=".repeat(50) + "\n");

        } catch (Exception ex) {
            throw new LoggingException("Error logging program state: " + ex.getMessage());
        }
    }

    @Override
    public List<ProgramState> getPrgList() {
        return programs;
    }

    @Override
    public void setPrgList(List<ProgramState> prgList) {
        programs.clear();
        programs.addAll(prgList);
    }

    @Override
    public String toString() {
        return programs.toString();
    }
}
