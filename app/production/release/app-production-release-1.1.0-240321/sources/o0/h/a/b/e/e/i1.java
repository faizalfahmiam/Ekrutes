package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.h.a.b.e.e.g4;

public final class i1 extends g4<i1, a> implements q5 {
    private static final i1 zzj;
    private static volatile a6<i1> zzk;
    private int zzc;
    private long zzd;
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;
    private long zzg;
    private float zzh;
    private double zzi;

    public static final class a extends g4.a<i1, a> implements q5 {
        public a() {
            super(i1.zzj);
        }

        public a(j1 j1Var) {
            super(i1.zzj);
        }

        public final a s(long j) {
            if (this.h) {
                p();
                this.h = false;
            }
            i1.w((i1) this.g, j);
            return this;
        }

        public final a t(String str) {
            if (this.h) {
                p();
                this.h = false;
            }
            i1.x((i1) this.g, str);
            return this;
        }

        public final a v(long j) {
            if (this.h) {
                p();
                this.h = false;
            }
            i1.B((i1) this.g, j);
            return this;
        }
    }

    static {
        i1 i1Var = new i1();
        zzj = i1Var;
        g4.r(i1.class, i1Var);
    }

    public static void A(i1 i1Var) {
        i1Var.zzc &= -9;
        i1Var.zzg = 0;
    }

    public static void B(i1 i1Var, long j) {
        i1Var.zzc |= 8;
        i1Var.zzg = j;
    }

    public static void C(i1 i1Var, String str) {
        Objects.requireNonNull(i1Var);
        str.getClass();
        i1Var.zzc |= 4;
        i1Var.zzf = str;
    }

    public static void E(i1 i1Var) {
        i1Var.zzc &= -33;
        i1Var.zzi = 0.0d;
    }

    public static a L() {
        return (a) zzj.s();
    }

    public static void u(i1 i1Var) {
        i1Var.zzc &= -5;
        i1Var.zzf = zzj.zzf;
    }

    public static void v(i1 i1Var, double d) {
        i1Var.zzc |= 32;
        i1Var.zzi = d;
    }

    public static void w(i1 i1Var, long j) {
        i1Var.zzc |= 1;
        i1Var.zzd = j;
    }

    public static void x(i1 i1Var, String str) {
        Objects.requireNonNull(i1Var);
        str.getClass();
        i1Var.zzc |= 2;
        i1Var.zze = str;
    }

    public final String D() {
        return this.zze;
    }

    public final boolean F() {
        return (this.zzc & 4) != 0;
    }

    public final String G() {
        return this.zzf;
    }

    public final boolean H() {
        return (this.zzc & 8) != 0;
    }

    public final long I() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zzc & 32) != 0;
    }

    public final double K() {
        return this.zzi;
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new i1();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                a6<i1> a6Var = zzk;
                if (a6Var == null) {
                    synchronized (i1.class) {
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

    public final boolean y() {
        return (this.zzc & 1) != 0;
    }

    public final long z() {
        return this.zzd;
    }
}
