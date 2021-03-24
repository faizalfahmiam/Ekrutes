package m0.h.a.b.e.d;

import java.lang.ref.Reference;
import java.util.List;
import java.util.Objects;
import java.util.Vector;

public final class i extends h {
    public final g a = new g();

    @Override // m0.h.a.b.e.d.h
    public final void a(Throwable th, Throwable th2) {
        List<Throwable> putIfAbsent;
        if (th2 != th) {
            Objects.requireNonNull(th2, "The suppressed exception cannot be null.");
            g gVar = this.a;
            while (true) {
                Reference<? extends Throwable> poll = gVar.b.poll();
                if (poll == null) {
                    break;
                }
                gVar.a.remove(poll);
            }
            List<Throwable> list = gVar.a.get(new j(th, null));
            if (list == null && (putIfAbsent = gVar.a.putIfAbsent(new j(th, gVar.b), (list = new Vector<>(2)))) != null) {
                list = putIfAbsent;
            }
            list.add(th2);
            return;
        }
        throw new IllegalArgumentException("Self suppression is not allowed.", th2);
    }
}
