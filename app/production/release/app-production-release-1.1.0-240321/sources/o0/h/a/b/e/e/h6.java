package o0.h.a.b.e.e;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;

public final class h6 {
    public static final Class<?> a;
    public static final t6<?, ?> b = e(false);
    public static final t6<?, ?> c = e(true);
    public static final t6<?, ?> d = new v6();

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
    }

    public static void A(int i, List<Long> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += n3.K(list.get(i4).longValue());
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.m(n3.R(list.get(i2).longValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.g(i, n3.R(list.get(i2).longValue()));
                i2++;
            }
        }
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<Ljava/lang/Integer;>;Z)I */
    public static int B(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (n3.D(i) * size) + C(list);
    }

    public static int C(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h4) {
            h4 h4Var = (h4) list;
            i = 0;
            while (i2 < size) {
                i += n3.L(h4Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += n3.L(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static void D(int i, List<Long> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    list.get(i4).longValue();
                    Logger logger = n3.b;
                    i3 += 8;
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.A(list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.z(i, list.get(i2).longValue());
                i2++;
            }
        }
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<Ljava/lang/Integer;>;Z)I */
    public static int E(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (n3.D(i) * size) + F(list);
    }

    public static int F(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h4) {
            h4 h4Var = (h4) list;
            i = 0;
            while (i2 < size) {
                i += n3.O(h4Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += n3.O(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static void G(int i, List<Long> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    list.get(i4).longValue();
                    Logger logger = n3.b;
                    i3 += 8;
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.A(list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.z(i, list.get(i2).longValue());
                i2++;
            }
        }
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<*>;Z)I */
    public static int H(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return n3.S(i) * size;
    }

    public static int I(List<?> list) {
        return list.size() << 2;
    }

    public static void J(int i, List<Integer> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += n3.H(list.get(i4).intValue());
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.e(list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.s(i, list.get(i2).intValue());
                i2++;
            }
        }
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<*>;Z)I */
    public static int K(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return n3.N(i) * size;
    }

    public static int L(List<?> list) {
        return list.size() << 3;
    }

    public static void M(int i, List<Integer> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += n3.L(list.get(i4).intValue());
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.r(list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.y(i, list.get(i2).intValue());
                i2++;
            }
        }
    }

    public static void N(int i, List<Integer> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += n3.O(list.get(i4).intValue());
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.r(n3.V(list.get(i2).intValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.y(i, n3.V(list.get(i2).intValue()));
                i2++;
            }
        }
    }

    public static void O(int i, List<Integer> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    list.get(i4).intValue();
                    Logger logger = n3.b;
                    i3 += 4;
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.C(list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.G(i, list.get(i2).intValue());
                i2++;
            }
        }
    }

    public static void P(int i, List<Integer> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    list.get(i4).intValue();
                    Logger logger = n3.b;
                    i3 += 4;
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.C(list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.G(i, list.get(i2).intValue());
                i2++;
            }
        }
    }

    public static void Q(int i, List<Integer> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += n3.H(list.get(i4).intValue());
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.e(list.get(i2).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.s(i, list.get(i2).intValue());
                i2++;
            }
        }
    }

    public static void R(int i, List<Boolean> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    list.get(i4).booleanValue();
                    Logger logger = n3.b;
                    i3++;
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.d(list.get(i2).booleanValue() ? (byte) 1 : 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.l(i, list.get(i2).booleanValue());
                i2++;
            }
        }
    }

    public static int a(int i, Object obj, f6 f6Var) {
        if (obj instanceof x4) {
            int D = n3.D(i);
            int a2 = ((x4) obj).a();
            return n3.L(a2) + a2 + D;
        }
        return n3.c((o5) obj, f6Var) + n3.D(i);
    }

    public static int b(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int D = n3.D(i) * size;
        if (list instanceof z4) {
            z4 z4Var = (z4) list;
            while (i2 < size) {
                Object r = z4Var.r(i2);
                D = (r instanceof g3 ? n3.p((g3) r) : n3.q((String) r)) + D;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                D = (obj instanceof g3 ? n3.p((g3) obj) : n3.q((String) obj)) + D;
                i2++;
            }
        }
        return D;
    }

    public static int c(int i, List<?> list, f6 f6Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int D = n3.D(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            D += obj instanceof x4 ? n3.b((x4) obj) : n3.c((o5) obj, f6Var);
        }
        return D;
    }

    public static int d(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c5) {
            c5 c5Var = (c5) list;
            i = 0;
            while (i2 < size) {
                i += n3.F(c5Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += n3.F(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static t6<?, ?> e(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (t6) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void f(int i, List<String> list, l7 l7Var) {
        if (list != null && !list.isEmpty()) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (list instanceof z4) {
                z4 z4Var = (z4) list;
                while (i2 < list.size()) {
                    Object r = z4Var.r(i2);
                    if (r instanceof String) {
                        p3Var.a.k(i, (String) r);
                    } else {
                        p3Var.a.h(i, (g3) r);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.k(i, list.get(i2));
                i2++;
            }
        }
    }

    public static void g(int i, List<?> list, l7 l7Var, f6 f6Var) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            for (int i2 = 0; i2 < list.size(); i2++) {
                p3Var.a.j(i, (o5) list.get(i2), f6Var);
            }
        }
    }

    public static void h(int i, List<Double> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    list.get(i4).doubleValue();
                    Logger logger = n3.b;
                    i3 += 8;
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    n3 n3Var = p3Var.a;
                    double doubleValue = list.get(i2).doubleValue();
                    Objects.requireNonNull(n3Var);
                    n3Var.A(Double.doubleToRawLongBits(doubleValue));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                n3 n3Var2 = p3Var.a;
                double doubleValue2 = list.get(i2).doubleValue();
                Objects.requireNonNull(n3Var2);
                n3Var2.z(i, Double.doubleToRawLongBits(doubleValue2));
                i2++;
            }
        }
    }

    public static <T, FT extends y3<FT>> void i(v3<FT> v3Var, T t, T t2) {
        w3<FT> b2 = v3Var.b(t2);
        if (!b2.a.isEmpty()) {
            w3<FT> f = v3Var.f(t);
            Objects.requireNonNull(f);
            for (int i = 0; i < b2.a.e(); i++) {
                f.j(b2.a.d(i));
            }
            for (Object obj : b2.a.g()) {
                f.j((Map.Entry) obj);
            }
        }
    }

    public static boolean j(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<Ljava/lang/Long;>;Z)I */
    public static int k(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (n3.D(i) * list.size()) + d(list);
    }

    public static int l(int i, List<g3> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int D = n3.D(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            D += n3.p(list.get(i2));
        }
        return D;
    }

    public static int m(int i, List<o5> list, f6 f6Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += n3.x(i, list.get(i3), f6Var);
        }
        return i2;
    }

    public static int n(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c5) {
            c5 c5Var = (c5) list;
            i = 0;
            while (i2 < size) {
                i += n3.F(c5Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += n3.F(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void o(int i, List<g3> list, l7 l7Var) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            for (int i2 = 0; i2 < list.size(); i2++) {
                p3Var.a.h(i, list.get(i2));
            }
        }
    }

    public static void p(int i, List<?> list, l7 l7Var, f6 f6Var) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            for (int i2 = 0; i2 < list.size(); i2++) {
                p3Var.e(i, list.get(i2), f6Var);
            }
        }
    }

    public static void q(int i, List<Float> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    list.get(i4).floatValue();
                    Logger logger = n3.b;
                    i3 += 4;
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    n3 n3Var = p3Var.a;
                    float floatValue = list.get(i2).floatValue();
                    Objects.requireNonNull(n3Var);
                    n3Var.C(Float.floatToRawIntBits(floatValue));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                n3 n3Var2 = p3Var.a;
                float floatValue2 = list.get(i2).floatValue();
                Objects.requireNonNull(n3Var2);
                n3Var2.G(i, Float.floatToRawIntBits(floatValue2));
                i2++;
            }
        }
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<Ljava/lang/Long;>;Z)I */
    public static int r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (n3.D(i) * size) + n(list);
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<Ljava/lang/Long;>;Z)I */
    public static int s(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (n3.D(i) * size) + t(list);
    }

    public static int t(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c5) {
            c5 c5Var = (c5) list;
            i = 0;
            while (i2 < size) {
                i += n3.K(c5Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += n3.K(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void u(int i, List<Long> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += n3.F(list.get(i4).longValue());
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.m(list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.g(i, list.get(i2).longValue());
                i2++;
            }
        }
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<Ljava/lang/Integer;>;Z)I */
    public static int v(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (n3.D(i) * size) + w(list);
    }

    public static int w(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h4) {
            h4 h4Var = (h4) list;
            i = 0;
            while (i2 < size) {
                i += n3.H(h4Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += n3.H(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static void x(int i, List<Long> list, l7 l7Var, boolean z) {
        if (!(list == null || list.isEmpty())) {
            p3 p3Var = (p3) l7Var;
            Objects.requireNonNull(p3Var);
            int i2 = 0;
            if (z) {
                p3Var.a.f(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += n3.F(list.get(i4).longValue());
                }
                p3Var.a.r(i3);
                while (i2 < list.size()) {
                    p3Var.a.m(list.get(i2).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                p3Var.a.g(i, list.get(i2).longValue());
                i2++;
            }
        }
    }

    /* JADX WARN: Incorrect args count in method signature: (ILjava/util/List<Ljava/lang/Integer;>;Z)I */
    public static int y(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (n3.D(i) * size) + z(list);
    }

    public static int z(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof h4) {
            h4 h4Var = (h4) list;
            i = 0;
            while (i2 < size) {
                i += n3.H(h4Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += n3.H(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }
}
