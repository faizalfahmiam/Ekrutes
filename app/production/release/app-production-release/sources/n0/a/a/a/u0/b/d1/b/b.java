package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import n0.a.c;
import n0.c0.h;
import n0.v.f;
import n0.z.b.d;
import n0.z.b.e;
import n0.z.b.g;
import n0.z.b.k;
import n0.z.b.l;
import n0.z.b.m;
import n0.z.b.n;
import n0.z.b.o;
import n0.z.b.p;
import n0.z.b.q;
import n0.z.b.r;
import n0.z.b.s;
import n0.z.b.t;
import n0.z.b.v;
import n0.z.b.w;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;

public final class b {
    public static final List<c<? extends Object>> a;
    public static final Map<Class<? extends Object>, Class<? extends Object>> b;
    public static final Map<Class<? extends Object>, Class<? extends Object>> c;
    public static final Map<Class<? extends n0.c<?>>, Integer> d;

    public static final class a extends j implements l<ParameterizedType, ParameterizedType> {
        public static final a g = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public ParameterizedType i(ParameterizedType parameterizedType) {
            ParameterizedType parameterizedType2 = parameterizedType;
            ParameterizedType parameterizedType3 = null;
            if (parameterizedType2 != null) {
                Type ownerType = parameterizedType2.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    parameterizedType3 = ownerType;
                }
                return parameterizedType3;
            }
            i.f("it");
            throw null;
        }
    }

    /* renamed from: n0.a.a.a.u0.b.d1.b.b$b  reason: collision with other inner class name */
    public static final class C0130b extends j implements l<ParameterizedType, h<? extends Type>> {
        public static final C0130b g = new C0130b();

        public C0130b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public h<? extends Type> i(ParameterizedType parameterizedType) {
            ParameterizedType parameterizedType2 = parameterizedType;
            if (parameterizedType2 != null) {
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                i.b(actualTypeArguments, "it.actualTypeArguments");
                return m0.k.a.a.q(actualTypeArguments);
            }
            i.f("it");
            throw null;
        }
    }

    static {
        int i = 0;
        List<c<? extends Object>> B = f.B(u.a(Boolean.TYPE), u.a(Byte.TYPE), u.a(Character.TYPE), u.a(Double.TYPE), u.a(Float.TYPE), u.a(Integer.TYPE), u.a(Long.TYPE), u.a(Short.TYPE));
        a = B;
        ArrayList arrayList = new ArrayList(m0.k.a.a.A(B, 10));
        for (T t : B) {
            arrayList.add(new n0.l(m0.k.a.a.I0(t), m0.k.a.a.J0(t)));
        }
        b = f.W(arrayList);
        List<c<? extends Object>> list = a;
        ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(list, 10));
        for (T t2 : list) {
            arrayList2.add(new n0.l(m0.k.a.a.J0(t2), m0.k.a.a.I0(t2)));
        }
        c = f.W(arrayList2);
        List B2 = f.B(n0.z.b.a.class, l.class, p.class, q.class, r.class, s.class, t.class, n0.z.b.u.class, v.class, w.class, n0.z.b.b.class, n0.z.b.c.class, d.class, e.class, n0.z.b.f.class, g.class, n0.z.b.h.class, n0.z.b.i.class, n0.z.b.j.class, k.class, m.class, n.class, o.class);
        ArrayList arrayList3 = new ArrayList(m0.k.a.a.A(B2, 10));
        for (Object obj : B2) {
            int i2 = i + 1;
            if (i >= 0) {
                arrayList3.add(new n0.l((Class) obj, Integer.valueOf(i)));
                i = i2;
            } else {
                f.T();
                throw null;
            }
        }
        d = f.W(arrayList3);
    }

    public static final Class<?> a(Class<?> cls) {
        if (cls != null) {
            return Array.newInstance(cls, 0).getClass();
        }
        i.f("$this$createArrayType");
        throw null;
    }

    public static final n0.a.a.a.u0.f.a b(Class<?> cls) {
        n0.a.a.a.u0.f.a b2;
        if (cls == null) {
            i.f("$this$classId");
            throw null;
        } else if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        } else if (!cls.isArray()) {
            if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
                String simpleName = cls.getSimpleName();
                i.b(simpleName, "simpleName");
                if (!(simpleName.length() == 0)) {
                    Class<?> declaringClass = cls.getDeclaringClass();
                    if (declaringClass != null && (b2 = b(declaringClass)) != null) {
                        return b2.d(n0.a.a.a.u0.f.d.n(cls.getSimpleName()));
                    }
                    n0.a.a.a.u0.f.a l = n0.a.a.a.u0.f.a.l(new n0.a.a.a.u0.f.b(cls.getName()));
                    i.b(l, "ClassId.topLevel(FqName(name))");
                    return l;
                }
            }
            n0.a.a.a.u0.f.b bVar = new n0.a.a.a.u0.f.b(cls.getName());
            return new n0.a.a.a.u0.f.a(bVar.e(), n0.a.a.a.u0.f.b.j(bVar.f()), true);
        } else {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
    }

    public static final String c(Class<?> cls) {
        if (i.a(cls, Void.TYPE)) {
            return "V";
        }
        String name = a(cls).getName();
        i.b(name, "createArrayType().name");
        String substring = name.substring(1);
        i.b(substring, "(this as java.lang.String).substring(startIndex)");
        return n0.d0.g.v(substring, '.', '/', false, 4);
    }

    public static final List<Type> d(Type type) {
        if (type == null) {
            i.f("$this$parameterizedTypeArguments");
            throw null;
        } else if (!(type instanceof ParameterizedType)) {
            return n0.v.l.f;
        } else {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            if (parameterizedType.getOwnerType() != null) {
                return n0.c0.q.j(n0.c0.q.e(n0.a.a.a.u0.m.o1.c.C(type, a.g), C0130b.g));
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            i.b(actualTypeArguments, "actualTypeArguments");
            return m0.k.a.a.Y2(actualTypeArguments);
        }
    }

    public static final ClassLoader e(Class<?> cls) {
        if (cls != null) {
            ClassLoader classLoader = cls.getClassLoader();
            if (classLoader != null) {
                return classLoader;
            }
            ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
            i.b(systemClassLoader, "ClassLoader.getSystemClassLoader()");
            return systemClassLoader;
        }
        i.f("$this$safeClassLoader");
        throw null;
    }

    public static final Class<?> f(Class<?> cls) {
        if (cls != null) {
            return c.get(cls);
        }
        i.f("$this$wrapperByPrimitive");
        throw null;
    }
}
