package model.statement;

import exceptions.FileClosingError;
import exceptions.InvalidTypeException;
import exceptions.MyException;
import model.expression.Expression;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.type.StringType;
import model.type.Type;
import model.value.StringValue;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public record closeRFile(Expression exp) implements Statement {
    @Override
    public ProgramState execute(ProgramState state) throws FileNotFoundException {
        var val = exp.evaluate(state.getSymbolTable(),state.getHeap());
        if (!(val.getType() instanceof StringType)){
            throw new InvalidTypeException("Expression is not a string type");
        }
        String stringVal = ((StringValue)val).value();
        if(!state.getFileTable().isDefined(stringVal)){
            throw new exceptions.FileNotFoundException("File does not exist");
        }
        BufferedReader br = state.getFileTable().get(stringVal);
        try {
            br.close();
            state.getFileTable().delete(stringVal);
        } catch (IOException e) {
            throw new FileClosingError("Error closing file");
        }

        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type check = exp.typecheck(typeEnv);
        if(!(check instanceof StringType)){
            throw new InvalidTypeException("Type is not a string type");
        }
        return typeEnv;
    }
}
