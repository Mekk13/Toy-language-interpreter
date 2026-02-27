package model.value;

import model.type.StringType;
import model.type.Type;

public record StringValue(String value) implements Value {

    @Override
    public Type getType() {
        return new StringType();
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof StringValue)) return false;
        return ((StringValue)obj).value().equals(this.value);
    }
}
