package m0.h.a.b.f.b;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import m0.h.a.b.e.e.n0;
import m0.h.a.b.e.e.p0;

public abstract class ea {
    public String a;
    public int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;

    public ea(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static Boolean b(long j, n0 n0Var) {
        try {
            return f(new BigDecimal(j), n0Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean c(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    public static Boolean d(String str, n0 n0Var) {
        if (!o9.P(str)) {
            return null;
        }
        try {
            return f(new BigDecimal(str), n0Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean e(String str, p0 p0Var, w3 w3Var) {
        List<String> list;
        boolean z;
        p0.b bVar = p0.b.REGEXP;
        p0.b bVar2 = p0.b.IN_LIST;
        Objects.requireNonNull(p0Var, "null reference");
        if (str == null || !p0Var.u() || p0Var.v() == p0.b.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        if (p0Var.v() == bVar2) {
            if (p0Var.B() == 0) {
                return null;
            }
        } else if (!p0Var.w()) {
            return null;
        }
        p0.b v = p0Var.v();
        boolean z2 = p0Var.z();
        String x = (z2 || v == bVar || v == bVar2) ? p0Var.x() : p0Var.x().toUpperCase(Locale.ENGLISH);
        if (p0Var.B() == 0) {
            list = null;
        } else {
            list = p0Var.A();
            if (!z2) {
                ArrayList arrayList = new ArrayList(list.size());
                for (String str2 : list) {
                    arrayList.add(str2.toUpperCase(Locale.ENGLISH));
                }
                list = Collections.unmodifiableList(arrayList);
            }
        }
        String str3 = v == bVar ? x : null;
        if (v == bVar2) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (x == null) {
            return null;
        }
        if (!z2 && v != bVar) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (aa.a[v.ordinal()]) {
            case 1:
                try {
                    return Boolean.valueOf(Pattern.compile(str3, z2 ? 0 : 66).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (w3Var == null) {
                        return null;
                    }
                    w3Var.i.b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    return null;
                }
            case 2:
                z = str.startsWith(x);
                break;
            case 3:
                z = str.endsWith(x);
                break;
            case 4:
                z = str.contains(x);
                break;
            case 5:
                z = str.equals(x);
                break;
            case 6:
                z = list.contains(str);
                break;
            default:
                return null;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0083, code lost:
        if (r3 != null) goto L_0x0085;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Boolean f(java.math.BigDecimal r9, m0.h.a.b.e.e.n0 r10, double r11) {
        /*
        // Method dump skipped, instructions count: 271
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.ea.f(java.math.BigDecimal, m0.h.a.b.e.e.n0, double):java.lang.Boolean");
    }

    public abstract int a();

    public abstract boolean g();

    public abstract boolean h();
}
