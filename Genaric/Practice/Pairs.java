public class Pairs<K,V> 
{
    private K key;
    private V value;
    Pairs(K key, V value)
    {
        this.key = key;
        this.value = value;
    }

    public K getKey()
    {
        return key;
    }

    public V getValue()
    {
        return value;
    }

    public Pair<V,K> toswapped()
    {
        Pair<V,K> swapped = new Pair<>(value,key); 
        return swapped;
    }


    public String toString()
    {
        String desc = "key: "+key+","+"value: "+value;
        return desc;
    }


    
}
