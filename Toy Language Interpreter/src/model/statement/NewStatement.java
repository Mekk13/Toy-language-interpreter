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

public record NewStatement(String varName, Expression expression) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) {
        var symTable = state.getSymbolTable();
        IHeap<Integer, Value> heap = state.getHeap();

        if (!symTable.isDefined(varName)) {
            throw new VariableNotDefineException("Variable '" + varName + "' is not defined");
        }

        Value varValue = symTable.getValue(varName);

        if (!(varValue.getType() instanceof RefType)) {
            throw new InvalidTypeException("Variable '" + varName + "' is not of RefType. Actual type: " + varValue.getType());
        }

        RefType refType = (RefType) varValue.getType();
        Type locationType = refType.getInner();

        Value evalValue = expression.evaluate(symTable, heap);



        if (!evalValue.getType().equals(locationType)) {
            throw new InvalidTypeException("Type of expression (" + evalValue.getType() +
                    ") does not match RefType inner type (" + locationType + ")");
        }

        int newAddress = heap.allocate(evalValue);

        symTable.update(varName, new RefValue(newAddress, locationType));

        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type typevar = typeEnv.getType(varName);
        Type typexp = expression.typecheck(typeEnv);
        if(typevar.equals(new RefType(typexp))) {
            return typeEnv;
        }
        else{
            throw new MyException("Type of expression (" + typexp + ") does not match Type");
        }
    }

    @Override
    public String toString() {
        return "new(" + varName + ", " + expression + ")";
    }
}