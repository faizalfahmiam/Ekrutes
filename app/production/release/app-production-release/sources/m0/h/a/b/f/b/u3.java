package m0.h.a.b.f.b;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import m0.b.a.a.a;
import m0.g.a.a.c;
import m0.h.a.b.e.e.h8;

public final class u3 extends y5 {
    public static final AtomicReference<String[]> c = new AtomicReference<>();
    public static final AtomicReference<String[]> d = new AtomicReference<>();
    public static final AtomicReference<String[]> e = new AtomicReference<>();

    public u3(a5 a5Var) {
        super(a5Var);
    }

    public static String v(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        Objects.requireNonNull(atomicReference, "null reference");
        c.a(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (s9.q0(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    if (strArr3[i] == null) {
                        strArr3[i] = strArr2[i] + "(" + strArr[i] + ")";
                    }
                    str2 = strArr3[i];
                }
                return str2;
            }
        }
        return str;
    }

    @Override // m0.h.a.b.f.b.y5
    public final boolean q() {
        return false;
    }

    public final String s(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!z()) {
            return bundle.toString();
        }
        StringBuilder s = a.s("Bundle[{");
        for (String str : bundle.keySet()) {
            if (s.length() != 8) {
                s.append(", ");
            }
            s.append(x(str));
            s.append("=");
            if (!h8.b() || !this.a.g.o(p.E0)) {
                s.append(bundle.get(str));
            } else {
                Object obj = bundle.get(str);
                s.append(obj instanceof Bundle ? w(new Object[]{obj}) : obj instanceof Object[] ? w((Object[]) obj) : obj instanceof ArrayList ? w(((ArrayList) obj).toArray()) : String.valueOf(obj));
            }
        }
        s.append("}]");
        return s.toString();
    }

    public final String t(n nVar) {
        if (!z()) {
            return nVar.toString();
        }
        StringBuilder s = a.s("origin=");
        s.append(nVar.h);
        s.append(",name=");
        s.append(u(nVar.f));
        s.append(",params=");
        m mVar = nVar.g;
        s.append(mVar == null ? null : !z() ? mVar.toString() : s(mVar.h()));
        return s.toString();
    }

    public final String u(String str) {
        if (str == null) {
            return null;
        }
        return !z() ? str : v(str, z5.b, z5.a, c);
    }

    public final String w(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder s = a.s("[");
        for (Object obj : objArr) {
            String s2 = obj instanceof Bundle ? s((Bundle) obj) : String.valueOf(obj);
            if (s2 != null) {
                if (s.length() != 1) {
                    s.append(", ");
                }
                s.append(s2);
            }
        }
        s.append("]");
        return s.toString();
    }

    public final String x(String str) {
        if (str == null) {
            return null;
        }
        return !z() ? str : v(str, b6.b, b6.a, d);
    }

    public final String y(String str) {
        if (str == null) {
            return null;
        }
        if (!z()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return v(str, a6.b, a6.a, e);
        }
        return "experiment_id" + "(" + str + ")";
    }

    public final boolean z() {
        a5 a5Var = this.a;
        ga gaVar = a5Var.f;
        return a5Var.v() && this.a.j().x(3);
    }
}
