package p0.v;

import java.util.AbstractList;
import java.util.List;
import p0.b0.c;
import p0.z.c.y.a;

/* JADX WARN: Incorrect class signature, class is equals to this class: <T:Ljava/lang/Object;>Lp0/v/t<TT;>; */
public final class t<T> extends AbstractList implements List, a {
    public final List<T> f;

    public t(List<T> list) {
        this.f = list;
    }

    @Override // java.util.List, java.util.AbstractList
    public void add(int i, T t) {
        List<T> list = this.f;
        int size = size();
        if (i < 0 || size < i) {
            StringBuilder t2 = o0.b.a.a.a.t("Position index ", i, " must be in range [");
            t2.append(new c(0, size()));
            t2.append("].");
            throw new IndexOutOfBoundsException(t2.toString());
        }
        list.add(size() - i, t);
    }

    public void clear() {
        this.f.clear();
    }

    @Override // java.util.List, java.util.AbstractList
    public T get(int i) {
        return this.f.get(f.a(this, i));
    }

    @Override // java.util.List, java.util.AbstractList
    public final Object remove(int i) {
        return this.f.remove(f.a(this, i));
    }

    @Override // java.util.List, java.util.AbstractList
    public T set(int i, T t) {
        return this.f.set(f.a(this, i), t);
    }

    public final int size() {
        return this.f.size();
    }
}
