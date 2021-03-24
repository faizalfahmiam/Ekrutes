package s0.a;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import o0.b.a.a.a;
import p0.t;
import p0.x.c;

public final class g extends e0<c0> {
    public final e<?> j;

    public g(c0 c0Var, e<?> eVar) {
        super(c0Var);
        this.j = eVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public /* bridge */ /* synthetic */ t i(Throwable th) {
        o(th);
        return t.a;
    }

    public void o(Throwable th) {
        e<?> eVar = this.j;
        J j2 = this.i;
        Objects.requireNonNull(eVar);
        CancellationException e = j2.e();
        boolean z = false;
        if (eVar.g == 0) {
            c<T> cVar = eVar.i;
            if (!(cVar instanceof s)) {
                cVar = null;
            }
            s sVar = (s) cVar;
            if (sVar != null) {
                z = sVar.l(e);
            }
        }
        if (!z) {
            eVar.j(e);
            eVar.k();
        }
    }

    @Override // s0.a.a.h
    public String toString() {
        StringBuilder s = a.s("ChildContinuation[");
        s.append(this.j);
        s.append(']');
        return s.toString();
    }
}
