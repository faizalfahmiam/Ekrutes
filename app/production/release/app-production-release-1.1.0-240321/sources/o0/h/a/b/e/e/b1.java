package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import o0.h.a.b.e.e.g4;

public final class b1 extends g4<b1, a> implements q5 {
    private static final b1 zzf;
    private static volatile a6<b1> zzg;
    private int zzc;
    private String zzd = BuildConfig.FLAVOR;
    private long zze;

    public static final class a extends g4.a<b1, a> implements q5 {
        public a(j1 j1Var) {
            super(b1.zzf);
        }
    }

    static {
        b1 b1Var = new b1();
        zzf = b1Var;
        g4.r(b1.class, b1Var);
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new b1();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a6<b1> a6Var = zzg;
                if (a6Var == null) {
                    synchronized (b1.class) {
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
}
