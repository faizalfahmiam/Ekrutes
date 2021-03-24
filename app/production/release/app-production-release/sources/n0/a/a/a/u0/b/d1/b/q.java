package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import m0.k.a.a;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.d.a.d0.a0;
import n0.a.a.a.u0.d.a.d0.g;
import n0.a.a.a.u0.d.a.d0.j;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.v.f;
import n0.v.l;
import n0.z.c.i;
import n0.z.c.w;

public final class q extends u implements f, a0, g {
    public final Class<?> a;

    public q(Class<?> cls) {
        this.a = cls;
    }

    @Override // n0.a.a.a.u0.d.a.d0.x
    public List<e0> A() {
        TypeVariable<Class<?>>[] typeParameters = this.a.getTypeParameters();
        i.b(typeParameters, "klass.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new e0(typeVariable));
        }
        return arrayList;
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public boolean C() {
        return this.a.isAnnotation();
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public boolean E() {
        return this.a.isInterface();
    }

    @Override // n0.a.a.a.u0.d.a.d0.r
    public boolean F() {
        return Modifier.isAbstract(v());
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public a0 G() {
        return null;
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public Collection I() {
        Class<?>[] declaredClasses = this.a.getDeclaredClasses();
        i.b(declaredClasses, "klass.declaredClasses");
        return n0.c0.q.j(n0.c0.q.h(n0.c0.q.d(a.q(declaredClasses), m.g), n.g));
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public Collection L() {
        Method[] declaredMethods = this.a.getDeclaredMethods();
        i.b(declaredMethods, "klass.declaredMethods");
        return n0.c0.q.j(n0.c0.q.g(n0.c0.q.c(a.q(declaredMethods), new o(this)), p.j));
    }

    @Override // n0.a.a.a.u0.b.d1.b.f
    public AnnotatedElement O() {
        return this.a;
    }

    @Override // n0.a.a.a.u0.d.a.d0.r
    public boolean R() {
        return Modifier.isStatic(v());
    }

    @Override // n0.a.a.a.u0.d.a.d0.s
    public d d() {
        d n = d.n(this.a.getSimpleName());
        i.b(n, "Name.identifier(klass.simpleName)");
        return n;
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public Collection<j> e() {
        Object obj = Object.class;
        if (i.a(this.a, obj)) {
            return l.f;
        }
        w wVar = new w(2);
        Object genericSuperclass = this.a.getGenericSuperclass();
        if (genericSuperclass != null) {
            obj = genericSuperclass;
        }
        wVar.a.add(obj);
        Type[] genericInterfaces = this.a.getGenericInterfaces();
        i.b(genericInterfaces, "klass.genericInterfaces");
        wVar.a(genericInterfaces);
        List<Type> B = f.B((Type[]) wVar.a.toArray(new Type[wVar.b()]));
        ArrayList arrayList = new ArrayList(a.A(B, 10));
        for (Type type : B) {
            arrayList.add(new s(type));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && i.a(this.a, ((q) obj).a);
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public b f() {
        b b = b.b(this.a).b();
        i.b(b, "klass.classId.asSingleFqName()");
        return b;
    }

    @Override // n0.a.a.a.u0.d.a.d0.r
    public z0 h() {
        return a.e1(this);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public n0.a.a.a.u0.d.a.d0.a k(b bVar) {
        if (bVar != null) {
            return a.f0(this, bVar);
        }
        i.f("fqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public g m() {
        Class<?> declaringClass = this.a.getDeclaringClass();
        if (declaringClass != null) {
            return new q(declaringClass);
        }
        return null;
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public Collection n() {
        Constructor<?>[] declaredConstructors = this.a.getDeclaredConstructors();
        i.b(declaredConstructors, "klass.declaredConstructors");
        return n0.c0.q.j(n0.c0.q.g(n0.c0.q.d(a.q(declaredConstructors), i.j), j.j));
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public boolean p() {
        return this.a.isEnum();
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public Collection r() {
        return a.q0(this);
    }

    @Override // n0.a.a.a.u0.d.a.d0.d
    public boolean s() {
        return false;
    }

    public String toString() {
        return q.class.getName() + ": " + this.a;
    }

    @Override // n0.a.a.a.u0.d.a.d0.g
    public Collection u() {
        Field[] declaredFields = this.a.getDeclaredFields();
        i.b(declaredFields, "klass.declaredFields");
        return n0.c0.q.j(n0.c0.q.g(n0.c0.q.d(a.q(declaredFields), k.j), l.j));
    }

    @Override // n0.a.a.a.u0.b.d1.b.a0
    public int v() {
        return this.a.getModifiers();
    }

    @Override // n0.a.a.a.u0.d.a.d0.r
    public boolean x() {
        return Modifier.isFinal(v());
    }
}
