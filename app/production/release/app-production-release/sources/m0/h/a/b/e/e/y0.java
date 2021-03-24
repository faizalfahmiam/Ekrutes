package m0.h.a.b.e.e;

import java.util.Objects;
import m0.h.a.b.e.e.g4;

public final class y0 extends g4<y0, a> implements q5 {
    private static final y0 zzh;
    private static volatile a6<y0> zzi;
    private int zzc;
    private int zzd;
    private g1 zze;
    private g1 zzf;
    private boolean zzg;

    public static final class a extends g4.a<y0, a> implements q5 {
        public a() {
            super(y0.zzh);
        }

        public a(j1 j1Var) {
            super(y0.zzh);
        }
    }

    static {
        y0 y0Var = new y0();
        zzh = y0Var;
        g4.r(y0.class, y0Var);
    }

    public static a F() {
        return (a) zzh.s();
    }

    public static void u(y0 y0Var, int i) {
        y0Var.zzc |= 1;
        y0Var.zzd = i;
    }

    public static void v(y0 y0Var, g1 g1Var) {
        Objects.requireNonNull(y0Var);
        y0Var.zze = g1Var;
        y0Var.zzc |= 2;
    }

    public static void w(y0 y0Var, boolean z) {
        y0Var.zzc |= 8;
        y0Var.zzg = z;
    }

    public static void z(y0 y0Var, g1 g1Var) {
        Objects.requireNonNull(y0Var);
        g1Var.getClass();
        y0Var.zzf = g1Var;
        y0Var.zzc |= 4;
    }

    public final g1 A() {
        g1 g1Var = this.zze;
        return g1Var == null ? g1.N() : g1Var;
    }

    public final boolean B() {
        return (this.zzc & 4) != 0;
    }

    public final g1 C() {
        g1 g1Var = this.zzf;
        return g1Var == null ? g1.N() : g1Var;
    }

    public final boolean D() {
        return (this.zzc & 8) != 0;
    }

    public final boolean E() {
        return this.zzg;
    }

    @Override // m0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new y0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                a6<y0> a6Var = zzi;
                if (a6Var == null) {
                    synchronized (y0.class) {
                        a6Var = zzi;
                        if (a6Var == null) {
                            a6Var = new g4.c<>(zzh);
                            zzi = a6Var;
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

    public final boolean x() {
        return (this.zzc & 1) != 0;
    }

    public final int y() {
        return this.zzd;
    }
}
