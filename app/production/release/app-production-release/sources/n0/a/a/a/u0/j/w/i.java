package n0.a.a.a.u0.j.w;

import java.util.Collection;
import java.util.Set;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.f.d;
import n0.v.n;
import n0.z.b.l;
import n0.z.c.j;

public interface i extends k {
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        /* renamed from: n0.a.a.a.u0.j.w.i$a$a  reason: collision with other inner class name */
        public static final class C0176a extends j implements l<d, Boolean> {
            public static final C0176a g = new C0176a();

            public C0176a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // n0.z.b.l
            public Boolean i(d dVar) {
                if (dVar != null) {
                    return Boolean.TRUE;
                }
                n0.z.c.i.f("it");
                throw null;
            }
        }
    }

    public static final class b extends j {
        public static final b b = new b();

        @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
        public Set<d> e() {
            return n.f;
        }

        @Override // n0.a.a.a.u0.j.w.i, n0.a.a.a.u0.j.w.j
        public Set<d> f() {
            return n.f;
        }
    }

    Collection<? extends l0> a(d dVar, n0.a.a.a.u0.c.a.b bVar);

    Collection<? extends f0> d(d dVar, n0.a.a.a.u0.c.a.b bVar);

    Set<d> e();

    Set<d> f();
}
