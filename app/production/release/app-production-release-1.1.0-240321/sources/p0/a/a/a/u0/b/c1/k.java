package p0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import o0.b.a.a.a;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.d;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.f;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.b.v;
import p0.a.a.a.u0.b.y0;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.n;
import p0.a.a.a.u0.m.v0;

public class k extends j {
    public final v m;
    public final f n;
    public final v0 o;
    public i p;
    public Set<d> q;
    public d r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(p0.a.a.a.u0.b.k kVar, p0.a.a.a.u0.f.d dVar, v vVar, f fVar, Collection<d0> collection, m0 m0Var, boolean z, j jVar) {
        super(jVar, kVar, dVar, m0Var, z);
        if (kVar == null) {
            g0(0);
            throw null;
        } else if (dVar == null) {
            g0(1);
            throw null;
        } else if (collection == null) {
            g0(4);
            throw null;
        } else if (jVar != null) {
            this.m = vVar;
            this.n = fVar;
            this.o = new n(this, Collections.emptyList(), collection, jVar);
        } else {
            g0(6);
            throw null;
        }
    }

    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(format);
            case 12:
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

    public final void J0(i iVar, Set<d> set, d dVar) {
        if (set != null) {
            this.p = iVar;
            this.q = set;
            this.r = dVar;
            return;
        }
        g0(8);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean L() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean S0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.c1.w
    public i b0(p0.a.a.a.u0.m.l1.f fVar) {
        if (fVar != null) {
            i iVar = this.p;
            if (iVar != null) {
                return iVar;
            }
            g0(13);
            throw null;
        }
        g0(12);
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
        z0 z0Var = y0.e;
        if (z0Var != null) {
            return z0Var;
        }
        g0(17);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.u
    public boolean j0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.i
    public boolean k0() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.h
    public v0 l() {
        v0 v0Var = this.o;
        if (v0Var != null) {
            return v0Var;
        }
        g0(10);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.u
    public v m() {
        v vVar = this.m;
        if (vVar != null) {
            return vVar;
        }
        g0(16);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public Collection<d> n() {
        Set<d> set = this.q;
        if (set != null) {
            return set;
        }
        g0(11);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.e
    public f o() {
        f fVar = this.n;
        if (fVar != null) {
            return fVar;
        }
        g0(15);
        throw null;
    }

    @Override // p0.a.a.a.u0.b.a1.a
    public h r() {
        Objects.requireNonNull(h.c);
        h hVar = h.a.a;
        if (hVar != null) {
            return hVar;
        }
        g0(9);
        throw null;
    }

    public String toString() {
        StringBuilder s = a.s("class ");
        s.append(d());
        return s.toString();
    }

    @Override // p0.a.a.a.u0.b.e
    public boolean u() {
        return false;
    }

    @Override // p0.a.a.a.u0.b.e
    public d w0() {
        return this.r;
    }

    @Override // p0.a.a.a.u0.b.e
    public i x0() {
        return i.b.b;
    }

    @Override // p0.a.a.a.u0.b.e, p0.a.a.a.u0.b.i
    public List<r0> z() {
        List<r0> emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        g0(18);
        throw null;
    }
}
