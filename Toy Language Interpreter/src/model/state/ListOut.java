package model.state;


import java.util.Collections;
import java.util.List;
import java.util.ArrayList;


public class ListOut<T> implements Out<T>{
    private final List<T> outputList;

    public ListOut() {
        outputList = new ArrayList<>();
    }

    @Override
    public void add(T value) {
        outputList.add(value);
    }

    @Override
    public List<T> asList() {
        return Collections.unmodifiableList(outputList);
    }

    @Override
    public String toString() { return outputList.toString(); }
}
