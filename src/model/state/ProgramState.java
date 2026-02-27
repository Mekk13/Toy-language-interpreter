package model.state;

import exceptions.EmptyStackException;
import model.statement.Statement;
import model.value.Value;

import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class ProgramState {
    private final ExecutionStack<Statement> exeStack;
    private final SymbolTable<String, Value> symTable;
    private final Out<Value> out;
    private final Statement originalProgram;
    private final FileTable<String, BufferedReader> fileTable;
    private final IHeap<Integer, Value> heap;
    private final int id;

    private static int pid=0;

    private static synchronized int nextID(){
        return ++pid;
    }

    public ProgramState(ExecutionStack<Statement> exeStack,
                        SymbolTable<String, Value> symTable,
                        Out<Value> out,
                        Statement originalProgram,
                        FileTable<String, BufferedReader> fileTable,
                        IHeap<Integer, Value> heap) {
        this.exeStack = exeStack;
        this.symTable = symTable;
        this.out = out;
        this.originalProgram = originalProgram;
        this.fileTable = fileTable;
        this.heap = heap;
        this.id = nextID();
    }

    public int getId() {
        return id;
    }

    public ExecutionStack<Statement> getExecutionStack() {
        return exeStack;
    }

    public SymbolTable<String, Value> getSymbolTable() {
        return symTable;
    }

    public Out<Value> getOut() {
        return out;
    }

    public FileTable<String, BufferedReader> getFileTable() {
        return fileTable;
    }

    public IHeap<Integer, Value> getHeap() {
        return heap;
    }

    @Override
    public String toString() {
        return "ProgramState:\nid= "+id+"\nExeStack=" + exeStack +
                "\nSymTable=" + symTable +
                "\nOut=" + out +
                "\nHeap=" + heap.getContent();
    }

    public Boolean isNotCompleted(){
        return(!(exeStack.isEmpty()));
    }

    public ProgramState oneStepExec() throws Exception {
        if (exeStack.isEmpty()) {
            return null; // Program is completed
        }
        Statement crrStmt = exeStack.pop();
        return crrStmt.execute(this);
    }
}
