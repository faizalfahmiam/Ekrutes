package n0.b0;

import java.util.Iterator;

public class a implements Iterable<Integer>, n0.z.c.y.a {
    public final int f;
    public final int g;
    public final int h;

    public a(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f = i;
            if (i3 > 0) {
                if (i < i2) {
                    i2 -= m0.k.a.a.k2(m0.k.a.a.k2(i2, i3) - m0.k.a.a.k2(i, i3), i3);
                }
            } else if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            } else if (i > i2) {
                int i4 = -i3;
                i2 += m0.k.a.a.k2(m0.k.a.a.k2(i, i4) - m0.k.a.a.k2(i2, i4), i4);
            }
            this.g = i2;
            this.h = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (!(this.f == aVar.f && this.g == aVar.g && this.h == aVar.h)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f * 31) + this.g) * 31) + this.h;
    }

    public boolean isEmpty() {
        if (this.h > 0) {
            if (this.f > this.g) {
                return true;
            }
        } else if (this.f < this.g) {
            return true;
        }
        return false;
    }

    /* Return type fixed from 'java.util.Iterator' to match base method */
    @Override // java.lang.Iterable
    public Iterator<Integer> iterator() {
        return new b(this.f, this.g, this.h);
    }

    public String toString() {
        int i;
        StringBuilder sb;
        if (this.h > 0) {
            sb = new StringBuilder();
            sb.append(this.f);
            sb.append("..");
            sb.append(this.g);
            sb.append(" step ");
            i = this.h;
        } else {
            sb = new StringBuilder();
            sb.append(this.f);
            sb.append(" downTo ");
            sb.append(this.g);
            sb.append(" step ");
            i = -this.h;
        }
        sb.append(i);
        return sb.toString();
    }
}
