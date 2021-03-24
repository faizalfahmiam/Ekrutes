package m0.h.b.h.e.m;

import m0.h.b.h.e.m.v;

public final class p extends v.d.AbstractC0079d.a.b.AbstractC0083d {
    public final String a;
    public final int b;
    public final w<v.d.AbstractC0079d.a.b.AbstractC0083d.AbstractC0084a> c;

    public p(String str, int i, w wVar, a aVar) {
        this.a = str;
        this.b = i;
        this.c = wVar;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b.AbstractC0083d
    public w<v.d.AbstractC0079d.a.b.AbstractC0083d.AbstractC0084a> a() {
        return this.c;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b.AbstractC0083d
    public int b() {
        return this.b;
    }

    @Override // m0.h.b.h.e.m.v.d.AbstractC0079d.a.b.AbstractC0083d
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0079d.a.b.AbstractC0083d)) {
            return false;
        }
        v.d.AbstractC0079d.a.b.AbstractC0083d dVar = (v.d.AbstractC0079d.a.b.AbstractC0083d) obj;
        return this.a.equals(dVar.c()) && this.b == dVar.b() && this.c.equals(dVar.a());
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Thread{name=");
        s.append(this.a);
        s.append(", importance=");
        s.append(this.b);
        s.append(", frames=");
        s.append(this.c);
        s.append("}");
        return s.toString();
    }
}
