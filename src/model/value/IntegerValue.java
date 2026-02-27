package model.value;

import model.type.IntType;
import model.type.Type;

public record IntegerValue(int value) implements Value {

    @Override
    public Type getType() {
        return new IntType();
    }

    @Override
    public boolean equals(Object obj) {
        if( !(obj instanceof IntegerValue ) ) return false;
        return ((IntegerValue)obj).value() == this.value;
    }
}
