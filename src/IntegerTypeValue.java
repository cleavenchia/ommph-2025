// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface
public class IntegerTypeValue implements DynamicTypeValue {
    private Integer value;

    public IntegerTypeValue(Integer value) {
        this.value = value;
    }

    @Override
    public String description() {
        return String.format("(Integer) %d", value);
    }

    public String getFnamePart() {
        return description();
    }

    public Integer getValue() {
        return this.value;
    }
}
