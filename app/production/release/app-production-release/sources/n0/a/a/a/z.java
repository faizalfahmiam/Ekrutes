package n0.a.a.a;

import java.lang.reflect.Field;
import n0.a.a.a.b0;
import n0.a.a.a.u0.b.f0;
import n0.a.i;
import n0.g;
import n0.h;
import n0.z.c.j;

public class z<T, R> extends b0<R> implements i<T, R> {
    public final k0<a<T, R>> n;
    public final g<Field> o;

    public static final class a<T, R> extends b0.b<R> implements i.a<T, R> {
        public final z<T, R> j;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.a.a.a.z<T, ? extends R> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(z<T, ? extends R> zVar) {
            if (zVar != 0) {
                this.j = zVar;
            } else {
                n0.z.c.i.f("property");
                throw null;
            }
        }

        @Override // n0.z.b.l
        public R i(T t) {
            return this.j.get(t);
        }

        @Override // n0.a.a.a.b0.a
        public b0 m() {
            return this.j;
        }
    }

    public static final class b extends j implements n0.z.b.a<a<T, ? extends R>> {
        public final /* synthetic */ z g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(z zVar) {
            super(0);
            this.g = zVar;
        }

        @Override // n0.z.b.a
        public Object invoke() {
            return new a(this.g);
        }
    }

    public static final class c extends j implements n0.z.b.a<Field> {
        public final /* synthetic */ z g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(z zVar) {
            super(0);
            this.g = zVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public Field invoke() {
            return this.g.l();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(m mVar, String str, String str2, Object obj) {
        super(mVar, str, str2, null, obj);
        if (mVar == null) {
            n0.z.c.i.f("container");
            throw null;
        } else if (str == null) {
            n0.z.c.i.f("name");
            throw null;
        } else if (str2 != null) {
            k0<a<T, R>> Z1 = m0.k.a.a.Z1(new b(this));
            n0.z.c.i.b(Z1, "ReflectProperties.lazy { Getter(this) }");
            this.n = Z1;
            this.o = m0.k.a.a.X1(h.PUBLICATION, new c(this));
        } else {
            n0.z.c.i.f("signature");
            throw null;
        }
    }

    public z(m mVar, f0 f0Var) {
        super(mVar, f0Var);
        k0<a<T, R>> Z1 = m0.k.a.a.Z1(new b(this));
        n0.z.c.i.b(Z1, "ReflectProperties.lazy { Getter(this) }");
        this.n = Z1;
        this.o = m0.k.a.a.X1(h.PUBLICATION, new c(this));
    }

    @Override // n0.a.i
    public R get(T t) {
        return q().e(t);
    }

    @Override // n0.z.b.l
    public R i(T t) {
        return get(t);
    }

    /* renamed from: o */
    public a<T, R> q() {
        a<T, R> a2 = this.n.a();
        n0.z.c.i.b(a2, "_getter()");
        return a2;
    }
}
