package model.value;

import model.type.BoolType;
import model.type.Type;

public record BooleanValue(boolean value) implements Value {
    @Override
    public Type getType() {
        return new BoolType();
    }

    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof BooleanValue)) return false;
        return ((BooleanValue)obj).value() == this.value;
    }

    public boolean getValue() {
        return value;
    }
}
