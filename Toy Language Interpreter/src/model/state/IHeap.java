package model.state;

import java.util.Map;

public interface IHeap<K,V> {
    boolean isDefined(K address);
    V getValue(K address);
    void declareVariable(K address, V value);
    void update(K address, V value);
    Map<K,V> getContent();
    void setContent(Map<K, V> newContent);
    K allocate(V Value);
    void deallocate(K address);

}
