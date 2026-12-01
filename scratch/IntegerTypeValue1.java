// from https://www.baeldung.com/java-hashmap-different-value-types
// create a class for each concrete type to wrap the value and implement the interface
public class IntegerTypeValue1 implements DynamicTypeValue1 {
    private Integer value;

    public IntegerTypeValue1(Integer value) {
        this.value = value;
    }

    @Override
    public String valueDescription() {
        if(value == null){
            return "The value is null.";
        }
        return String.format("The value is a %s integer: %d", value > 0 ? "positive" : "negative", value);
    }
}
