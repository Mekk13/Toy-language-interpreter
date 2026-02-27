package model.statement;

import exceptions.MyException;
import exceptions.VariableAlreadyDefinedException;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Type;

public record VariableDeclarationStatement(Type type, String variableName) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) {
        var symbolTable = state.getSymbolTable();
        if(symbolTable.isDefined(variableName)) {
            throw new VariableAlreadyDefinedException(variableName);
        }

        symbolTable.declareVariable(variableName, type.defaultValue());
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        typeEnv.declareVariable(variableName,type);
        return typeEnv;
    }

    @Override
    public String toString(){
        return type.toString() + " " + variableName;
    }
}
