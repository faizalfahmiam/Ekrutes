package p0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import o0.b.a.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.f;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.n;
import p0.a.a.a.u0.m.v0;

public class c0 extends j {
    public final f m;
    public final boolean n;
    public v o;
    public z0 p;
    public v0 q;
    public List<r0> r;
    public final Collection<d0> s;
    public final j t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0(k kVar, f fVar, boolean z, boolean z2, d dVar, m0 m0Var, j jVar) {
        super(jVar, kVar, dVar, m0Var, z2);
        if (dVar == null) {
            g0(2);
            throw null;
        } else if (jVar != null) {
            this.s = new ArrayList();
            this.t = jVar;
            this.m = fVar;
            this.n = z;
        } else {
            g0(4);
            throw null;
        }
    }

    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(format);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p0.a.a.a.u0.b.e
    public e A0() {
        return null;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean I0() {
        return false;
    }

    public void J0() {
        this.q = new n(this, this.r, this.s, this.t);
        Set<p0.a.a.a.u0.b.d> emptySet = Collections.emptySet();
        if (emptySet != null) {
            for (p0.a.a.a.u0.b.d dVar : emptySet) {
                ((i) dVar).a1(p());
            }
            return;
        }
        g0(13);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean L() {
        return false;
    }

    public void P0(List<r0> list) {
        if (this.r == null) {
            this.r = new ArrayList(list);
            return;
        }
        StringBuilder s2 = a.s("Type parameters are already set for ");
        s2.append(d());
        throw new IllegalStateException(s2.toString());
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean S0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.c1.w
    public i b0(p0.a.a.a.u0.m.l1.f fVar) {
        if (fVar != null) {
            return i.b.b;
        }
        g0(16);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public Collection<e> d0() {
        List emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        g0(19);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.u, p0.a.a.a.u0.b.o
    public z0 h() {
        z0 z0Var = this.p;
        if (z0Var != null) {
            return z0Var;
        }
        g0(10);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean j0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.i
    public boolean k0() {
        return this.n;
    }

    @Override // p0.a.a.a.u0.b.h
    public v0 l() {
        v0 v0Var = this.q;
        if (v0Var != null) {
            return v0Var;
        }
        g0(11);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.u
    public v m() {
        v vVar = this.o;
        if (vVar != null) {
            return vVar;
        }
        g0(7);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public Collection n() {
        Set emptySet = Collections.emptySet();
        if (emptySet != null) {
            return emptySet;
        }
        g0(13);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public f o() {
        f fVar = this.m;
        if (fVar != null) {
            return fVar;
        }
        g0(8);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.a1.a
    public h r() {
        Objects.requireNonNull(h.c);
        h hVar = h.a.a;
        if (hVar != null) {
            return hVar;
        }
        g0(5);
        throw null;
    }

    public String toString() {
        return m.b0(this);
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean u() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.e
    public p0.a.a.a.u0.b.d w0() {
        return null;
    }

    @Override // p0.a.a.a.u0.b.e
    public i x0() {
        return i.b.b;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.i
    public List<r0> z() {
        List<r0> list = this.r;
        if (list != null) {
            return list;
        }
        g0(15);
        throw null;
    }
}
