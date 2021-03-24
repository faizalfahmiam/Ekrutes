package p0.a.a.a.u0.k.b;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.e.s;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.v0;
import p0.a.a.a.u0.m.y0;
import p0.v.f;
import p0.v.m;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class c0 {
    public final l<Integer, e> a;
    public final l<Integer, h> b;
    public final Map<Integer, r0> c;
    public final l d;
    public final c0 e;
    public final String f;
    public final String g;
    public boolean h;

    public static final class a extends j implements l<q, List<? extends q.b>> {
        public final /* synthetic */ c0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(c0 c0Var) {
            super(1);
            this.g = c0Var;
        }

        /* renamed from: a */
        public final List<q.b> i(q qVar) {
            List<q.b> list = null;
            if (qVar != null) {
                List<q.b> list2 = qVar.i;
                i.b(list2, "argumentList");
                q m2 = o0.k.a.a.m2(qVar, this.g.d.f);
                if (m2 != null) {
                    list = i(m2);
                }
                if (list == null) {
                    list = p0.v.l.f;
                }
                return f.I(list2, list);
            }
            i.f("$this$collectAllArguments");
            throw null;
        }
    }

    public static final class b extends j implements p0.z.b.a<List<? extends c>> {
        public final /* synthetic */ c0 g;
        public final /* synthetic */ q h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(c0 c0Var, q qVar) {
            super(0);
            this.g = c0Var;
            this.h = qVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends c> invoke() {
            l lVar = this.g.d;
            return lVar.c.f.g(this.h, lVar.d);
        }
    }

    public c0(l lVar, c0 c0Var, List list, String str, String str2, boolean z, int i) {
        Map<Integer, r0> map;
        int i2 = 0;
        z = (i & 32) != 0 ? false : z;
        if (str != null) {
            this.d = lVar;
            this.e = c0Var;
            this.f = str;
            this.g = str2;
            this.h = z;
            this.a = lVar.c.b.h(new b0(this));
            this.b = lVar.c.b.h(new d0(this));
            if (list.isEmpty()) {
                map = m.f;
            } else {
                map = new LinkedHashMap<>();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    s sVar = (s) it.next();
                    map.put(Integer.valueOf(sVar.i), new p0.a.a.a.u0.k.b.g0.m(this.d, sVar, i2));
                    i2++;
                }
            }
            this.c = map;
            return;
        }
        i.f("debugName");
        throw null;
    }

    public final k0 a(int i) {
        if (o0.k.a.a.y0(this.d.d, i).c) {
            Objects.requireNonNull(this.d.c);
        }
        return null;
    }

    public final k0 b(d0 d0Var, d0 d0Var2) {
        g E = p0.a.a.a.u0.m.o1.c.E(d0Var);
        p0.a.a.a.u0.b.a1.h r = d0Var.r();
        d0 d2 = p0.a.a.a.u0.a.f.d(d0Var);
        List<y0> k = f.k(p0.a.a.a.u0.a.f.f(d0Var), 1);
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(k, 10));
        for (y0 y0Var : k) {
            arrayList.add(y0Var.b());
        }
        return p0.a.a.a.u0.a.f.a(E, r, d2, arrayList, null, d0Var2, true).a1(d0Var.X0());
    }

    public final List<r0> c() {
        return f.V(this.c.values());
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x031b  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0134  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.m.k0 d(p0.a.a.a.u0.e.q r14) {
        /*
        // Method dump skipped, instructions count: 882
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.k.b.c0.d(p0.a.a.a.u0.e.q):p0.a.a.a.u0.m.k0");
    }

    public final d0 e(q qVar) {
        q qVar2;
        if (qVar != null) {
            boolean z = false;
            if (!((qVar.h & 2) == 2)) {
                return d(qVar);
            }
            String a2 = this.d.d.a(qVar.k);
            k0 d2 = d(qVar);
            p0.a.a.a.u0.e.z.e eVar = this.d.f;
            if (eVar != null) {
                if (qVar.t()) {
                    qVar2 = qVar.l;
                } else {
                    if ((qVar.h & 8) == 8) {
                        z = true;
                    }
                    qVar2 = z ? eVar.a(qVar.m) : null;
                }
                if (qVar2 != null) {
                    return this.d.c.j.a(qVar, a2, d2, d(qVar2));
                }
                i.e();
                throw null;
            }
            i.f("typeTable");
            throw null;
        }
        i.f("proto");
        throw null;
    }

    public final v0 f(int i) {
        v0 l;
        r0 r0Var = this.c.get(Integer.valueOf(i));
        if (r0Var != null && (l = r0Var.l()) != null) {
            return l;
        }
        c0 c0Var = this.e;
        if (c0Var != null) {
            return c0Var.f(i);
        }
        return null;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f);
        if (this.e == null) {
            str = BuildConfig.FLAVOR;
        } else {
            StringBuilder s = o0.b.a.a.a.s(". Child of ");
            s.append(this.e.f);
            str = s.toString();
        }
        sb.append(str);
        return sb.toString();
    }
}
