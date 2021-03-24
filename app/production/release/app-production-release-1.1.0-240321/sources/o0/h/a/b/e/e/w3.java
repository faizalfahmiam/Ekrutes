package o0.h.a.b.e.e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import o0.h.a.b.e.e.g4;
import o0.h.a.b.e.e.y3;

public final class w3<T extends y3<T>> {
    public static final w3 d = new w3(true);
    public final g6<T, Object> a = new i6(16);
    public boolean b;
    public boolean c;

    public w3() {
        int i = g6.l;
    }

    public static int a(y3<?> y3Var, Object obj) {
        f7 b2 = y3Var.b();
        int a2 = y3Var.a();
        if (!y3Var.d()) {
            return b(b2, a2, obj);
        }
        int i = 0;
        List<Object> list = (List) obj;
        if (y3Var.e()) {
            for (Object obj2 : list) {
                i += g(b2, obj2);
            }
            return n3.D(a2) + i + n3.L(i);
        }
        for (Object obj3 : list) {
            i += b(b2, a2, obj3);
        }
        return i;
    }

    public static int b(f7 f7Var, int i, Object obj) {
        int D = n3.D(i);
        if (f7Var == f7.q) {
            o5 o5Var = (o5) obj;
            if (o5Var instanceof z2) {
                z2 z2Var = (z2) o5Var;
            }
            D <<= 1;
        }
        return g(f7Var, obj) + D;
    }

