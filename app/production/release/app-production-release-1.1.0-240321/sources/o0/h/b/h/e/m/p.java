package o0.h.b.h.e.m;

import o0.h.b.h.e.m.v;

public final class p extends v.d.AbstractC0093d.a.b.AbstractC0097d {
    public final String a;
    public final int b;
    public final w<v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a> c;

    public p(String str, int i, w wVar, a aVar) {
        this.a = str;
        this.b = i;
        this.c = wVar;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d
    public w<v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a> a() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d
    public int b() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0097d
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d.a.b.AbstractC0097d)) {
            return false;
        }
        v.d.AbstractC0093d.a.b.AbstractC0097d dVar = (v.d.AbstractC0093d.a.b.AbstractC0097d) obj;
        return this.a.equals(dVar.c()) && this.b == dVar.b() && this.c.equals(dVar.a());
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Thread{name=");
        s.append(this.a);
        s.append(", importance=");
        s.append(this.b);
        s.append(", frames=");
        s.append(this.c);
        s.append("}");
        return s.toString();
    }
}
