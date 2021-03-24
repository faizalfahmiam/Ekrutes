package p0.a.a.a.u0.a.p;

import p0.a.a.a.u0.b.b1.c;
import p0.a.a.a.u0.b.c1.b0;
import p0.a.a.a.u0.b.w;
import p0.a.j;
import p0.v.f;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public final class g extends p0.a.a.a.u0.a.g {
    public static final /* synthetic */ j[] p = {u.c(new p(u.a(g.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsSettings;"))};
    public w m;
    public boolean n = true;
    public final p0.a.a.a.u0.l.g o;

    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<k> {
        public final /* synthetic */ g g;
        public final /* synthetic */ p0.a.a.a.u0.l.j h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(g gVar, p0.a.a.a.u0.l.j jVar) {
            super(0);
            this.g = gVar;
            this.h = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public k invoke() {
            b0 b0Var = this.g.a;
            if (b0Var != null) {
                i.b(b0Var, "builtInsModule");
                return new k(b0Var, this.h, new h(this), new i(this));
            }
            p0.a.a.a.u0.a.g.a(6);
            throw null;
        }
    }

    public g(p0.a.a.a.u0.l.j jVar, a aVar) {
        super(jVar);
        this.o = ((p0.a.a.a.u0.l.b) jVar).a(new b(this, jVar));
        int ordinal = aVar.ordinal();
        if (ordinal == 1) {
            d(false);
        } else if (ordinal == 2) {
            d(true);
        }
    }

    public final k P() {
        return (k) o0.k.a.a.b1(this.o, p[0]);
    }

    @Override // p0.a.a.a.u0.a.g
    public p0.a.a.a.u0.b.b1.a e() {
        return P();
    }

    @Override // p0.a.a.a.u0.a.g
    public Iterable k() {
        Iterable<p0.a.a.a.u0.b.b1.b> k = super.k();
        i.b(k, "super.getClassDescriptorFactories()");
        p0.a.a.a.u0.l.j jVar = this.d;
        if (jVar != null) {
            i.b(jVar, "storageManager");
            b0 b0Var = this.a;
            if (b0Var != null) {
                i.b(b0Var, "builtInsModule");
                return f.H(k, new e(jVar, b0Var, null, 4));
            }
            p0.a.a.a.u0.a.g.a(6);
            throw null;
        }
        p0.a.a.a.u0.a.g.a(5);
        throw null;
    }

    @Override // p0.a.a.a.u0.a.g
    public c q() {
        return P();
    }
}
