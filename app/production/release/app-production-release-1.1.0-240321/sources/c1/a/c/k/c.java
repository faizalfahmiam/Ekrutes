package c1.a.c.k;

import p0.z.c.i;

public abstract class c {
    public b a;

    public c(b bVar) {
        this.a = bVar;
    }

    public final void a(String str) {
        if (str != null) {
            b(b.DEBUG, str);
        } else {
            i.f("msg");
            throw null;
        }
    }

    public final void b(b bVar, String str) {
        if (this.a.compareTo(bVar) <= 0) {
            f(bVar, str);
        }
    }

    public final void c(String str) {
        if (str != null) {
            b(b.ERROR, str);
        } else {
            i.f("msg");
            throw null;
        }
    }

    public final void d(String str) {
        if (str != null) {
            b(b.INFO, str);
        } else {
            i.f("msg");
            throw null;
        }
    }

    public final boolean e(b bVar) {
        return this.a.compareTo(bVar) <= 0;
    }

    public abstract void f(b bVar, String str);
}
