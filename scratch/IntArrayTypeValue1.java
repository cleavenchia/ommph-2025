// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface

import java.util.Arrays;

public class IntArrayTypeValue1 implements DynamicTypeValue1 {
    private int[] value;

    public IntArrayTypeValue1(int[] value) {
        this.value = value;
    }

    @Override
    public String valueDescription() {
        // null handling omitted
        return String.format("The value is an array of %d integers: %s", value.length, Arrays.toString(value));
    }
}