package baseline;

import java.util.ArrayList;
import java.util.List;

public class ArrayListWrapper<E> {

    private List<E> list = new ArrayList<>();

    public void add(E e) {
        list.add(e);
    }

    public E get(int index) {
        return list.get(index);
    }

    public int size() {
        return list.size();
    }
}
