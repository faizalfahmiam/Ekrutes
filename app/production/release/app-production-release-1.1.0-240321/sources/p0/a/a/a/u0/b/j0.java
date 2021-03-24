package p0.a.a.a.u0.b;

import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.l.g;
import p0.a.a.a.u0.m.l1.f;
import p0.a.a.a.u0.m.v0;
import p0.a.j;
import p0.z.b.l;
import p0.z.c.p;
import p0.z.c.u;

public final class j0<T extends i> {
    public static final /* synthetic */ j[] e = {u.c(new p(u.a(j0.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    public static final a f = new a(null);
    public final g a;
    public final e b;
    public final l<f, T> c;
    public final f d;

    public static final class a {
        public a(p0.z.c.f fVar) {
        }

        public final <T extends i> j0<T> a(e eVar, p0.a.a.a.u0.l.j jVar, f fVar, l<? super f, ? extends T> lVar) {
            if (jVar == null) {
                p0.z.c.i.f("storageManager");
                throw null;
            } else if (fVar != null) {
                return new j0<>(eVar, jVar, lVar, fVar, null);
            } else {
                p0.z.c.i.f("kotlinTypeRefinerForOwnerModule");
                throw null;
            }
        }
    }

    public static final class b extends p0.z.c.j implements p0.z.b.a<T> {
        public final /* synthetic */ j0 g;
        public final /* synthetic */ f h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(j0 j0Var, f fVar) {
            super(0);
            this.g = j0Var;
            this.h = fVar;
        }

        @Override // p0.z.b.a
        public Object invoke() {
            return this.g.c.i(this.h);
        }
    }

    public j0(e eVar, p0.a.a.a.u0.l.j jVar, l lVar, f fVar, p0.z.c.f fVar2) {
        this.b = eVar;
        this.c = lVar;
        this.d = fVar;
        this.a = jVar.a(new k0(this));
    }

    public final T a(f fVar) {
        if (fVar == null) {
            p0.z.c.i.f("kotlinTypeRefiner");
            throw null;
        } else if (!fVar.c(p0.a.a.a.u0.j.u.b.k(this.b))) {
            return (T) ((i) o0.k.a.a.b1(this.a, e[0]));
        } else {
            v0 l = this.b.l();
            p0.z.c.i.b(l, "classDescriptor.typeConstructor");
            return !fVar.d(l) ? (T) ((i) o0.k.a.a.b1(this.a, e[0])) : (T) fVar.b(this.b, new b(this, fVar));
        }
    }
}
