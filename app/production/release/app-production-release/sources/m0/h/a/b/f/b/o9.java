package m0.h.a.b.f.b;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import m0.b.a.a.a;
import m0.h.a.b.b.p.c;
import m0.h.a.b.e.e.a1;
import m0.h.a.b.e.e.a2;
import m0.h.a.b.e.e.c1;
import m0.h.a.b.e.e.c5;
import m0.h.a.b.e.e.d1;
import m0.h.a.b.e.e.e1;
import m0.h.a.b.e.e.f4;
import m0.h.a.b.e.e.g1;
import m0.h.a.b.e.e.g4;
import m0.h.a.b.e.e.h1;
import m0.h.a.b.e.e.h8;
import m0.h.a.b.e.e.i1;
import m0.h.a.b.e.e.m0;
import m0.h.a.b.e.e.n0;
import m0.h.a.b.e.e.n1;
import m0.h.a.b.e.e.o0;
import m0.h.a.b.e.e.p0;
import m0.h.a.b.e.e.r5;
import m0.h.a.b.e.e.t3;
import m0.h.a.b.e.e.w2;
import m0.h.a.b.e.e.y0;
import m0.h.a.b.e.e.z0;

public final class o9 extends i9 {
    public o9(k9 k9Var) {
        super(k9Var);
    }

