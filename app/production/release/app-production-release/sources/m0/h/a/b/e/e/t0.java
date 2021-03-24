package m0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Objects;
import m0.h.a.b.e.e.g4;

public final class t0 extends g4<t0, a> implements q5 {
    private static final t0 zzl;
    private static volatile a6<t0> zzm;
    private int zzc;
    private long zzd;
    private String zze = BuildConfig.FLAVOR;
    private int zzf;
    private o4<u0> zzg;
    private o4<s0> zzh;
    private o4<k0> zzi;
    private String zzj;
    private boolean zzk;

    public static final class a extends g4.a<t0, a> implements q5 {
        public a() {
            super(t0.zzl);
        }

        public a(x0 x0Var) {
            super(t0.zzl);
        }
    }

    static {
        t0 t0Var = new t0();
        zzl = t0Var;
        g4.r(t0.class, t0Var);
    }

    public t0() {
        b6<Object> b6Var = b6.i;
        this.zzg = b6Var;
        this.zzh = b6Var;
        this.zzi = b6Var;
        this.zzj = BuildConfig.FLAVOR;
    }

    public static a F() {
        return (a) zzl.s();
    }

    public static t0 G() {
        return zzl;
    }

    public static void v(t0 t0Var) {
        Objects.requireNonNull(t0Var);
        t0Var.zzi = b6.i;
    }

    public static void w(t0 t0Var, int i, s0 s0Var) {
        Objects.requireNonNull(t0Var);
        o4<s0> o4Var = t0Var.zzh;
        if (!o4Var.a()) {
            t0Var.zzh = g4.o(o4Var);
        }
        t0Var.zzh.set(i, s0Var);
    }

    public final String A() {
        return this.zze;
    }

    public final List<u0> B() {
        return this.zzg;
    }

    public final int C() {
        return this.zzh.size();
    }

    public final List<k0> D() {
        return this.zzi;
    }

    public final boolean E() {
        return this.zzk;
    }

    @Override // m0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (x0.a[i - 1]) {
            case 1:
                return new t0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", u0.class, "zzh", s0.class, "zzi", k0.class, "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                a6<t0> a6Var = zzm;
                if (a6Var == null) {
                    synchronized (t0.class) {
                        a6Var = zzm;
                        if (a6Var == null) {
                            a6Var = new g4.c<>(zzl);
                            zzm = a6Var;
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

    public final s0 u(int i) {
        return this.zzh.get(i);
    }

    public final boolean x() {
        return (this.zzc & 1) != 0;
    }

    public final long y() {
        return this.zzd;
    }

    public final boolean z() {
        return (this.zzc & 2) != 0;
    }
}
