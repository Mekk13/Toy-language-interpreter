package model.statement;

import exceptions.MyException;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.type.Type;

public class NoOperationStatement implements Statement {
    @Override
    public ProgramState execute(ProgramState state) {
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        return typeEnv;
    }

    @Override
    public String toString(){
        return "";
    }
}
