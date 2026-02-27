package model.state;

import model.type.Type;

import java.util.Map;

public interface SymbolTable<K,V> {
    boolean isDefined(K variableName);

    Type getType(K variableName);

    V getValue(K variableName);

    void declareVariable(K variableName, V value);

    void update(K variableName, V value);

    Map<K,V> getMap();

    SymbolTable<K,V> deepCopy();
}
