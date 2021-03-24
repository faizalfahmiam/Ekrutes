package p0.a.a.a.u0.j.s;

import java.util.Objects;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.m.a1;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.o1.c;
import p0.j;
import p0.z.c.f;
import p0.z.c.i;

public final class s extends g<a> {

    public static abstract class a {

        /* renamed from: p0.a.a.a.u0.j.s.s$a$a  reason: collision with other inner class name */
        public static final class C0186a extends a {
            public final d0 a;

            public C0186a(d0 d0Var) {
                super(null);
                this.a = d0Var;
            }

            public boolean equals(Object obj) {
                if (this != obj) {
                    return (obj instanceof C0186a) && i.a(this.a, ((C0186a) obj).a);
                }
                return true;
            }

            public int hashCode() {
                d0 d0Var = this.a;
                if (d0Var != null) {
                    return d0Var.hashCode();
                }
                return 0;
            }

            public String toString() {
                StringBuilder s = o0.b.a.a.a.s("LocalClass(type=");
                s.append(this.a);
                s.append(")");
                return s.toString();
            }
        }

        public static final class b extends a {
            public final f a;

            public b(f fVar) {
                super(null);
                this.a = fVar;
            }

            public boolean equals(Object obj) {
                if (this != obj) {
                    return (obj instanceof b) && i.a(this.a, ((b) obj).a);
                }
                return true;
            }

            public int hashCode() {
                f fVar = this.a;
                if (fVar != null) {
                    return fVar.hashCode();
                }
                return 0;
            }

            public String toString() {
                StringBuilder s = o0.b.a.a.a.s("NormalClass(value=");
                s.append(this.a);
                s.append(")");
                return s.toString();
            }
        }

        public a() {
        }

        public a(f fVar) {
        }
    }

    public s(p0.a.a.a.u0.f.a aVar, int i) {
        this(new f(aVar, i));
    }

    public s(f fVar) {
        super(new a.b(fVar));
    }

    public s(a aVar) {
        super(aVar);
    }

    @Override // p0.a.a.a.u0.j.s.g
    public d0 a(w wVar) {
        d0 d0Var;
        if (wVar != null) {
            Objects.requireNonNull(h.c);
            h hVar = h.a.a;
            g t = wVar.t();
            Objects.requireNonNull(t);
            e i = t.i(g.k.W.i());
            if (i != null) {
                i.b(i, "module.builtIns.kClass");
                T t2 = this.a;
                T t3 = t2;
                if (t3 instanceof a.C0186a) {
                    d0Var = t2.a;
                } else if (t3 instanceof a.b) {
                    f fVar = t2.a;
                    p0.a.a.a.u0.f.a aVar = fVar.a;
                    int i2 = fVar.b;
                    e h0 = o0.k.a.a.h0(wVar, aVar);
                    if (h0 != null) {
                        k0 p = h0.p();
                        i.b(p, "descriptor.defaultType");
                        d0 c0 = c.c0(p);
                        for (int i3 = 0; i3 < i2; i3++) {
                            c0 = wVar.t().h(j1.INVARIANT, c0);
                            i.b(c0, "module.builtIns.getArray…Variance.INVARIANT, type)");
                        }
                        d0Var = c0;
                    } else {
                        d0Var = p0.a.a.a.u0.m.w.d("Unresolved type: " + aVar + " (arrayDimensions=" + i2 + ')');
                        i.b(d0Var, "ErrorUtils.createErrorTy…sions=$arrayDimensions)\")");
                    }
                } else {
                    throw new j();
                }
                return e0.d(hVar, i, o0.k.a.a.c2(new a1(d0Var)));
            }
            g.a(19);
            throw null;
        }
        i.f("module");
        throw null;
    }
}
