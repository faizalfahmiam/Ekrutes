package n0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.b.r0;
import n0.q;
import n0.z.c.f;
import n0.z.c.i;

public abstract class x0 extends b1 {
    public static final a b = new a(null);

    public static final class a {
        public a(f fVar) {
        }

        public static x0 c(a aVar, Map map, boolean z, int i) {
            if ((i & 2) != 0) {
                z = false;
            }
            return new w0(map, z);
        }

        public final b1 a(d0 d0Var) {
            return b(d0Var.W0(), d0Var.V0());
        }

        public final b1 b(v0 v0Var, List<? extends y0> list) {
            if (v0Var == null) {
                i.f("typeConstructor");
                throw null;
            } else if (list != null) {
                List<r0> f = v0Var.f();
                i.b(f, "typeConstructor.parameters");
                r0 r0Var = (r0) n0.v.f.A(f);
                if (r0Var != null ? r0Var.V() : false) {
                    List<r0> f2 = v0Var.f();
                    i.b(f2, "typeConstructor.parameters");
                    ArrayList arrayList = new ArrayList(m0.k.a.a.A(f2, 10));
                    for (T t : f2) {
                        i.b(t, "it");
                        arrayList.add(t.l());
                    }
                    return c(this, n0.v.f.W(n0.v.f.d0(arrayList, list)), false, 2);
                }
                Object[] array = f.toArray(new r0[0]);
                if (array != null) {
                    r0[] r0VarArr = (r0[]) array;
                    Object[] array2 = list.toArray(new y0[0]);
                    if (array2 != null) {
                        return new a0(r0VarArr, (y0[]) array2, false);
                    }
                    throw new q("null cannot be cast to non-null type kotlin.Array<T>");
                }
                throw new q("null cannot be cast to non-null type kotlin.Array<T>");
            } else {
                i.f("arguments");
                throw null;
            }
        }
    }

    @Override // n0.a.a.a.u0.m.b1
    public y0 e(d0 d0Var) {
        return h(d0Var.W0());
    }

    public abstract y0 h(v0 v0Var);
}
