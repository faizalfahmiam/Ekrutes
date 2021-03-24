package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;
import m0.k.a.a;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.d.a.d0.p;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.f.f;
import n0.q;
import n0.z.c.i;

public abstract class y extends u implements f, a0, p {
    @Override // n0.a.a.a.u0.d.a.d0.r
    public boolean F() {
        return Modifier.isAbstract(v());
    }

    @Override // n0.a.a.a.u0.d.a.d0.p
    public g N() {
        Class<?> declaringClass = q().getDeclaringClass();
        i.b(declaringClass, "member.declaringClass");
        return new q(declaringClass);
    }

    @Override // n0.a.a.a.u0.b.d1.b.f
    public AnnotatedElement O() {
        Member q = q();
        if (q != null) {
            return (AnnotatedElement) q;
        }
        throw new q("null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
    }

    @Override // n0.a.a.a.u0.d.a.d0.r
    public boolean R() {
        return Modifier.isStatic(v());
    }

    @Override // n0.a.a.a.u0.d.a.d0.s
    public d d() {
        String name = q().getName();
        if (name != null) {
            return d.n(name);
        }
        d dVar = f.a;
        i.b(dVar, "SpecialNames.NO_NAME_PROVIDED");
        return dVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && i.a(q(), ((y) obj).q());
    }

    @Override // n0.a.a.a.u0.d.a.d0.r
    public z0 h() {
        return a.e1(this);
    }

    public int hashCode() {
        return q().hashCode();
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public n0.a.a.a.u0.d.a.d0.a k(b bVar) {
        if (bVar != null) {
            return a.f0(this, bVar);
        }
        i.f("fqName");
        throw null;
    }

    public abstract Member q();

    @Override // n0.a.a.a.u0.d.a.d0.d
    public Collection r() {
        return a.q0(this);
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<n0.a.a.a.u0.d.a.d0.y> t(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.b.d1.b.y.t(java.lang.reflect.Type[], java.lang.annotation.Annotation[][], boolean):java.util.List");
    }

    public String toString() {
        return getClass().getName() + ": " + q();
    }

    @Override // n0.a.a.a.u0.b.d1.b.a0
    public int v() {
        return q().getModifiers();
    }

    @Override // n0.a.a.a.u0.d.a.d0.r
    public boolean x() {
        return Modifier.isFinal(v());
    }
}
