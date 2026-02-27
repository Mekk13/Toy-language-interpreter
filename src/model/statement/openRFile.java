package model.statement;

import exceptions.FileAlreadyOpenException;
import exceptions.FileOpeningError;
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
import java.io.FileReader;

public record openRFile(Expression expression) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) throws FileNotFoundException {
        var val = expression.evaluate(state.getSymbolTable(),state.getHeap());
        if (!(val.getType() instanceof StringType)){
            throw new InvalidTypeException("Expression is not a string type");
        }
        String fileName = ((StringValue) val).value();
        var fileTable = state.getFileTable();
        if ( fileTable.isDefined(fileName) ){
            throw new FileAlreadyOpenException("File already opened "+fileName);
        }

        BufferedReader reader;
        try{
            reader = new BufferedReader(new FileReader(fileName));
        }catch(Exception e){
            throw new FileOpeningError("Error opening file "+fileName);
        }

        fileTable.put(fileName, reader);
        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type check = expression.typecheck(typeEnv);
        if( check instanceof StringType){
            return typeEnv;
        }
        throw new MyException("Type checking failed");
    }
}
