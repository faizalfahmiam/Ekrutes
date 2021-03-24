package p0.a.a.a.u0.k.b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.e.q;
import p0.z.b.l;
import p0.z.c.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;

public final class e0 extends j implements l<Integer, e> {
    public final /* synthetic */ c0 g;
    public final /* synthetic */ q h;

    public static final /* synthetic */ class a extends h implements l<p0.a.a.a.u0.f.a, p0.a.a.a.u0.f.a> {
        public static final a j = new a();

        public a() {
            super(1);
        }

        @Override // p0.z.c.b, p0.a.b
        public final String d() {
            return "getOuterClassId";
        }

        @Override // p0.z.c.b
        public final p0.a.e f() {
            return u.a(p0.a.a.a.u0.f.a.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public p0.a.a.a.u0.f.a i(p0.a.a.a.u0.f.a aVar) {
            p0.a.a.a.u0.f.a aVar2 = aVar;
            if (aVar2 != null) {
                return aVar2.g();
            }
            i.f("p1");
            throw null;
        }

        @Override // p0.z.c.b
        public final String j() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }
    }

    public static final class b extends j implements l<q, q> {
        public final /* synthetic */ e0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(e0 e0Var) {
            super(1);
            this.g = e0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public q i(q qVar) {
            q qVar2 = qVar;
            if (qVar2 != null) {
                return o0.k.a.a.m2(qVar2, this.g.g.d.f);
            }
            i.f("it");
            throw null;
        }
    }

    public static final class c extends j implements l<q, Integer> {
        public static final c g = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Integer i(q qVar) {
            q qVar2 = qVar;
            if (qVar2 != null) {
                return Integer.valueOf(qVar2.i.size());
            }
            i.f("it");
            throw null;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e0(c0 c0Var, q qVar) {
        super(1);
        this.g = c0Var;
        this.h = qVar;
    }

    public final e a(int i) {
        p0.a.a.a.u0.f.a y02 = o0.k.a.a.y0(this.g.d.d, i);
        List<Integer> k = p0.c0.q.k(p0.c0.q.g(p0.a.a.a.u0.m.o1.c.C(this.h, new b(this)), c.g));
        Iterator it = p0.a.a.a.u0.m.o1.c.C(y02, a.j).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            it.next();
            i2++;
            if (i2 < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        while (true) {
            ArrayList arrayList = (ArrayList) k;
            if (arrayList.size() >= i2) {
                return this.g.d.c.l.a(y02, k);
            }
            arrayList.add(0);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public /* bridge */ /* synthetic */ e i(Integer num) {
        return a(num.intValue());
    }
}
