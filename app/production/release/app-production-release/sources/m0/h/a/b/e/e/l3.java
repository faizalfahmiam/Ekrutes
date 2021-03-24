package m0.h.a.b.e.e;

import java.nio.charset.Charset;
import java.util.Objects;
import m0.h.a.b.e.e.n3;

public class l3 extends g3 {
    public final byte[] i;

    public l3(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.i = bArr;
    }

    @Override // m0.h.a.b.e.e.g3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g3) || g() != ((g3) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof l3)) {
            return obj.equals(this);
        }
        l3 l3Var = (l3) obj;
        int i2 = this.f;
        int i3 = l3Var.f;
        if (i2 != 0 && i3 != 0 && i2 != i3) {
            return false;
        }
        int g = g();
        if (g > l3Var.g()) {
            int g2 = g();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(g);
            sb.append(g2);
            throw new IllegalArgumentException(sb.toString());
        } else if (g <= l3Var.g()) {
            byte[] bArr = this.i;
            byte[] bArr2 = l3Var.i;
            int u = u() + g;
            int u2 = u();
            int u3 = l3Var.u();
            while (u2 < u) {
                if (bArr[u2] != bArr2[u3]) {
                    return false;
                }
                u2++;
                u3++;
            }
            return true;
        } else {
            int g3 = l3Var.g();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(g);
            sb2.append(", ");
            sb2.append(g3);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    @Override // m0.h.a.b.e.e.g3
    public byte f(int i2) {
        return this.i[i2];
    }

    @Override // m0.h.a.b.e.e.g3
    public int g() {
        return this.i.length;
    }

    @Override // m0.h.a.b.e.e.g3
    public final int h(int i2, int i3, int i4) {
        byte[] bArr = this.i;
        int u = u();
        Charset charset = j4.a;
        for (int i5 = u; i5 < u + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    @Override // m0.h.a.b.e.e.g3
    public final g3 i(int i2, int i3) {
        int p = g3.p(0, i3, g());
        return p == 0 ? g3.g : new h3(this.i, u(), p);
    }

    @Override // m0.h.a.b.e.e.g3
    public final String l(Charset charset) {
        return new String(this.i, u(), g(), charset);
    }

    @Override // m0.h.a.b.e.e.g3
    public final void m(d3 d3Var) {
        ((n3.a) d3Var).Z(this.i, u(), g());
    }

    @Override // m0.h.a.b.e.e.g3
    public byte n(int i2) {
        return this.i[i2];
    }

    @Override // m0.h.a.b.e.e.g3
    public final boolean t() {
        int u = u();
        return a7.b(this.i, u, g() + u);
    }

    public int u() {
        return 0;
    }
}
