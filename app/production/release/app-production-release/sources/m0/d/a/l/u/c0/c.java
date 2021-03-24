package m0.d.a.l.u.c0;

import java.util.ArrayDeque;
import java.util.Queue;
import m0.d.a.l.u.c0.l;
import m0.d.a.r.j;

public abstract class c<T extends l> {
    public final Queue<T> a = new ArrayDeque(20);

    public c() {
        char[] cArr = j.a;
    }

    public abstract T a();

    public T b() {
        T poll = this.a.poll();
        return poll == null ? a() : poll;
    }

    public void c(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }
}
