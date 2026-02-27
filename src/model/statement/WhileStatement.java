package model.statement;

import exceptions.InvalidTypeException;
import exceptions.MyException;
import model.expression.Expression;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.type.BoolType;
import model.type.Type;
import model.value.BooleanValue;
import model.value.Value;

public class WhileStatement implements Statement {
    private Expression condition;
    private Statement body;

    public WhileStatement(Expression condition, Statement body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public ProgramState execute(ProgramState state) {
        var symTable = state.getSymbolTable();
        var heap = state.getHeap();

        Value condValue = condition.evaluate(symTable, heap);

        if (!(condValue instanceof BooleanValue)) {
            throw new InvalidTypeException("While condition must be a boolean");
        }

        boolean condBool = ((BooleanValue) condValue).value();

        if (condBool) {
            state.getExecutionStack().push(new WhileStatement(condition, body));
            state.getExecutionStack().push(body);
        }

        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type typeexp = condition.typecheck(typeEnv);
        if(typeexp.equals(new BoolType())) {
            ITypeDictionary<String, Type> typeEnv1 = body.typecheck(typeEnv.deepCopy());
            return typeEnv;
        }
        else{
            throw new MyException("ew");
        }
    }

    @Override
    public String toString() {
        return "while(" + condition + ") " + body;
    }
}