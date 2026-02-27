package model.statement;


import exceptions.InvalidTypeException;
import exceptions.MyException;
import exceptions.UndefinedVariableException;
import exceptions.VariableNotDefineException;
import model.expression.Expression;
import model.state.IHeap;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.type.RefType;
import model.type.Type;
import model.value.RefValue;
import model.value.Value;

public record WriteHeapStatement(String varName, Expression expression) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) {
        var symTable = state.getSymbolTable();
        IHeap<Integer, Value> heap = state.getHeap();

        if (!symTable.isDefined(varName)) {
            throw new VariableNotDefineException("Variable '" + varName + "' is not defined");
        }

        Value varValue = symTable.getValue(varName);

        if (!(varValue instanceof RefValue refValue)) {
            throw new InvalidTypeException("Variable '" + varName + "' is not a RefValue");
        }

        int address = refValue.getAddress();

        if (!heap.isDefined(address)) {
            throw new UndefinedVariableException("Address " + address + " is not in the heap");
        }

        Value evalValue = expression.evaluate(symTable, heap);


        if (!evalValue.getType().equals(refValue.getLocationType())) {
            throw new InvalidTypeException("Type of expression (" + evalValue.getType() +
                    ") does not match location type (" + refValue.getLocationType() + ")");
        }

        heap.update(address, evalValue);
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type varType = typeEnv.getType(varName);
        if (!(varType instanceof RefType)) {
            throw new InvalidTypeException("Variable '" + varName + "' is not a RefValue");
        }
        Type exptype = expression.typecheck(typeEnv);
        if(!exptype.equals(((RefType) varType).getInner())){
            throw new InvalidTypeException("Wrong type of expression (" + exptype + ")");
        }
        return typeEnv;

    }

    @Override
    public String toString() {
        return "wH(" + varName + ", " + expression + ")";
    }
}