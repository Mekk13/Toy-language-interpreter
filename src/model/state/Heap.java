package model.state;

import exceptions.UndefinedVariableException;
import exceptions.VariableAlreadyDefinedException;
import model.value.Value;

import java.util.HashMap;
import java.util.Map;

public class Heap<K,V extends Value> implements IHeap<K,V > {

    private final Map<K,V> heap =new HashMap<>();
    private int freeLocation = 1;

    @Override
    public boolean isDefined(K address) {
        return heap.containsKey(address);
    }

    @Override
    public V getValue(K address) {
        if(isDefined(address)) {
            return heap.get(address);
        }
        else{
            throw new UndefinedVariableException("not  defined");
        }
    }

    @Override
    public void declareVariable(K address, V value) {
        if(!isDefined(address)) {
            heap.put(address,value);
        }
        else{
            throw new VariableAlreadyDefinedException("Variable already defined");
        }
    }

    @Override
    public void update(K address, V value) {
        if (isDefined(address)) {
            heap.put(address, value);
        } else {
            throw new UndefinedVariableException("Address not defined in heap");
        }
    }


    @Override
    public Map<K,V> getContent() {
        return heap;
    }

    @Override
    public void setContent(Map<K, V> newContent) {
        heap.clear();
        heap.putAll(newContent);
    }

    @Override
    public K allocate(V value) {
        K addr = (K) Integer.valueOf(freeLocation);
        heap.put(addr,value);
        freeLocation++;

        return addr;
    }

    @Override
    public void deallocate(K address) {
        if (isDefined(address)) {
            heap.remove(address);
        } else {
            throw new UndefinedVariableException("Address not defined in heap");
        }
    }

}
