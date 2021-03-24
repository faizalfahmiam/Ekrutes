package m0.h.a.b.e.e;

import java.util.List;
import m0.h.a.b.e.e.g4;

public final class h1 extends g4<h1, a> implements q5 {
    private static final h1 zzf;
    private static volatile a6<h1> zzg;
    private int zzc;
    private int zzd;
    private l4 zze = c5.i;

    public static final class a extends g4.a<h1, a> implements q5 {
        public a() {
            super(h1.zzf);
        }

        public a(j1 j1Var) {
            super(h1.zzf);
        }
    }

    static {
        h1 h1Var = new h1();
        zzf = h1Var;
        g4.r(h1.class, h1Var);
    }

    public static a B() {
        return (a) zzf.s();
    }

    public static void v(h1 h1Var, int i) {
        h1Var.zzc |= 1;
        h1Var.zzd = i;
    }

    public static void w(h1 h1Var, Iterable iterable) {
        l4 l4Var = h1Var.zze;
        if (!((b3) l4Var).f) {
            h1Var.zze = g4.n(l4Var);
        }
        x2.f(iterable, h1Var.zze);
    }

    public final int A() {
        return ((c5) this.zze).size();
    }

    @Override // m0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new h1();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a6<h1> a6Var = zzg;
                if (a6Var == null) {
                    synchronized (h1.class) {
                        a6Var = zzg;
                        if (a6Var == null) {
                            a6Var = new g4.c<>(zzf);
                            zzg = a6Var;
                        }
                    }
                }
                return a6Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final long u(int i) {
        c5 c5Var = (c5) this.zze;
        c5Var.j(i);
        return c5Var.g[i];
    }

    public final boolean x() {
        return (this.zzc & 1) != 0;
    }

    public final int y() {
        return this.zzd;
    }

    public final List<Long> z() {
        return this.zze;
    }
}
