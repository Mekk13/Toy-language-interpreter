package model.statement;

import exceptions.ExpressionEvaluationException;
import exceptions.MyException;
import model.expression.Expression;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.type.BoolType;
import model.type.Type;
import model.value.BooleanValue;
import model.value.Value;

public record IfStatement(Expression condition, Statement thenBranch, Statement elseBranch) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) {
        Value result = condition.evaluate(state.getSymbolTable(), state.getHeap());
        if (result instanceof BooleanValue booleanValue) {
            if (booleanValue.value()) {
                state.getExecutionStack().push(thenBranch);
            } else {
                state.getExecutionStack().push(elseBranch);
            }
        } else {
            throw new ExpressionEvaluationException("Condition evaluation failed");
        }
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type typeexp = condition.typecheck(typeEnv);
        if(typeexp.equals(new BoolType())){
            thenBranch.typecheck(typeEnv.deepCopy());
            elseBranch.typecheck(typeEnv.deepCopy());
            return typeEnv;
        }
        else{
            throw new MyException("Condition typecheck failed");
        }
    }

    @Override
    public String toString(){
        String s = "if(" + condition + ") { " + thenBranch + " }";
        if (elseBranch != null) s += " else { " + elseBranch + " }";
        return s;
    }
}
