package p0.a.a.a.u0.a;

import java.util.ServiceLoader;
import p0.a.a.a.u0.b.b1.b;
import p0.a.a.a.u0.b.b1.c;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.z;
import p0.g;
import p0.h;
import p0.v.f;
import p0.z.c.i;
import p0.z.c.j;

public interface a {
    public static final C0133a a = C0133a.b;

    /* renamed from: p0.a.a.a.u0.a.a$a  reason: collision with other inner class name */
    public static final class C0133a {
        public static final g a = o0.k.a.a.X1(h.PUBLICATION, C0134a.g);
        public static final /* synthetic */ C0133a b = new C0133a();

        /* renamed from: p0.a.a.a.u0.a.a$a$a  reason: collision with other inner class name */
        public static final class C0134a extends j implements p0.z.b.a<a> {
            public static final C0134a g = new C0134a();

            public C0134a() {
                super(0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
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

    z a(p0.a.a.a.u0.l.j jVar, w wVar, Iterable<? extends b> iterable, c cVar, p0.a.a.a.u0.b.b1.a aVar, boolean z);
}
