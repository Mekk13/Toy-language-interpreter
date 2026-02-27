package model.statement;

import exceptions.MyException;
import model.expression.Expression;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.type.Type;

public record PrintStatement(Expression expression) implements Statement {
    @Override
    public ProgramState execute(ProgramState state) {
        state.getOut().add(expression.evaluate(state.getSymbolTable(),state.getHeap()));
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        expression.typecheck(typeEnv);
        return typeEnv;
    }

    @Override
    public String toString(){
        return "print( "+expression.toString()+" )";
    }
}
