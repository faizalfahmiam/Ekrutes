package n0.a.a.a.u0.b;

import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.l.g;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.v0;
import n0.a.j;
import n0.z.b.l;
import n0.z.c.p;
import n0.z.c.u;

public final class j0<T extends i> {
    public static final /* synthetic */ j[] e = {u.c(new p(u.a(j0.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    public static final a f = new a(null);
    public final g a;
    public final e b;
    public final l<f, T> c;
    public final f d;

    public static final class a {
        public a(n0.z.c.f fVar) {
        }

        public final <T extends i> j0<T> a(e eVar, n0.a.a.a.u0.l.j jVar, f fVar, l<? super f, ? extends T> lVar) {
            if (jVar == null) {
                n0.z.c.i.f("storageManager");
                throw null;
            } else if (fVar != null) {
                return new j0<>(eVar, jVar, lVar, fVar, null);
            } else {
                n0.z.c.i.f("kotlinTypeRefinerForOwnerModule");
                throw null;
            }
        }
    }

    public static final class b extends n0.z.c.j implements n0.z.b.a<T> {
        public final /* synthetic */ j0 g;
        public final /* synthetic */ f h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(j0 j0Var, f fVar) {
            super(0);
            this.g = j0Var;
            this.h = fVar;
        }

        @Override // n0.z.b.a
        public Object invoke() {
            return this.g.c.i(this.h);
        }
    }

    public j0(e eVar, n0.a.a.a.u0.l.j jVar, l lVar, f fVar, n0.z.c.f fVar2) {
        this.b = eVar;
        this.c = lVar;
        this.d = fVar;
        this.a = jVar.a(new k0(this));
    }

    public final T a(f fVar) {
        if (fVar == null) {
            n0.z.c.i.f("kotlinTypeRefiner");
            throw null;
        } else if (!fVar.c(n0.a.a.a.u0.j.u.b.k(this.b))) {
            return (T) ((i) m0.k.a.a.b1(this.a, e[0]));
        } else {
            v0 l = this.b.l();
            n0.z.c.i.b(l, "classDescriptor.typeConstructor");
            return !fVar.d(l) ? (T) ((i) m0.k.a.a.b1(this.a, e[0])) : (T) fVar.b(this.b, new b(this, fVar));
        }
    }
}
