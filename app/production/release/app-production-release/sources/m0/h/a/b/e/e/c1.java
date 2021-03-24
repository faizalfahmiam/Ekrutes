package m0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Objects;
import m0.h.a.b.e.e.g4;

public final class c1 extends g4<c1, a> implements q5 {
    private static final c1 zzj;
    private static volatile a6<c1> zzk;
    private int zzc;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;
    private long zzf;
    private float zzg;
    private double zzh;
    private o4<c1> zzi = b6.i;

    public static final class a extends g4.a<c1, a> implements q5 {
        public a() {
            super(c1.zzj);
        }

        public a(j1 j1Var) {
            super(c1.zzj);
        }

        public final a s(double d) {
            if (this.h) {
                p();
                this.h = false;
            }
            c1.v((c1) this.g, d);
            return this;
        }

        public final a t(long j) {
            if (this.h) {
                p();
                this.h = false;
            }
            c1.w((c1) this.g, j);
            return this;
        }

        public final a v(String str) {
            if (this.h) {
                p();
                this.h = false;
            }
            c1.z((c1) this.g, str);
            return this;
        }

        public final a w(String str) {
            if (this.h) {
                p();
                this.h = false;
            }
            c1.D((c1) this.g, str);
            return this;
        }
    }

    static {
        c1 c1Var = new c1();
        zzj = c1Var;
        g4.r(c1.class, c1Var);
    }

    public static void C(c1 c1Var) {
        c1Var.zzc &= -5;
        c1Var.zzf = 0;
    }

    public static void D(c1 c1Var, String str) {
        Objects.requireNonNull(c1Var);
        str.getClass();
        c1Var.zzc |= 2;
        c1Var.zze = str;
    }

    public static void E(c1 c1Var) {
        c1Var.zzc &= -17;
        c1Var.zzh = 0.0d;
    }

    public static void H(c1 c1Var) {
        Objects.requireNonNull(c1Var);
        c1Var.zzi = b6.i;
    }

    public static a Q() {
        return (a) zzj.s();
    }

    public static void u(c1 c1Var) {
        c1Var.zzc &= -3;
        c1Var.zze = zzj.zze;
    }

    public static void v(c1 c1Var, double d) {
        c1Var.zzc |= 16;
        c1Var.zzh = d;
    }

    public static void w(c1 c1Var, long j) {
        c1Var.zzc |= 4;
        c1Var.zzf = j;
    }

    public static void x(c1 c1Var, c1 c1Var2) {
        Objects.requireNonNull(c1Var);
        o4<c1> o4Var = c1Var.zzi;
        if (!o4Var.a()) {
            c1Var.zzi = g4.o(o4Var);
        }
        c1Var.zzi.add(c1Var2);
    }

    public static void y(c1 c1Var, Iterable iterable) {
        o4<c1> o4Var = c1Var.zzi;
        if (!o4Var.a()) {
            c1Var.zzi = g4.o(o4Var);
        }
        x2.f(iterable, c1Var.zzi);
    }

    public static void z(c1 c1Var, String str) {
        Objects.requireNonNull(c1Var);
        str.getClass();
        c1Var.zzc |= 1;
        c1Var.zzd = str;
    }

    public final boolean A() {
        return (this.zzc & 1) != 0;
    }

    public final String B() {
        return this.zzd;
    }

    public final boolean F() {
        return (this.zzc & 2) != 0;
    }

    public final String G() {
        return this.zze;
    }

    public final boolean I() {
        return (this.zzc & 4) != 0;
    }

    public final long J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zzc & 8) != 0;
    }

    public final float L() {
        return this.zzg;
    }

    public final boolean M() {
        return (this.zzc & 16) != 0;
    }

    public final double N() {
        return this.zzh;
    }

    public final List<c1> O() {
        return this.zzi;
    }

    public final int P() {
        return this.zzi.size();
    }

    @Override // m0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new c1();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", c1.class});
            case 4:
                return zzj;
            case 5:
                a6<c1> a6Var = zzk;
                if (a6Var == null) {
                    synchronized (c1.class) {
                        a6Var = zzk;
                        if (a6Var == null) {
                            a6Var = new g4.c<>(zzj);
                            zzk = a6Var;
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
}
