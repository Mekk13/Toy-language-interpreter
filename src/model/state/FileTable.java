package model.state;

import exceptions.FileAlreadyOpenException;
import exceptions.FileNotFoundException;
import exceptions.UndefinedVariableException;
import exceptions.VariableAlreadyDefinedException;
import model.type.Type;
import model.value.Value;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class FileTable<K,V> implements IFileTable<K,V>{
    Map<K,V> map;

    public FileTable()
    {
        map = new HashMap<K,V>();
    }

    @Override
    public V get(K key) {
        if(!isDefined(key))
            throw new FileNotFoundException("file not found");

        return map.get(key);
    }

    @Override
    public void put(K key, V value) {
        if(isDefined(key))
            throw new FileAlreadyOpenException("file already open");

        map.put(key, value);
    }

    @Override
    public boolean isDefined(K key) {
        return map.containsKey(key);
    }


    @Override
    public Map<K, V> getMap() {
        return Collections.unmodifiableMap(map);
    }

    public void delete(K key) {
        if(!isDefined(key))
            throw new FileNotFoundException("file not found");
        map.remove(key);
    }
}
