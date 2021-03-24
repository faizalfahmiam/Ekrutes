package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Objects;
import o0.h.a.b.e.e.g4;

public final class l0 extends g4<l0, a> implements q5 {
    private static final l0 zzl;
    private static volatile a6<l0> zzm;
    private int zzc;
    private int zzd;
    private String zze = BuildConfig.FLAVOR;
    private o4<m0> zzf = b6.i;
    private boolean zzg;
    private n0 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    public static final class a extends g4.a<l0, a> implements q5 {
        public a() {
            super(l0.zzl);
        }

        public a(q0 q0Var) {
            super(l0.zzl);
        }
    }

    static {
        l0 l0Var = new l0();
        zzl = l0Var;
        g4.r(l0.class, l0Var);
    }

    public static a I() {
        return (a) zzl.s();
    }

    public static void v(l0 l0Var, int i, m0 m0Var) {
        Objects.requireNonNull(l0Var);
        m0Var.getClass();
        o4<m0> o4Var = l0Var.zzf;
        if (!o4Var.a()) {
            l0Var.zzf = g4.o(o4Var);
        }
        l0Var.zzf.set(i, m0Var);
    }

    public static void w(l0 l0Var, String str) {
        Objects.requireNonNull(l0Var);
        str.getClass();
        l0Var.zzc |= 2;
        l0Var.zze = str;
    }

    public final List<m0> A() {
        return this.zzf;
    }

    public final int B() {
        return this.zzf.size();
    }

    public final boolean C() {
        return (this.zzc & 8) != 0;
    }

    public final n0 D() {
        n0 n0Var = this.zzh;
        return n0Var == null ? n0.E() : n0Var;
    }

    public final boolean E() {
        return this.zzi;
    }

    public final boolean F() {
        return this.zzj;
    }

    public final boolean G() {
        return (this.zzc & 64) != 0;
    }

    public final boolean H() {
        return this.zzk;
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (q0.a[i - 1]) {
            case 1:
                return new l0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", m0.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                a6<l0> a6Var = zzm;
                if (a6Var == null) {
                    synchronized (l0.class) {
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

    public final m0 u(int i) {
        return this.zzf.get(i);
    }

    public final boolean x() {
        return (this.zzc & 1) != 0;
    }

    public final int y() {
        return this.zzd;
    }

    public final String z() {
        return this.zze;
    }
}
