package o0.g.b.a.d;

import java.util.ArrayList;
import java.util.List;
import o0.g.b.a.g.a.d;

public abstract class b<T extends d<? extends c>> {
    public List<T> a = new ArrayList();

    public T a(int i) {
        List<T> list = this.a;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.a.get(i);
    }

    public int b() {
        List<T> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int c() {
        int i = 0;
        for (T t : this.a) {
            i += t.R();
        }
        return i;
    }

    public abstract c d(o0.g.b.a.f.b bVar);

    public T e() {
        List<T> list = this.a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        T t = this.a.get(0);
        for (T t2 : this.a) {
            if (t2.R() > t.R()) {
                t = t2;
            }
        }
        return t;
    }
}
