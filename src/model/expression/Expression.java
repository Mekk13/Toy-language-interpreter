package model.expression;

import exceptions.MyException;
import model.state.IHeap;
import model.state.ITypeDictionary;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

public interface Expression {
    Value evaluate(SymbolTable<String,Value> symTable, IHeap<Integer,Value> heap);
    Type typecheck(ITypeDictionary<String,Type> typeEnv) throws MyException;
}
