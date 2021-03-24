package n0.a.a.a.u0.a.p;

import n0.a.a.a.u0.b.b1.c;
import n0.a.a.a.u0.b.c1.b0;
import n0.a.a.a.u0.b.w;
import n0.a.j;
import n0.v.f;
import n0.z.c.i;
import n0.z.c.p;
import n0.z.c.u;

public final class g extends n0.a.a.a.u0.a.g {
    public static final /* synthetic */ j[] p = {u.c(new p(u.a(g.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsSettings;"))};
    public w m;
    public boolean n = true;
    public final n0.a.a.a.u0.l.g o;

    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK
    }

    public static final class b extends n0.z.c.j implements n0.z.b.a<k> {
        public final /* synthetic */ g g;
        public final /* synthetic */ n0.a.a.a.u0.l.j h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(g gVar, n0.a.a.a.u0.l.j jVar) {
            super(0);
            this.g = gVar;
            this.h = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public k invoke() {
            b0 b0Var = this.g.a;
            if (b0Var != null) {
                i.b(b0Var, "builtInsModule");
                return new k(b0Var, this.h, new h(this), new i(this));
            }
            n0.a.a.a.u0.a.g.a(6);
            throw null;
        }
    }

    public g(n0.a.a.a.u0.l.j jVar, a aVar) {
        super(jVar);
        this.o = ((n0.a.a.a.u0.l.b) jVar).a(new b(this, jVar));
        int ordinal = aVar.ordinal();
        if (ordinal == 1) {
            d(false);
        } else if (ordinal == 2) {
            d(true);
        }
    }

    public final k P() {
        return (k) m0.k.a.a.b1(this.o, p[0]);
    }

    @Override // n0.a.a.a.u0.a.g
    public n0.a.a.a.u0.b.b1.a e() {
        return P();
    }

    @Override // n0.a.a.a.u0.a.g
    public Iterable k() {
        Iterable<n0.a.a.a.u0.b.b1.b> k = super.k();
        i.b(k, "super.getClassDescriptorFactories()");
        n0.a.a.a.u0.l.j jVar = this.d;
        if (jVar != null) {
            i.b(jVar, "storageManager");
            b0 b0Var = this.a;
            if (b0Var != null) {
                i.b(b0Var, "builtInsModule");
                return f.H(k, new e(jVar, b0Var, null, 4));
            }
            n0.a.a.a.u0.a.g.a(6);
            throw null;
        }
        n0.a.a.a.u0.a.g.a(5);
        throw null;
    }

    @Override // n0.a.a.a.u0.a.g
    public c q() {
        return P();
    }
}
