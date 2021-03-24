package p0.a.a.a.u0.d.a.b0.n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.c1.d0;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.d.a.d0.t;
import p0.a.a.a.u0.d.b.l;
import p0.a.a.a.u0.d.b.m;
import p0.a.a.a.u0.l.g;
import p0.a.j;
import p0.v.f;
import p0.z.c.p;
import p0.z.c.u;

public final class i extends d0 {
    public static final /* synthetic */ j[] q = {u.c(new p(u.a(i.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), u.c(new p(u.a(i.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};
    public final h k;
    public final g l;
    public final c m;
    public final g<List<p0.a.a.a.u0.f.b>> n;
    public final p0.a.a.a.u0.b.a1.h o;
    public final t p;

    public static final class a extends p0.z.c.j implements p0.z.b.a<Map<String, ? extends l>> {
        public final /* synthetic */ i g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(i iVar) {
            super(0);
            this.g = iVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Map<String, ? extends l> invoke() {
            i iVar = this.g;
            p0.a.a.a.u0.d.b.p pVar = iVar.k.c.l;
            String b = iVar.j.b();
            p0.z.c.i.b(b, "fqName.asString()");
            List<String> a = pVar.a(b);
            ArrayList arrayList = new ArrayList();
            for (T t : a) {
                p0.a.a.a.u0.j.v.b d = p0.a.a.a.u0.j.v.b.d(t);
                p0.z.c.i.b(d, "JvmClassName.byInternalName(partName)");
                p0.a.a.a.u0.f.a l = p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b(d.a.replace('/', '.')));
                p0.z.c.i.b(l, "ClassId.topLevel(JvmClas…velClassMaybeWithDollars)");
                l j0 = o0.k.a.a.j0(this.g.k.c.c, l);
                p0.l lVar = j0 != null ? new p0.l(t, j0) : null;
                if (lVar != null) {
                    arrayList.add(lVar);
                }
            }
            return f.W(arrayList);
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<HashMap<p0.a.a.a.u0.j.v.b, p0.a.a.a.u0.j.v.b>> {
        public final /* synthetic */ i g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(i iVar) {
            super(0);
            this.g = iVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public HashMap<p0.a.a.a.u0.j.v.b, p0.a.a.a.u0.j.v.b> invoke() {
            String a;
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, l> entry : this.g.v0().entrySet()) {
                p0.a.a.a.u0.j.v.b d = p0.a.a.a.u0.j.v.b.d(entry.getKey());
                p0.z.c.i.b(d, "JvmClassName.byInternalName(partInternalName)");
                p0.a.a.a.u0.d.b.w.a a2 = entry.getValue().a();
                int ordinal = a2.a.ordinal();
                if (ordinal == 2) {
                    hashMap.put(d, d);
                } else if (ordinal == 5 && (a = a2.a()) != null) {
                    p0.a.a.a.u0.j.v.b d2 = p0.a.a.a.u0.j.v.b.d(a);
                    p0.z.c.i.b(d2, "JvmClassName.byInternalN…: continue@kotlinClasses)");
                    hashMap.put(d, d2);
                }
            }
            return hashMap;
        }
    }

    public static final class c extends p0.z.c.j implements p0.z.b.a<List<? extends p0.a.a.a.u0.f.b>> {
        public final /* synthetic */ i g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(i iVar) {
            super(0);
            this.g = iVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends p0.a.a.a.u0.f.b> invoke() {
            Collection<t> o = this.g.p.o();
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(o, 10));
            Iterator<T> it = o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f());
            }
            return arrayList;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(h hVar, t tVar) {
        super(hVar.c.o, tVar.f());
        p0.a.a.a.u0.b.a1.h hVar2;
        if (hVar == null) {
            p0.z.c.i.f("outerContext");
            throw null;
        } else if (tVar != null) {
            this.p = tVar;
            h w = o0.k.a.a.w(hVar, this, null, 0, 6);
            this.k = w;
            this.l = w.c.a.a(new a(this));
            this.m = new c(w, tVar, this);
            this.n = w.c.a.f(new c(this), p0.v.l.f);
            if (w.c.q.b) {
                Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
                hVar2 = h.a.a;
            } else {
                hVar2 = o0.k.a.a.z2(w, tVar);
            }
            this.o = hVar2;
            w.c.a.a(new b(this));
        } else {
            p0.z.c.i.f("jPackage");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.a1.a, p0.a.a.a.u0.b.a1.b
    public p0.a.a.a.u0.b.a1.h r() {
        return this.o;
    }

    @Override // p0.a.a.a.u0.b.c1.d0, p0.a.a.a.u0.b.c1.m
    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Lazy Java package fragment: ");
        s.append(this.j);
        return s.toString();
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.c1.d0, p0.a.a.a.u0.b.n
    public m0 v() {
        return new m(this);
    }

    public final Map<String, l> v0() {
        return (Map) o0.k.a.a.b1(this.l, q[0]);
    }

    @Override // p0.a.a.a.u0.b.y
    public p0.a.a.a.u0.j.w.i y() {
        return this.m;
    }
}
