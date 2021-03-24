package o0.h.c.c0;

import com.karumi.dexter.R;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Objects;
import o0.b.a.a.a;

public class c implements Closeable, Flushable {
    public static final String[] n = new String[128];
    public static final String[] o;
    public final Writer f;
    public int[] g = new int[32];
    public int h = 0;
    public String i;
    public String j;
    public boolean k;
    public String l;
    public boolean m;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            n[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = n;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        o = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        V(6);
        this.j = ":";
        this.m = true;
        Objects.requireNonNull(writer, "out == null");
        this.f = writer;
    }

    public final void D() {
        if (this.i != null) {
            this.f.write(10);
            int i2 = this.h;
            for (int i3 = 1; i3 < i2; i3++) {
                this.f.write(this.i);
            }
        }
    }

    public c N() {
        if (this.l != null) {
            if (this.m) {
                d0();
            } else {
                this.l = null;
                return this;
            }
        }
        a();
        this.f.write("null");
        return this;
    }

    public final int U() {
        int i2 = this.h;
        if (i2 != 0) {
            return this.g[i2 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void V(int i2) {
        int i3 = this.h;
        int[] iArr = this.g;
        if (i3 == iArr.length) {
            this.g = Arrays.copyOf(iArr, i3 * 2);
        }
        int[] iArr2 = this.g;
        int i4 = this.h;
        this.h = i4 + 1;
        iArr2[i4] = i2;
    }

    public final void W(int i2) {
        this.g[this.h - 1] = i2;
    }

    public final void X(String str) {
        String str2;
        String[] strArr = n;
        this.f.write(34);
        int length = str.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char charAt = str.charAt(i3);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
            } else if (charAt == 8232) {
                str2 = "\\u2028";
            } else if (charAt == 8233) {
                str2 = "\\u2029";
            }
            if (i2 < i3) {
                this.f.write(str, i2, i3 - i2);
            }
            this.f.write(str2);
            i2 = i3 + 1;
        }
        if (i2 < length) {
            this.f.write(str, i2, length - i2);
        }
        this.f.write(34);
    }

    public c Y(long j2) {
        d0();
        a();
        this.f.write(Long.toString(j2));
        return this;
    }

    public c Z(Boolean bool) {
        if (bool == null) {
            return N();
        }
        d0();
        a();
        this.f.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public final void a() {
        int U = U();
        if (U == 1) {
            W(2);
        } else if (U == 2) {
            this.f.append(',');
        } else if (U != 4) {
            if (U != 6) {
                if (U != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.k) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            W(7);
            return;
        } else {
            this.f.append((CharSequence) this.j);
            W(5);
            return;
        }
        D();
    }

    public c a0(Number number) {
        if (number == null) {
            return N();
        }
        d0();
        String obj = number.toString();
        if (this.k || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            a();
            this.f.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public c b0(String str) {
        if (str == null) {
            return N();
        }
        d0();
        a();
        X(str);
        return this;
    }

    public c c0(boolean z) {
        d0();
        a();
        this.f.write(z ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f.close();
        int i2 = this.h;
        if (i2 > 1 || (i2 == 1 && this.g[i2 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.h = 0;
    }

    public final void d0() {
        if (this.l != null) {
            int U = U();
            if (U == 5) {
                this.f.write(44);
            } else if (U != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            D();
            W(4);
            X(this.l);
            this.l = null;
        }
    }

    public c f() {
        d0();
        a();
        V(1);
        this.f.write(91);
        return this;
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.h != 0) {
            this.f.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public c g() {
        d0();
        a();
        V(3);
        this.f.write(R.styleable.AppCompatTheme_windowMinWidthMinor);
        return this;
    }

    public final c h(int i2, int i3, char c) {
        int U = U();
        if (U != i3 && U != i2) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.l == null) {
            this.h--;
            if (U == i3) {
                D();
            }
            this.f.write(c);
            return this;
        } else {
            StringBuilder s = a.s("Dangling name: ");
            s.append(this.l);
            throw new IllegalStateException(s.toString());
        }
    }

    public c i() {
        h(1, 2, ']');
        return this;
    }

    public c l() {
        h(3, 5, '}');
        return this;
    }

    public c u(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.l != null) {
            throw new IllegalStateException();
        } else if (this.h != 0) {
            this.l = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }
}
