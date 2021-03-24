package p0.a.a.a.u0.b.d1.a;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;
import p0.a.a.a.u0.a.g;
import p0.a.a.a.u0.b.d1.b.b;
import p0.a.a.a.u0.d.b.l;
import p0.a.a.a.u0.f.a;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.s.f;
import p0.q;
import p0.z.c.i;

public final class c {
    public static final f a(Class<?> cls) {
        f fVar;
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
            i.b(cls, "currentClass.componentType");
        }
        if (!cls.isPrimitive()) {
            a b = b.b(cls);
            p0.a.a.a.u0.a.p.c cVar = p0.a.a.a.u0.a.p.c.m;
            p0.a.a.a.u0.f.b b2 = b.b();
            i.b(b2, "javaClassId.asSingleFqName()");
            a j = cVar.j(b2);
            if (j != null) {
                b = j;
            }
            return new f(b, i);
        } else if (i.a(cls, Void.TYPE)) {
            a l = a.l(g.k.d.i());
            i.b(l, "ClassId.topLevel(KotlinB…s.FQ_NAMES.unit.toSafe())");
            return new f(l, i);
        } else {
            p0.a.a.a.u0.j.v.c j2 = p0.a.a.a.u0.j.v.c.j(cls.getName());
            i.b(j2, "JvmPrimitiveType.get(currentClass.name)");
            p0.a.a.a.u0.a.i n = j2.n();
            i.b(n, "JvmPrimitiveType.get(cur…Class.name).primitiveType");
            if (i > 0) {
                p0.a.a.a.u0.f.b bVar = n.i;
                if (bVar == null) {
                    bVar = g.f.c(n.g);
                    n.i = bVar;
                }
                i.b(a.l(bVar), "ClassId.topLevel(primitiveType.arrayTypeFqName)");
                int i2 = i - 1;
                return fVar;
            }
            p0.a.a.a.u0.f.b bVar2 = n.h;
            if (bVar2 == null) {
                bVar2 = g.f.c(n.f);
                n.h = bVar2;
            }
            a l2 = a.l(bVar2);
            i.b(l2, "ClassId.topLevel(primitiveType.typeFqName)");
            fVar = new f(l2, i);
            return fVar;
        }
    }

    public static final void b(l.c cVar, Annotation annotation) {
        Class H0 = o0.k.a.a.H0(o0.k.a.a.o0(annotation));
        l.a a = cVar.a(b.b(H0), new b(annotation));
        if (a != null) {
            c(a, annotation, H0);
        }
    }

    public static final void c(l.a aVar, Annotation annotation, Class<?> cls) {
        Method[] declaredMethods = cls.getDeclaredMethods();
        for (Method method : declaredMethods) {
            try {
                Object invoke = method.invoke(annotation, new Object[0]);
                if (invoke != null) {
                    i.b(method, "method");
                    d n = d.n(method.getName());
                    i.b(n, "Name.identifier(method.name)");
                    Class<?> cls2 = invoke.getClass();
                    if (i.a(cls2, Class.class)) {
                        aVar.b(n, a((Class) invoke));
                    } else if (g.a.contains(cls2)) {
                        aVar.d(n, invoke);
                    } else {
                        List<p0.a.c<? extends Object>> list = b.a;
                        if (cls2 == null) {
                            i.f("$this$isEnumClassOrSpecializedEnumEntryClass");
                            throw null;
                        } else if (Enum.class.isAssignableFrom(cls2)) {
                            if (!cls2.isEnum()) {
                                cls2 = cls2.getEnclosingClass();
                            }
                            i.b(cls2, "(if (clazz.isEnum) clazz…lse clazz.enclosingClass)");
                            a b = b.b(cls2);
                            d n2 = d.n(((Enum) invoke).name());
                            i.b(n2, "Name.identifier((value as Enum<*>).name)");
                            aVar.e(n, b, n2);
                        } else if (Annotation.class.isAssignableFrom(cls2)) {
                            Class<?>[] interfaces = cls2.getInterfaces();
                            i.b(interfaces, "clazz.interfaces");
                            Class cls3 = (Class) o0.k.a.a.L2(interfaces);
                            i.b(cls3, "annotationClass");
                            l.a c = aVar.c(n, b.b(cls3));
                            if (c != null) {
                                c(c, (Annotation) invoke, cls3);
                            }
                        } else if (cls2.isArray()) {
                            l.b f = aVar.f(n);
                            if (f != null) {
                                Class<?> componentType = cls2.getComponentType();
                                i.b(componentType, "componentType");
                                if (componentType.isEnum()) {
                                    a b2 = b.b(componentType);
                                    Object[] objArr = (Object[]) invoke;
                                    for (Object obj : objArr) {
                                        if (obj != null) {
                                            d n3 = d.n(((Enum) obj).name());
                                            i.b(n3, "Name.identifier((element as Enum<*>).name)");
                                            f.d(b2, n3);
                                        } else {
                                            throw new q("null cannot be cast to non-null type kotlin.Enum<*>");
                                        }
                                    }
                                } else {
                                    Object[] objArr2 = (Object[]) invoke;
                                    if (i.a(componentType, Class.class)) {
                                        for (Object obj2 : objArr2) {
                                            if (obj2 != null) {
                                                f.b(a((Class) obj2));
                                            } else {
                                                throw new q("null cannot be cast to non-null type java.lang.Class<*>");
                                            }
                                        }
                                    } else {
                                        for (Object obj3 : objArr2) {
                                            f.c(obj3);
                                        }
                                    }
                                }
                                f.a();
                            } else {
                                continue;
                            }
                        } else {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + cls2 + "): " + invoke);
                        }
                    }
                } else {
                    i.e();
                    throw null;
                }
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }
}
