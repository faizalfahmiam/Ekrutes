package o0.h.c.a0.z;

import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import o0.h.c.a0.s;
import o0.h.c.c0.b;
import o0.h.c.k;
import o0.h.c.p;
import o0.h.c.q;
import o0.h.c.s;

public final class e extends o0.h.c.c0.a {
    public static final Object z = new Object();
    public Object[] v;
    public int w;
    public String[] x;
    public int[] y;

    public class a extends Reader {
        @Override // java.io.Closeable, java.io.Reader, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    static {
        new a();
    }

    @Override // o0.h.c.c0.a
    private String V() {
        StringBuilder s = o0.b.a.a.a.s(" at path ");
        s.append(D());
        return s.toString();
    }

    @Override // o0.h.c.c0.a
    public String D() {
        StringBuilder q = o0.b.a.a.a.q('$');
        int i = 0;
        while (i < this.w) {
            Object[] objArr = this.v;
            if (objArr[i] instanceof k) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    q.append('[');
                    q.append(this.y[i]);
                    q.append(']');
                }
            } else if (objArr[i] instanceof q) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    q.append('.');
                    String[] strArr = this.x;
                    if (strArr[i] != null) {
                        q.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return q.toString();
    }

    @Override // o0.h.c.c0.a
    public boolean N() {
        b g0 = g0();
        return (g0 == b.END_OBJECT || g0 == b.END_ARRAY) ? false : true;
    }

    @Override // o0.h.c.c0.a
    public boolean W() {
        n0(b.BOOLEAN);
        boolean g = ((s) p0()).g();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return g;
    }

    @Override // o0.h.c.c0.a
    public double X() {
        b g0 = g0();
        b bVar = b.NUMBER;
        if (g0 == bVar || g0 == b.STRING) {
            s sVar = (s) o0();
            double doubleValue = sVar.a instanceof Number ? sVar.h().doubleValue() : Double.parseDouble(sVar.i());
            if (this.g || (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue))) {
                p0();
                int i = this.w;
                if (i > 0) {
                    int[] iArr = this.y;
                    int i2 = i - 1;
                    iArr[i2] = iArr[i2] + 1;
                }
                return doubleValue;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + doubleValue);
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + g0 + V());
    }

    @Override // o0.h.c.c0.a
    public int Y() {
        b g0 = g0();
        b bVar = b.NUMBER;
        if (g0 == bVar || g0 == b.STRING) {
            s sVar = (s) o0();
            int intValue = sVar.a instanceof Number ? sVar.h().intValue() : Integer.parseInt(sVar.i());
            p0();
            int i = this.w;
            if (i > 0) {
                int[] iArr = this.y;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return intValue;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + g0 + V());
    }

    @Override // o0.h.c.c0.a
    public long Z() {
        b g0 = g0();
        b bVar = b.NUMBER;
        if (g0 == bVar || g0 == b.STRING) {
            s sVar = (s) o0();
            long longValue = sVar.a instanceof Number ? sVar.h().longValue() : Long.parseLong(sVar.i());
            p0();
            int i = this.w;
            if (i > 0) {
                int[] iArr = this.y;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return longValue;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + g0 + V());
    }

    @Override // o0.h.c.c0.a
    public void a() {
        n0(b.BEGIN_ARRAY);
        q0(((k) o0()).iterator());
        this.y[this.w - 1] = 0;
    }

    @Override // o0.h.c.c0.a
    public String a0() {
        n0(b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) o0()).next();
        String str = (String) entry.getKey();
        this.x[this.w - 1] = str;
        q0(entry.getValue());
        return str;
    }

    @Override // o0.h.c.c0.a
    public void c0() {
        n0(b.NULL);
        p0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // o0.h.c.c0.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.v = new Object[]{z};
        this.w = 1;
    }

    @Override // o0.h.c.c0.a
    public String e0() {
        b g0 = g0();
        b bVar = b.STRING;
        if (g0 == bVar || g0 == b.NUMBER) {
            String i = ((s) p0()).i();
            int i2 = this.w;
            if (i2 > 0) {
                int[] iArr = this.y;
                int i3 = i2 - 1;
                iArr[i3] = iArr[i3] + 1;
            }
            return i;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + g0 + V());
    }

    @Override // o0.h.c.c0.a
    public void f() {
        n0(b.BEGIN_OBJECT);
        q0(new s.b.a((s.b) ((q) o0()).a.entrySet()));
    }

    @Override // o0.h.c.c0.a
    public b g0() {
        if (this.w == 0) {
            return b.END_DOCUMENT;
        }
        Object o02 = o0();
        if (o02 instanceof Iterator) {
            boolean z2 = this.v[this.w - 2] instanceof q;
            Iterator it = (Iterator) o02;
            if (!it.hasNext()) {
                return z2 ? b.END_OBJECT : b.END_ARRAY;
            }
            if (z2) {
                return b.NAME;
            }
            q0(it.next());
            return g0();
        } else if (o02 instanceof q) {
            return b.BEGIN_OBJECT;
        } else {
            if (o02 instanceof k) {
                return b.BEGIN_ARRAY;
            }
            if (o02 instanceof o0.h.c.s) {
                Object obj = ((o0.h.c.s) o02).a;
                if (obj instanceof String) {
                    return b.STRING;
                }
                if (obj instanceof Boolean) {
                    return b.BOOLEAN;
                }
                if (obj instanceof Number) {
                    return b.NUMBER;
                }
                throw new AssertionError();
            } else if (o02 instanceof p) {
                return b.NULL;
            } else {
                if (o02 == z) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    @Override // o0.h.c.c0.a
    public void i() {
        n0(b.END_ARRAY);
        p0();
        p0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // o0.h.c.c0.a
    public void l() {
        n0(b.END_OBJECT);
        p0();
        p0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // o0.h.c.c0.a
    public void l0() {
        if (g0() == b.NAME) {
            a0();
            this.x[this.w - 2] = "null";
        } else {
            p0();
            int i = this.w;
            if (i > 0) {
                this.x[i - 1] = "null";
            }
        }
        int i2 = this.w;
        if (i2 > 0) {
            int[] iArr = this.y;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    public final void n0(b bVar) {
        if (g0() != bVar) {
            throw new IllegalStateException("Expected " + bVar + " but was " + g0() + V());
        }
    }

    public final Object o0() {
        return this.v[this.w - 1];
    }

    public final Object p0() {
        Object[] objArr = this.v;
        int i = this.w - 1;
        this.w = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void q0(Object obj) {
        int i = this.w;
        Object[] objArr = this.v;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.v = Arrays.copyOf(objArr, i2);
            this.y = Arrays.copyOf(this.y, i2);
            this.x = (String[]) Arrays.copyOf(this.x, i2);
        }
        Object[] objArr2 = this.v;
        int i3 = this.w;
        this.w = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // o0.h.c.c0.a
    public String toString() {
        return e.class.getSimpleName();
    }
}
