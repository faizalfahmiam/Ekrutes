package p0.a.a.a;

import com.karumi.dexter.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import p0.a.a.a.u0.e.a0.b.e;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public abstract class d {

    public static final class a extends d {
        public final List<Method> a;
        public final Class<?> b;

        /* renamed from: p0.a.a.a.d$a$a  reason: collision with other inner class name */
        public static final class C0127a<T> implements Comparator<T> {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                T t3 = t;
                i.b(t3, "it");
                String name = t3.getName();
                T t4 = t2;
                i.b(t4, "it");
                return o0.k.a.a.B(name, t4.getName());
            }
        }

        public static final class b extends j implements l<Method, String> {
            public static final b g = new b();

            public b() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public String i(Method method) {
                Method method2 = method;
                i.b(method2, "it");
                Class<?> returnType = method2.getReturnType();
                i.b(returnType, "it.returnType");
                return p0.a.a.a.u0.b.d1.b.b.c(returnType);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Class<?> cls) {
            super(null);
            if (cls != null) {
                this.b = cls;
                Method[] declaredMethods = cls.getDeclaredMethods();
                i.b(declaredMethods, "jClass.declaredMethods");
                this.a = o0.k.a.a.P2(declaredMethods, new C0127a());
                return;
            }
            i.f("jClass");
            throw null;
        }

        @Override // p0.a.a.a.d
        public String a() {
            return f.x(this.a, BuildConfig.FLAVOR, "<init>(", ")V", 0, null, b.g, 24);
        }
    }

    public static final class b extends d {
        public final Constructor<?> a;

        public static final class a extends j implements l<Class<?>, String> {
            public static final a g = new a();

            public a() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public String i(Class<?> cls) {
                Class<?> cls2 = cls;
                i.b(cls2, "it");
                return p0.a.a.a.u0.b.d1.b.b.c(cls2);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Constructor<?> constructor) {
            super(null);
            if (constructor != null) {
                this.a = constructor;
                return;
            }
            i.f("constructor");
            throw null;
        }

        @Override // p0.a.a.a.d
        public String a() {
            Class<?>[] parameterTypes = this.a.getParameterTypes();
            i.b(parameterTypes, "constructor.parameterTypes");
            return o0.k.a.a.V1(parameterTypes, BuildConfig.FLAVOR, "<init>(", ")V", 0, null, a.g, 24);
        }
    }

    public static final class c extends d {
        public final Method a;

        public c(Method method) {
            super(null);
            this.a = method;
        }

        @Override // p0.a.a.a.d
        public String a() {
            return o0.k.a.a.i(this.a);
        }
    }

    /* renamed from: p0.a.a.a.d$d  reason: collision with other inner class name */
    public static final class C0128d extends d {
        public final String a;
        public final e.b b;

        public C0128d(e.b bVar) {
            super(null);
            this.b = bVar;
            this.a = bVar.a();
        }

        @Override // p0.a.a.a.d
        public String a() {
            return this.a;
        }
    }

    public static final class e extends d {
        public final String a;
        public final e.b b;

        public e(e.b bVar) {
            super(null);
            this.b = bVar;
            this.a = bVar.a();
        }

        @Override // p0.a.a.a.d
        public String a() {
            return this.a;
        }
    }

    public d(p0.z.c.f fVar) {
    }

    public abstract String a();
}
