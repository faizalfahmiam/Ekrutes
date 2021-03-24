package m0.d.a.l.u.d0;

import m0.d.a.l.m;
import m0.d.a.l.u.d0.i;
import m0.d.a.l.u.l;
import m0.d.a.l.u.w;
import m0.d.a.r.g;

public class h extends g<m, w<?>> implements i {
    public i.a d;

    public h(long j) {
        super(j);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.d.a.r.g
    public int b(w<?> wVar) {
        w<?> wVar2 = wVar;
        if (wVar2 == null) {
            return 1;
        }
        return wVar2.b();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // m0.d.a.r.g
    public void c(m mVar, w<?> wVar) {
        w<?> wVar2 = wVar;
        i.a aVar = this.d;
        if (aVar != null && wVar2 != null) {
            ((l) aVar).e.a(wVar2, true);
        }
    }
}
