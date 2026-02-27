package model.statement;

import exceptions.MyException;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Type;

import java.io.FileNotFoundException;

public interface Statement {
    ProgramState execute(ProgramState state) throws FileNotFoundException;
    ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException;
}
