package n0.a.a.a.u0.i;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.g;
import n0.v.t;
import n0.z.c.i;

public interface b {

    public static final class a implements b {
        public static final a a = new a();

        @Override // n0.a.a.a.u0.i.b
        public String a(h hVar, c cVar) {
            if (hVar instanceof r0) {
                d d = ((r0) hVar).d();
                i.b(d, "classifier.name");
                return cVar.v(d, false);
            }
            n0.a.a.a.u0.f.c g = g.g(hVar);
            i.b(g, "DescriptorUtils.getFqName(classifier)");
            return cVar.u(g);
        }
    }

    /* renamed from: n0.a.a.a.u0.i.b$b  reason: collision with other inner class name */
    public static final class C0169b implements b {
        public static final C0169b a = new C0169b();

        @Override // n0.a.a.a.u0.i.b
        public String a(h hVar, c cVar) {
            boolean z;
            if (hVar instanceof r0) {
                d d = ((r0) hVar).d();
                i.b(d, "classifier.name");
                return cVar.v(d, false);
            }
            ArrayList arrayList = new ArrayList();
            h hVar2 = hVar;
            do {
                arrayList.add(hVar2.d());
                k c = hVar2.c();
                z = c instanceof e;
                hVar2 = c;
            } while (z);
            return m0.k.a.a.u2(new t(arrayList));
        }
    }

    public static final class c implements b {
        public static final c a = new c();

        @Override // n0.a.a.a.u0.i.b
        public String a(h hVar, c cVar) {
            return b(hVar);
        }

        public final String b(h hVar) {
            String str;
            d d = hVar.d();
            i.b(d, "descriptor.name");
            String t2 = m0.k.a.a.t2(d);
            if (hVar instanceof r0) {
                return t2;
            }
            k c = hVar.c();
            i.b(c, "descriptor.containingDeclaration");
            if (c instanceof e) {
                str = b((h) c);
            } else if (c instanceof y) {
                n0.a.a.a.u0.f.c i = ((y) c).f().i();
                i.b(i, "descriptor.fqName.toUnsafe()");
                List<d> g = i.g();
                i.b(g, "pathSegments()");
                str = m0.k.a.a.u2(g);
            } else {
                str = null;
            }
            return (str == null || !(i.a(str, BuildConfig.FLAVOR) ^ true)) ? t2 : m0.b.a.a.a.i(str, ".", t2);
        }
    }

    String a(h hVar, c cVar);
}
