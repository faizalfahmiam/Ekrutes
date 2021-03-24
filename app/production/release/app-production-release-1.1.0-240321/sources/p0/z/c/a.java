package p0.z.c;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class a<T> implements Iterator<T>, p0.z.c.y.a {
    public int f;
    public final T[] g;

    public a(T[] tArr) {
        this.g = tArr;
    }

    public boolean hasNext() {
        return this.f < this.g.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.g;
            int i = this.f;
            this.f = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
