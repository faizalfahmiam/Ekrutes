package n0.a.a.a;

import n0.a.a.a.b0;
import n0.a.a.a.u0.b.f0;
import n0.a.g;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class s<T, R> extends z<T, R> implements g<T, R> {
    public final k0<a<T, R>> p;

    public static final class a<T, R> extends b0.c<R> implements Object<T, R>, p {
        public final s<T, R> j;

        public a(s<T, R> sVar) {
            if (sVar != null) {
                this.j = sVar;
            } else {
                i.f("property");
                throw null;
            }
        }

        @Override // n0.z.b.p
        public Object h(Object obj, Object obj2) {
            a<T, R> a = this.j.p.a();
            i.b(a, "_setter()");
            a.e(obj, obj2);
            return t.a;
        }

        @Override // n0.a.a.a.b0.a
        public b0 m() {
            return this.j;
        }
    }

    public static final class b extends j implements n0.z.b.a<a<T, R>> {
        public final /* synthetic */ s g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(s sVar) {
            super(0);
            this.g = sVar;
        }

        @Override // n0.z.b.a
        public Object invoke() {
            return new a(this.g);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(m mVar, String str, String str2, Object obj) {
        super(mVar, str, str2, obj);
        if (mVar == null) {
            i.f("container");
            throw null;
        } else if (str == null) {
            i.f("name");
            throw null;
        } else if (str2 != null) {
            k0<a<T, R>> Z1 = m0.k.a.a.Z1(new b(this));
            i.b(Z1, "ReflectProperties.lazy { Setter(this) }");
            this.p = Z1;
        } else {
            i.f("signature");
            throw null;
        }
    }

    public s(m mVar, f0 f0Var) {
        super(mVar, f0Var);
        k0<a<T, R>> Z1 = m0.k.a.a.Z1(new b(this));
        i.b(Z1, "ReflectProperties.lazy { Setter(this) }");
        this.p = Z1;
    }
}
