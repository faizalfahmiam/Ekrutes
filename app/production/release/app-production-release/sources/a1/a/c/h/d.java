package a1.a.c.h;

import m0.b.a.a.a;

public final class d {
    public boolean a;
    public boolean b;

    public d() {
        this(false, false, 3);
    }

    public d(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public d(boolean z, boolean z2, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        this.a = z;
        this.b = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b == dVar.b;
    }

    public int hashCode() {
        boolean z = this.a;
        int i = 1;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = i2 * 31;
        boolean z2 = this.b;
        if (!z2) {
            i = z2 ? 1 : 0;
        }
        return i5 + i;
    }

    public String toString() {
        StringBuilder s = a.s("Options(isCreatedAtStart=");
        s.append(this.a);
        s.append(", override=");
        s.append(this.b);
        s.append(")");
        return s.toString();
    }
}
