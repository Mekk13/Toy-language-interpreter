package model.statement;

import exceptions.MyException;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Type;

public record CompoundStatement(Statement first , Statement second) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) {
        var stack = state.getExecutionStack();
        stack.push(second);
        stack.push(first);
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        ITypeDictionary<String,Type> typEnv1 = first.typecheck(typeEnv);
        return second.typecheck(typEnv1);
    }


    @Override
    public String toString(){
        return "( " +first.toString() + " ; " + second.toString()+ " )";
    }
}
