package model.expression;

import exceptions.MyException;
import exceptions.UndefinedVariableException;
import model.state.IHeap;
import model.state.ITypeDictionary;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

public record VariableExpression(String variableName) implements Expression {

    @Override
    public Value evaluate(SymbolTable<String,Value> symTable, IHeap<Integer,Value> heap) {
        if(!symTable.isDefined(variableName)){
            throw new UndefinedVariableException("Variable " + variableName + " is not defined");
        }
        return symTable.getValue(variableName);
    }

    @Override
    public Type typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        return typeEnv.getType(variableName);
    }

    @Override
    public String toString(){
        return variableName;
    }
}
