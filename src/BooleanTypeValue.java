// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface
public class BooleanTypeValue implements DynamicTypeValue {
    private Boolean value;

    public BooleanTypeValue(Boolean value) {
        this.value = value;
    }

    @Override
    public String description() {
        return String.format("(Boolean) %b", value);
    }

    // public String getFnamePart(double scl, String fmt) {
    //     String outF = String.format(fmt, value*scl);
    //     return outF;
    // }

    public Boolean getValue() {
        return this.value;
    }
}
