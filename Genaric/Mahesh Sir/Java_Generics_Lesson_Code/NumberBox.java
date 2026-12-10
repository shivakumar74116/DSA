// Section 6: A bounded generic class
public class NumberBox<T extends Number> {
    private final T value;

    public NumberBox(T value) {
        this.value = value;
    }

    public boolean isGreaterThan(NumberBox<?> other) {
        boolean greater = this.value.doubleValue() > other.value.doubleValue();
        return greater;
    }

    public T get() {
        return value;
    }
}
