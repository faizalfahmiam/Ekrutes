package m0.h.a.b.f.b;

import android.text.TextUtils;
import java.util.Map;
import m0.g.a.a.c;
import m0.h.a.b.b.p.d;
import m0.h.a.b.e.e.g4;
import m0.h.a.b.e.e.h8;
import m0.h.a.b.e.e.n4;
import m0.h.a.b.e.e.s0;
import m0.h.a.b.e.e.t0;
import m0.h.a.b.e.e.u0;
import s0.e.a;

public final class v4 extends i9 implements b {
    public final Map<String, Map<String, String>> d = new a();
    public final Map<String, Map<String, Boolean>> e = new a();
    public final Map<String, Map<String, Boolean>> f = new a();
    public final Map<String, t0> g = new a();
    public final Map<String, Map<String, Integer>> h = new a();
    public final Map<String, String> i = new a();

    public v4(k9 k9Var) {
        super(k9Var);
    }

    public static Map<String, String> u(t0 t0Var) {
        a aVar = new a();
        for (u0 u0Var : t0Var.B()) {
            aVar.put(u0Var.u(), u0Var.v());
        }
        return aVar;
    }

    public final boolean A(String str) {
        b();
        t0 s = s(str);
        if (s == null) {
            return false;
        }
        return s.E();
    }

    public final long B(String str) {
        String g2 = g(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(g2)) {
            return 0;
        }
        try {
            return Long.parseLong(g2);
        } catch (NumberFormatException e2) {
            j().i.c("Unable to parse timezone offset. appId", w3.s(str), e2);
            return 0;
        }
    }

    public final boolean C(String str) {
        return "1".equals(g(str, "measurement.upload.blacklist_internal"));
    }

    public final boolean D(String str) {
        return "1".equals(g(str, "measurement.upload.blacklist_public"));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007a, code lost:
        if (r2 != null) goto L_0x0043;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(java.lang.String r12) {
        /*
        // Method dump skipped, instructions count: 217
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.v4.E(java.lang.String):void");
    }

    @Override // m0.h.a.b.f.b.b
    public final String g(String str, String str2) {
        b();
        E(str);
        Map<String, String> map = this.d.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @Override // m0.h.a.b.f.b.i9
    public final boolean o() {
        return false;
    }

    public final t0 s(String str) {
        m();
        b();
        c.e(str);
        E(str);
        return this.g.get(str);
    }

    public final t0 t(String str, byte[] bArr) {
        w3 j;
        if (bArr == null) {
            return t0.G();
        }
        try {
            t0 t0Var = (t0) ((g4) ((t0.a) o9.x(t0.F(), bArr)).r());
            y3 y3Var = j().n;
            String str2 = null;
            Long valueOf = t0Var.x() ? Long.valueOf(t0Var.y()) : null;
            if (t0Var.z()) {
                str2 = t0Var.A();
            }
            y3Var.c("Parsed config. version, gmp_app_id", valueOf, str2);
            return t0Var;
        } catch (n4 e2) {
            e = e2;
            j = j();
            j.i.c("Unable to merge remote config. appId", w3.s(str), e);
            return t0.G();
        } catch (RuntimeException e3) {
            e = e3;
            j = j();
            j.i.c("Unable to merge remote config. appId", w3.s(str), e);
            return t0.G();
        }
    }

    public final void v(String str, t0.a aVar) {
        a aVar2 = new a();
        a aVar3 = new a();
        a aVar4 = new a();
        for (int i2 = 0; i2 < ((t0) aVar.g).C(); i2++) {
            s0.a aVar5 = (s0.a) ((t0) aVar.g).u(i2).t();
            if (TextUtils.isEmpty(aVar5.s())) {
                j().i.a("EventConfig contained null event name");
            } else {
                String A = d.A(aVar5.s(), z5.a, z5.b);
                if (!TextUtils.isEmpty(A)) {
                    if (aVar5.h) {
                        aVar5.p();
                        aVar5.h = false;
                    }
                    s0.v((s0) aVar5.g, A);
                    if (aVar.h) {
                        aVar.p();
                        aVar.h = false;
                    }
                    t0.w((t0) aVar.g, i2, (s0) ((g4) aVar5.r()));
                }
                aVar2.put(aVar5.s(), Boolean.valueOf(((s0) aVar5.g).w()));
                aVar3.put(aVar5.s(), Boolean.valueOf(((s0) aVar5.g).x()));
                if (((s0) aVar5.g).y()) {
                    if (aVar5.t() < 2 || aVar5.t() > 65535) {
                        j().i.c("Invalid sampling rate. Event name, sample rate", aVar5.s(), Integer.valueOf(aVar5.t()));
                    } else {
                        aVar4.put(aVar5.s(), Integer.valueOf(aVar5.t()));
                    }
                }
            }
        }
        this.e.put(str, aVar2);
        this.f.put(str, aVar3);
        this.h.put(str, aVar4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:74:0x029c, code lost:
        r5.c(r10, r11, java.lang.Integer.valueOf(r9));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean w(java.lang.String r22, byte[] r23, java.lang.String r24) {
        /*
        // Method dump skipped, instructions count: 989
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.v4.w(java.lang.String, byte[], java.lang.String):boolean");
    }

    public final boolean x(String str, String str2) {
        Boolean bool;
        b();
        E(str);
        if ("1".equals(g(str, "measurement.upload.blacklist_internal")) && s9.s0(str2)) {
            return true;
        }
        if ("1".equals(g(str, "measurement.upload.blacklist_public")) && s9.U(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.e.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean y(String str, String str2) {
        Boolean bool;
        b();
        E(str);
        if ("ecommerce_purchase".equals(str2)) {
            return true;
        }
        if (h8.b() && this.a.g.o(p.J0) && ("purchase".equals(str2) || "refund".equals(str2))) {
            return true;
        }
        Map<String, Boolean> map = this.f.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int z(String str, String str2) {
        Integer num;
        b();
        E(str);
        Map<String, Integer> map = this.h.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }
}
