
public class Box<T>
{
    T value;

    public Box(T value)
    {
        this.value = value;
    }

    public T get()
    {
        return value;
    }

    public void set(T newValue)
    {
        this.value = newValue;
    }

    public boolean isEmpty()
    {
        return value == null;
    }

    public String toString()
    {
        return "Box [" + value + "]";
    }

}