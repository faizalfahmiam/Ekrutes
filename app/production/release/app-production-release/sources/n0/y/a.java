package n0.y;

import java.lang.reflect.Method;

public class a {

    /* renamed from: n0.y.a$a  reason: collision with other inner class name */
    public static final class C0194a {
        public static final Method a;

        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0037, code lost:
            if (n0.z.c.i.a(r5, java.lang.Throwable.class) != false) goto L_0x003b;
         */
        static {
            /*
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableClass.methods"
                n0.z.c.i.b(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            L_0x000e:
                r5 = 0
                if (r4 >= r2) goto L_0x0042
                r6 = r1[r4]
                java.lang.String r7 = "it"
                n0.z.c.i.b(r6, r7)
                java.lang.String r7 = r6.getName()
                java.lang.String r8 = "addSuppressed"
                boolean r7 = n0.z.c.i.a(r7, r8)
                r8 = 1
                if (r7 == 0) goto L_0x003a
                java.lang.Class[] r7 = r6.getParameterTypes()
                java.lang.String r9 = "it.parameterTypes"
                n0.z.c.i.b(r7, r9)
                int r9 = r7.length
                if (r9 != r8) goto L_0x0033
                r5 = r7[r3]
            L_0x0033:
                boolean r5 = n0.z.c.i.a(r5, r0)
                if (r5 == 0) goto L_0x003a
                goto L_0x003b
            L_0x003a:
                r8 = 0
            L_0x003b:
                if (r8 == 0) goto L_0x003f
                r5 = r6
                goto L_0x0042
            L_0x003f:
                int r4 = r4 + 1
                goto L_0x000e
            L_0x0042:
                n0.y.a.C0194a.a = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.y.a.C0194a.<clinit>():void");
        }
    }

    public void a(Throwable th, Throwable th2) {
        Method method = C0194a.a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
