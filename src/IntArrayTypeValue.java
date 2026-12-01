// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface

import java.util.Arrays;

public class IntArrayTypeValue implements DynamicTypeValue {
    private int[] value;

    public IntArrayTypeValue(int[] value) {
        this.value = value;
    }

    @Override
    public String description() {
        return String.format("(int[]) %s", Arrays.toString(value));
    }

    public String getFnamePart() {
        return description();
    }

    public int[] getValue() {
        return this.value;
    }
}
