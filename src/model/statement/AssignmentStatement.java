package model.statement;

import exceptions.MyException;
import exceptions.UndefinedVariableException;
import exceptions.ValueTypeMismatchException;
import model.expression.Expression;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

public record AssignmentStatement(String variableName,Expression expression) implements Statement{

    @Override
    public ProgramState execute(ProgramState state) {
        SymbolTable<String, Value> symbolTable = state.getSymbolTable();
        if(! symbolTable.isDefined(variableName)){
            throw new UndefinedVariableException(variableName+" is not defined");
        }
        Value value = expression.evaluate(symbolTable,state.getHeap());
        if(!value.getType().equals(symbolTable.getType(variableName))){
            throw new ValueTypeMismatchException(variableName + " is not of type " + symbolTable.getType(variableName));
        }
        symbolTable.update(variableName, value);
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type typevar = typeEnv.getType(variableName);
        Type typexp = expression.typecheck(typeEnv);
        if(typexp.equals(typevar)){
            return typeEnv;
        }
        else{
            throw new ValueTypeMismatchException(variableName + " is not of type " + typexp + " , loser ");
        }
    }

    @Override
    public String toString(){
        return variableName+" = "+ expression.toString();
    }
}
