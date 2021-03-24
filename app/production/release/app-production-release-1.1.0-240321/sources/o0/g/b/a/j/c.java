package o0.g.b.a.j;

import o0.g.b.a.j.d;

public class c extends d.a {
    public static d<c> d;
    public float b;
    public float c;

    static {
        d<c> a = d.a(32, new c(0.0f, 0.0f));
        d = a;
        a.e(0.5f);
    }

    public c() {
    }

    public c(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public static c b(float f, float f2) {
        c b2 = d.b();
        b2.b = f;
        b2.c = f2;
        return b2;
    }

    @Override // o0.g.b.a.j.d.a
    public d.a a() {
        return new c(0.0f, 0.0f);
    }
}
