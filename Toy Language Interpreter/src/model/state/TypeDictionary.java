package model.state;

import exceptions.MyException;
import exceptions.VariableAlreadyDefinedException;
import exceptions.VariableNotDefineException;
import model.type.Type;

import java.util.HashMap;
import java.util.Map;

public class TypeDictionary<K,V extends Type> implements ITypeDictionary<K,V> {

    private final Map<K,V> map;

    public TypeDictionary() {
        this.map = new HashMap<>();
    }

    @Override
    public boolean isDefined(K key) {
        return map.containsKey(key);
    }

    @Override
    public Type getType(K key) {
        if(isDefined(key)) {
            return map.get(key); // the stored value is actually a TYPE
        }
        else{
            throw new VariableNotDefineException("NOOOOOOOOOOOOOOOOO");
        }
    }

    @Override
    public void declareVariable(K key, V value) {
        if(!isDefined(key)) {
            map.put(key,value);
        }
        else{
            throw new VariableAlreadyDefinedException("NOOOOOOOOOOOOOOO, it aleady exists!");
        }
    }

    @Override
    public void updateVariable(K key, V value) {
        if(isDefined(key)) {
            map.put(key,value);
        }
        else{
            throw new VariableNotDefineException("NOOOOOOOOOOOOOOO it doesn't exist!");
        }
    }

    @Override
    public Map<K, V> getAll() {
        return map;
    }

    @Override
    public ITypeDictionary<K, V> deepCopy() {
        TypeDictionary<K,V> copy = new TypeDictionary<>();
        for(Map.Entry<K,V> entry : map.entrySet()){
            copy.declareVariable(entry.getKey(),entry.getValue());
        }
        return copy;
    }

}
