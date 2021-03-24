package o0.g.b.a.j;

import o0.g.b.a.j.d;

public final class b extends d.a {
    public static d<b> d;
    public float b;
    public float c;

    static {
        d<b> a = d.a(256, new b(0.0f, 0.0f));
        d = a;
        a.e(0.5f);
    }

    public b() {
    }

    public b(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public static b b(float f, float f2) {
        b b2 = d.b();
        b2.b = f;
        b2.c = f2;
        return b2;
    }

    @Override // o0.g.b.a.j.d.a
    public d.a a() {
        return new b(0.0f, 0.0f);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.b == bVar.b && this.c == bVar.c;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.b) ^ Float.floatToIntBits(this.c);
    }

    public String toString() {
        return this.b + "x" + this.c;
    }
}
