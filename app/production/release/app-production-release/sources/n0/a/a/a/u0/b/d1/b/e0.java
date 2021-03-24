package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import n0.a.a.a.u0.d.a.d0.a;
import n0.a.a.a.u0.d.a.d0.w;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.v.f;
import n0.v.l;
import n0.z.c.i;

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

    @Override // n0.a.a.a.u0.b.d1.b.f
    public AnnotatedElement O() {
        TypeVariable<?> typeVariable = this.a;
        if (!(typeVariable instanceof AnnotatedElement)) {
            typeVariable = null;
        }
        return (AnnotatedElement) typeVariable;
    }

    @Override // n0.a.a.a.u0.d.a.d0.s
    public d d() {
        d n = d.n(this.a.getName());
        i.b(n, "Name.identifier(typeVariable.name)");
        return n;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e0) && i.a(this.a, ((e0) obj).a);
    }

    @Override // n0.a.a.a.u0.d.a.d0.w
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

    @Override // n0.a.a.a.u0.d.a.d0.d
    public a k(b bVar) {
        if (bVar != null) {
            return m0.k.a.a.f0(this, bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public Collection r() {
        return m0.k.a.a.q0(this);
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    public String toString() {
        return e0.class.getName() + ": " + this.a;
    }
}
