package model.expression;

import exceptions.InvalidOperatorException;
import exceptions.InvalidTypeException;
import exceptions.MyException;
import model.state.IHeap;
import model.state.ITypeDictionary;
import model.state.SymbolTable;
import model.type.BoolType;
import model.type.IntType;
import model.type.Type;
import model.value.BooleanValue;
import model.value.IntegerValue;
import model.value.Value;

public record RelationalExpression(Expression exp1 , Expression exp2, String op ) implements Expression {

    @Override
    public Value evaluate(SymbolTable<String, Value> symTable, IHeap<Integer,Value> heap) {

        var left = exp1.evaluate(symTable,heap);
        var right = exp2.evaluate(symTable,heap);

        if (!(left.getType() instanceof IntType))
            throw new InvalidTypeException("First operand is not an integer");

        if (!(right.getType() instanceof IntType))
            throw new InvalidTypeException("Second operand is not an integer");

        int leftValue =((IntegerValue)left).value();
        int rightValue =((IntegerValue)right).value();

        return switch(op){
            case "==" -> new BooleanValue(leftValue == rightValue);
            case "!=" -> new BooleanValue(leftValue != rightValue);
            case ">" -> new BooleanValue(leftValue > rightValue);
            case "<" -> new BooleanValue(leftValue < rightValue);
            case ">=" -> new BooleanValue(leftValue >= rightValue);
            case "<=" -> new BooleanValue(leftValue <= rightValue);
            default -> throw new InvalidOperatorException("Invalid operator");
        };
    }

    @Override
    public Type typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type t1,t2;
        t1= exp1.typecheck(typeEnv);
        t2= exp2.typecheck(typeEnv);

        if( t1.equals(new IntType())){
            if( t2.equals(new IntType())){
                return new BoolType();
            }
            else{
                throw new MyException("2nd operand is not an integer");
            }
        }else{
            throw new MyException("First operand is not an integer");
        }
    }

    @Override
    public String toString(){
        return exp1.toString() + " "+ op+ " " + exp2.toString();
    }
}
