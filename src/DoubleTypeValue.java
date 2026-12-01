// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface
public class DoubleTypeValue implements DynamicTypeValue {
    private Double value;

    public DoubleTypeValue(Double value) {
        this.value = value;
    }

    @Override
    public String description() {
        return String.format("(Double) %.3e", value);
    }

    public String getFnamePart(double scl, String fmt) {
        String outF = String.format(fmt, value*scl);
        return outF;
    }

    public Double getValue() {
        return this.value;
    }
}
