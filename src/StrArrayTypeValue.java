// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface

import java.util.Arrays;

public class StrArrayTypeValue implements DynamicTypeValue {
    private String[] value;

    public StrArrayTypeValue(String[] value) {
        this.value = value;
    }

    @Override
    public String description() {
        return String.format("(String[]) %s", Arrays.toString(value));
    }

    public String getFnamePart() {
        return description();
    }

    public String[] getValue() {
        return this.value;
    }
}
