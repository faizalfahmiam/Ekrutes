package m0.h.a.b.e.e;

import m0.h.a.b.e.e.g4;

public final class z0 extends g4<z0, a> implements q5 {
    private static final z0 zzf;
    private static volatile a6<z0> zzg;
    private int zzc;
    private int zzd;
    private long zze;

    public static final class a extends g4.a<z0, a> implements q5 {
        public a() {
            super(z0.zzf);
        }

        public a(j1 j1Var) {
            super(z0.zzf);
        }
    }

    static {
        z0 z0Var = new z0();
        zzf = z0Var;
        g4.r(z0.class, z0Var);
    }

    public static a A() {
        return (a) zzf.s();
    }

    public static void u(z0 z0Var, int i) {
        z0Var.zzc |= 1;
        z0Var.zzd = i;
    }

    public static void v(z0 z0Var, long j) {
        z0Var.zzc |= 2;
        z0Var.zze = j;
    }

    @Override // m0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new z0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a6<z0> a6Var = zzg;
                if (a6Var == null) {
                    synchronized (z0.class) {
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

    public final boolean w() {
        return (this.zzc & 1) != 0;
    }

    public final int x() {
        return this.zzd;
    }

    public final boolean y() {
        return (this.zzc & 2) != 0;
    }

    public final long z() {
        return this.zze;
    }
}
