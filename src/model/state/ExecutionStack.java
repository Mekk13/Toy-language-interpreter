package model.state;


import java.util.List;

public interface ExecutionStack<T> {
    void push(T statement);
    T pop();

    boolean isEmpty();
    List<T> asList();
}
