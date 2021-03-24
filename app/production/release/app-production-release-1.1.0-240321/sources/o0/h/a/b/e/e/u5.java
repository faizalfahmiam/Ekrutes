package o0.h.a.b.e.e;

import java.util.Iterator;
import java.util.Map;
import o0.h.a.b.b.p.d;
import o0.h.a.b.e.e.g4;

public final class u5<T> implements f6<T> {
    public final o5 a;
    public final t6<?, ?> b;
    public final boolean c;
    public final v3<?> d;

    public u5(t6<?, ?> t6Var, v3<?> v3Var, o5 o5Var) {
        this.b = t6Var;
        this.c = v3Var.e(o5Var);
        this.d = v3Var;
        this.a = o5Var;
    }

    @Override // o0.h.a.b.e.e.f6
    public final T a() {
        return (T) ((g4.a) this.a.m()).q();
    }

    @Override // o0.h.a.b.e.e.f6
    public final int b(T t) {
        int hashCode = this.b.e(t).hashCode();
        return this.c ? (hashCode * 53) + this.d.b(t).hashCode() : hashCode;
    }

    @Override // o0.h.a.b.e.e.f6
    public final boolean c(T t) {
        return this.d.b(t).m();
    }

    @Override // o0.h.a.b.e.e.f6
    public final boolean d(T t, T t2) {
        if (!this.b.e(t).equals(this.b.e(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.b(t).equals(this.d.b(t2));
        }
        return true;
    }

    @Override // o0.h.a.b.e.e.f6
    public final void e(T t) {
        this.b.h(t);
        this.d.g(t);
    }

    @Override // o0.h.a.b.e.e.f6
    public final int f(T t) {
        t6<?, ?> t6Var = this.b;
        int i = t6Var.i(t6Var.e(t)) + 0;
        if (!this.c) {
            return i;
        }
        w3<?> b2 = this.d.b(t);
        int i2 = 0;
        for (int i3 = 0; i3 < b2.a.e(); i3++) {
            i2 += w3.k(b2.a.d(i3));
        }
        for (Map.Entry<T, Object> entry : b2.a.g()) {
            i2 += w3.k(entry);
        }
        return i + i2;
    }

    @Override // o0.h.a.b.e.e.f6
    public final void g(T t, T t2) {
        t6<?, ?> t6Var = this.b;
        Class<?> cls = h6.a;
        t6Var.d(t, t6Var.g(t6Var.e(t), t6Var.e(t2)));
        if (this.c) {
            h6.i(this.d, t, t2);
        }
    }

    @Override // o0.h.a.b.e.e.f6
    public final void h(T t, l7 l7Var) {
        Iterator<Map.Entry<?, Object>> l = this.d.b(t).l();
        while (l.hasNext()) {
            Map.Entry<?, Object> next = l.next();
            y3 y3Var = (y3) next.getKey();
            if (y3Var.c() != m7.MESSAGE || y3Var.d() || y3Var.e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            ((p3) l7Var).c(y3Var.a(), next instanceof v4 ? ((v4) next).f.getValue().c() : next.getValue());
        }
        t6<?, ?> t6Var = this.b;
        t6Var.f(t6Var.e(t), l7Var);
    }

    @Override // o0.h.a.b.e.e.f6
    public final void i(T t, byte[] bArr, int i, int i2, c3 c3Var) {
        T t2 = t;
        s6 s6Var = t2.zzb;
        if (s6Var == s6.f) {
            s6Var = s6.c();
            t2.zzb = s6Var;
        }
        t.u();
        g4.d dVar = null;
        while (i < i2) {
            int t3 = d.t(bArr, i, c3Var);
            int i3 = c3Var.a;
            if (i3 == 11) {
                int i4 = 0;
                g3 g3Var = null;
                while (t3 < i2) {
                    t3 = d.t(bArr, t3, c3Var);
                    int i5 = c3Var.a;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 != 2) {
                        if (i6 == 3) {
                            if (dVar != null) {
                                c6 c6Var = c6.c;
                                throw new NoSuchMethodError();
                            } else if (i7 == 2) {
                                t3 = d.R(bArr, t3, c3Var);
                                g3Var = (g3) c3Var.c;
                            }
                        }
                    } else if (i7 == 0) {
                        t3 = d.t(bArr, t3, c3Var);
                        i4 = c3Var.a;
                        dVar = (g4.d) this.d.c(c3Var.d, this.a, i4);
                    }
                    if (i5 == 12) {
                        break;
                    }
                    t3 = d.l(i5, bArr, t3, i2, c3Var);
                }
                if (g3Var != null) {
                    s6Var.a((i4 << 3) | 2, g3Var);
                }
                i = t3;
            } else if ((i3 & 7) == 2) {
                dVar = (g4.d) this.d.c(c3Var.d, this.a, i3 >>> 3);
                if (dVar == null) {
                    i = d.n(i3, bArr, t3, i2, s6Var, c3Var);
                } else {
                    c6 c6Var2 = c6.c;
                    throw new NoSuchMethodError();
                }
            } else {
                i = d.l(i3, bArr, t3, i2, c3Var);
            }
        }
        if (i != i2) {
            throw n4.d();
        }
    }
}
