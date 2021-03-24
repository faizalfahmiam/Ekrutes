package p0.a.a.a.u0.d.b;

import java.util.List;
import java.util.Set;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.d.b.w.a;
import p0.a.a.a.u0.e.a0.b.g;
import p0.a.a.a.u0.e.a0.b.h;
import p0.a.a.a.u0.e.c;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.k.b.j;
import p0.a.a.a.u0.k.b.r;
import p0.v.f;
import p0.v.l;

public final class d {
    public static final Set<a.EnumC0159a> b = o0.k.a.a.J2(a.EnumC0159a.CLASS);
    public static final Set<a.EnumC0159a> c = f.M(a.EnumC0159a.FILE_FACADE, a.EnumC0159a.MULTIFILE_CLASS_PART);
    public static final p0.a.a.a.u0.e.a0.b.f d = new p0.a.a.a.u0.e.a0.b.f(1, 1, 2);
    public static final p0.a.a.a.u0.e.a0.b.f e = new p0.a.a.a.u0.e.a0.b.f(1, 1, 11);
    public static final p0.a.a.a.u0.e.a0.b.f f = new p0.a.a.a.u0.e.a0.b.f(1, 1, 13);
    public static final a g = new a(null);
    public j a;

    public static final class a {
        public a(p0.z.c.f fVar) {
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<List<? extends p0.a.a.a.u0.f.d>> {
        public static final b g = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public /* bridge */ /* synthetic */ List<? extends p0.a.a.a.u0.f.d> invoke() {
            return l.f;
        }
    }

    public final i a(y yVar, l lVar) {
        String[] strArr;
        p0.l<g, p0.a.a.a.u0.e.l> lVar2;
        if (yVar == null) {
            p0.z.c.i.f("descriptor");
            throw null;
        } else if (lVar != null) {
            String[] f2 = f(lVar, c);
            if (f2 == null || (strArr = lVar.a().e) == null) {
                return null;
            }
            try {
                lVar2 = h.g(f2, strArr);
            } catch (p0.a.a.a.u0.h.j e2) {
                throw new IllegalStateException("Could not read data from " + lVar.f(), e2);
            } catch (Throwable th) {
                j jVar = this.a;
                if (jVar == null) {
                    p0.z.c.i.g("components");
                    throw null;
                } else if (jVar.d.b() || lVar.a().b.b()) {
                    throw th;
                } else {
                    lVar2 = null;
                }
            }
            if (lVar2 == null) {
                return null;
            }
            A a2 = lVar2.f;
            B b2 = lVar2.g;
            g gVar = new g(lVar, b2, a2, c(lVar), d(lVar));
            p0.a.a.a.u0.e.a0.b.f fVar = lVar.a().b;
            j jVar2 = this.a;
            if (jVar2 != null) {
                return new p0.a.a.a.u0.k.b.g0.i(yVar, b2, a2, fVar, gVar, jVar2, b.g);
            }
            p0.z.c.i.g("components");
            throw null;
        } else {
            p0.z.c.i.f("kotlinClass");
            throw null;
        }
    }

    public final j b() {
        j jVar = this.a;
        if (jVar != null) {
            return jVar;
        }
        p0.z.c.i.g("components");
        throw null;
    }

    public final r<p0.a.a.a.u0.e.a0.b.f> c(l lVar) {
        j jVar = this.a;
        if (jVar == null) {
            p0.z.c.i.g("components");
            throw null;
        } else if (jVar.d.b() || lVar.a().b.b()) {
            return null;
        } else {
            return new r<>(lVar.a().b, p0.a.a.a.u0.e.a0.b.f.g, lVar.f(), lVar.c());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x005d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(p0.a.a.a.u0.d.b.l r7) {
        /*
        // Method dump skipped, instructions count: 103
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.b.d.d(p0.a.a.a.u0.d.b.l):boolean");
    }

    public final p0.a.a.a.u0.k.b.f e(l lVar) {
        String[] strArr;
        p0.l<g, c> lVar2;
        if (lVar != null) {
            String[] f2 = f(lVar, b);
            if (f2 == null || (strArr = lVar.a().e) == null) {
                return null;
            }
            try {
                lVar2 = h.f(f2, strArr);
            } catch (p0.a.a.a.u0.h.j e2) {
                throw new IllegalStateException("Could not read data from " + lVar.f(), e2);
            } catch (Throwable th) {
                j jVar = this.a;
                if (jVar == null) {
                    p0.z.c.i.g("components");
                    throw null;
                } else if (jVar.d.b() || lVar.a().b.b()) {
                    throw th;
                } else {
                    lVar2 = null;
                }
            }
            if (lVar2 != null) {
                return new p0.a.a.a.u0.k.b.f(lVar2.f, lVar2.g, lVar.a().b, new n(lVar, c(lVar), d(lVar)));
            }
            return null;
        }
        p0.z.c.i.f("kotlinClass");
        throw null;
    }

    public final String[] f(l lVar, Set<? extends a.EnumC0159a> set) {
        p0.a.a.a.u0.d.b.w.a a2 = lVar.a();
        String[] strArr = a2.c;
        if (strArr == null) {
            strArr = a2.d;
        }
        if (strArr == null || !set.contains(a2.a)) {
            return null;
        }
        return strArr;
    }
}
