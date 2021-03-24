package o0.h.b.h.e.m;

import o0.h.b.h.e.m.v;

public final class n extends v.d.AbstractC0093d.a.b.AbstractC0096b {
    public final String a;
    public final String b;
    public final w<v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a> c;
    public final v.d.AbstractC0093d.a.b.AbstractC0096b d;
    public final int e;

    public n(String str, String str2, w wVar, v.d.AbstractC0093d.a.b.AbstractC0096b bVar, int i, a aVar) {
        this.a = str;
        this.b = str2;
        this.c = wVar;
        this.d = bVar;
        this.e = i;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0096b
    public v.d.AbstractC0093d.a.b.AbstractC0096b a() {
        return this.d;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0096b
    public w<v.d.AbstractC0093d.a.b.AbstractC0097d.AbstractC0098a> b() {
        return this.c;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0096b
    public int c() {
        return this.e;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0096b
    public String d() {
        return this.b;
    }

    @Override // o0.h.b.h.e.m.v.d.AbstractC0093d.a.b.AbstractC0096b
    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        String str;
        v.d.AbstractC0093d.a.b.AbstractC0096b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0093d.a.b.AbstractC0096b)) {
            return false;
        }
        v.d.AbstractC0093d.a.b.AbstractC0096b bVar2 = (v.d.AbstractC0093d.a.b.AbstractC0096b) obj;
        return this.a.equals(bVar2.e()) && ((str = this.b) != null ? str.equals(bVar2.d()) : bVar2.d() == null) && this.c.equals(bVar2.b()) && ((bVar = this.d) != null ? bVar.equals(bVar2.a()) : bVar2.a() == null) && this.e == bVar2.c();
    }

    public int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int i = 0;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        v.d.AbstractC0093d.a.b.AbstractC0096b bVar = this.d;
        if (bVar != null) {
            i = bVar.hashCode();
        }
        return ((hashCode2 ^ i) * 1000003) ^ this.e;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Exception{type=");
        s.append(this.a);
        s.append(", reason=");
        s.append(this.b);
        s.append(", frames=");
        s.append(this.c);
        s.append(", causedBy=");
        s.append(this.d);
        s.append(", overflowCount=");
        return o0.b.a.a.a.k(s, this.e, "}");
    }
}
