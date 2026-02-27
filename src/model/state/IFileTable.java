package model.state;

import model.type.Type;

import java.util.Map;

public interface IFileTable<K,V> {
    public V get(K key);
    void put(K key, V value);
    boolean isDefined(K key);
    Map<K,V> getMap();
}
