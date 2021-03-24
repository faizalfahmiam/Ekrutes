package p0.a.a.a.u0.d.b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.d.b.l;
import p0.a.a.a.u0.f.d;
import p0.z.c.i;

public final class b implements l.d {
    public final /* synthetic */ a a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ HashMap c;

    public final class a extends C0156b implements l.e {
        public a(o oVar) {
            super(oVar);
        }

        public l.a c(int i, p0.a.a.a.u0.f.a aVar, m0 m0Var) {
            o oVar = this.b;
            if (oVar != null) {
                o oVar2 = new o(oVar.a + '@' + i, null);
                List list = (List) b.this.b.get(oVar2);
                if (list == null) {
                    list = new ArrayList();
                    b.this.b.put(oVar2, list);
                }
                return a.k(b.this.a, aVar, m0Var, list);
            }
            i.f("signature");
            throw null;
        }
    }

    /* renamed from: p0.a.a.a.u0.d.b.b$b  reason: collision with other inner class name */
    public class C0156b implements l.c {
        public final ArrayList<A> a = new ArrayList<>();
        public final o b;

        public C0156b(o oVar) {
            this.b = oVar;
        }

        @Override // p0.a.a.a.u0.d.b.l.c
        public l.a a(p0.a.a.a.u0.f.a aVar, m0 m0Var) {
            return a.k(b.this.a, aVar, m0Var, this.a);
        }

        public void b() {
            if (!this.a.isEmpty()) {
                b.this.b.put(this.b, this.a);
            }
        }
    }

    public b(a aVar, HashMap hashMap, HashMap hashMap2) {
        this.a = aVar;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public l.c a(d dVar, String str, Object obj) {
        String j = dVar.j();
        i.b(j, "name.asString()");
        return new C0156b(new o(o0.b.a.a.a.L(j, '#', str), null));
    }

    public l.e b(d dVar, String str) {
        String j = dVar.j();
        i.b(j, "name.asString()");
        return new a(new o(o0.b.a.a.a.h(j, str), null));
    }
}
