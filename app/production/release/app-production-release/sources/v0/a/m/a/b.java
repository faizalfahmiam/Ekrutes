package v0.a.m.a;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import m0.k.a.a;
import v0.a.k.c;

public enum b implements v0.a.j.b {
    DISPOSED;

    public static boolean j(AtomicReference<v0.a.j.b> atomicReference) {
        v0.a.j.b andSet;
        v0.a.j.b bVar = atomicReference.get();
        b bVar2 = DISPOSED;
        if (bVar == bVar2 || (andSet = atomicReference.getAndSet(bVar2)) == bVar2) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.f();
        return true;
    }

    public static boolean l(AtomicReference<v0.a.j.b> atomicReference, v0.a.j.b bVar) {
        Objects.requireNonNull(bVar, "d is null");
        if (atomicReference.compareAndSet(null, bVar)) {
            return true;
        }
        bVar.f();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        a.l2(new c("Disposable already set!"));
        return false;
    }

    public static boolean n(v0.a.j.b bVar, v0.a.j.b bVar2) {
        if (bVar2 == null) {
            a.l2(new NullPointerException("next is null"));
            return false;
        } else if (bVar == null) {
            return true;
        } else {
            bVar2.f();
            a.l2(new c("Disposable already set!"));
            return false;
        }
    }

    @Override // v0.a.j.b
    public void f() {
    }
}
