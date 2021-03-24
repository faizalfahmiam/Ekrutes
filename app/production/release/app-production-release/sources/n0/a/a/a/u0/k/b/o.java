package n0.a.a.a.u0.k.b;

import java.util.List;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.e.m;
import n0.a.a.a.u0.e.p;
import n0.a.a.a.u0.e.z.d;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.k.b.g0.f;
import n0.z.b.l;
import n0.z.c.j;

public abstract class o extends n {
    public final d l;
    public final x m;
    public m n;
    public i o;
    public final n0.a.a.a.u0.e.z.a p;
    public final f q;

    public static final class a extends j implements l<n0.a.a.a.u0.f.a, m0> {
        public final /* synthetic */ o g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(o oVar) {
            super(1);
            this.g = oVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public m0 i(n0.a.a.a.u0.f.a aVar) {
            if (aVar != null) {
                f fVar = this.g.q;
                if (fVar != null) {
                    return fVar;
                }
                m0 m0Var = m0.a;
                n0.z.c.i.b(m0Var, "SourceElement.NO_SOURCE");
                return m0Var;
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements n0.z.b.a<List<? extends n0.a.a.a.u0.f.d>> {
        public final /* synthetic */ o g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(o oVar) {
            super(0);
            this.g = oVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x0035  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0013 A[SYNTHETIC] */
        @Override // n0.z.b.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.util.List<? extends n0.a.a.a.u0.f.d> invoke() {
            /*
                r5 = this;
                n0.a.a.a.u0.k.b.o r0 = r5.g
                n0.a.a.a.u0.k.b.x r0 = r0.m
                java.util.Map<n0.a.a.a.u0.f.a, n0.a.a.a.u0.e.c> r0 = r0.a
                java.util.Set r0 = r0.keySet()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Iterator r0 = r0.iterator()
            L_0x0013:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L_0x0039
                java.lang.Object r2 = r0.next()
                r3 = r2
                n0.a.a.a.u0.f.a r3 = (n0.a.a.a.u0.f.a) r3
                boolean r4 = r3.k()
                if (r4 != 0) goto L_0x0032
                n0.a.a.a.u0.k.b.h r4 = n0.a.a.a.u0.k.b.h.d
                java.util.Set<n0.a.a.a.u0.f.a> r4 = n0.a.a.a.u0.k.b.h.c
                boolean r3 = r4.contains(r3)
                if (r3 != 0) goto L_0x0032
                r3 = 1
                goto L_0x0033
            L_0x0032:
                r3 = 0
            L_0x0033:
                if (r3 == 0) goto L_0x0013
                r1.add(r2)
                goto L_0x0013
            L_0x0039:
                java.util.ArrayList r0 = new java.util.ArrayList
                r2 = 10
                int r2 = m0.k.a.a.A(r1, r2)
                r0.<init>(r2)
                java.util.Iterator r1 = r1.iterator()
            L_0x0048:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x005c
                java.lang.Object r2 = r1.next()
                n0.a.a.a.u0.f.a r2 = (n0.a.a.a.u0.f.a) r2
                n0.a.a.a.u0.f.d r2 = r2.j()
                r0.add(r2)
                goto L_0x0048
            L_0x005c:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.k.b.o.b.invoke():java.lang.Object");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(n0.a.a.a.u0.f.b bVar, n0.a.a.a.u0.l.j jVar, w wVar, m mVar, n0.a.a.a.u0.e.z.a aVar, f fVar) {
        super(bVar, jVar, wVar);
        if (bVar == null) {
            n0.z.c.i.f("fqName");
            throw null;
        } else if (jVar == null) {
            n0.z.c.i.f("storageManager");
            throw null;
        } else if (wVar == null) {
            n0.z.c.i.f("module");
            throw null;
        } else if (mVar == null) {
            n0.z.c.i.f("proto");
            throw null;
        } else if (aVar != null) {
            this.p = aVar;
            this.q = null;
            p pVar = mVar.i;
            n0.z.c.i.b(pVar, "proto.strings");
            n0.a.a.a.u0.e.o oVar = mVar.j;
            n0.z.c.i.b(oVar, "proto.qualifiedNames");
            d dVar = new d(pVar, oVar);
            this.l = dVar;
            this.m = new x(mVar, dVar, aVar, new a(this));
            this.n = mVar;
        } else {
            n0.z.c.i.f("metadataVersion");
            throw null;
        }
    }

    public void J0(j jVar) {
        m mVar = this.n;
        if (mVar != null) {
            this.n = null;
            n0.a.a.a.u0.e.l lVar = mVar.k;
            n0.z.c.i.b(lVar, "proto.`package`");
            this.o = new n0.a.a.a.u0.k.b.g0.i(this, lVar, this.l, this.p, this.q, jVar, new b(this));
            return;
        }
        throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
    }

    @Override // n0.a.a.a.u0.k.b.n
    public g v0() {
        return this.m;
    }

    @Override // n0.a.a.a.u0.b.y
    public i y() {
        i iVar = this.o;
        if (iVar != null) {
            return iVar;
        }
        n0.z.c.i.g("_memberScope");
        throw null;
    }
}