    public static Object d(Object obj) {
        if (obj instanceof w5) {
            return ((w5) obj).a();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if ((r2 instanceof byte[]) == false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        if ((r2 instanceof o0.h.a.b.e.e.t4) == false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        if ((r2 instanceof o0.h.a.b.e.e.i4) == false) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(o0.h.a.b.e.e.f7 r1, java.lang.Object r2) {
        /*
            java.nio.charset.Charset r0 = o0.h.a.b.e.e.j4.a
            java.util.Objects.requireNonNull(r2)
            int[] r0 = o0.h.a.b.e.e.z3.a
            o0.h.a.b.e.e.m7 r1 = r1.f
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L_0x003e;
                case 2: goto L_0x003b;
                case 3: goto L_0x0038;
                case 4: goto L_0x0035;
                case 5: goto L_0x0032;
                case 6: goto L_0x002f;
                case 7: goto L_0x0025;
                case 8: goto L_0x001c;
                case 9: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0041
        L_0x0013:
            boolean r1 = r2 instanceof o0.h.a.b.e.e.o5
            if (r1 != 0) goto L_0x002d
            boolean r1 = r2 instanceof o0.h.a.b.e.e.t4
            if (r1 == 0) goto L_0x0041
            goto L_0x002d
        L_0x001c:
            boolean r1 = r2 instanceof java.lang.Integer
            if (r1 != 0) goto L_0x002d
            boolean r1 = r2 instanceof o0.h.a.b.e.e.i4
            if (r1 == 0) goto L_0x0041
            goto L_0x002d
        L_0x0025:
            boolean r1 = r2 instanceof o0.h.a.b.e.e.g3
            if (r1 != 0) goto L_0x002d
            boolean r1 = r2 instanceof byte[]
            if (r1 == 0) goto L_0x0041
        L_0x002d:
            r1 = 1
            goto L_0x0042
        L_0x002f:
            boolean r1 = r2 instanceof java.lang.String
            goto L_0x0042
        L_0x0032:
            boolean r1 = r2 instanceof java.lang.Boolean
            goto L_0x0042
        L_0x0035:
            boolean r1 = r2 instanceof java.lang.Double
            goto L_0x0042
        L_0x0038:
            boolean r1 = r2 instanceof java.lang.Float
            goto L_0x0042
        L_0x003b:
            boolean r1 = r2 instanceof java.lang.Long
            goto L_0x0042
        L_0x003e:
            boolean r1 = r2 instanceof java.lang.Integer
            goto L_0x0042
        L_0x0041:
            r1 = 0
        L_0x0042:
            if (r1 == 0) goto L_0x0045
            return
        L_0x0045:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Wrong object type used with protocol message reflection."
            r1.<init>(r2)
            throw r1
            switch-data {1->0x003e, 2->0x003b, 3->0x0038, 4->0x0035, 5->0x0032, 6->0x002f, 7->0x0025, 8->0x001c, 9->0x0013, }
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.w3.e(o0.h.a.b.e.e.f7, java.lang.Object):void");
    }

    public static <T extends y3<T>> boolean f(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.c() == m7.MESSAGE) {
            boolean d2 = key.d();
            Object value = entry.getValue();
            if (d2) {
                for (o5 o5Var : (List) value) {
                    if (!o5Var.b()) {
                        return false;
                    }
                }
            } else if (value instanceof o5) {
                if (!((o5) value).b()) {
                    return false;
                }
            } else if (value instanceof t4) {
                return true;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }
        return true;
    }

    public static int g(f7 f7Var, Object obj) {
        int e;
        int L;
        switch (z3.b[f7Var.ordinal()]) {
            case 1:
                ((Double) obj).doubleValue();
                Logger logger = n3.b;
                return 8;
            case 2:
                ((Float) obj).floatValue();
                Logger logger2 = n3.b;
                return 4;
            case 3:
                return n3.F(((Long) obj).longValue());
            case 4:
                return n3.F(((Long) obj).longValue());
            case 5:
                return n3.H(((Integer) obj).intValue());
            case 6:
            case 15:
                ((Long) obj).longValue();
                Logger logger3 = n3.b;
                return 8;
            case 7:
            case 14:
                ((Integer) obj).intValue();
                Logger logger22 = n3.b;
                return 4;
            case 8:
                ((Boolean) obj).booleanValue();
                Logger logger4 = n3.b;
                return 1;
            case 9:
                Logger logger5 = n3.b;
                return ((o5) obj).e();
            case 10:
                if (obj instanceof t4) {
                    Logger logger6 = n3.b;
                    e = ((t4) obj).a();
                    L = n3.L(e);
                } else {
                    Logger logger7 = n3.b;
                    e = ((o5) obj).e();
                    L = n3.L(e);
                }
                return L + e;
            case 11:
                return obj instanceof g3 ? n3.p((g3) obj) : n3.q((String) obj);
            case 12:
                if (obj instanceof g3) {
                    return n3.p((g3) obj);
                }
                Logger logger8 = n3.b;
                e = ((byte[]) obj).length;
                L = n3.L(e);
                return L + e;
            case 13:
                return n3.L(((Integer) obj).intValue());
            case 16:
                return n3.O(((Integer) obj).intValue());
            case 17:
                return n3.K(((Long) obj).longValue());
            case 18:
                if (obj instanceof i4) {
                    return n3.H(((i4) obj).a());
                }
                return n3.H(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int k(Map.Entry<T, Object> entry) {
        int M;
        int D;
        int e;
        int L;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.c() != m7.MESSAGE || key.d() || key.e()) {
            return a(key, value);
        }
        boolean z = value instanceof t4;
        int a2 = entry.getKey().a();
        if (z) {
            M = n3.M(2, a2) + (n3.D(1) << 1);
            D = n3.D(3);
            e = ((t4) value).a();
            L = n3.L(e);
        } else {
            M = n3.M(2, a2) + (n3.D(1) << 1);
            D = n3.D(3);
            e = ((o5) value).e();
            L = n3.L(e);
        }
        return L + e + D + M;
    }

    public final Object c(T t) {
        Object obj = this.a.get(t);
        if (!(obj instanceof t4)) {
            return obj;
        }
        t4 t4Var = (t4) obj;
        int i = t4.c;
        throw new NoSuchMethodError();
    }

    public final /* synthetic */ Object clone() {
        w3 w3Var = new w3();
        for (int i = 0; i < this.a.e(); i++) {
            Map.Entry<T, Object> d2 = this.a.d(i);
            w3Var.i(d2.getKey(), d2.getValue());
        }
        for (Map.Entry<T, Object> entry : this.a.g()) {
            w3Var.i(entry.getKey(), entry.getValue());
        }
        w3Var.c = this.c;
        return w3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        return this.a.equals(((w3) obj).a);
    }

    public final void h() {
        if (!this.b) {
            this.a.c();
            this.b = true;
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(T t, Object obj) {
        if (!t.d()) {
            e(t.b(), obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                e(t.b(), obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof t4) {
            this.c = true;
        }
        this.a.put(t, obj);
    }

    public final void j(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof t4) {
            t4 t4Var = (t4) value;
            int i = t4.c;
            throw new NoSuchMethodError();
        } else if (key.d()) {
            Object c2 = c(key);
            if (c2 == null) {
                c2 = new ArrayList();
            }
            for (Object obj : (List) value) {
                ((List) c2).add(d(obj));
            }
            this.a.put(key, c2);
        } else if (key.c() == m7.MESSAGE) {
            Object c3 = c(key);
            if (c3 == null) {
                this.a.put(key, d(value));
            } else {
                this.a.put(key, c3 instanceof w5 ? key.o((w5) c3, (w5) value) : ((g4.a) key.s(((o5) c3).j(), (o5) value)).r());
            }
        } else {
            this.a.put(key, d(value));
        }
    }

    public final Iterator<Map.Entry<T, Object>> l() {
        return this.c ? new u4(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public final boolean m() {
        for (int i = 0; i < this.a.e(); i++) {
            if (!f(this.a.d(i))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.a.g()) {
            if (!f(entry)) {
                return false;
            }
        }
        return true;
    }

    public w3(boolean z) {
        int i = g6.l;
        h();
        h();
    }
}
