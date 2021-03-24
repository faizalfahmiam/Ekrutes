package y0;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import n0.z.c.f;
import n0.z.c.i;

public final class y {
    public static final Pattern d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    public static final a f = null;
    public final String a;
    public final String b;
    public final String c;

    public static final class a {
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00aa A[LOOP:0: B:5:0x0049->B:30:0x00aa, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x00af A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final y0.y a(java.lang.String r13) {
            /*
            // Method dump skipped, instructions count: 311
            */
            throw new UnsupportedOperationException("Method not decompiled: y0.y.a.a(java.lang.String):y0.y");
        }

        public static final y b(String str) {
            if (str != null) {
                try {
                    return a(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            } else {
                i.f("$this$toMediaTypeOrNull");
                throw null;
            }
        }
    }

    public y(String str, String str2, String str3, String str4, f fVar) {
        this.a = str;
        this.b = str2;
        this.c = str4;
    }

    public static final y b(String str) {
        return a.a(str);
    }

    public final Charset a(Charset charset) {
        try {
            String str = this.c;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && i.a(((y) obj).a, this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
