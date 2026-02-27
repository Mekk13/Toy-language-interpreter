package model.expression;

import exceptions.MyException;
import model.state.IHeap;
import model.state.ITypeDictionary;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

public record ConstantExpression(Value value)implements Expression {
    @Override
    public Value evaluate(SymbolTable<String,Value> symTable,  IHeap<Integer,Value> heap) {
        return value;
    }

    @Override
    public Type typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        return value.getType();
    }

    @Override
    public String toString(){
        return value.toString();
    }
}
