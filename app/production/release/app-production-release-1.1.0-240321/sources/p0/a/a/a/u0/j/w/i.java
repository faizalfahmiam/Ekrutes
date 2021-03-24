package p0.a.a.a.u0.j.w;

import java.util.Collection;
import java.util.Set;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.l0;
import p0.a.a.a.u0.f.d;
import p0.v.n;
import p0.z.b.l;
import p0.z.c.j;

public interface i extends k {
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        /* renamed from: p0.a.a.a.u0.j.w.i$a$a  reason: collision with other inner class name */
        public static final class C0190a extends j implements l<d, Boolean> {
            public static final C0190a g = new C0190a();

            public C0190a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public Boolean i(d dVar) {
                if (dVar != null) {
                    return Boolean.TRUE;
                }
                p0.z.c.i.f("it");
                throw null;
            }
        }
    }

    public static final class b extends j {
        public static final b b = new b();

        @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
        public Set<d> e() {
            return n.f;
        }

        @Override // p0.a.a.a.u0.j.w.j, p0.a.a.a.u0.j.w.i
        public Set<d> f() {
            return n.f;
        }
    }

    Collection<? extends l0> a(d dVar, p0.a.a.a.u0.c.a.b bVar);

    Collection<? extends f0> d(d dVar, p0.a.a.a.u0.c.a.b bVar);

    Set<d> e();

    Set<d> f();
}
