package model.statement;

import exceptions.MyException;
import model.state.*;
import model.type.Type;
import model.value.Value;

import java.io.FileNotFoundException;

public class forkStmt implements Statement {
    private final Statement innerStatement;

    public forkStmt(Statement stmt) {
        this.innerStatement = stmt;
    }

    @Override
    public ProgramState execute(ProgramState state) throws FileNotFoundException {
        SymbolTable<String, Value> newSymTable = state.getSymbolTable().deepCopy();

        var newStack = new StackExecutionStack<Statement>();
        newStack.push(innerStatement);

        // shared:
        var heap = state.getHeap();
        var fileTable = state.getFileTable();
        var out = state.getOut();

        return new ProgramState(newStack, newSymTable, out, innerStatement, fileTable, heap);
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        ITypeDictionary<String, Type> typeEnv1 = innerStatement.typecheck(typeEnv.deepCopy());
        return typeEnv1;
    }

    @Override
    public String toString() {
        return "fork: " + innerStatement.toString();
    }
}
