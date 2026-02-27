package model.expression;

import exceptions.MyException;
import model.state.IHeap;
import model.state.ITypeDictionary;
import model.state.SymbolTable;
import model.type.RefType;
import model.type.Type;
import model.value.RefValue;
import model.value.Value;

public record ReadHeapExpression(Expression  expression) implements Expression {

    @Override
    public Value evaluate(SymbolTable<String, Value> symTable, IHeap<Integer, Value> heap) {
        Value v = expression.evaluate(symTable, heap);

        if(!(v instanceof RefValue refValue)){
            throw new IllegalArgumentException("Not a RefValue");
        }

        if(!heap.isDefined(refValue.getAddress())){
            throw new IllegalArgumentException("Not a Heap");
        }
        return heap.getValue(refValue.getAddress());
    }

    @Override
    public Type typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type typ = expression.typecheck(typeEnv);
        if(typ instanceof RefType){
            RefType refType = (RefType) typ;
            return refType.getInner();
        }
        else{
            throw new MyException("the RH arg is not a RefType");
        }
    }

    @Override
    public String toString() {
        return "rH(" + expression + ")";
    }
}
