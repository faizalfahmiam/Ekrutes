package x0.a.m.a;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import o0.k.a.a;
import x0.a.k.c;

public enum b implements x0.a.j.b {
    DISPOSED;

    public static boolean j(AtomicReference<x0.a.j.b> atomicReference) {
        x0.a.j.b andSet;
        x0.a.j.b bVar = atomicReference.get();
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

    public static boolean l(AtomicReference<x0.a.j.b> atomicReference, x0.a.j.b bVar) {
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

    public static boolean n(x0.a.j.b bVar, x0.a.j.b bVar2) {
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

    @Override // x0.a.j.b
    public void f() {
    }
}
