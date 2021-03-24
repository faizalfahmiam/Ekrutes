package p0.a.a.a.u0.b.d1.b;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import p0.a.a.a.u0.d.a.d0.a;
import p0.a.a.a.u0.d.a.d0.w;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.v.f;
import p0.v.l;
import p0.z.c.i;

public final class e0 extends u implements f, w {
    public final TypeVariable<?> a;

    public e0(TypeVariable<?> typeVariable) {
        if (typeVariable != null) {
            this.a = typeVariable;
        } else {
            i.f("typeVariable");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.b.d1.b.f
    public AnnotatedElement O() {
        TypeVariable<?> typeVariable = this.a;
        if (!(typeVariable instanceof AnnotatedElement)) {
            typeVariable = null;
        }
        return (AnnotatedElement) typeVariable;
    }

    @Override // p0.a.a.a.u0.d.a.d0.s
    public d d() {
        d n = d.n(this.a.getName());
        i.b(n, "Name.identifier(typeVariable.name)");
        return n;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e0) && i.a(this.a, ((e0) obj).a);
    }

    @Override // p0.a.a.a.u0.d.a.d0.w
    public Collection getUpperBounds() {
        Type[] bounds = this.a.getBounds();
        i.b(bounds, "typeVariable.bounds");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new s(type));
        }
        s sVar = (s) f.Q(arrayList);
        return i.a(sVar != null ? sVar.b : null, Object.class) ? l.f : arrayList;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public a k(b bVar) {
        if (bVar != null) {
            return o0.k.a.a.f0(this, bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public Collection r() {
        return o0.k.a.a.q0(this);
    }

    @Override // p0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    public String toString() {
        return e0.class.getName() + ": " + this.a;
    }
}
