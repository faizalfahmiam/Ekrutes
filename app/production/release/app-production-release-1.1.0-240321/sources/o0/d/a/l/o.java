package o0.d.a.l;

import java.security.MessageDigest;
import o0.d.a.l.n;
import o0.d.a.r.b;
import u0.e.a;

public final class o implements m {
    public final a<n<?>, Object> b = new b();

    @Override // o0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            a<n<?>, Object> aVar = this.b;
            if (i < aVar.h) {
                n<?> h = aVar.h(i);
                Object m = this.b.m(i);
                n.b<T> bVar = h.b;
                if (h.d == null) {
                    h.d = h.c.getBytes(m.a);
                }
                bVar.a(h.d, m, messageDigest);
                i++;
            } else {
                return;
            }
        }
    }

    public <T> T c(n<T> nVar) {
        return this.b.e(nVar) >= 0 ? (T) this.b.getOrDefault(nVar, null) : nVar.a;
    }

    public void d(o oVar) {
        this.b.i(oVar.b);
    }

    @Override // o0.d.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.b.equals(((o) obj).b);
        }
        return false;
    }

    @Override // o0.d.a.l.m
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Options{values=");
        s.append(this.b);
        s.append('}');
        return s.toString();
    }
}
