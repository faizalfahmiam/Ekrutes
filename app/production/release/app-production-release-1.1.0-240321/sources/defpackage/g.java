package defpackage;

import p0.t;
import p0.z.b.l;
import x0.a.l.b;

/* renamed from: g  reason: default package */
/* compiled from: java-style lambda group */
public final class g<T> implements b<T> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public g(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // x0.a.l.b
    public final void a(T t) {
        int i = this.a;
        if (i == 0) {
            l lVar = (l) this.b;
            if (lVar != null) {
                t tVar = (t) lVar.i(t);
            }
        } else if (i == 1) {
            l lVar2 = (l) this.b;
            if (lVar2 != null) {
                t tVar2 = (t) lVar2.i(t);
            }
        } else {
            throw null;
        }
    }
}
