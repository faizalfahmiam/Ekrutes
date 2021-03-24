package o0.h.a.b.e.e;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import o0.h.a.b.b.p.d;

public abstract class g3 implements Serializable, Iterable<Byte> {
    public static final g3 g = new l3(j4.b);
    public static final j3 h = (a3.a() ? new k3(null) : new i3(null));
    public int f = 0;

    public static g3 j(byte[] bArr, int i, int i2) {
        p(i, i + i2, bArr.length);
        return new l3(h.a(bArr, i, i2));
    }

    public static int p(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        } else if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        } else {
            StringBuilder sb3 = new StringBuilder(37);
            sb3.append("End index: ");
            sb3.append(i2);
            sb3.append(" >= ");
            sb3.append(i3);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    public abstract boolean equals(Object obj);

    public abstract byte f(int i);

    public abstract int g();

    public abstract int h(int i, int i2, int i3);

    public final int hashCode() {
        int i = this.f;
        if (i == 0) {
            int g2 = g();
            i = h(g2, 0, g2);
            if (i == 0) {
                i = 1;
            }
            this.f = i;
        }
        return i;
    }

    public abstract g3 i(int i, int i2);

    /* Return type fixed from 'java.util.Iterator' to match base method */
    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new f3(this);
    }

    public abstract String l(Charset charset);

    public abstract void m(d3 d3Var);

    public abstract byte n(int i);

    public abstract boolean t();

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(g());
        objArr[2] = g() <= 50 ? d.y(this) : String.valueOf(d.y(i(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }
}
