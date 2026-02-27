package model.statement;

import exceptions.FileReadingError;
import exceptions.InvalidTypeException;
import exceptions.MyException;
import exceptions.VariableNotDefineException;
import model.expression.Expression;
import model.state.ITypeDictionary;
import model.state.ProgramState;
import model.type.IntType;
import model.type.StringType;
import model.type.Type;
import model.value.IntegerValue;
import model.value.StringValue;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public record readFile(Expression exp,String var_name) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) throws FileNotFoundException {
        var val = exp.evaluate(state.getSymbolTable(),state.getHeap());
        if (! state.getSymbolTable().isDefined(var_name)){
            throw new VariableNotDefineException("Variable " + var_name + " is not defined");
        }
        if(! (state.getSymbolTable().getType(var_name) instanceof IntType)){
            throw new InvalidTypeException("Type of " + var_name + " is not an integer");
        }
        if(!(val.getType() instanceof StringType)){
            throw new InvalidTypeException("Type of " + var_name + " is not a string");
        }
        String stringVal = ((StringValue) val).value();

        if(!state.getFileTable().isDefined(stringVal)){
            throw new VariableNotDefineException("Variable " + stringVal + " is not defined");
        }
        BufferedReader br = state.getFileTable().get(stringVal);

        try {
            String line = br.readLine();
            int intValue = (line==null) ? 0 : Integer.parseInt(line);
            state.getSymbolTable().update(var_name,new IntegerValue(intValue));
        }catch(IOException e){
            throw new FileReadingError("Error reading file");
        }

        return null;
    }

    @Override
    public ITypeDictionary<String, Type> typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type varType = typeEnv.getType(var_name);
        if (!(varType instanceof IntType)) {
            throw new MyException("readFile: variable must be of type int");
        }

        Type expType = exp.typecheck(typeEnv);
        if (!(expType instanceof StringType)) {
            throw new MyException("readFile: expression must be of type string");
        }

        return typeEnv;
    }

}
