package y0;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import y0.c0;

public final class p {
    public ExecutorService a;
    public final ArrayDeque<c0.a> b = new ArrayDeque<>();
    public final ArrayDeque<c0.a> c = new ArrayDeque<>();
    public final ArrayDeque<c0> d = new ArrayDeque<>();

    public final synchronized void a() {
        Iterator<c0.a> it = this.b.iterator();
        while (it.hasNext()) {
            c0.this.cancel();
        }
        Iterator<c0.a> it2 = this.c.iterator();
        while (it2.hasNext()) {
            c0.this.cancel();
        }
        Iterator<c0> it3 = this.d.iterator();
        while (it3.hasNext()) {
            it3.next().cancel();
        }
    }

    public final <T> void b(Deque<T> deque, T t) {
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        d();
    }

    public final void c(c0.a aVar) {
        aVar.f.decrementAndGet();
        b(this.c, aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d() {
        /*
        // Method dump skipped, instructions count: 235
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.p.d():boolean");
    }
}
