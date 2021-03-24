package p0.z.c;

import p0.a.e;

public class l extends k {
    public final e i;
    public final String j;
    public final String k;

    public l(e eVar, String str, String str2) {
        this.i = eVar;
        this.j = str;
        this.k = str2;
    }

    @Override // p0.z.c.b, p0.a.b
    public String d() {
        return this.j;
    }

    @Override // p0.z.c.b
    public e f() {
        return this.i;
    }

    @Override // p0.a.i
    public Object get(Object obj) {
        return q().e(obj);
    }

    @Override // p0.z.c.b
    public String j() {
        return this.k;
    }
}
