package v0.a;

import java.util.Objects;
import v0.a.j.b;
import v0.a.l.a;
import v0.a.m.d.c;
import v0.a.m.e.b.k;

public abstract class d<T> implements e<T> {
    public final b a(v0.a.l.b<? super T> bVar, v0.a.l.b<? super Throwable> bVar2, a aVar, v0.a.l.b<? super b> bVar3) {
        Objects.requireNonNull(bVar, "onNext is null");
        Objects.requireNonNull(bVar2, "onError is null");
        c cVar = new c(bVar, bVar2, aVar, bVar3);
        b(cVar);
        return cVar;
    }

    public final void b(f<? super T> fVar) {
        Objects.requireNonNull(fVar, "observer is null");
        try {
            c(fVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            m0.k.a.a.U2(th);
            m0.k.a.a.l2(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void c(f<? super T> fVar);

    public final d<T> d(g gVar) {
        Objects.requireNonNull(gVar, "scheduler is null");
        return new k(this, gVar);
    }
}
