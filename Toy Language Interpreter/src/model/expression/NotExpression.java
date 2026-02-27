package model.expression;

import exceptions.MyException;
import model.state.IHeap;
import model.state.ITypeDictionary;
import model.state.SymbolTable;
import model.type.BoolType;
import model.type.Type;
import model.value.BooleanValue;
import model.value.Value;

public record NotExpression(Expression expression) implements Expression {
    @Override
    public Value evaluate(SymbolTable<String, Value> symTable, IHeap<Integer, Value> heap) throws MyException {
        Value val = this.expression.evaluate(symTable, heap);
        if(!val.getType().equals(new BoolType())) {
            throw new MyException("Not a boolean value");
        }
        BooleanValue boolVal = (BooleanValue) val;
        boolean b1 = boolVal.getValue();

        return new BooleanValue(!b1);
    }

    @Override
    public Type typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type exprType = expression.typecheck(typeEnv);
        if(!exprType.equals(new BoolType())) {
            throw new MyException("Not a boolean value");
        }
        return new BoolType();
    }

    @Override
    public String toString() {
        return "!(" + expression.toString() + ")";
    }
}
