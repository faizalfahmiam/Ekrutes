package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;
import o0.k.a.a;
import p0.a.a.a.u0.b.z0;
import p0.a.a.a.u0.d.a.d0.g;
import p0.a.a.a.u0.d.a.d0.p;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.f.f;
import p0.q;
import p0.z.c.i;

public abstract class y extends u implements f, a0, p {
    @Override // p0.a.a.a.u0.d.a.d0.r
    public boolean F() {
        return Modifier.isAbstract(v());
    }

    @Override // p0.a.a.a.u0.d.a.d0.p
    public g N() {
        Class<?> declaringClass = q().getDeclaringClass();
        i.b(declaringClass, "member.declaringClass");
        return new q(declaringClass);
    }

    @Override // p0.a.a.a.u0.b.d1.b.f
    public AnnotatedElement O() {
        Member q = q();
        if (q != null) {
            return (AnnotatedElement) q;
        }
        throw new q("null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
    }

    @Override // p0.a.a.a.u0.d.a.d0.r
    public boolean R() {
        return Modifier.isStatic(v());
    }

    @Override // p0.a.a.a.u0.d.a.d0.s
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

    @Override // p0.a.a.a.u0.d.a.d0.r
    public z0 h() {
        return a.e1(this);
    }

    public int hashCode() {
        return q().hashCode();
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public p0.a.a.a.u0.d.a.d0.a k(b bVar) {
        if (bVar != null) {
            return a.f0(this, bVar);
        }
        i.f("fqName");
        throw null;
    }

    public abstract Member q();

    @Override // p0.a.a.a.u0.d.a.d0.d
    public Collection r() {
        return a.q0(this);
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<p0.a.a.a.u0.d.a.d0.y> t(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.b.d1.b.y.t(java.lang.reflect.Type[], java.lang.annotation.Annotation[][], boolean):java.util.List");
    }

    public String toString() {
        return getClass().getName() + ": " + q();
    }

    @Override // p0.a.a.a.u0.b.d1.b.a0
    public int v() {
        return q().getModifiers();
    }

    @Override // p0.a.a.a.u0.d.a.d0.r
    public boolean x() {
        return Modifier.isFinal(v());
    }
}
