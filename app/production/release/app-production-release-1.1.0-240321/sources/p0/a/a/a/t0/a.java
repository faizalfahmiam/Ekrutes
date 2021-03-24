package p0.a.a.a.t0;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.z.c.i;

public final class a implements h {
    public final List<Type> a;
    public final List<Class<?>> b;
    public final List<Object> c;
    public final Class<?> d;
    public final List<String> e;
    public final EnumC0130a f;
    public final List<Method> g;

    /* renamed from: p0.a.a.a.t0.a$a  reason: collision with other inner class name */
    public enum EnumC0130a {
        CALL_BY_NAME,
        POSITIONAL_CALL
    }

    public enum b {
        JAVA,
        KOTLIN
    }

    public a(Class<?> cls, List<String> list, EnumC0130a aVar, b bVar, List<Method> list2) {
        if (cls == null) {
            i.f("jClass");
            throw null;
        } else if (list == null) {
            i.f("parameterNames");
            throw null;
        } else if (aVar == null) {
            i.f("callMode");
            throw null;
        } else if (bVar == null) {
            i.f("origin");
            throw null;
        } else if (list2 != null) {
            this.d = cls;
            this.e = list;
            this.f = aVar;
            this.g = list2;
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getGenericReturnType());
            }
            this.a = arrayList;
            List<Method> list3 = this.g;
            ArrayList arrayList2 = new ArrayList(o0.k.a.a.A(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                Class<?> returnType = it2.next().getReturnType();
                i.b(returnType, "it");
                Class<?> f2 = p0.a.a.a.u0.b.d1.b.b.f(returnType);
                if (f2 != null) {
                    returnType = f2;
                }
                arrayList2.add(returnType);
            }
            this.b = arrayList2;
            List<Method> list4 = this.g;
            ArrayList arrayList3 = new ArrayList(o0.k.a.a.A(list4, 10));
            Iterator<T> it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList3.add(it3.next().getDefaultValue());
            }
            this.c = arrayList3;
            if (this.f == EnumC0130a.POSITIONAL_CALL && bVar == b.JAVA) {
                List<String> list5 = this.e;
                if (list5 != null) {
                    ArrayList arrayList4 = new ArrayList(o0.k.a.a.A(list5, 10));
                    Iterator<T> it4 = list5.iterator();
                    boolean z = false;
                    while (true) {
                        boolean z2 = true;
                        if (!it4.hasNext()) {
                            break;
                        }
                        T next = it4.next();
                        if (!z && i.a(next, "value")) {
                            z = true;
                            z2 = false;
                        }
                        if (z2) {
                            arrayList4.add(next);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
                    }
                    return;
                }
                i.f("$this$minus");
                throw null;
            }
        } else {
            i.f("methods");
            throw null;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.Class r7, java.util.List r8, p0.a.a.a.t0.a.EnumC0130a r9, p0.a.a.a.t0.a.b r10, java.util.List r11, int r12) {
        /*
            r6 = this;
            r11 = r12 & 16
            if (r11 == 0) goto L_0x002a
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 10
            int r12 = o0.k.a.a.A(r8, r12)
            r11.<init>(r12)
            java.util.Iterator r12 = r8.iterator()
        L_0x0013:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x002b
            java.lang.Object r0 = r12.next()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.reflect.Method r0 = r7.getDeclaredMethod(r0, r1)
            r11.add(r0)
            goto L_0x0013
        L_0x002a:
            r11 = 0
        L_0x002b:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.t0.a.<init>(java.lang.Class, java.util.List, p0.a.a.a.t0.a$a, p0.a.a.a.t0.a$b, java.util.List, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0086, code lost:
        if (r8.isInstance(r6) != false) goto L_0x008a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0113  */
    @Override // p0.a.a.a.t0.h
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object e(java.lang.Object[] r14) {
        /*
        // Method dump skipped, instructions count: 343
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.t0.a.e(java.lang.Object[]):java.lang.Object");
    }

    @Override // p0.a.a.a.t0.h
    public Type i() {
        return this.d;
    }

    @Override // p0.a.a.a.t0.h
    public List<Type> j() {
        return this.a;
    }

    @Override // p0.a.a.a.t0.h
    public /* bridge */ /* synthetic */ Member k() {
        return null;
    }
}
