package model.state;

import exceptions.UndefinedVariableException;
import exceptions.VariableAlreadyDefinedException;
import model.type.Type;
import model.value.Value;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


public class MapSymbolTable<K,V extends Value> implements SymbolTable<K,V> {
    private final Map<K,V> map;

    public MapSymbolTable() {
        map = new HashMap<>();
    }

    @Override
    public boolean isDefined(K variableName) {
        return map.containsKey(variableName);
    }

    @Override
    public Type getType(K variableName) {
        if(!isDefined(variableName)) {
            throw new UndefinedVariableException(variableName + " undefined");
        }
        return map.get(variableName).getType();
    }

    @Override
    public V getValue(K variableName) {
        if(!isDefined(variableName)) {
            throw new UndefinedVariableException(variableName + " undefined");
        }
        return map.get(variableName);
    }

    @Override
    public void declareVariable(K variableName, V value) {
        if(isDefined(variableName)) {
            throw new VariableAlreadyDefinedException(variableName + " already exists");
        }
        map.put(variableName,value);
    }

    @Override
    public void update(K variableName, V value) {
        if(!isDefined(variableName)) {
            throw new UndefinedVariableException(variableName + " undefined");
        }
        map.put(variableName,value);
    }

    @Override
    public Map<K, V> getMap() {
        return Collections.unmodifiableMap(map);
    }

    @Override
    public SymbolTable<K, V> deepCopy() {
        MapSymbolTable<K,V> copy = new MapSymbolTable<>();
        for(Map.Entry<K,V> entry : map.entrySet()) {
            copy.declareVariable(entry.getKey(), entry.getValue());
        }
        return copy;
    }

    @Override
    public String toString() {
        return map.toString();
    }
}
