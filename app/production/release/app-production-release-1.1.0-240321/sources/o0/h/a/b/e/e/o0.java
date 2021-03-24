package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.h.a.b.e.e.g4;

public final class o0 extends g4<o0, a> implements q5 {
    private static final o0 zzj;
    private static volatile a6<o0> zzk;
    private int zzc;
    private int zzd;
    private String zze = BuildConfig.FLAVOR;
    private m0 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public static final class a extends g4.a<o0, a> implements q5 {
        public a() {
            super(o0.zzj);
        }

        public a(q0 q0Var) {
            super(o0.zzj);
        }
    }

    static {
        o0 o0Var = new o0();
        zzj = o0Var;
        g4.r(o0.class, o0Var);
    }

    public static a D() {
        return (a) zzj.s();
    }

    public static void u(o0 o0Var, String str) {
        Objects.requireNonNull(o0Var);
        str.getClass();
        o0Var.zzc |= 2;
        o0Var.zze = str;
    }

    public final boolean A() {
        return this.zzh;
    }

    public final boolean B() {
        return (this.zzc & 32) != 0;
    }

    public final boolean C() {
        return this.zzi;
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (q0.a[i - 1]) {
            case 1:
                return new o0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                a6<o0> a6Var = zzk;
                if (a6Var == null) {
                    synchronized (o0.class) {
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

    public final boolean v() {
        return (this.zzc & 1) != 0;
    }

    public final int w() {
        return this.zzd;
    }

    public final String x() {
        return this.zze;
    }

    public final m0 y() {
        m0 m0Var = this.zzf;
        return m0Var == null ? m0.D() : m0Var;
    }

    public final boolean z() {
        return this.zzg;
    }
}
