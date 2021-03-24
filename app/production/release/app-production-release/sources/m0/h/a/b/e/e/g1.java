package m0.h.a.b.e.e;

import java.util.List;
import java.util.Objects;
import m0.h.a.b.e.e.g4;

public final class g1 extends g4<g1, a> implements q5 {
    private static final g1 zzg;
    private static volatile a6<g1> zzh;
    private l4 zzc;
    private l4 zzd;
    private o4<z0> zze;
    private o4<h1> zzf;

    public static final class a extends g4.a<g1, a> implements q5 {
        public a() {
            super(g1.zzg);
        }

        public a(j1 j1Var) {
            super(g1.zzg);
        }

        public final a s(int i) {
            if (this.h) {
                p();
                this.h = false;
            }
            g1.C((g1) this.g, i);
            return this;
        }
    }

    static {
        g1 g1Var = new g1();
        zzg = g1Var;
        g4.r(g1.class, g1Var);
    }

    public g1() {
        c5 c5Var = c5.i;
        this.zzc = c5Var;
        this.zzd = c5Var;
        b6<Object> b6Var = b6.i;
        this.zze = b6Var;
        this.zzf = b6Var;
    }

    public static void B(g1 g1Var) {
        Objects.requireNonNull(g1Var);
        g1Var.zzd = c5.i;
    }

    public static void C(g1 g1Var, int i) {
        o4<h1> o4Var = g1Var.zzf;
        if (!o4Var.a()) {
            g1Var.zzf = g4.o(o4Var);
        }
        g1Var.zzf.remove(i);
    }

    public static void D(g1 g1Var, Iterable iterable) {
        l4 l4Var = g1Var.zzd;
        if (!((b3) l4Var).f) {
            g1Var.zzd = g4.n(l4Var);
        }
        x2.f(iterable, g1Var.zzd);
    }

    public static void F(g1 g1Var, Iterable iterable) {
        o4<z0> o4Var = g1Var.zze;
        if (!o4Var.a()) {
            g1Var.zze = g4.o(o4Var);
        }
        x2.f(iterable, g1Var.zze);
    }

    public static void H(g1 g1Var, Iterable iterable) {
        o4<h1> o4Var = g1Var.zzf;
        if (!o4Var.a()) {
            g1Var.zzf = g4.o(o4Var);
        }
        x2.f(iterable, g1Var.zzf);
    }

    public static a M() {
        return (a) zzg.s();
    }

    public static g1 N() {
        return zzg;
    }

    public static void w(g1 g1Var) {
        Objects.requireNonNull(g1Var);
        g1Var.zzc = c5.i;
    }

    public static void x(g1 g1Var, int i) {
        o4<z0> o4Var = g1Var.zze;
        if (!o4Var.a()) {
            g1Var.zze = g4.o(o4Var);
        }
        g1Var.zze.remove(i);
    }

    public static void y(g1 g1Var, Iterable iterable) {
        l4 l4Var = g1Var.zzc;
        if (!((b3) l4Var).f) {
            g1Var.zzc = g4.n(l4Var);
        }
        x2.f(iterable, g1Var.zzc);
    }

    public final h1 A(int i) {
        return this.zzf.get(i);
    }

    public final List<Long> E() {
        return this.zzd;
    }

    public final int G() {
        return ((c5) this.zzd).size();
    }

    public final List<z0> I() {
        return this.zze;
    }

    public final int J() {
        return this.zze.size();
    }

    public final List<h1> K() {
        return this.zzf;
    }

    public final int L() {
        return this.zzf.size();
    }

    @Override // m0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new g1();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", z0.class, "zzf", h1.class});
            case 4:
                return zzg;
            case 5:
                a6<g1> a6Var = zzh;
                if (a6Var == null) {
                    synchronized (g1.class) {
                        a6Var = zzh;
                        if (a6Var == null) {
                            a6Var = new g4.c<>(zzg);
                            zzh = a6Var;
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

    public final z0 u(int i) {
        return this.zze.get(i);
    }

    public final List<Long> v() {
        return this.zzc;
    }

    public final int z() {
        return ((c5) this.zzc).size();
    }
}
