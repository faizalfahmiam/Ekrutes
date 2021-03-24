package p0.a.a.a.u0.b.c1;

import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.j.w.m;
import p0.a.a.a.u0.l.g;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.b1;
import p0.a.a.a.u0.m.d1;
import p0.a.a.a.u0.m.f1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.l1.f;

public abstract class b extends w {
    public final d f;
    public final g<k0> g;
    public final g<i> h;
    public final g<i0> i;

    public class a implements p0.z.b.a<k0> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public k0 invoke() {
            b bVar = b.this;
            return f1.n(bVar, bVar.F0(), new a(this));
        }
    }

    /* renamed from: p0.a.a.a.u0.b.c1.b$b  reason: collision with other inner class name */
    public class C0140b implements p0.z.b.a<i> {
        public C0140b() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public i invoke() {
            return new p0.a.a.a.u0.j.w.g(b.this.F0());
        }
    }

    public class c implements p0.z.b.a<i0> {
        public c() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public i0 invoke() {
            return new t(b.this);
        }
    }

    public b(j jVar, d dVar) {
        if (jVar == null) {
            g0(0);
            throw null;
        } else if (dVar != null) {
            this.f = dVar;
            this.g = jVar.a(new a());
            this.h = jVar.a(new C0140b());
            this.i = jVar.a(new c());
        } else {
            g0(1);
            throw null;
        }
    }

    public static /* synthetic */ void g0(int i2) {
        String str = (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5 || i2 == 8 || i2 == 11 || i2 == 13 || i2 == 15 || i2 == 16 || i2 == 18 || i2 == 19) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5 || i2 == 8 || i2 == 11 || i2 == 13 || i2 == 15 || i2 == 16 || i2 == 18 || i2 == 19) ? 2 : 3)];
        switch (i2) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 6:
            case 12:
                objArr[0] = "typeArguments";
                break;
            case 7:
            case 10:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 9:
            case 14:
                objArr[0] = "typeSubstitution";
                break;
            case 17:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i2 == 2) {
            objArr[1] = "getName";
        } else if (i2 == 3) {
            objArr[1] = "getOriginal";
        } else if (i2 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i2 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i2 == 8 || i2 == 11 || i2 == 13 || i2 == 15) {
            objArr[1] = "getMemberScope";
        } else if (i2 == 16) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i2 == 18) {
            objArr[1] = "substitute";
        } else if (i2 != 19) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i2) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 19:
                break;
            case 6:
            case 7:
            case 9:
            case 10:
            case 12:
            case 14:
                objArr[2] = "getMemberScope";
                break;
            case 17:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5 || i2 == 8 || i2 == 11 || i2 == 13 || i2 == 15 || i2 == 16 || i2 == 18 || i2 == 19) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    @Override // p0.a.a.a.u0.b.e
    public i B(b1 b1Var) {
        i Z = Z(b1Var, p0.a.a.a.u0.j.u.b.j(p0.a.a.a.u0.j.g.d(this)));
        if (Z != null) {
            return Z;
        }
        g0(15);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public i F0() {
        i b0 = b0(p0.a.a.a.u0.j.u.b.j(p0.a.a.a.u0.j.g.d(this)));
        if (b0 != null) {
            return b0;
        }
        g0(16);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public i0 U0() {
        i0 i0Var = (i0) this.i.invoke();
        if (i0Var != null) {
            return i0Var;
        }
        g0(5);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.c1.w
    public i Z(b1 b1Var, f fVar) {
        if (b1Var == null) {
            g0(9);
            throw null;
        } else if (fVar == null) {
            g0(10);
            throw null;
        } else if (b1Var.f()) {
            i b0 = b0(fVar);
            if (b0 != null) {
                return b0;
            }
            g0(11);
            throw null;
        } else {
            return new m(b0(fVar), d1.e(b1Var));
        }
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.c1.w, p0.a.a.a.u0.b.c1.w, p0.a.a.a.u0.b.k
    public e a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.c1.w, p0.a.a.a.u0.b.c1.w, p0.a.a.a.u0.b.k
    /* renamed from: a  reason: collision with other method in class */
    public h m2a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.h, p0.a.a.a.u0.b.c1.w, p0.a.a.a.u0.b.c1.w, p0.a.a.a.u0.b.k
    /* renamed from: a  reason: collision with other method in class */
    public k m3a() {
        return this;
    }

    @Override // p0.a.a.a.u0.b.k
    public d d() {
        d dVar = this.f;
        if (dVar != null) {
            return dVar;
        }
        g0(2);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.k
    public <R, D> R i0(p0.a.a.a.u0.b.m<R, D> mVar, D d) {
        return mVar.a(this, d);
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.h
    public k0 p() {
        k0 k0Var = (k0) this.g.invoke();
        if (k0Var != null) {
            return k0Var;
        }
        g0(19);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public i u0() {
        i iVar = (i) this.h.invoke();
        if (iVar != null) {
            return iVar;
        }
        g0(4);
        throw null;
    }

    /* renamed from: v0 */
    public e e(d1 d1Var) {
        if (d1Var != null) {
            return d1Var.h() ? this : new v(this, d1Var);
        }
        g0(17);
        throw null;
    }
}
