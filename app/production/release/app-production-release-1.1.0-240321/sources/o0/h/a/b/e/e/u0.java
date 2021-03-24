package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import o0.h.a.b.e.e.g4;

public final class u0 extends g4<u0, a> implements q5 {
    private static final u0 zzf;
    private static volatile a6<u0> zzg;
    private int zzc;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;

    public static final class a extends g4.a<u0, a> implements q5 {
        public a(x0 x0Var) {
            super(u0.zzf);
        }
    }

    static {
        u0 u0Var = new u0();
        zzf = u0Var;
        g4.r(u0.class, u0Var);
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (x0.a[i - 1]) {
            case 1:
                return new u0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a6<u0> a6Var = zzg;
                if (a6Var == null) {
                    synchronized (u0.class) {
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

    public final String u() {
        return this.zzd;
    }

    public final String v() {
        return this.zze;
    }
}
