package v0.a.j;

import java.util.concurrent.atomic.AtomicReference;
import m0.b.a.a.a;

/* JADX WARN: Incorrect class signature, class is equals to this class: Lv0/a/j/c<Ljava/lang/Runnable;>; */
public final class c extends AtomicReference implements b {
    public c(Runnable runnable) {
        super(runnable);
    }

    @Override // v0.a.j.b
    public final void f() {
        Object andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            ((Runnable) andSet).run();
        }
    }

    public String toString() {
        StringBuilder s = a.s("RunnableDisposable(disposed=");
        s.append(get() == null);
        s.append(", ");
        s.append(get());
        s.append(")");
        return s.toString();
    }
}
