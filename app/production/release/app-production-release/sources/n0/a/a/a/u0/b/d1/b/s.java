package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import m0.b.a.a.a;
import n0.a.a.a.u0.d.a.d0.i;
import n0.a.a.a.u0.d.a.d0.j;
import n0.a.a.a.u0.f.b;
import n0.q;
import n0.v.l;

public final class s extends d0 implements j {
    public final i a;
    public final Type b;

    public s(Type type) {
        i iVar;
        if (type != null) {
            this.b = type;
            if (type instanceof Class) {
                iVar = new q((Class) type);
            } else if (type instanceof TypeVariable) {
                iVar = new e0((TypeVariable) type);
            } else if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType != null) {
                    iVar = new q((Class) rawType);
                } else {
                    throw new q("null cannot be cast to non-null type java.lang.Class<*>");
                }
            } else {
                StringBuilder s = a.s("Not a classifier type (");
                s.append(type.getClass());
                s.append("): ");
                s.append(type);
                throw new IllegalStateException(s.toString());
            }
            this.a = iVar;
            return;
        }
        n0.z.c.i.f("reflectType");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.d0.j
    public boolean P() {
        Type type = this.b;
        if (!(type instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
        n0.z.c.i.b(typeParameters, "getTypeParameters()");
        return (typeParameters.length == 0) ^ true;
    }

    @Override // n0.a.a.a.u0.d.a.d0.j
    public String Q() {
        StringBuilder s = a.s("Type not found: ");
        s.append(this.b);
        throw new UnsupportedOperationException(s.toString());
    }

    @Override // n0.a.a.a.u0.b.d1.b.d0
    public Type S() {
        return this.b;
    }

    @Override // n0.a.a.a.u0.d.a.d0.j
    public i a() {
        return this.a;
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public n0.a.a.a.u0.d.a.d0.a k(b bVar) {
        if (bVar != null) {
            return null;
        }
        n0.z.c.i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public Collection<n0.a.a.a.u0.d.a.d0.a> r() {
        return l.f;
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [n0.a.a.a.u0.b.d1.b.h] */
    /* JADX WARN: Type inference failed for: r3v4, types: [n0.a.a.a.u0.b.d1.b.s] */
    /* JADX WARN: Type inference failed for: r3v5, types: [n0.a.a.a.u0.b.d1.b.g0] */
    /* JADX WARNING: Unknown variable types count: 3 */
    @Override // n0.a.a.a.u0.d.a.d0.j
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<n0.a.a.a.u0.d.a.d0.v> w() {
        /*
        // Method dump skipped, instructions count: 106
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.b.d1.b.s.w():java.util.List");
    }

    @Override // n0.a.a.a.u0.d.a.d0.j
    public String z() {
        return this.b.toString();
    }
}
