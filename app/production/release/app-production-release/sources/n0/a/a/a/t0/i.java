package n0.a.a.a.t0;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import n0.t;
import n0.z.c.w;

public abstract class i<M extends Member> implements h<M> {
    public final List<Type> a;
    public final M b;
    public final Type c;
    public final Class<?> d;

    public static final class a extends i<Constructor<?>> implements g {
        public final Object e;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(java.lang.reflect.Constructor<?> r7, java.lang.Object r8) {
            /*
                r6 = this;
                if (r7 == 0) goto L_0x0030
                java.lang.Class r2 = r7.getDeclaringClass()
                java.lang.String r0 = "constructor.declaringClass"
                n0.z.c.i.b(r2, r0)
                r3 = 0
                java.lang.reflect.Type[] r0 = r7.getGenericParameterTypes()
                java.lang.String r1 = "constructor.genericParameterTypes"
                n0.z.c.i.b(r0, r1)
                int r1 = r0.length
                r4 = 2
                if (r1 > r4) goto L_0x001d
                r0 = 0
                java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
                goto L_0x0024
            L_0x001d:
                int r1 = r0.length
                r4 = 1
                int r1 = r1 - r4
                java.lang.Object[] r0 = n0.v.f.i(r0, r4, r1)
            L_0x0024:
                r4 = r0
                java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
                r5 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                r6.e = r8
                return
            L_0x0030:
                java.lang.String r7 = "constructor"
                n0.z.c.i.f(r7)
                r7 = 0
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.a.<init>(java.lang.reflect.Constructor, java.lang.Object):void");
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            if (objArr != null) {
                m0.k.a.a.v(this, objArr);
                w wVar = new w(3);
                wVar.a.add(this.e);
                wVar.a(objArr);
                wVar.a.add(null);
                return ((Constructor) this.b).newInstance(wVar.a.toArray(new Object[wVar.b()]));
            }
            n0.z.c.i.f("args");
            throw null;
        }
    }

    public static final class b extends i<Constructor<?>> {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(java.lang.reflect.Constructor<?> r7) {
            /*
                r6 = this;
                if (r7 == 0) goto L_0x002d
                java.lang.Class r2 = r7.getDeclaringClass()
                java.lang.String r0 = "constructor.declaringClass"
                n0.z.c.i.b(r2, r0)
                r3 = 0
                java.lang.reflect.Type[] r0 = r7.getGenericParameterTypes()
                java.lang.String r1 = "constructor.genericParameterTypes"
                n0.z.c.i.b(r0, r1)
                int r1 = r0.length
                r4 = 0
                r5 = 1
                if (r1 > r5) goto L_0x001d
                java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r4]
                goto L_0x0023
            L_0x001d:
                int r1 = r0.length
                int r1 = r1 - r5
                java.lang.Object[] r0 = n0.v.f.i(r0, r4, r1)
            L_0x0023:
                r4 = r0
                java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
                r5 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                return
            L_0x002d:
                java.lang.String r7 = "constructor"
                n0.z.c.i.f(r7)
                r7 = 0
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.b.<init>(java.lang.reflect.Constructor):void");
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            if (objArr != null) {
                m0.k.a.a.v(this, objArr);
                w wVar = new w(2);
                wVar.a(objArr);
                wVar.a.add(null);
                return ((Constructor) this.b).newInstance(wVar.a.toArray(new Object[wVar.b()]));
            }
            n0.z.c.i.f("args");
            throw null;
        }
    }

    public static final class c extends i<Constructor<?>> implements g {
        public final Object e;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public c(java.lang.reflect.Constructor<?> r7, java.lang.Object r8) {
            /*
                r6 = this;
                if (r7 == 0) goto L_0x001e
                java.lang.Class r2 = r7.getDeclaringClass()
                java.lang.String r0 = "constructor.declaringClass"
                n0.z.c.i.b(r2, r0)
                r3 = 0
                java.lang.reflect.Type[] r4 = r7.getGenericParameterTypes()
                java.lang.String r0 = "constructor.genericParameterTypes"
                n0.z.c.i.b(r4, r0)
                r5 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                r6.e = r8
                return
            L_0x001e:
                java.lang.String r7 = "constructor"
                n0.z.c.i.f(r7)
                r7 = 0
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.c.<init>(java.lang.reflect.Constructor, java.lang.Object):void");
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            if (objArr != null) {
                m0.k.a.a.v(this, objArr);
                w wVar = new w(2);
                wVar.a.add(this.e);
                wVar.a(objArr);
                return ((Constructor) this.b).newInstance(wVar.a.toArray(new Object[wVar.b()]));
            }
            n0.z.c.i.f("args");
            throw null;
        }
    }

    public static final class d extends i<Constructor<?>> {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public d(java.lang.reflect.Constructor<?> r8) {
            /*
                r7 = this;
                r0 = 0
                if (r8 == 0) goto L_0x0038
                java.lang.Class r3 = r8.getDeclaringClass()
                java.lang.String r1 = "constructor.declaringClass"
                n0.z.c.i.b(r3, r1)
                java.lang.Class r1 = r8.getDeclaringClass()
                java.lang.String r2 = "klass"
                n0.z.c.i.b(r1, r2)
                java.lang.Class r2 = r1.getDeclaringClass()
                if (r2 == 0) goto L_0x0027
                int r1 = r1.getModifiers()
                boolean r1 = java.lang.reflect.Modifier.isStatic(r1)
                if (r1 != 0) goto L_0x0027
                r4 = r2
                goto L_0x0028
            L_0x0027:
                r4 = r0
            L_0x0028:
                java.lang.reflect.Type[] r5 = r8.getGenericParameterTypes()
                java.lang.String r0 = "constructor.genericParameterTypes"
                n0.z.c.i.b(r5, r0)
                r6 = 0
                r1 = r7
                r2 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                return
            L_0x0038:
                java.lang.String r8 = "constructor"
                n0.z.c.i.f(r8)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.d.<init>(java.lang.reflect.Constructor):void");
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            if (objArr != null) {
                m0.k.a.a.v(this, objArr);
                return ((Constructor) this.b).newInstance(Arrays.copyOf(objArr, objArr.length));
            }
            n0.z.c.i.f("args");
            throw null;
        }
    }

    public static abstract class e extends i<Field> {

        public static final class a extends e implements g {
            public final Object e;

            public a(Field field, Object obj) {
                super(field, false, null);
                this.e = obj;
            }

            @Override // n0.a.a.a.t0.h, n0.a.a.a.t0.i.e
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    m0.k.a.a.v(this, objArr);
                    return ((Field) this.b).get(this.e);
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class b extends e implements g {
            public b(Field field) {
                super(field, false, null);
            }
        }

        public static final class c extends e {
            public c(Field field) {
                super(field, true, null);
            }
        }

        public static final class d extends e {
            public d(Field field) {
                super(field, true, null);
            }

            @Override // n0.a.a.a.t0.i
            public void a(Object[] objArr) {
                m0.k.a.a.v(this, objArr);
                b(m0.k.a.a.m0(objArr));
            }
        }

        /* renamed from: n0.a.a.a.t0.i$e$e  reason: collision with other inner class name */
        public static final class C0117e extends e {
            public C0117e(Field field) {
                super(field, false, null);
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public e(java.lang.reflect.Field r7, boolean r8, n0.z.c.f r9) {
            /*
                r6 = this;
                java.lang.reflect.Type r2 = r7.getGenericType()
                java.lang.String r9 = "field.genericType"
                n0.z.c.i.b(r2, r9)
                if (r8 == 0) goto L_0x0010
                java.lang.Class r8 = r7.getDeclaringClass()
                goto L_0x0011
            L_0x0010:
                r8 = 0
            L_0x0011:
                r3 = r8
                r8 = 0
                java.lang.reflect.Type[] r4 = new java.lang.reflect.Type[r8]
                r5 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.e.<init>(java.lang.reflect.Field, boolean, n0.z.c.f):void");
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            Object obj = null;
            if (objArr != null) {
                a(objArr);
                Field field = (Field) this.b;
                if (this.d != null) {
                    obj = m0.k.a.a.l0(objArr);
                }
                return field.get(obj);
            }
            n0.z.c.i.f("args");
            throw null;
        }
    }

    public static abstract class f extends i<Field> {
        public final boolean e;

        public static final class a extends f implements g {
            public final Object f;

            public a(Field field, boolean z, Object obj) {
                super(field, z, false, null);
                this.f = obj;
            }

            @Override // n0.a.a.a.t0.i.f, n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    a(objArr);
                    ((Field) this.b).set(this.f, m0.k.a.a.l0(objArr));
                    return t.a;
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class b extends f implements g {
            public b(Field field, boolean z) {
                super(field, z, false, null);
            }

            @Override // n0.a.a.a.t0.i.f, n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    a(objArr);
                    ((Field) this.b).set(null, m0.k.a.a.W1(objArr));
                    return t.a;
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class c extends f {
            public c(Field field, boolean z) {
                super(field, z, true, null);
            }
        }

        public static final class d extends f {
            public d(Field field, boolean z) {
                super(field, z, true, null);
            }

            @Override // n0.a.a.a.t0.i.f, n0.a.a.a.t0.i
            public void a(Object[] objArr) {
                super.a(objArr);
                b(m0.k.a.a.m0(objArr));
            }
        }

        public static final class e extends f {
            public e(Field field, boolean z) {
                super(field, z, false, null);
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public f(java.lang.reflect.Field r7, boolean r8, boolean r9, n0.z.c.f r10) {
            /*
                r6 = this;
                java.lang.Class r2 = java.lang.Void.TYPE
                java.lang.String r10 = "Void.TYPE"
                n0.z.c.i.b(r2, r10)
                if (r9 == 0) goto L_0x000e
                java.lang.Class r9 = r7.getDeclaringClass()
                goto L_0x000f
            L_0x000e:
                r9 = 0
            L_0x000f:
                r3 = r9
                r9 = 1
                java.lang.reflect.Type[] r4 = new java.lang.reflect.Type[r9]
                r9 = 0
                java.lang.reflect.Type r10 = r7.getGenericType()
                java.lang.String r0 = "field.genericType"
                n0.z.c.i.b(r10, r0)
                r4[r9] = r10
                r5 = 0
                r0 = r6
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                r6.e = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.f.<init>(java.lang.reflect.Field, boolean, boolean, n0.z.c.f):void");
        }

        @Override // n0.a.a.a.t0.i
        public void a(Object[] objArr) {
            m0.k.a.a.v(this, objArr);
            if (this.e && m0.k.a.a.W1(objArr) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        @Override // n0.a.a.a.t0.h
        public Object e(Object[] objArr) {
            Object obj = null;
            if (objArr != null) {
                a(objArr);
                Field field = (Field) this.b;
                if (this.d != null) {
                    obj = m0.k.a.a.l0(objArr);
                }
                field.set(obj, m0.k.a.a.W1(objArr));
                return t.a;
            }
            n0.z.c.i.f("args");
            throw null;
        }
    }

    public static abstract class g extends i<Method> {
        public final boolean e;

        public static final class a extends g implements g {
            public final Object f;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(method, false, null, 4);
                if (method != null) {
                    this.f = obj;
                    return;
                }
                n0.z.c.i.f("method");
                throw null;
            }

            @Override // n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    m0.k.a.a.v(this, objArr);
                    return c(this.f, objArr);
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class b extends g implements g {
            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(method, false, null, 4);
                if (method != null) {
                } else {
                    n0.z.c.i.f("method");
                    throw null;
                }
            }

            @Override // n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    m0.k.a.a.v(this, objArr);
                    return c(null, objArr);
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class c extends g implements g {
            public final Object f;

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public c(java.lang.reflect.Method r5, java.lang.Object r6) {
                /*
                    r4 = this;
                    if (r5 == 0) goto L_0x0020
                    java.lang.reflect.Type[] r0 = r5.getGenericParameterTypes()
                    java.lang.String r1 = "method.genericParameterTypes"
                    n0.z.c.i.b(r0, r1)
                    int r1 = r0.length
                    r2 = 1
                    r3 = 0
                    if (r1 > r2) goto L_0x0013
                    java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r3]
                    goto L_0x0018
                L_0x0013:
                    int r1 = r0.length
                    java.lang.Object[] r0 = n0.v.f.i(r0, r2, r1)
                L_0x0018:
                    java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
                    r4.<init>(r5, r3, r0)
                    r4.f = r6
                    return
                L_0x0020:
                    java.lang.String r5 = "method"
                    n0.z.c.i.f(r5)
                    r5 = 0
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.g.c.<init>(java.lang.reflect.Method, java.lang.Object):void");
            }

            @Override // n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    m0.k.a.a.v(this, objArr);
                    w wVar = new w(2);
                    wVar.a.add(this.f);
                    wVar.a(objArr);
                    return c(null, wVar.a.toArray(new Object[wVar.b()]));
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class d extends g {
            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public d(Method method) {
                super(method, false, null, 6);
                if (method != null) {
                } else {
                    n0.z.c.i.f("method");
                    throw null;
                }
            }

            @Override // n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    m0.k.a.a.v(this, objArr);
                    return c(objArr[0], objArr.length <= 1 ? new Object[0] : n0.v.f.i(objArr, 1, objArr.length));
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class e extends g {
            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(method, true, null, 4);
                if (method != null) {
                } else {
                    n0.z.c.i.f("method");
                    throw null;
                }
            }

            @Override // n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    m0.k.a.a.v(this, objArr);
                    b(m0.k.a.a.m0(objArr));
                    return c(null, objArr.length <= 1 ? new Object[0] : n0.v.f.i(objArr, 1, objArr.length));
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        public static final class f extends g {
            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(method, false, null, 6);
                if (method != null) {
                } else {
                    n0.z.c.i.f("method");
                    throw null;
                }
            }

            @Override // n0.a.a.a.t0.h
            public Object e(Object[] objArr) {
                if (objArr != null) {
                    m0.k.a.a.v(this, objArr);
                    return c(null, objArr);
                }
                n0.z.c.i.f("args");
                throw null;
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public g(java.lang.reflect.Method r8, boolean r9, java.lang.reflect.Type[] r10) {
            /*
                r7 = this;
                java.lang.reflect.Type r6 = r8.getGenericReturnType()
                java.lang.String r0 = "method.genericReturnType"
                n0.z.c.i.b(r6, r0)
                if (r9 == 0) goto L_0x0010
                java.lang.Class r9 = r8.getDeclaringClass()
                goto L_0x0011
            L_0x0010:
                r9 = 0
            L_0x0011:
                r3 = r9
                r5 = 0
                r0 = r7
                r1 = r8
                r2 = r6
                r4 = r10
                r0.<init>(r1, r2, r3, r4, r5)
                java.lang.Class r8 = java.lang.Void.TYPE
                boolean r8 = n0.z.c.i.a(r6, r8)
                r7.e = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.g.<init>(java.lang.reflect.Method, boolean, java.lang.reflect.Type[]):void");
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ g(java.lang.reflect.Method r1, boolean r2, java.lang.reflect.Type[] r3, int r4) {
            /*
                r0 = this;
                r3 = r4 & 2
                if (r3 == 0) goto L_0x000e
                int r2 = r1.getModifiers()
                boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
                r2 = r2 ^ 1
            L_0x000e:
                r3 = r4 & 4
                if (r3 == 0) goto L_0x001c
                java.lang.reflect.Type[] r3 = r1.getGenericParameterTypes()
                java.lang.String r4 = "method.genericParameterTypes"
                n0.z.c.i.b(r3, r4)
                goto L_0x001d
            L_0x001c:
                r3 = 0
            L_0x001d:
                r0.<init>(r1, r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.t0.i.g.<init>(java.lang.reflect.Method, boolean, java.lang.reflect.Type[], int):void");
        }

        public final Object c(Object obj, Object[] objArr) {
            if (objArr != null) {
                return this.e ? t.a : ((Method) this.b).invoke(obj, Arrays.copyOf(objArr, objArr.length));
            }
            n0.z.c.i.f("args");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.reflect.Member */
    /* JADX WARN: Multi-variable type inference failed */
    public i(Member member, Type type, Class cls, Type[] typeArr, n0.z.c.f fVar) {
        List<Type> list;
        this.b = member;
        this.c = type;
        this.d = cls;
        if (cls != null) {
            w wVar = new w(2);
            wVar.a.add(cls);
            wVar.a(typeArr);
            list = n0.v.f.B((Type[]) wVar.a.toArray(new Type[wVar.b()]));
        } else {
            list = m0.k.a.a.Y2(typeArr);
        }
        this.a = list;
    }

    public void a(Object[] objArr) {
        m0.k.a.a.v(this, objArr);
    }

    public final void b(Object obj) {
        if (obj == null || !this.b.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // n0.a.a.a.t0.h
    public final Type i() {
        return this.c;
    }

    @Override // n0.a.a.a.t0.h
    public List<Type> j() {
        return this.a;
    }

    @Override // n0.a.a.a.t0.h
    public final M k() {
        return this.b;
    }
}
