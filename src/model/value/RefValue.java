package model.value;

import model.type.RefType;
import model.type.Type;

public class RefValue implements Value {

    int address;
    Type locationType;

    public RefValue(int address, Type locationType) {
        this.address = address;
        this.locationType = locationType;
    }

    public int getAddress() {
        return address;
    }

    public Type getLocationType() {
        return locationType;
    }

    @Override
    public Type getType() {
        return new RefType(locationType);  // This should return RefType, not locationType
    }

    @Override
    public String toString() {
        return "(" + address + ", " + locationType + ")";
    }
}
