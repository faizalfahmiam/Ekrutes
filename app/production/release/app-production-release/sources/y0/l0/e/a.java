package y0.l0.e;

import n0.z.c.i;

public abstract class a {
    public b a;
    public long b;
    public final String c;
    public final boolean d;

    public a(String str, boolean z) {
        if (str != null) {
            this.c = str;
            this.d = z;
            this.b = -1;
            return;
        }
        i.f("name");
        throw null;
    }

    public abstract long a();

    public String toString() {
        return this.c;
    }
}
