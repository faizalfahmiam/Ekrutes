package o0.h.a.b.f.b;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.b.a.a.a;
import o0.h.a.b.b.p.c;

public final class w3 extends y5 {
    public char c = 0;
    public long d = -1;
    public String e;
    public final y3 f = new y3(this, 6, false, false);
    public final y3 g = new y3(this, 6, true, false);
    public final y3 h = new y3(this, 6, false, true);
    public final y3 i = new y3(this, 5, false, false);
    public final y3 j = new y3(this, 5, true, false);
    public final y3 k = new y3(this, 5, false, true);
    public final y3 l = new y3(this, 4, false, false);
    public final y3 m = new y3(this, 3, false, false);
    public final y3 n = new y3(this, 2, false, false);

    public w3(a5 a5Var) {
        super(a5Var);
    }

    public static Object s(String str) {
        if (str == null) {
            return null;
        }
        return new b4(str);
    }

    public static String t(boolean z, Object obj) {
        String className;
        String str = BuildConfig.FLAVOR;
        if (obj == null) {
            return str;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf((long) ((Integer) obj).intValue());
        }
        int i2 = 0;
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l2 = (Long) obj;
            if (Math.abs(l2.longValue()) < 100) {
                return String.valueOf(obj);
            }
            if (String.valueOf(obj).charAt(0) == '-') {
                str = "-";
            }
            String valueOf = String.valueOf(Math.abs(l2.longValue()));
            long round = Math.round(Math.pow(10.0d, (double) (valueOf.length() - 1)));
            long round2 = Math.round(Math.pow(10.0d, (double) valueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(str.length() + str.length() + 43);
            sb.append(str);
            sb.append(round);
            sb.append("...");
            sb.append(str);
            sb.append(round2);
            return sb.toString();
        } else if (obj instanceof Boolean) {
            return String.valueOf(obj);
        } else {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
                String z2 = z(a5.class.getCanonicalName());
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i2];
                    if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && z(className).equals(z2)) {
                        sb2.append(": ");
                        sb2.append(stackTraceElement);
                        break;
                    }
                    i2++;
                }
                return sb2.toString();
            } else if (obj instanceof b4) {
                return ((b4) obj).a;
            } else {
                if (z) {
                    return "-";
                }
                return String.valueOf(obj);
            }
        }
    }

    public static String u(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = BuildConfig.FLAVOR;
        if (str == null) {
            str = str2;
        }
        String t = t(z, obj);
        String t2 = t(z, obj2);
        String t3 = t(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(t)) {
            sb.append(str2);
            sb.append(t);
            str2 = str3;
        }
        if (!TextUtils.isEmpty(t2)) {
            sb.append(str2);
            sb.append(t2);
        } else {
            str3 = str2;
        }
        if (!TextUtils.isEmpty(t3)) {
            sb.append(str3);
            sb.append(t3);
        }
        return sb.toString();
    }

    public static String z(String str) {
        if (TextUtils.isEmpty(str)) {
            return BuildConfig.FLAVOR;
        }
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    public final y3 A() {
        return this.f;
    }

    public final y3 B() {
        return this.i;
    }

    public final y3 C() {
        return this.k;
    }

    public final y3 D() {
        return this.m;
    }

    public final y3 E() {
        return this.n;
    }

    public final String F() {
        long j2;
        Pair<String, Long> pair;
        q4 q4Var = l().d;
        q4Var.e.b();
        q4Var.e.b();
        long j3 = q4Var.e.w().getLong(q4Var.a, 0);
        if (j3 == 0) {
            q4Var.a();
            j2 = 0;
        } else {
            Objects.requireNonNull((c) q4Var.e.a.n);
            j2 = Math.abs(j3 - System.currentTimeMillis());
        }
        long j4 = q4Var.d;
        if (j2 >= j4) {
            if (j2 > (j4 << 1)) {
                q4Var.a();
            } else {
                String string = q4Var.e.w().getString(q4Var.c, null);
                long j5 = q4Var.e.w().getLong(q4Var.b, 0);
                q4Var.a();
                pair = (string == null || j5 <= 0) ? j4.D : new Pair<>(string, Long.valueOf(j5));
                if (pair != null || pair == j4.D) {
                    return null;
                }
                String valueOf = String.valueOf(pair.second);
                String str = (String) pair.first;
                StringBuilder sb = new StringBuilder(a.b(str, valueOf.length() + 1));
                sb.append(valueOf);
                sb.append(":");
                sb.append(str);
                return sb.toString();
            }
        }
        pair = null;
        if (pair != null) {
        }
        return null;
    }

    @Override // o0.h.a.b.f.b.y5
    public final boolean q() {
        return false;
    }

    public final void v(int i2, String str) {
        Log.println(i2, y(), str);
    }

    public final void w(int i2, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        String str2;
        if (!z && Log.isLoggable(y(), i2)) {
            Log.println(i2, y(), u(false, str, obj, obj2, obj3));
        }
        if (!z2 && i2 >= 5) {
            Objects.requireNonNull(str, "null reference");
            x4 x4Var = this.a.j;
            if (x4Var == null) {
                str2 = "Scheduler not set. Not logging error/warn";
            } else if (!x4Var.r()) {
                str2 = "Scheduler not initialized. Not logging error/warn";
            } else {
                if (i2 < 0) {
                    i2 = 0;
                }
                x4Var.v(new z3(this, i2 >= 9 ? 8 : i2, str, obj, obj2, obj3));
                return;
            }
            v(6, str2);
        }
    }

    public final boolean x(int i2) {
        return Log.isLoggable(y(), i2);
    }

    public final String y() {
        String str;
        synchronized (this) {
            if (this.e == null) {
                a5 a5Var = this.a;
                String str2 = a5Var.d;
                if (str2 == null) {
                    ga gaVar = a5Var.g.a.f;
                    str2 = "FA";
                }
                this.e = str2;
            }
            str = this.e;
        }
        return str;
    }
}
