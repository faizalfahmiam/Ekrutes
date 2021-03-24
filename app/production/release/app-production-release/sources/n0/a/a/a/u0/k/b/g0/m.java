package n0.a.a.a.u0.k.b.g0;

import java.util.List;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.c1.c;
import n0.a.a.a.u0.e.s;
import n0.a.a.a.u0.k.b.l;
import n0.a.a.a.u0.m.d0;
import n0.v.f;
import n0.z.c.i;
import n0.z.c.j;

public final class m extends c {
    public final a p;
    public final l q;
    public final s r;

    public static final class a extends j implements n0.z.b.a<List<? extends n0.a.a.a.u0.b.a1.c>> {
        public final /* synthetic */ m g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(m mVar) {
            super(0);
            this.g = mVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends n0.a.a.a.u0.b.a1.c> invoke() {
            m mVar = this.g;
            l lVar = mVar.q;
            return f.V(lVar.c.f.a(mVar.r, lVar.d));
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m(n0.a.a.a.u0.k.b.l r11, n0.a.a.a.u0.e.s r12, int r13) {
        /*
            r10 = this;
            if (r11 == 0) goto L_0x0052
            n0.a.a.a.u0.k.b.j r0 = r11.c
            n0.a.a.a.u0.l.j r2 = r0.b
            n0.a.a.a.u0.b.k r3 = r11.e
            n0.a.a.a.u0.e.z.c r0 = r11.d
            int r1 = r12.j
            n0.a.a.a.u0.f.d r4 = m0.k.a.a.P0(r0, r1)
            n0.a.a.a.u0.e.s$c r0 = r12.l
            java.lang.String r1 = "proto.variance"
            n0.z.c.i.b(r0, r1)
            int r0 = r0.ordinal()
            if (r0 == 0) goto L_0x002f
            r1 = 1
            if (r0 == r1) goto L_0x002c
            r1 = 2
            if (r0 != r1) goto L_0x0026
            n0.a.a.a.u0.m.j1 r0 = n0.a.a.a.u0.m.j1.INVARIANT
            goto L_0x0031
        L_0x0026:
            n0.j r11 = new n0.j
            r11.<init>()
            throw r11
        L_0x002c:
            n0.a.a.a.u0.m.j1 r0 = n0.a.a.a.u0.m.j1.OUT_VARIANCE
            goto L_0x0031
        L_0x002f:
            n0.a.a.a.u0.m.j1 r0 = n0.a.a.a.u0.m.j1.IN_VARIANCE
        L_0x0031:
            r5 = r0
            boolean r6 = r12.k
            n0.a.a.a.u0.b.m0 r8 = n0.a.a.a.u0.b.m0.a
            n0.a.a.a.u0.b.p0$a r9 = n0.a.a.a.u0.b.p0.a.a
            r1 = r10
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.q = r11
            r10.r = r12
            n0.a.a.a.u0.k.b.g0.a r12 = new n0.a.a.a.u0.k.b.g0.a
            n0.a.a.a.u0.k.b.j r11 = r11.c
            n0.a.a.a.u0.l.j r11 = r11.b
            n0.a.a.a.u0.k.b.g0.m$a r13 = new n0.a.a.a.u0.k.b.g0.m$a
            r13.<init>(r10)
            r12.<init>(r11, r13)
            r10.p = r12
            return
        L_0x0052:
            java.lang.String r11 = "c"
            n0.z.c.i.f(r11)
            r11 = 0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.k.b.g0.m.<init>(n0.a.a.a.u0.k.b.l, n0.a.a.a.u0.e.s, int):void");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x004c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // n0.a.a.a.u0.b.c1.g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<n0.a.a.a.u0.m.d0> J0() {
        /*
        // Method dump skipped, instructions count: 145
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.k.b.g0.m.J0():java.util.List");
    }

    @Override // n0.a.a.a.u0.b.a1.b, n0.a.a.a.u0.b.a1.a
    public h r() {
        return this.p;
    }

    @Override // n0.a.a.a.u0.b.c1.g
    public void v0(d0 d0Var) {
        if (d0Var != null) {
            throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
        }
        i.f("type");
        throw null;
    }
}
