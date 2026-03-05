package creational;
import java.util.*;

public class ObjectPool {
    private List<String> available = new ArrayList<>(Arrays.asList("Об'єкт 1", "Об'єкт 2"));

    public String acquire() {
        return available.isEmpty() ? "Новий об'єкт" : available.remove(0);
    }
    public void release(String obj) { available.add(obj); }
}