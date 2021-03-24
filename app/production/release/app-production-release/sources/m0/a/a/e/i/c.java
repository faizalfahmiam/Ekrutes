package m0.a.a.e.i;

import b1.l;
import n0.t;
import n0.z.b.q;
import v0.a.l.b;

public final class c<T> implements b<Throwable> {
    public final /* synthetic */ q a;

    public c(q qVar) {
        this.a = qVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // v0.a.l.b
    public void a(Throwable th) {
        Throwable th2 = th;
        if (th2 instanceof l) {
            int i = ((l) th2).f;
            q qVar = this.a;
            if (qVar != null) {
                t tVar = (t) qVar.g(th2, Integer.valueOf(i), th2);
            }
        }
    }
}
