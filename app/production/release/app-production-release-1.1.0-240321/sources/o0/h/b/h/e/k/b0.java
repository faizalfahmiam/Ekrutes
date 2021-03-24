package o0.h.b.h.e.k;

import java.util.List;
import java.util.concurrent.Executor;
import o0.h.a.b.b.p.d;
import o0.h.a.b.h.g;
import o0.h.a.b.h.h;
import o0.h.b.h.e.q.b;
import o0.h.b.h.e.q.c.c;
import o0.h.b.h.e.s.i.b;

public class b0 implements g<b, Void> {
    public final /* synthetic */ List a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Executor c;
    public final /* synthetic */ c0 d;

    public b0(c0 c0Var, List list, boolean z, Executor executor) {
        this.d = c0Var;
        this.a = list;
        this.b = z;
        this.c = executor;
    }

    /* Return type fixed from 'o0.h.a.b.h.h' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.h.a.b.h.g
    public h<Void> a(b bVar) {
        b bVar2 = bVar;
        o0.h.b.h.e.b bVar3 = o0.h.b.h.e.b.a;
        if (bVar2 == null) {
            bVar3.f("Received null app settings, cannot send reports during app startup.");
        } else {
            for (c cVar : this.a) {
                if (cVar.b() == c.a.JAVA) {
                    t.c(bVar2.e, cVar.g());
                }
            }
            t.a(t.this);
            o0.h.b.h.e.q.b a2 = ((d0) t.this.j).a(bVar2);
            List list = this.a;
            boolean z = this.b;
            float f = this.d.g.b;
            synchronized (a2) {
                if (a2.g != null) {
                    bVar3.b("Report upload has already been started.");
                } else {
                    Thread thread = new Thread(new b.d(list, z, f), "Crashlytics Report Uploader");
                    a2.g = thread;
                    thread.start();
                }
            }
            t.this.s.a(this.c, n0.f(bVar2));
            t.this.w.b(null);
        }
        return d.d(null);
    }
}
