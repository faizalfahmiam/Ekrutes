package m0.h.c.c0;

import com.karumi.dexter.R;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import m0.h.c.a0.q;

public class a implements Closeable {
    public static final char[] u = ")]}'\n".toCharArray();
    public final Reader f;
    public boolean g = false;
    public final char[] h = new char[1024];
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public long n;
    public int o;
    public String p;
    public int[] q;
    public int r;
    public String[] s;
    public int[] t;

    /* renamed from: m0.h.c.c0.a$a  reason: collision with other inner class name */
    public class C0096a extends q {
    }

    static {
        q.a = new C0096a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.q = iArr;
        this.r = 0;
        this.r = 0 + 1;
        iArr[0] = 6;
        this.s = new String[32];
        this.t = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f = reader;
    }

    public String D() {
        StringBuilder q2 = m0.b.a.a.a.q('$');
        int i2 = this.r;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.q[i3];
            if (i4 == 1 || i4 == 2) {
                q2.append('[');
                q2.append(this.t[i3]);
                q2.append(']');
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                q2.append('.');
                String[] strArr = this.s;
                if (strArr[i3] != null) {
                    q2.append(strArr[i3]);
                }
            }
        }
        return q2.toString();
    }

    public boolean N() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        return (i2 == 2 || i2 == 4) ? false : true;
    }

    public final boolean U(char c) {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (!(c == '/' || c == '=')) {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case R.styleable.AppCompatTheme_ratingBarStyleIndicator:
                        case R.styleable.AppCompatTheme_searchViewStyle:
                            return false;
                        case R.styleable.AppCompatTheme_ratingBarStyleSmall:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        g();
        return false;
    }

    public String V() {
        StringBuilder u2 = m0.b.a.a.a.u(" at line ", this.k + 1, " column ", (this.i - this.l) + 1, " path ");
        u2.append(D());
        return u2.toString();
    }

    public boolean W() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 5) {
            this.m = 0;
            int[] iArr = this.t;
            int i3 = this.r - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        } else if (i2 == 6) {
            this.m = 0;
            int[] iArr2 = this.t;
            int i4 = this.r - 1;
            iArr2[i4] = iArr2[i4] + 1;
            return false;
        } else {
            StringBuilder s2 = m0.b.a.a.a.s("Expected a boolean but was ");
            s2.append(g0());
            s2.append(V());
            throw new IllegalStateException(s2.toString());
        }
    }

    public double X() {
        String str;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 15) {
            this.m = 0;
            int[] iArr = this.t;
            int i3 = this.r - 1;
            iArr[i3] = iArr[i3] + 1;
            return (double) this.n;
        }
        if (i2 == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else {
            if (i2 == 8 || i2 == 9) {
                str = d0(i2 == 8 ? '\'' : '\"');
            } else if (i2 == 10) {
                str = f0();
            } else if (i2 != 11) {
                StringBuilder s2 = m0.b.a.a.a.s("Expected a double but was ");
                s2.append(g0());
                s2.append(V());
                throw new IllegalStateException(s2.toString());
            }
            this.p = str;
        }
        this.m = 11;
        double parseDouble = Double.parseDouble(this.p);
        if (this.g || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.p = null;
            this.m = 0;
            int[] iArr2 = this.t;
            int i4 = this.r - 1;
            iArr2[i4] = iArr2[i4] + 1;
            return parseDouble;
        }
        throw new d("JSON forbids NaN and infinities: " + parseDouble + V());
    }

    public int Y() {
        String str;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 15) {
            long j2 = this.n;
            int i3 = (int) j2;
            if (j2 == ((long) i3)) {
                this.m = 0;
                int[] iArr = this.t;
                int i4 = this.r - 1;
                iArr[i4] = iArr[i4] + 1;
                return i3;
            }
            StringBuilder s2 = m0.b.a.a.a.s("Expected an int but was ");
            s2.append(this.n);
            s2.append(V());
            throw new NumberFormatException(s2.toString());
        }
        if (i2 == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else if (i2 == 8 || i2 == 9 || i2 == 10) {
            if (i2 == 10) {
                str = f0();
            } else {
                str = d0(i2 == 8 ? '\'' : '\"');
            }
            this.p = str;
            try {
                int parseInt = Integer.parseInt(this.p);
                this.m = 0;
                int[] iArr2 = this.t;
                int i5 = this.r - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder s3 = m0.b.a.a.a.s("Expected an int but was ");
            s3.append(g0());
            s3.append(V());
            throw new IllegalStateException(s3.toString());
        }
        this.m = 11;
        double parseDouble = Double.parseDouble(this.p);
        int i6 = (int) parseDouble;
        if (((double) i6) == parseDouble) {
            this.p = null;
            this.m = 0;
            int[] iArr3 = this.t;
            int i7 = this.r - 1;
            iArr3[i7] = iArr3[i7] + 1;
            return i6;
        }
        StringBuilder s4 = m0.b.a.a.a.s("Expected an int but was ");
        s4.append(this.p);
        s4.append(V());
        throw new NumberFormatException(s4.toString());
    }

    public long Z() {
        String str;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 15) {
            this.m = 0;
            int[] iArr = this.t;
            int i3 = this.r - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.n;
        }
        if (i2 == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else if (i2 == 8 || i2 == 9 || i2 == 10) {
            if (i2 == 10) {
                str = f0();
            } else {
                str = d0(i2 == 8 ? '\'' : '\"');
            }
            this.p = str;
            try {
                long parseLong = Long.parseLong(this.p);
                this.m = 0;
                int[] iArr2 = this.t;
                int i4 = this.r - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder s2 = m0.b.a.a.a.s("Expected a long but was ");
            s2.append(g0());
            s2.append(V());
            throw new IllegalStateException(s2.toString());
        }
        this.m = 11;
        double parseDouble = Double.parseDouble(this.p);
        long j2 = (long) parseDouble;
        if (((double) j2) == parseDouble) {
            this.p = null;
            this.m = 0;
            int[] iArr3 = this.t;
            int i5 = this.r - 1;
            iArr3[i5] = iArr3[i5] + 1;
            return j2;
        }
        StringBuilder s3 = m0.b.a.a.a.s("Expected a long but was ");
        s3.append(this.p);
        s3.append(V());
        throw new NumberFormatException(s3.toString());
    }

    public void a() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 3) {
            h0(1);
            this.t[this.r - 1] = 0;
            this.m = 0;
            return;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Expected BEGIN_ARRAY but was ");
        s2.append(g0());
        s2.append(V());
        throw new IllegalStateException(s2.toString());
    }

    public String a0() {
        String str;
        char c;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 14) {
            str = f0();
        } else {
            if (i2 == 12) {
                c = '\'';
            } else if (i2 == 13) {
                c = '\"';
            } else {
                StringBuilder s2 = m0.b.a.a.a.s("Expected a name but was ");
                s2.append(g0());
                s2.append(V());
                throw new IllegalStateException(s2.toString());
            }
            str = d0(c);
        }
        this.m = 0;
        this.s[this.r - 1] = str;
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0051, code lost:
        if (r1 != '/') goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0053, code lost:
        r9.i = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0056, code lost:
        if (r4 != r2) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0058, code lost:
        r9.i = r4 - 1;
        r2 = u(2);
        r9.i++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0065, code lost:
        if (r2 != false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0067, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0068, code lost:
        g();
        r2 = r9.i;
        r4 = r0[r2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0071, code lost:
        if (r4 == '*') goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0073, code lost:
        if (r4 == '/') goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0075, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0076, code lost:
        r9.i = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007b, code lost:
        r9.i = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007f, code lost:
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0085, code lost:
        if ((r9.i + 2) <= r9.j) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008b, code lost:
        if (u(2) == false) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x008e, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0090, code lost:
        r1 = r9.h;
        r2 = r9.i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0096, code lost:
        if (r1[r2] != '\n') goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0098, code lost:
        r9.k++;
        r9.l = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a2, code lost:
        if (r4 >= 2) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b1, code lost:
        if (r9.h[r9.i + r4] == "*\/".charAt(r4)) goto L_0x00b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b3, code lost:
        r9.i++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b9, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00bc, code lost:
        if (r3 == false) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00c3, code lost:
        m0("Unterminated comment");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c9, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ca, code lost:
        r9.i = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00ce, code lost:
        if (r1 != '#') goto L_0x00d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00d0, code lost:
        g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00d8, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int b0(boolean r10) {
        /*
        // Method dump skipped, instructions count: 220
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.c.c0.a.b0(boolean):int");
    }

    public void c0() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 7) {
            this.m = 0;
            int[] iArr = this.t;
            int i3 = this.r - 1;
            iArr[i3] = iArr[i3] + 1;
            return;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Expected null but was ");
        s2.append(g0());
        s2.append(V());
        throw new IllegalStateException(s2.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.m = 0;
        this.q[0] = 8;
        this.r = 1;
        this.f.close();
    }

    public final String d0(char c) {
        char[] cArr = this.h;
        StringBuilder sb = null;
        while (true) {
            int i2 = this.i;
            int i3 = this.j;
            while (true) {
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    char c2 = cArr[i2];
                    if (c2 == c) {
                        this.i = i4;
                        int i5 = (i4 - i2) - 1;
                        if (sb == null) {
                            return new String(cArr, i2, i5);
                        }
                        sb.append(cArr, i2, i5);
                        return sb.toString();
                    } else if (c2 == '\\') {
                        this.i = i4;
                        int i6 = (i4 - i2) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i6 + 1) * 2, 16));
                        }
                        sb.append(cArr, i2, i6);
                        sb.append(i0());
                    } else {
                        if (c2 == '\n') {
                            this.k++;
                            this.l = i4;
                        }
                        i2 = i4;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i2 - i2) * 2, 16));
                    }
                    sb.append(cArr, i2, i2 - i2);
                    this.i = i2;
                    if (!u(1)) {
                        m0("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    public String e0() {
        String str;
        char c;
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 10) {
            str = f0();
        } else {
            if (i2 == 8) {
                c = '\'';
            } else if (i2 == 9) {
                c = '\"';
            } else if (i2 == 11) {
                str = this.p;
                this.p = null;
            } else if (i2 == 15) {
                str = Long.toString(this.n);
            } else if (i2 == 16) {
                str = new String(this.h, this.i, this.o);
                this.i += this.o;
            } else {
                StringBuilder s2 = m0.b.a.a.a.s("Expected a string but was ");
                s2.append(g0());
                s2.append(V());
                throw new IllegalStateException(s2.toString());
            }
            str = d0(c);
        }
        this.m = 0;
        int[] iArr = this.t;
        int i3 = this.r - 1;
        iArr[i3] = iArr[i3] + 1;
        return str;
    }

    public void f() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 1) {
            h0(3);
            this.m = 0;
            return;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Expected BEGIN_OBJECT but was ");
        s2.append(g0());
        s2.append(V());
        throw new IllegalStateException(s2.toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x004a, code lost:
        g();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String f0() {
        /*
        // Method dump skipped, instructions count: 166
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.c.c0.a.f0():java.lang.String");
    }

    public final void g() {
        if (!this.g) {
            m0("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
    }

    public b g0() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        switch (i2) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0203, code lost:
        if (U(r6) != false) goto L_0x018a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0205, code lost:
        if (r13 != 2) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0207, code lost:
        if (r15 == false) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x020d, code lost:
        if (r10 != Long.MIN_VALUE) goto L_0x0211;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x020f, code lost:
        if (r16 == false) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0215, code lost:
        if (r10 != 0) goto L_0x0219;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0217, code lost:
        if (r16 != false) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0219, code lost:
        if (r16 == false) goto L_0x021c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x021c, code lost:
        r10 = -r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x021d, code lost:
        r19.n = r10;
        r19.i += r9;
        r6 = 15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0229, code lost:
        if (r13 == 2) goto L_0x0231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x022c, code lost:
        if (r13 == 4) goto L_0x0231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x022f, code lost:
        if (r13 != 7) goto L_0x018a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0231, code lost:
        r19.o = r9;
        r6 = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0237, code lost:
        r19.m = r6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x02aa  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0174 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int h() {
        /*
        // Method dump skipped, instructions count: 786
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.c.c0.a.h():int");
    }

    public final void h0(int i2) {
        int i3 = this.r;
        int[] iArr = this.q;
        if (i3 == iArr.length) {
            int i4 = i3 * 2;
            this.q = Arrays.copyOf(iArr, i4);
            this.t = Arrays.copyOf(this.t, i4);
            this.s = (String[]) Arrays.copyOf(this.s, i4);
        }
        int[] iArr2 = this.q;
        int i5 = this.r;
        this.r = i5 + 1;
        iArr2[i5] = i2;
    }

    public void i() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 4) {
            int i3 = this.r - 1;
            this.r = i3;
            int[] iArr = this.t;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.m = 0;
            return;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Expected END_ARRAY but was ");
        s2.append(g0());
        s2.append(V());
        throw new IllegalStateException(s2.toString());
    }

    public final char i0() {
        int i2;
        int i3;
        if (this.i != this.j || u(1)) {
            char[] cArr = this.h;
            int i4 = this.i;
            int i5 = i4 + 1;
            this.i = i5;
            char c = cArr[i4];
            if (c == '\n') {
                this.k++;
                this.l = i5;
            } else if (!(c == '\"' || c == '\'' || c == '/' || c == '\\')) {
                if (c == 'b') {
                    return '\b';
                }
                if (c == 'f') {
                    return '\f';
                }
                if (c == 'n') {
                    return '\n';
                }
                if (c == 'r') {
                    return '\r';
                }
                if (c == 't') {
                    return '\t';
                }
                if (c != 'u') {
                    m0("Invalid escape sequence");
                    throw null;
                } else if (i5 + 4 <= this.j || u(4)) {
                    char c2 = 0;
                    int i6 = this.i;
                    int i7 = i6 + 4;
                    while (i6 < i7) {
                        char c3 = this.h[i6];
                        char c4 = (char) (c2 << 4);
                        if (c3 < '0' || c3 > '9') {
                            if (c3 >= 'a' && c3 <= 'f') {
                                i3 = c3 - 'a';
                            } else if (c3 < 'A' || c3 > 'F') {
                                StringBuilder s2 = m0.b.a.a.a.s("\\u");
                                s2.append(new String(this.h, this.i, 4));
                                throw new NumberFormatException(s2.toString());
                            } else {
                                i3 = c3 - 'A';
                            }
                            i2 = i3 + 10;
                        } else {
                            i2 = c3 - '0';
                        }
                        c2 = (char) (i2 + c4);
                        i6++;
                    }
                    this.i += 4;
                    return c2;
                } else {
                    m0("Unterminated escape sequence");
                    throw null;
                }
            }
            return c;
        }
        m0("Unterminated escape sequence");
        throw null;
    }

    public final void j0(char c) {
        char[] cArr = this.h;
        while (true) {
            int i2 = this.i;
            int i3 = this.j;
            while (true) {
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    char c2 = cArr[i2];
                    if (c2 == c) {
                        this.i = i4;
                        return;
                    } else if (c2 == '\\') {
                        this.i = i4;
                        i0();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.k++;
                            this.l = i4;
                        }
                        i2 = i4;
                    }
                } else {
                    this.i = i2;
                    if (!u(1)) {
                        m0("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    public final void k0() {
        char c;
        do {
            if (this.i < this.j || u(1)) {
                char[] cArr = this.h;
                int i2 = this.i;
                int i3 = i2 + 1;
                this.i = i3;
                c = cArr[i2];
                if (c == '\n') {
                    this.k++;
                    this.l = i3;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    public void l() {
        int i2 = this.m;
        if (i2 == 0) {
            i2 = h();
        }
        if (i2 == 2) {
            int i3 = this.r - 1;
            this.r = i3;
            this.s[i3] = null;
            int[] iArr = this.t;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.m = 0;
            return;
        }
        StringBuilder s2 = m0.b.a.a.a.s("Expected END_OBJECT but was ");
        s2.append(g0());
        s2.append(V());
        throw new IllegalStateException(s2.toString());
    }

    public void l0() {
        int i2;
        char c;
        int i3 = 0;
        do {
            int i4 = this.m;
            if (i4 == 0) {
                i4 = h();
            }
            if (i4 == 3) {
                h0(1);
            } else if (i4 == 1) {
                h0(3);
            } else if (i4 == 4 || i4 == 2) {
                this.r--;
                i3--;
                this.m = 0;
            } else if (i4 == 14 || i4 == 10) {
                while (true) {
                    i2 = 0;
                    while (true) {
                        int i5 = this.i + i2;
                        if (i5 < this.j) {
                            char c2 = this.h[i5];
                            if (!(c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ')) {
                                if (c2 != '#') {
                                    if (c2 != ',') {
                                        if (!(c2 == '/' || c2 == '=')) {
                                            if (!(c2 == '{' || c2 == '}' || c2 == ':')) {
                                                if (c2 != ';') {
                                                    switch (c2) {
                                                        case R.styleable.AppCompatTheme_ratingBarStyleIndicator:
                                                        case R.styleable.AppCompatTheme_searchViewStyle:
                                                            break;
                                                        case R.styleable.AppCompatTheme_ratingBarStyleSmall:
                                                            break;
                                                        default:
                                                            i2++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            this.i = i5;
                            if (!u(1)) {
                            }
                        }
                    }
                }
                g();
                this.i += i2;
                this.m = 0;
            } else {
                if (i4 == 8 || i4 == 12) {
                    c = '\'';
                } else if (i4 == 9 || i4 == 13) {
                    c = '\"';
                } else {
                    if (i4 == 16) {
                        this.i += this.o;
                    }
                    this.m = 0;
                }
                j0(c);
                this.m = 0;
            }
            i3++;
            this.m = 0;
        } while (i3 != 0);
        int[] iArr = this.t;
        int i6 = this.r;
        int i7 = i6 - 1;
        iArr[i7] = iArr[i7] + 1;
        this.s[i6 - 1] = "null";
    }

    public final IOException m0(String str) {
        StringBuilder s2 = m0.b.a.a.a.s(str);
        s2.append(V());
        throw new d(s2.toString());
    }

    public String toString() {
        return getClass().getSimpleName() + V();
    }

    public final boolean u(int i2) {
        int i3;
        int i4;
        char[] cArr = this.h;
        int i5 = this.l;
        int i6 = this.i;
        this.l = i5 - i6;
        int i7 = this.j;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.j = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.j = 0;
        }
        this.i = 0;
        do {
            Reader reader = this.f;
            int i9 = this.j;
            int read = reader.read(cArr, i9, cArr.length - i9);
            if (read == -1) {
                return false;
            }
            i3 = this.j + read;
            this.j = i3;
            if (this.k == 0 && (i4 = this.l) == 0 && i3 > 0 && cArr[0] == 65279) {
                this.i++;
                this.l = i4 + 1;
                i2++;
                continue;
            }
        } while (i3 < i2);
        return true;
    }
}
