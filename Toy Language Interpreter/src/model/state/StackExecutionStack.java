package model.state;

import model.statement.Statement;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;


public class StackExecutionStack<T> implements ExecutionStack<T> {
    private final Stack<T> stack;

    public StackExecutionStack() {
        this.stack = new Stack<>();
    }

    @Override
    public void push(T statement) {
        stack.push(statement);
    }

    @Override
    public T pop() {
        return stack.pop();
    }

    public boolean isEmpty(){
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        return stack.toString();
    }

    public List<T> asList(){
        return new ArrayList<>(stack);
    }
}
