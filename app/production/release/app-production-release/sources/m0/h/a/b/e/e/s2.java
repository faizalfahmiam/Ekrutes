package m0.h.a.b.e.e;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Objects;

public final class s2 extends WeakReference<Throwable> {
    public final int a;

    public s2(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        Objects.requireNonNull(th, "The referent cannot be null");
        this.a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == s2.class) {
            if (this == obj) {
                return true;
            }
            s2 s2Var = (s2) obj;
            return this.a == s2Var.a && get() == s2Var.get();
        }
    }

    public final int hashCode() {
        return this.a;
    }
}
