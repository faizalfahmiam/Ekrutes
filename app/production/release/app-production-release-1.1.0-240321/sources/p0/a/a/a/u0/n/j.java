package p0.a.a.a.u0.n;

import java.util.Arrays;
import java.util.List;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.s;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.n.d;
import p0.a.a.a.u0.n.g;
import p0.a.a.a.u0.n.l;
import p0.a.a.a.u0.n.m;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.i;

public final class j extends a {
    public static final List<d> a;
    public static final j b = new j();

    public static final class a extends p0.z.c.j implements l<s, String> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public String i(s sVar) {
            s sVar2 = sVar;
            if (sVar2 != null) {
                List<w0> j = sVar2.j();
                i.b(j, "valueParameters");
                w0 w0Var = (w0) f.A(j);
                boolean z = false;
                if (w0Var != null) {
                    if (!p0.a.a.a.u0.j.u.b.a(w0Var) && w0Var.P() == null) {
                        z = true;
                    }
                }
                j jVar = j.b;
                if (!z) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            }
            i.f("$receiver");
            throw null;
        }
    }

    public static final class b extends p0.z.c.j implements l<s, String> {
        public static final b g = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x006d, code lost:
            if (r6 != false) goto L_0x006f;
         */
        @Override // p0.z.b.l
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String i(p0.a.a.a.u0.b.s r6) {
            /*
            // Method dump skipped, instructions count: 123
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.n.j.b.i(java.lang.Object):java.lang.Object");
        }
    }

    public static final class c extends p0.z.c.j implements l<s, String> {
        public static final c g = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public String i(s sVar) {
            boolean z;
            s sVar2 = sVar;
            if (sVar2 != null) {
                i0 I = sVar2.I();
                if (I == null) {
                    I = sVar2.S();
                }
                j jVar = j.b;
                boolean z2 = false;
                if (I != null) {
                    d0 i = sVar2.i();
                    if (i != null) {
                        d0 b = I.b();
                        i.b(b, "receiver.type");
                        z = p0.a.a.a.u0.m.o1.c.T(i, b);
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    }
                }
                if (!z2) {
                    return "receiver must be a supertype of the return type";
                }
                return null;
            }
            i.f("$receiver");
            throw null;
        }
    }

    static {
        d[] dVarArr = new d[18];
        d dVar = k.i;
        g.b bVar = g.b.b;
        b[] bVarArr = {bVar, new m.a(1)};
        d.a aVar = d.a.g;
        dVarArr[0] = new d(dVar, bVarArr, aVar);
        dVarArr[1] = new d(k.j, new b[]{bVar, new m.a(2)}, a.g);
        p0.a.a.a.u0.f.d dVar2 = k.a;
        i iVar = i.a;
        f fVar = f.a;
        dVarArr[2] = new d(dVar2, new b[]{bVar, iVar, new m.a(2), fVar}, aVar);
        dVarArr[3] = new d(k.b, new b[]{bVar, iVar, new m.a(3), fVar}, aVar);
        dVarArr[4] = new d(k.c, new b[]{bVar, iVar, new m.b(2), fVar}, aVar);
        dVarArr[5] = new d(k.g, new b[]{bVar}, aVar);
        p0.a.a.a.u0.f.d dVar3 = k.f;
        m.d dVar4 = m.d.b;
        l.a aVar2 = l.a.d;
        dVarArr[6] = new d(dVar3, new b[]{bVar, dVar4, iVar, aVar2}, aVar);
        p0.a.a.a.u0.f.d dVar5 = k.h;
        m.c cVar = m.c.b;
        dVarArr[7] = new d(dVar5, new b[]{bVar, cVar}, aVar);
        dVarArr[8] = new d(k.k, new b[]{bVar, cVar}, aVar);
        dVarArr[9] = new d(k.l, new b[]{bVar, cVar, aVar2}, aVar);
        dVarArr[10] = new d(k.y, new b[]{bVar, dVar4, iVar}, aVar);
        dVarArr[11] = new d(k.d, new b[]{g.a.b}, b.g);
        dVarArr[12] = new d(k.e, new b[]{bVar, l.b.d, dVar4, iVar}, aVar);
        d.b bVar2 = d.b.g;
        dVarArr[13] = new d(k.G, new b[]{bVar, dVar4, iVar}, bVar2);
        dVarArr[14] = new d(k.F, new b[]{bVar, cVar}, bVar2);
        dVarArr[15] = new d(f.B(k.n, k.o), new b[]{bVar}, c.g);
        dVarArr[16] = new d(k.H, new b[]{bVar, l.c.d, dVar4, iVar}, bVar2);
        p0.d0.d dVar6 = k.m;
        b[] bVarArr2 = {bVar, cVar};
        e eVar = e.g;
        if (dVar6 == null) {
            i.f("regex");
            throw null;
        } else if (eVar != null) {
            dVarArr[17] = new d(null, dVar6, null, eVar, (b[]) Arrays.copyOf(bVarArr2, 2));
            a = f.B(dVarArr);
        } else {
            i.f("additionalChecks");
            throw null;
        }
    }

    public List<d> a() {
        return a;
    }
}
