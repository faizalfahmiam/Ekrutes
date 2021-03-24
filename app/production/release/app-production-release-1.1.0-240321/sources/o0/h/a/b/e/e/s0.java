package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.h.a.b.e.e.g4;

public final class s0 extends g4<s0, a> implements q5 {
    private static final s0 zzh;
    private static volatile a6<s0> zzi;
    private int zzc;
    private String zzd = BuildConfig.FLAVOR;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public static final class a extends g4.a<s0, a> implements q5 {
        public a() {
            super(s0.zzh);
        }

        public a(x0 x0Var) {
            super(s0.zzh);
        }

        public final String s() {
            return ((s0) this.g).u();
        }

        public final int t() {
            return ((s0) this.g).z();
        }
    }

    static {
        s0 s0Var = new s0();
        zzh = s0Var;
        g4.r(s0.class, s0Var);
    }

    public static void v(s0 s0Var, String str) {
        Objects.requireNonNull(s0Var);
        str.getClass();
        s0Var.zzc |= 1;
        s0Var.zzd = str;
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (x0.a[i - 1]) {
            case 1:
                return new s0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                a6<s0> a6Var = zzi;
                if (a6Var == null) {
                    synchronized (s0.class) {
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

    public final String u() {
        return this.zzd;
    }

    public final boolean w() {
        return this.zze;
    }

    public final boolean x() {
        return this.zzf;
    }

    public final boolean y() {
        return (this.zzc & 8) != 0;
    }

    public final int z() {
        return this.zzg;
    }
}
