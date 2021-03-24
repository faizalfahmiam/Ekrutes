package n0.a.a.a.u0.a;

import java.util.ServiceLoader;
import n0.a.a.a.u0.b.b1.b;
import n0.a.a.a.u0.b.b1.c;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.z;
import n0.g;
import n0.h;
import n0.v.f;
import n0.z.c.i;
import n0.z.c.j;

public interface a {
    public static final C0119a a = C0119a.b;

    /* renamed from: n0.a.a.a.u0.a.a$a  reason: collision with other inner class name */
    public static final class C0119a {
        public static final g a = m0.k.a.a.X1(h.PUBLICATION, C0120a.g);
        public static final /* synthetic */ C0119a b = new C0119a();

        /* renamed from: n0.a.a.a.u0.a.a$a$a  reason: collision with other inner class name */
        public static final class C0120a extends j implements n0.z.b.a<a> {
            public static final C0120a g = new C0120a();

            public C0120a() {
                super(0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // n0.z.b.a
            public a invoke() {
                ServiceLoader load = ServiceLoader.load(a.class, a.class.getClassLoader());
                i.b(load, "implementations");
                a aVar = (a) f.p(load);
                if (aVar != null) {
                    return aVar;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
        }
    }

    z a(n0.a.a.a.u0.l.j jVar, w wVar, Iterable<? extends b> iterable, c cVar, n0.a.a.a.u0.b.b1.a aVar, boolean z);
}
