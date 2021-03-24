package p0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.n;
import p0.a.a.a.u0.b.p0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.v0;
import p0.a.a.a.u0.m.w;

public abstract class g extends n implements r0 {
    public final j1 j;
    public final boolean k;
    public final int l;
    public final p0.a.a.a.u0.l.g<v0> m;
    public final p0.a.a.a.u0.l.g<k0> n;
    public final j o;

    public class a implements p0.z.b.a<v0> {
        public final /* synthetic */ j f;
        public final /* synthetic */ p0 g;

        public a(j jVar, p0 p0Var) {
            this.f = jVar;
            this.g = p0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public v0 invoke() {
            return new c(g.this, this.f, this.g);
        }
    }

    public class b implements p0.z.b.a<k0> {
        public final /* synthetic */ j f;
        public final /* synthetic */ d g;

        public b(j jVar, d dVar) {
            this.f = jVar;
            this.g = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public k0 invoke() {
            Objects.requireNonNull(h.c);
            return e0.f(h.a.a, g.this.l(), Collections.emptyList(), false, new p0.a.a.a.u0.j.w.h(this.f.a(new h(this))));
        }
    }

    public class c extends p0.a.a.a.u0.m.h {
        public final p0 b;
        public final /* synthetic */ g c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(g gVar, j jVar, p0 p0Var) {
            super(jVar);
            if (jVar != null) {
                this.c = gVar;
                this.b = p0Var;
                return;
            }
            n(0);
            throw null;
        }

        public static /* synthetic */ void n(int i) {
            String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 1 || i == 2 || i == 3 || i == 4 || i == 5) ? 2 : 3)];
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i == 2) {
                objArr[1] = "getParameters";
            } else if (i == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i != 5) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "getSupertypeLoopChecker";
            }
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String format = String.format(str, objArr);
            if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        @Override // p0.a.a.a.u0.m.v0
        public boolean b() {
            return true;
        }

        @Override // p0.a.a.a.u0.m.h, p0.a.a.a.u0.m.v0
        public p0.a.a.a.u0.b.h d() {
            g gVar = this.c;
            if (gVar != null) {
                return gVar;
            }
            n(3);
            throw null;
        }

        @Override // p0.a.a.a.u0.m.v0
        public List<r0> f() {
            List<r0> emptyList = Collections.emptyList();
            if (emptyList != null) {
                return emptyList;
            }
            n(2);
            throw null;
        }

        @Override // p0.a.a.a.u0.m.h
        public Collection<d0> h() {
            List<d0> J0 = this.c.J0();
            if (J0 != null) {
                return J0;
            }
            n(1);
            throw null;
        }

        @Override // p0.a.a.a.u0.m.h
        public d0 i() {
            return w.d("Cyclic upper bounds");
        }

        @Override // p0.a.a.a.u0.m.h
        public p0 k() {
            p0 p0Var = this.b;
            if (p0Var != null) {
                return p0Var;
            }
            n(5);
            throw null;
        }

        @Override // p0.a.a.a.u0.m.h
        public void m(d0 d0Var) {
            this.c.v0(d0Var);
        }

        @Override // p0.a.a.a.u0.m.v0
        public p0.a.a.a.u0.a.g t() {
            p0.a.a.a.u0.a.g f = p0.a.a.a.u0.j.u.b.f(this.c);
            if (f != null) {
                return f;
            }
            n(4);
            throw null;
        }

        public String toString() {
            return this.c.d().f;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(j jVar, k kVar, h hVar, d dVar, j1 j1Var, boolean z, int i, m0 m0Var, p0 p0Var) {
        super(kVar, hVar, dVar, m0Var);
        if (jVar == null) {
            Z(0);
            throw null;
        } else if (kVar == null) {
            Z(1);
            throw null;
        } else if (hVar == null) {
            Z(2);
            throw null;
        } else if (dVar == null) {
            Z(3);
            throw null;
        } else if (j1Var == null) {
            Z(4);
            throw null;
        } else if (m0Var == null) {
            Z(5);
            throw null;
        } else if (p0Var != null) {
            this.j = j1Var;
            this.k = z;
            this.l = i;
            this.m = jVar.a(new a(jVar, p0Var));
            this.n = jVar.a(new b(jVar, dVar));
            this.o = jVar;
        } else {
            Z(6);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
                objArr[1] = "getStorageManager";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public abstract List<d0> J0();

    @Override // p0.a.a.a.u0.b.r0
    public j K() {
        j jVar = this.o;
        if (jVar != null) {
            return jVar;
        }
        Z(12);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.r0
    public boolean V() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.r0
    public boolean W() {
        return this.k;
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.r0, p0.a.a.a.u0.b.c1.m
    public p0.a.a.a.u0.b.h a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.r0, p0.a.a.a.u0.b.c1.m
    /* renamed from: a  reason: collision with other method in class */
    public k m6a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.c1.n, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.k, p0.a.a.a.u0.b.r0, p0.a.a.a.u0.b.c1.m
    /* renamed from: a  reason: collision with other method in class */
    public r0 m7a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.c1.n
    public n g0() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.r0
    public List<d0> getUpperBounds() {
        List<d0> l2 = ((c) l()).e();
        if (l2 != null) {
            return l2;
        }
        Z(8);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        return mVar.l(this, d);
    }

    @Override // p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.r0
    public final v0 l() {
        v0 v0Var = (v0) this.m.invoke();
        if (v0Var != null) {
            return v0Var;
        }
        Z(9);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.r0
    public j1 l0() {
        j1 j1Var = this.j;
        if (j1Var != null) {
            return j1Var;
        }
        Z(7);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.h
    public k0 p() {
        k0 k0Var = (k0) this.n.invoke();
        if (k0Var != null) {
            return k0Var;
        }
        Z(10);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.r0
    public int s() {
        return this.l;
    }

    public abstract void v0(d0 d0Var);
}
