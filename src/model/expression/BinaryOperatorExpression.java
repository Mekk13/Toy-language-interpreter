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

public record BinaryOperatorExpression(String operator, Expression left, Expression right) implements Expression {


    private IntegerValue evaluateArithmeticExpression(IntegerValue a, IntegerValue b) {
        return switch ( operator ){
            case "+" -> new IntegerValue(a.value() + b.value());
            case "-" -> new IntegerValue(a.value() - b.value());
            case "*" -> new IntegerValue(a.value() * b.value());
            case "/" -> new IntegerValue(a.value() / b.value());
            default -> throw new InvalidOperatorException("Invalid arithmetic operator");
        };
    }

    private BooleanValue evaluateBooleanExpression(BooleanValue a, BooleanValue b) {
        return switch(operator){
            case "&&" -> new BooleanValue(a.value() && b.value());
            case "||" -> new BooleanValue(a.value() || b.value());
            default -> throw new InvalidOperatorException("Invalid boolean operator");
        };
    }

    private void checkTypes(Value leftTerm, Value rightTerm, Type type) {
        if(!leftTerm.getType().equals(type) || !rightTerm.getType().equals(type)) {
            throw new InvalidTypeException("Wrong types for operator " + operator);
        }
    }

    @Override
    public Value evaluate(SymbolTable<String,Value> symTable, IHeap<Integer,Value> heap) {
        var leftTerm = left.evaluate(symTable,heap);
        var rightTerm = right.evaluate(symTable,heap);

        switch (operator) {
            case "+","-","*","/":
                checkTypes(leftTerm,rightTerm, new IntType());
                var leftValue = (IntegerValue) leftTerm;
                var rightValue = (IntegerValue) rightTerm;
                return evaluateArithmeticExpression(leftValue,rightValue);
            case "&&", "||":
                checkTypes(leftTerm,rightTerm, new BoolType());
                var leftValueB = (BooleanValue) leftTerm;
                var rightValueB = (BooleanValue) rightTerm;
                return evaluateBooleanExpression(leftValueB,rightValueB);
        }
        throw new InvalidOperatorException("Unknown operator" + operator);
    }

    @Override
    public Type typecheck(ITypeDictionary<String, Type> typeEnv) throws MyException {
        Type t1, t2;
        t1 = left.typecheck(typeEnv);
        t2 = right.typecheck(typeEnv);

        switch (operator) {
            case "+","-","*","/":
                if( t1.equals(new IntType())){
                    if ( t2.equals(new IntType())){
                        return new IntType();
                    }
                    else{
                        throw new MyException("second operand is not an integer");
                    }
                }
                else
                    throw new MyException("first operand is not an integer");
            case "&&", "||":
                if( t1.equals(new BoolType())){
                    if ( t2.equals(new BoolType())){
                        return new BoolType();
                    }
                    else{
                        throw new MyException("second operand is not a boolean");
                    }
                }
                else
                    throw new MyException("first operand is not a boolean");
            default:
                throw new MyException("Unknown operator" + operator);
        }
       }

    @Override
    public String toString() {
        return "(" + left.toString() + " "+ operator+" " + right.toString() + ")";
    }
}
