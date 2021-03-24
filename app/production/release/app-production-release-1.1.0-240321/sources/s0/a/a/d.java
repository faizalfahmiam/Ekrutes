package s0.a.a;

import java.util.Comparator;
import o0.k.a.a;

public final class d<T> implements Comparator<T> {
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return a.B(Integer.valueOf(t2.getParameterTypes().length), Integer.valueOf(t.getParameterTypes().length));
    }
}
