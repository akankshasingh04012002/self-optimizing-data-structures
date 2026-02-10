package adaptive;

import java.util.*;

public class AdaptiveList<E> {

    private List<E> delegate = new ArrayList<>();
    private int readCount = 0;
    private int writeCount = 0;

    public void add(E e) {
        writeCount++;
        optimize();
        delegate.add(e);
    }

    public E get(int index) {
        readCount++;
        optimize();
        return delegate.get(index);
    }

    private void optimize() {
        if (readCount > writeCount * 5 && delegate instanceof LinkedList) {
            delegate = new ArrayList<>(delegate);
        }

        if (writeCount > readCount * 3 && delegate instanceof ArrayList) {
            delegate = new LinkedList<>(delegate);
        }
    }

    public int size() {
        return delegate.size();
    }
}
