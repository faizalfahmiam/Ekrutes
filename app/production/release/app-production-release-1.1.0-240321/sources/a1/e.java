package a1;

import com.karumi.dexter.BuildConfig;
import java.util.concurrent.TimeUnit;
import p0.d0.g;
import p0.z.c.f;
import p0.z.c.i;

public final class e {
    public static final e n;
    public static final a o = new a(null);
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public String m;

    public static final class a {
        public a(f fVar) {
        }

        public final int a(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                if (g.b(str2, str.charAt(i), false, 2)) {
                    return i;
                }
                i++;
            }
            return str.length();
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00e6  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00ea  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final a1.e b(a1.v r27) {
            /*
            // Method dump skipped, instructions count: 423
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.e.a.b(a1.v):a1.e");
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (timeUnit != null) {
            long j2 = (long) Integer.MAX_VALUE;
            long seconds = timeUnit.toSeconds(j2);
            n = new e(false, false, -1, -1, false, false, false, seconds > j2 ? Integer.MAX_VALUE : (int) seconds, -1, true, false, false, null, null);
            return;
        }
        i.f("timeUnit");
        throw null;
    }

    public e(boolean z, boolean z2, int i2, int i3, boolean z3, boolean z4, boolean z5, int i4, int i5, boolean z6, boolean z7, boolean z8, String str, f fVar) {
        this.a = z;
        this.b = z2;
        this.c = i2;
        this.d = i3;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = i4;
        this.i = i5;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = str;
    }

    public String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a) {
            sb.append("no-cache, ");
        }
        if (this.b) {
            sb.append("no-store, ");
        }
        if (this.c != -1) {
            sb.append("max-age=");
            sb.append(this.c);
            sb.append(", ");
        }
        if (this.d != -1) {
            sb.append("s-maxage=");
            sb.append(this.d);
            sb.append(", ");
        }
        if (this.e) {
            sb.append("private, ");
        }
        if (this.f) {
            sb.append("public, ");
        }
        if (this.g) {
            sb.append("must-revalidate, ");
        }
        if (this.h != -1) {
            sb.append("max-stale=");
            sb.append(this.h);
            sb.append(", ");
        }
        if (this.i != -1) {
            sb.append("min-fresh=");
            sb.append(this.i);
            sb.append(", ");
        }
        if (this.j) {
            sb.append("only-if-cached, ");
        }
        if (this.k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        i.b(sb2, "StringBuilder().apply(builderAction).toString()");
        this.m = sb2;
        return sb2;
    }
}
