package p0.a.a.a.t0;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import p0.b0.c;
import p0.z.c.i;

public final class j<M extends Member> implements h<M> {
    public final a a;
    public final h<M> b;
    public final boolean c;

    public static final class a {
        public final c a;
        public final Method[] b;
        public final Method c;

        public a(c cVar, Method[] methodArr, Method method) {
            if (cVar != null) {
                this.a = cVar;
                this.b = methodArr;
                this.c = method;
                return;
            }
            i.f("argumentRange");
            throw null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x00ad */
    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: p0.a.a.a.t0.h<? extends M extends java.lang.reflect.Member> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0079, code lost:
        if ((r9 instanceof p0.a.a.a.t0.g) != false) goto L_0x0097;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00e8, code lost:
        if (r0.u() != false) goto L_0x00ea;
     */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0104 A[LOOP:0: B:52:0x00fe->B:54:0x0104, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x015e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(p0.a.a.a.u0.b.b r8, p0.a.a.a.t0.h<? extends M> r9, boolean r10) {
        /*
        // Method dump skipped, instructions count: 428
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.t0.j.<init>(p0.a.a.a.u0.b.b, p0.a.a.a.t0.h, boolean):void");
    }

    @Override // p0.a.a.a.t0.h
    public Object e(Object[] objArr) {
        Object invoke;
        if (objArr != null) {
            a aVar = this.a;
            c cVar = aVar.a;
            Method[] methodArr = aVar.b;
            Method method = aVar.c;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            i.b(copyOf, "java.util.Arrays.copyOf(this, size)");
            int i = cVar.f;
            int i2 = cVar.g;
            if (i <= i2) {
                while (true) {
                    Method method2 = methodArr[i];
                    Object obj = objArr[i];
                    if (!(method2 == null || obj == null)) {
                        obj = method2.invoke(obj, new Object[0]);
                    }
                    copyOf[i] = obj;
                    if (i == i2) {
                        break;
                    }
                    i++;
                }
            }
            Object e = this.b.e(copyOf);
            return (method == null || (invoke = method.invoke(null, new Object[]{e})) == null) ? e : invoke;
        }
        i.f("args");
        throw null;
    }

    @Override // p0.a.a.a.t0.h
    public Type i() {
        return this.b.i();
    }

    @Override // p0.a.a.a.t0.h
    public List<Type> j() {
        return this.b.j();
    }

    @Override // p0.a.a.a.t0.h
    public M k() {
        return this.b.k();
    }
}
