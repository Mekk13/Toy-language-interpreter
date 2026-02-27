package model.type;

import model.value.RefValue;
import model.value.Value;

public class RefType implements Type {

    Type inner;
    public RefType(Type inner) {
        this.inner = inner;
    }

    public Type getInner() {return inner;}

    @Override
    public boolean equals(Object other) {
        if(other instanceof RefType) {
            return inner.equals(((RefType) other).getInner());
        }
        else
            return false;
    }

    @Override
    public String toString(){
        return "Ref("+  inner.toString()+")";
    }

    @Override
    public Value defaultValue() {
        return new RefValue(0,inner);
    }
}
