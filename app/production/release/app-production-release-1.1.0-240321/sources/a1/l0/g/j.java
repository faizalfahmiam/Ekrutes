package a1.l0.g;

import a1.b0;
import com.karumi.dexter.BuildConfig;
import java.net.ProtocolException;
import o0.b.a.a.a;
import p0.d0.g;
import p0.z.c.i;

public final class j {
    public final b0 a;
    public final int b;
    public final String c;

    public j(b0 b0Var, int i, String str) {
        if (b0Var == null) {
            i.f("protocol");
            throw null;
        } else if (str != null) {
            this.a = b0Var;
            this.b = i;
            this.c = str;
        } else {
            i.f("message");
            throw null;
        }
    }

    public static final j a(String str) {
        String str2;
        b0 b0Var = b0.HTTP_1_0;
        if (str != null) {
            int i = 9;
            if (g.C(str, "HTTP/1.", false)) {
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException(a.h("Unexpected status line: ", str));
                }
                int charAt = str.charAt(7) - '0';
                if (charAt != 0) {
                    if (charAt == 1) {
                        b0Var = b0.HTTP_1_1;
                    } else {
                        throw new ProtocolException(a.h("Unexpected status line: ", str));
                    }
                }
            } else if (g.C(str, "ICY ", false)) {
                i = 4;
            } else {
                throw new ProtocolException(a.h("Unexpected status line: ", str));
            }
            int i2 = i + 3;
            if (str.length() >= i2) {
                try {
                    String substring = str.substring(i, i2);
                    i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    int parseInt = Integer.parseInt(substring);
                    if (str.length() <= i2) {
                        str2 = BuildConfig.FLAVOR;
                    } else if (str.charAt(i2) == ' ') {
                        str2 = str.substring(i + 4);
                        i.b(str2, "(this as java.lang.String).substring(startIndex)");
                    } else {
                        throw new ProtocolException(a.h("Unexpected status line: ", str));
                    }
                    return new j(b0Var, parseInt, str2);
                } catch (NumberFormatException unused) {
                    throw new ProtocolException(a.h("Unexpected status line: ", str));
                }
            } else {
                throw new ProtocolException(a.h("Unexpected status line: ", str));
            }
        } else {
            i.f("statusLine");
            throw null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a == b0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.c);
        String sb2 = sb.toString();
        i.b(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
