// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface
public class StringTypeValue implements DynamicTypeValue {
    private String value;

    public StringTypeValue(String value) {
        this.value = value;
    }

    @Override
    public String description() {
        return String.format("(String) %s", value);
    }

    public String getFnamePart() {
        return description();
    }

    public String getValue() {
        return this.value;
    }
}
