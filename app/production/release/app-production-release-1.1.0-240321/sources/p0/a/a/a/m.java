package p0.a.a.a;

import com.karumi.dexter.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import p0.a.a.a.u0.b.c1.o;
import p0.a.a.a.u0.b.c1.q0;
import p0.a.a.a.u0.b.d1.a.i;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.s;
import p0.a.j;
import p0.d0.d;
import p0.d0.g;
import p0.q;
import p0.t;
import p0.z.c.p;
import p0.z.c.u;

public abstract class m implements p0.z.c.c {
    public static final Class<?> a = Class.forName("p0.z.c.f");
    public static final d b = new d("<v#(\\d+)>");
    public static final m c = null;

    public abstract class a {
        public static final /* synthetic */ j[] c = {u.c(new p(u.a(a.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};
        public final j0 a = o0.k.a.a.b2(new C0129a(this));

        /* renamed from: p0.a.a.a.m$a$a  reason: collision with other inner class name */
        public static final class C0129a extends p0.z.c.j implements p0.z.b.a<i> {
            public final /* synthetic */ a g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0129a(a aVar) {
                super(0);
                this.g = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public i invoke() {
                return i0.a(m.this.c());
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }
    }

    public enum b {
        DECLARED,
        INHERITED
    }

    public static final class c extends o<f<?>, t> {
        public final /* synthetic */ m a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(m mVar) {
            this.a = mVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [p0.a.a.a.u0.b.s, java.lang.Object] */
        @Override // p0.a.a.a.u0.b.c1.o, p0.a.a.a.u0.b.m
        public f<?> c(s sVar, t tVar) {
            t tVar2 = tVar;
            if (sVar == null) {
                p0.z.c.i.f("descriptor");
                throw null;
            } else if (tVar2 != null) {
                return new b(this.a, sVar);
            } else {
                p0.z.c.i.f("data");
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.b.m
        public Object e(p0.a.a.a.u0.b.j jVar, Object obj) {
            if (((t) obj) != null) {
                throw new IllegalStateException("No constructors should appear in this scope: " + jVar);
            }
            p0.z.c.i.f("data");
            throw null;
        }

        @Override // p0.a.a.a.u0.b.m
        public Object i(f0 f0Var, Object obj) {
            if (((t) obj) != null) {
                m mVar = this.a;
                Objects.requireNonNull(mVar);
                p0.a.a.a.u0.b.c1.f0 f0Var2 = (p0.a.a.a.u0.b.c1.f0) f0Var;
                int i = 0;
                int i2 = f0Var2.x != null ? 1 : 0;
                if (f0Var2.y != null) {
                    i = 1;
                }
                int i3 = i2 + i;
                if (((q0) f0Var).k) {
                    if (i3 == 0) {
                        return new q(mVar, f0Var);
                    }
                    if (i3 == 1) {
                        return new s(mVar, f0Var);
                    }
                    if (i3 == 2) {
                        return new t(mVar, f0Var);
                    }
                } else if (i3 == 0) {
                    return new w(mVar, f0Var);
                } else {
                    if (i3 == 1) {
                        return new z(mVar, f0Var);
                    }
                    if (i3 == 2) {
                        return new a0(mVar, f0Var);
                    }
                }
                throw new h0("Unsupported property: " + f0Var);
            }
            p0.z.c.i.f("data");
            throw null;
        }
    }

    public final void d(List<Class<?>> list, String str, boolean z) {
        List<Class<?>> l = l(str);
        list.addAll(l);
        int size = ((((ArrayList) l).size() + 32) - 1) / 32;
        for (int i = 0; i < size; i++) {
            Class<?> cls = Integer.TYPE;
            p0.z.c.i.b(cls, "Integer.TYPE");
            list.add(cls);
        }
        Class cls2 = z ? a : Object.class;
        p0.z.c.i.b(cls2, "if (isConstructor) DEFAU…RKER else Any::class.java");
        list.add(cls2);
    }

    public final Method e(String str, String str2) {
        Method n;
        if (str == null) {
            p0.z.c.i.f("name");
            throw null;
        } else if (str2 == null) {
            p0.z.c.i.f("desc");
            throw null;
        } else if (p0.z.c.i.a(str, "<init>")) {
            return null;
        } else {
            Object[] array = l(str2).toArray(new Class[0]);
            if (array != null) {
                Class<?>[] clsArr = (Class[]) array;
                Class<?> m = m(str2);
                Method n2 = n(j(), str, clsArr, m, false);
                if (n2 != null) {
                    return n2;
                }
                if (!j().isInterface() || (n = n(Object.class, str, clsArr, m, false)) == null) {
                    return null;
                }
                return n;
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }

    public abstract Collection<p0.a.a.a.u0.b.j> f();

    public abstract Collection<s> g(p0.a.a.a.u0.f.d dVar);

    public abstract f0 h(int i);

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0016 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Collection<p0.a.a.a.f<?>> i(p0.a.a.a.u0.j.w.i r9, p0.a.a.a.m.b r10) {
        /*
        // Method dump skipped, instructions count: 109
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.m.i(p0.a.a.a.u0.j.w.i, p0.a.a.a.m$b):java.util.Collection");
    }

    public Class<?> j() {
        Class<?> f = p0.a.a.a.u0.b.d1.b.b.f(c());
        return f != null ? f : c();
    }

    public abstract Collection<f0> k(p0.a.a.a.u0.f.d dVar);

    public final List<Class<?>> l(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (str.charAt(i) != ')') {
            int i2 = i;
            while (str.charAt(i2) == '[') {
                i2++;
            }
            char charAt = str.charAt(i2);
            if (!g.b("VZCBSIFJD", charAt, false, 2)) {
                if (charAt == 'L') {
                    i2 = g.k(str, ';', i, false, 4);
                } else {
                    throw new h0(o0.b.a.a.a.h("Unknown type prefix in the method signature: ", str));
                }
            }
            int i3 = i2 + 1;
            arrayList.add(o(str, i, i3));
            i = i3;
        }
        return arrayList;
    }

    public final Class<?> m(String str) {
        return o(str, g.k(str, ')', 0, false, 6) + 1, str.length());
    }

    public final Method n(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z) {
        Method n;
        if (z) {
            clsArr[0] = cls;
        }
        Method q = q(cls, str, clsArr, cls2);
        if (q != null) {
            return q;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (!(superclass == null || (n = n(superclass, str, clsArr, cls2, z)) == null)) {
            return n;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        for (Class<?> cls3 : interfaces) {
            p0.z.c.i.b(cls3, "superInterface");
            Method n2 = n(cls3, str, clsArr, cls2, z);
            if (n2 != null) {
                return n2;
            }
            if (z) {
                ClassLoader classLoader = cls3.getClassLoader();
                p0.z.c.i.b(classLoader, "superInterface.classLoader");
                Class<?> c3 = o0.k.a.a.c3(classLoader, cls3.getName() + "$DefaultImpls");
                if (c3 != null) {
                    clsArr[0] = cls3;
                    Method q2 = q(c3, str, clsArr, cls2);
                    if (q2 != null) {
                        return q2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public final Class<?> o(String str, int i, int i2) {
        String str2;
        Class<?> cls;
        char charAt = str.charAt(i);
        if (charAt == 'F') {
            return Float.TYPE;
        }
        if (charAt == 'L') {
            ClassLoader e = p0.a.a.a.u0.b.d1.b.b.e(c());
            String substring = str.substring(i + 1, i2 - 1);
            p0.z.c.i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            cls = e.loadClass(g.v(substring, '/', '.', false, 4));
            str2 = "jClass.safeClassLoader.l…d - 1).replace('/', '.'))";
        } else if (charAt == 'S') {
            return Short.TYPE;
        } else {
            if (charAt == 'V') {
                cls = Void.TYPE;
                str2 = "Void.TYPE";
            } else if (charAt == 'I') {
                return Integer.TYPE;
            } else {
                if (charAt == 'J') {
                    return Long.TYPE;
                }
                if (charAt == 'Z') {
                    return Boolean.TYPE;
                }
                if (charAt == '[') {
                    return p0.a.a.a.u0.b.d1.b.b.a(o(str, i + 1, i2));
                }
                switch (charAt) {
                    case R.styleable.AppCompatTheme_editTextBackground:
                        return Byte.TYPE;
                    case R.styleable.AppCompatTheme_editTextColor:
                        return Character.TYPE;
                    case R.styleable.AppCompatTheme_editTextStyle:
                        return Double.TYPE;
                    default:
                        throw new h0(o0.b.a.a.a.h("Unknown type prefix in the method signature: ", str));
                }
            }
        }
        p0.z.c.i.b(cls, str2);
        return cls;
    }

    public final Constructor<?> p(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Object[] array = list.toArray(new Class[0]);
            if (array != null) {
                Class[] clsArr = (Class[]) array;
                return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d A[LOOP:0: B:6:0x0029->B:21:0x005d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.reflect.Method q(java.lang.Class<?> r7, java.lang.String r8, java.lang.Class<?>[] r9, java.lang.Class<?> r10) {
        /*
            r6 = this;
            r0 = 0
            int r1 = r9.length     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r9, r1)     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.Class[] r1 = (java.lang.Class[]) r1     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.reflect.Method r1 = r7.getDeclaredMethod(r8, r1)     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.String r2 = "result"
            p0.z.c.i.b(r1, r2)     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.Class r2 = r1.getReturnType()     // Catch:{ NoSuchMethodException -> 0x0060 }
            boolean r2 = p0.z.c.i.a(r2, r10)     // Catch:{ NoSuchMethodException -> 0x0060 }
            if (r2 == 0) goto L_0x001d
            r0 = r1
            goto L_0x0060
        L_0x001d:
            java.lang.reflect.Method[] r7 = r7.getDeclaredMethods()     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.String r1 = "declaredMethods"
            p0.z.c.i.b(r7, r1)     // Catch:{ NoSuchMethodException -> 0x0060 }
            int r1 = r7.length     // Catch:{ NoSuchMethodException -> 0x0060 }
            r2 = 0
            r3 = 0
        L_0x0029:
            if (r3 >= r1) goto L_0x0060
            r4 = r7[r3]     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.String r5 = "method"
            p0.z.c.i.b(r4, r5)     // Catch:{ NoSuchMethodException -> 0x0060 }
            java.lang.String r5 = r4.getName()     // Catch:{ NoSuchMethodException -> 0x0060 }
            boolean r5 = p0.z.c.i.a(r5, r8)     // Catch:{ NoSuchMethodException -> 0x0060 }
            if (r5 == 0) goto L_0x0058
            java.lang.Class r5 = r4.getReturnType()     // Catch:{ NoSuchMethodException -> 0x0060 }
            boolean r5 = p0.z.c.i.a(r5, r10)     // Catch:{ NoSuchMethodException -> 0x0060 }
            if (r5 == 0) goto L_0x0058
            java.lang.Class[] r5 = r4.getParameterTypes()     // Catch:{ NoSuchMethodException -> 0x0060 }
            if (r5 == 0) goto L_0x0054
            boolean r5 = java.util.Arrays.equals(r5, r9)     // Catch:{ NoSuchMethodException -> 0x0060 }
            if (r5 == 0) goto L_0x0058
            r5 = 1
            goto L_0x0059
        L_0x0054:
            p0.z.c.i.e()     // Catch:{ NoSuchMethodException -> 0x0060 }
            throw r0
        L_0x0058:
            r5 = 0
        L_0x0059:
            if (r5 == 0) goto L_0x005d
            r0 = r4
            goto L_0x0060
        L_0x005d:
            int r3 = r3 + 1
            goto L_0x0029
        L_0x0060:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.m.q(java.lang.Class, java.lang.String, java.lang.Class[], java.lang.Class):java.lang.reflect.Method");
    }
}
