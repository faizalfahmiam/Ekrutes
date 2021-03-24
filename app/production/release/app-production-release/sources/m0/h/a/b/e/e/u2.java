package m0.h.a.b.e.e;

import java.lang.ref.Reference;
import java.util.List;
import java.util.Objects;
import java.util.Vector;

public final class u2 extends q2 {
    public final t2 a = new t2();

    @Override // m0.h.a.b.e.e.q2
    public final void a(Throwable th, Throwable th2) {
        List<Throwable> putIfAbsent;
        if (th2 != th) {
            Objects.requireNonNull(th2, "The suppressed exception cannot be null.");
            t2 t2Var = this.a;
            while (true) {
                Reference<? extends Throwable> poll = t2Var.b.poll();
                if (poll == null) {
                    break;
                }
                t2Var.a.remove(poll);
            }
            List<Throwable> list = t2Var.a.get(new s2(th, null));
            if (list == null && (putIfAbsent = t2Var.a.putIfAbsent(new s2(th, t2Var.b), (list = new Vector<>(2)))) != null) {
                list = putIfAbsent;
            }
            list.add(th2);
            return;
        }
        throw new IllegalArgumentException("Self suppression is not allowed.", th2);
    }
}