    public static String A(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static List<Long> B(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static List<c1> D(Bundle[] bundleArr) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : bundleArr) {
            if (bundle != null) {
                c1.a Q = c1.Q();
                for (String str : bundle.keySet()) {
                    c1.a Q2 = c1.Q();
                    Q2.v(str);
                    Object obj = bundle.get(str);
                    if (obj instanceof Long) {
                        Q2.t(((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        Q2.w((String) obj);
                    } else if (obj instanceof Double) {
                        Q2.s(((Double) obj).doubleValue());
                    }
                    if (Q.h) {
                        Q.p();
                        Q.h = false;
                    }
                    c1.x((c1) Q.g, (c1) ((g4) Q2.r()));
                }
                if (((c1) Q.g).P() > 0) {
                    arrayList.add((c1) ((g4) Q.r()));
                }
            }
        }
        return arrayList;
    }

    public static void H(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static void K(StringBuilder sb, int i, String str, g1 g1Var) {
        if (g1Var != null) {
            H(sb, 3);
            sb.append(str);
            sb.append(" {\n");
            if (g1Var.G() != 0) {
                H(sb, 4);
                sb.append("results: ");
                int i2 = 0;
                for (Long l : g1Var.E()) {
                    int i3 = i2 + 1;
                    if (i2 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l);
                    i2 = i3;
                }
                sb.append('\n');
            }
            if (g1Var.z() != 0) {
                H(sb, 4);
                sb.append("status: ");
                int i4 = 0;
                for (Long l2 : g1Var.v()) {
                    int i5 = i4 + 1;
                    if (i4 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l2);
                    i4 = i5;
                }
                sb.append('\n');
            }
            if (g1Var.J() != 0) {
                H(sb, 4);
                sb.append("dynamic_filter_timestamps: {");
                int i6 = 0;
                for (z0 z0Var : g1Var.I()) {
                    int i7 = i6 + 1;
                    if (i6 != 0) {
                        sb.append(", ");
                    }
                    sb.append(z0Var.w() ? Integer.valueOf(z0Var.x()) : null);
                    sb.append(":");
                    sb.append(z0Var.y() ? Long.valueOf(z0Var.z()) : null);
                    i6 = i7;
                }
                sb.append("}\n");
            }
            if (g1Var.L() != 0) {
                H(sb, 4);
                sb.append("sequence_filter_timestamps: {");
                int i8 = 0;
                for (h1 h1Var : g1Var.K()) {
                    int i9 = i8 + 1;
                    if (i8 != 0) {
                        sb.append(", ");
                    }
                    sb.append(h1Var.x() ? Integer.valueOf(h1Var.y()) : null);
                    sb.append(": [");
                    int i10 = 0;
                    for (Long l3 : h1Var.z()) {
                        long longValue = l3.longValue();
                        int i11 = i10 + 1;
                        if (i10 != 0) {
                            sb.append(", ");
                        }
                        sb.append(longValue);
                        i10 = i11;
                    }
                    sb.append("]");
                    i8 = i9;
                }
                sb.append("}\n");
            }
            H(sb, 3);
            sb.append("}\n");
        }
    }

    public static void L(StringBuilder sb, int i, String str, Object obj) {
        if (obj != null) {
            H(sb, i + 1);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append('\n');
        }
    }

    public static boolean O(n nVar, w9 w9Var) {
        Objects.requireNonNull(nVar, "null reference");
        return !TextUtils.isEmpty(w9Var.g) || !TextUtils.isEmpty(w9Var.w);
    }

    public static boolean P(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean Q(List<Long> list, int i) {
        if (i >= (((c5) list).h << 6)) {
            return false;
        }
        return ((1 << (i % 64)) & ((Long) ((c5) list).get(i / 64)).longValue()) != 0;
    }

    public static int s(e1.a aVar, String str) {
        for (int i = 0; i < ((e1) aVar.g).N0(); i++) {
            if (str.equals(((e1) aVar.g).h0(i).D())) {
                return i;
            }
        }
        return -1;
    }

    public static c1 w(a1 a1Var, String str) {
        for (c1 c1Var : a1Var.v()) {
            if (c1Var.B().equals(str)) {
                return c1Var;
            }
        }
        return null;
    }

    public static <Builder extends r5> Builder x(Builder builder, byte[] bArr) {
        t3 t3Var = t3.c;
        if (t3Var == null) {
            synchronized (t3.class) {
                t3Var = t3.c;
                if (t3Var == null) {
                    t3Var = f4.b(t3.class);
                    t3.c = t3Var;
                }
            }
        }
        w2 w2Var = (w2) builder;
        if (t3Var != null) {
            Objects.requireNonNull(w2Var);
            g4.a aVar = (g4.a) w2Var;
            aVar.o(bArr, bArr.length, t3Var);
            return aVar;
        }
        Objects.requireNonNull(w2Var);
        g4.a aVar2 = (g4.a) w2Var;
        aVar2.o(bArr, bArr.length, t3.a());
        return aVar2;
    }

    public final List<Long> C(List<Long> list, List<Integer> list2) {
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                j().i.b("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    j().i.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            size = size2;
            if (size >= 0 && ((Long) arrayList.get(size)).longValue() == 0) {
                size2 = size - 1;
            }
        }
        return arrayList.subList(0, size);
    }

    public final void E(a1.a aVar, String str, Object obj) {
        List<c1> y = aVar.y();
        int i = 0;
        while (true) {
            if (i >= y.size()) {
                i = -1;
                break;
            } else if (str.equals(y.get(i).B())) {
                break;
            } else {
                i++;
            }
        }
        c1.a Q = c1.Q();
        Q.v(str);
        if (obj instanceof Long) {
            Q.t(((Long) obj).longValue());
        } else if (obj instanceof String) {
            Q.w((String) obj);
        } else if (obj instanceof Double) {
            Q.s(((Double) obj).doubleValue());
        } else if (h8.b() && this.a.g.o(p.G0) && (obj instanceof Bundle[])) {
            List<c1> D = D((Bundle[]) obj);
            if (Q.h) {
                Q.p();
                Q.h = false;
            }
            c1.y((c1) Q.g, D);
        }
        if (i >= 0) {
            if (aVar.h) {
                aVar.p();
                aVar.h = false;
            }
            a1.y((a1) aVar.g, i, (c1) ((g4) Q.r()));
            return;
        }
        aVar.v(Q);
    }

    public final void F(c1.a aVar, Object obj) {
        Objects.requireNonNull(obj, "null reference");
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        c1.u((c1) aVar.g);
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        c1.C((c1) aVar.g);
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        c1.E((c1) aVar.g);
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        c1.H((c1) aVar.g);
        if (obj instanceof String) {
            aVar.w((String) obj);
        } else if (obj instanceof Long) {
            aVar.t(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.s(((Double) obj).doubleValue());
        } else if (!h8.b() || !this.a.g.o(p.G0) || !(obj instanceof Bundle[])) {
            j().f.b("Ignoring invalid (type) event param value", obj);
        } else {
            List<c1> D = D((Bundle[]) obj);
            if (aVar.h) {
                aVar.p();
                aVar.h = false;
            }
            c1.y((c1) aVar.g, D);
        }
    }

    public final void G(i1.a aVar, Object obj) {
        Objects.requireNonNull(obj, "null reference");
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        i1.u((i1) aVar.g);
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        i1.A((i1) aVar.g);
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        i1.E((i1) aVar.g);
        if (obj instanceof String) {
            String str = (String) obj;
            if (aVar.h) {
                aVar.p();
                aVar.h = false;
            }
            i1.C((i1) aVar.g, str);
        } else if (obj instanceof Long) {
            aVar.v(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (aVar.h) {
                aVar.p();
                aVar.h = false;
            }
            i1.v((i1) aVar.g, doubleValue);
        } else {
            j().f.b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final void I(StringBuilder sb, int i, m0 m0Var) {
        if (m0Var != null) {
            H(sb, i);
            sb.append("filter {\n");
            if (m0Var.z()) {
                L(sb, i, "complement", Boolean.valueOf(m0Var.A()));
            }
            if (m0Var.B()) {
                L(sb, i, "param_name", d().x(m0Var.C()));
            }
            if (m0Var.v()) {
                int i2 = i + 1;
                p0 w = m0Var.w();
                if (w != null) {
                    H(sb, i2);
                    sb.append("string_filter");
                    sb.append(" {\n");
                    if (w.u()) {
                        L(sb, i2, "match_type", w.v().name());
                    }
                    if (w.w()) {
                        L(sb, i2, "expression", w.x());
                    }
                    if (w.y()) {
                        L(sb, i2, "case_sensitive", Boolean.valueOf(w.z()));
                    }
                    if (w.B() > 0) {
                        H(sb, i2 + 1);
                        sb.append("expression_list {\n");
                        for (String str : w.A()) {
                            H(sb, i2 + 2);
                            sb.append(str);
                            sb.append("\n");
                        }
                        sb.append("}\n");
                    }
                    H(sb, i2);
                    sb.append("}\n");
                }
            }
            if (m0Var.x()) {
                J(sb, i + 1, "number_filter", m0Var.y());
            }
            H(sb, i);
            sb.append("}\n");
        }
    }

    public final void J(StringBuilder sb, int i, String str, n0 n0Var) {
        if (n0Var != null) {
            H(sb, i);
            sb.append(str);
            sb.append(" {\n");
            if (n0Var.u()) {
                L(sb, i, "comparison_type", n0Var.v().name());
            }
            if (n0Var.w()) {
                L(sb, i, "match_as_float", Boolean.valueOf(n0Var.x()));
            }
            if (n0Var.y()) {
                L(sb, i, "comparison_value", n0Var.z());
            }
            if (n0Var.A()) {
                L(sb, i, "min_comparison_value", n0Var.B());
            }
            if (n0Var.C()) {
                L(sb, i, "max_comparison_value", n0Var.D());
            }
            H(sb, i);
            sb.append("}\n");
        }
    }

    public final void M(StringBuilder sb, int i, List<c1> list) {
        if (list != null) {
            int i2 = i + 1;
            for (c1 c1Var : list) {
                if (c1Var != null) {
                    H(sb, i2);
                    sb.append("param {\n");
                    Double d = null;
                    if (!h8.b() || !this.a.g.o(p.E0)) {
                        L(sb, i2, "name", d().x(c1Var.B()));
                        L(sb, i2, "string_value", c1Var.G());
                        L(sb, i2, "int_value", c1Var.I() ? Long.valueOf(c1Var.J()) : null);
                        if (c1Var.M()) {
                            d = Double.valueOf(c1Var.N());
                        }
                        L(sb, i2, "double_value", d);
                    } else {
                        L(sb, i2, "name", c1Var.A() ? d().x(c1Var.B()) : null);
                        L(sb, i2, "string_value", c1Var.F() ? c1Var.G() : null);
                        L(sb, i2, "int_value", c1Var.I() ? Long.valueOf(c1Var.J()) : null);
                        if (c1Var.M()) {
                            d = Double.valueOf(c1Var.N());
                        }
                        L(sb, i2, "double_value", d);
                        if (c1Var.P() > 0) {
                            M(sb, i2, c1Var.O());
                        }
                    }
                    H(sb, i2);
                    sb.append("}\n");
                }
            }
        }
    }

    public final boolean N(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        Objects.requireNonNull((c) this.a.n);
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    public final Object R(a1 a1Var, String str) {
        c1 w = w(a1Var, str);
        if (w == null) {
            return null;
        }
        if (w.F()) {
            return w.G();
        }
        if (w.I()) {
            return Long.valueOf(w.J());
        }
        if (w.M()) {
            return Double.valueOf(w.N());
        }
        if (!h8.b() || !this.a.g.o(p.G0) || w.P() <= 0) {
            return null;
        }
        List<c1> O = w.O();
        ArrayList arrayList = new ArrayList();
        for (c1 c1Var : O) {
            if (c1Var != null) {
                Bundle bundle = new Bundle();
                for (c1 c1Var2 : c1Var.O()) {
                    if (c1Var2.F()) {
                        bundle.putString(c1Var2.B(), c1Var2.G());
                    } else if (c1Var2.I()) {
                        bundle.putLong(c1Var2.B(), c1Var2.J());
                    } else if (c1Var2.M()) {
                        bundle.putDouble(c1Var2.B(), c1Var2.N());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final byte[] S(byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            j().f.b("Failed to ungzip content", e);
            throw e;
        }
    }

    public final byte[] T(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            j().f.b("Failed to gzip content", e);
            throw e;
        }
    }

    public final List<Integer> U() {
        Context context = this.b.i.a;
        List<p3<?>> list = p.a;
        n1 a = n1.a(context.getContentResolver(), a2.a("com.google.android.gms.measurement"));
        Map<String, String> emptyMap = a == null ? Collections.emptyMap() : a.b();
        if (emptyMap == null || emptyMap.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = p.P.a(null).intValue();
        Iterator<Map.Entry<String, String>> it = emptyMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            if (next.getKey().startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt(next.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            j().i.b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    j().i.b("Experiment ID NumberFormatException", e);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    @Override // m0.h.a.b.f.b.i9
    public final boolean o() {
        return false;
    }

    public final long t(byte[] bArr) {
        e().b();
        MessageDigest y02 = s9.y0();
        if (y02 != null) {
            return s9.v(y02.digest(bArr));
        }
        j().f.a("Failed to get MD5");
        return 0;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:9|10|11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        j().f.a("Failed to load parcelable from buffer");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002a, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        r1.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002e, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x001c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T extends android.os.Parcelable> T u(byte[] r5, android.os.Parcelable.Creator<T> r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            android.os.Parcel r1 = android.os.Parcel.obtain()
            int r2 = r5.length     // Catch:{ b -> 0x001c }
            r3 = 0
            r1.unmarshall(r5, r3, r2)     // Catch:{ b -> 0x001c }
            r1.setDataPosition(r3)     // Catch:{ b -> 0x001c }
            java.lang.Object r5 = r6.createFromParcel(r1)     // Catch:{ b -> 0x001c }
            android.os.Parcelable r5 = (android.os.Parcelable) r5     // Catch:{ b -> 0x001c }
            r1.recycle()
            return r5
        L_0x001a:
            r5 = move-exception
            goto L_0x002b
        L_0x001c:
            m0.h.a.b.f.b.w3 r5 = r4.j()     // Catch:{ all -> 0x001a }
            m0.h.a.b.f.b.y3 r5 = r5.f     // Catch:{ all -> 0x001a }
            java.lang.String r6 = "Failed to load parcelable from buffer"
            r5.a(r6)     // Catch:{ all -> 0x001a }
            r1.recycle()
            return r0
        L_0x002b:
            r1.recycle()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.o9.u(byte[], android.os.Parcelable$Creator):android.os.Parcelable");
    }

    public final a1 v(k kVar) {
        a1.a M = a1.M();
        long j = kVar.e;
        if (M.h) {
            M.p();
            M.h = false;
        }
        a1.E((a1) M.g, j);
        m mVar = kVar.f;
        Objects.requireNonNull(mVar);
        for (String str : mVar.f.keySet()) {
            c1.a Q = c1.Q();
            Q.v(str);
            F(Q, kVar.f.g(str));
            M.v(Q);
        }
        return (a1) ((g4) M.r());
    }

    public final String y(o0 o0Var) {
        StringBuilder s = a.s("\nproperty_filter {\n");
        if (o0Var.v()) {
            L(s, 0, "filter_id", Integer.valueOf(o0Var.w()));
        }
        L(s, 0, "property_name", d().y(o0Var.x()));
        String A = A(o0Var.z(), o0Var.A(), o0Var.C());
        if (!A.isEmpty()) {
            L(s, 0, "filter_type", A);
        }
        I(s, 1, o0Var.y());
        s.append("}\n");
        return s.toString();
    }

    public final String z(d1 d1Var) {
        StringBuilder s = a.s("\nbatch {\n");
        for (e1 e1Var : d1Var.v()) {
            if (e1Var != null) {
                H(s, 1);
                s.append("bundle {\n");
                if (e1Var.E()) {
                    L(s, 1, "protocol_version", Integer.valueOf(e1Var.g0()));
                }
                L(s, 1, "platform", e1Var.t1());
                if (e1Var.C1()) {
                    L(s, 1, "gmp_version", Long.valueOf(e1Var.F()));
                }
                if (e1Var.H()) {
                    L(s, 1, "uploading_gmp_version", Long.valueOf(e1Var.I()));
                }
                if (e1Var.p0()) {
                    L(s, 1, "dynamite_version", Long.valueOf(e1Var.q0()));
                }
                if (e1Var.a0()) {
                    L(s, 1, "config_version", Long.valueOf(e1Var.b0()));
                }
                L(s, 1, "gmp_app_id", e1Var.S());
                L(s, 1, "admob_app_id", e1Var.o0());
                L(s, 1, "app_id", e1Var.A1());
                L(s, 1, "app_version", e1Var.B1());
                if (e1Var.X()) {
                    L(s, 1, "app_version_major", Integer.valueOf(e1Var.Y()));
                }
                L(s, 1, "firebase_instance_id", e1Var.W());
                if (e1Var.N()) {
                    L(s, 1, "dev_cert_hash", Long.valueOf(e1Var.O()));
                }
                L(s, 1, "app_store", e1Var.z1());
                if (e1Var.V0()) {
                    L(s, 1, "upload_timestamp_millis", Long.valueOf(e1Var.W0()));
                }
                if (e1Var.b1()) {
                    L(s, 1, "start_timestamp_millis", Long.valueOf(e1Var.c1()));
                }
                if (e1Var.h1()) {
                    L(s, 1, "end_timestamp_millis", Long.valueOf(e1Var.i1()));
                }
                if (e1Var.m1()) {
                    L(s, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(e1Var.n1()));
                }
                if (e1Var.q1()) {
                    L(s, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(e1Var.r1()));
                }
                L(s, 1, "app_instance_id", e1Var.M());
                L(s, 1, "resettable_device_id", e1Var.J());
                L(s, 1, "device_id", e1Var.Z());
                L(s, 1, "ds_id", e1Var.e0());
                if (e1Var.K()) {
                    L(s, 1, "limited_ad_tracking", Boolean.valueOf(e1Var.L()));
                }
                L(s, 1, "os_version", e1Var.u1());
                L(s, 1, "device_model", e1Var.v1());
                L(s, 1, "user_default_language", e1Var.w1());
                if (e1Var.x1()) {
                    L(s, 1, "time_zone_offset_minutes", Integer.valueOf(e1Var.y1()));
                }
                if (e1Var.P()) {
                    L(s, 1, "bundle_sequential_index", Integer.valueOf(e1Var.Q()));
                }
                if (e1Var.T()) {
                    L(s, 1, "service_upload", Boolean.valueOf(e1Var.U()));
                }
                L(s, 1, "health_monitor", e1Var.R());
                if (!this.a.g.o(p.M0) && e1Var.c0() && e1Var.d0() != 0) {
                    L(s, 1, "android_id", Long.valueOf(e1Var.d0()));
                }
                if (e1Var.f0()) {
                    L(s, 1, "retry_counter", Integer.valueOf(e1Var.n0()));
                }
                List<i1> I0 = e1Var.I0();
                if (I0 != null) {
                    for (i1 i1Var : I0) {
                        if (i1Var != null) {
                            H(s, 2);
                            s.append("user_property {\n");
                            Double d = null;
                            L(s, 2, "set_timestamp_millis", i1Var.y() ? Long.valueOf(i1Var.z()) : null);
                            L(s, 2, "name", d().y(i1Var.D()));
                            L(s, 2, "string_value", i1Var.G());
                            L(s, 2, "int_value", i1Var.H() ? Long.valueOf(i1Var.I()) : null);
                            if (i1Var.J()) {
                                d = Double.valueOf(i1Var.K());
                            }
                            L(s, 2, "double_value", d);
                            H(s, 2);
                            s.append("}\n");
                        }
                    }
                }
                List<y0> V = e1Var.V();
                if (V != null) {
                    for (y0 y0Var : V) {
                        if (y0Var != null) {
                            H(s, 2);
                            s.append("audience_membership {\n");
                            if (y0Var.x()) {
                                L(s, 2, "audience_id", Integer.valueOf(y0Var.y()));
                            }
                            if (y0Var.D()) {
                                L(s, 2, "new_audience", Boolean.valueOf(y0Var.E()));
                            }
                            K(s, 2, "current_data", y0Var.A());
                            if (y0Var.B()) {
                                K(s, 2, "previous_data", y0Var.C());
                            }
                            H(s, 2);
                            s.append("}\n");
                        }
                    }
                }
                List<a1> w02 = e1Var.w0();
                if (w02 != null) {
                    for (a1 a1Var : w02) {
                        if (a1Var != null) {
                            H(s, 2);
                            s.append("event {\n");
                            L(s, 2, "name", d().u(a1Var.F()));
                            if (a1Var.G()) {
                                L(s, 2, "timestamp_millis", Long.valueOf(a1Var.H()));
                            }
                            if (a1Var.I()) {
                                L(s, 2, "previous_timestamp_millis", Long.valueOf(a1Var.J()));
                            }
                            if (a1Var.K()) {
                                L(s, 2, "count", Integer.valueOf(a1Var.L()));
                            }
                            if (a1Var.D() != 0) {
                                M(s, 2, a1Var.v());
                            }
                            H(s, 2);
                            s.append("}\n");
                        }
                    }
                }
                H(s, 1);
                s.append("}\n");
            }
        }
        s.append("}\n");
        return s.toString();
    }
}
