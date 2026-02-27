package model.state;

import model.type.Type;

import java.util.Map;

public interface ITypeDictionary<K,V> {
    boolean isDefined(K key);
    Type getType(K key);
    void declareVariable(K key, V value);
    void updateVariable(K key, V value);
    Map<K,V> getAll();
    ITypeDictionary<K,V> deepCopy();
}
