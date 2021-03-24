package n0.z.c;

import n0.a.e;

public class l extends k {
    public final e i;
    public final String j;
    public final String k;

    public l(e eVar, String str, String str2) {
        this.i = eVar;
        this.j = str;
        this.k = str2;
    }

    @Override // n0.a.b, n0.z.c.b
    public String d() {
        return this.j;
    }

    @Override // n0.z.c.b
    public e f() {
        return this.i;
    }

    @Override // n0.a.i
    public Object get(Object obj) {
        return q().e(obj);
    }

    @Override // n0.z.c.b
    public String j() {
        return this.k;
    }
}
