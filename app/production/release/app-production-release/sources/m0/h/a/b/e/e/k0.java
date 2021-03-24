package m0.h.a.b.e.e;

import java.util.List;
import java.util.Objects;
import m0.h.a.b.e.e.g4;

public final class k0 extends g4<k0, a> implements q5 {
    private static final k0 zzi;
    private static volatile a6<k0> zzj;
    private int zzc;
    private int zzd;
    private o4<o0> zze;
    private o4<l0> zzf;
    private boolean zzg;
    private boolean zzh;

    public static final class a extends g4.a<k0, a> implements q5 {
        public a() {
            super(k0.zzi);
        }

        public a(q0 q0Var) {
            super(k0.zzi);
        }
    }

    static {
        k0 k0Var = new k0();
        zzi = k0Var;
        g4.r(k0.class, k0Var);
    }

    public k0() {
        b6<Object> b6Var = b6.i;
        this.zze = b6Var;
        this.zzf = b6Var;
    }

    public static void v(k0 k0Var, int i, l0 l0Var) {
        Objects.requireNonNull(k0Var);
        o4<l0> o4Var = k0Var.zzf;
        if (!o4Var.a()) {
            k0Var.zzf = g4.o(o4Var);
        }
        k0Var.zzf.set(i, l0Var);
    }

    public static void w(k0 k0Var, int i, o0 o0Var) {
        Objects.requireNonNull(k0Var);
        o4<o0> o4Var = k0Var.zze;
        if (!o4Var.a()) {
            k0Var.zze = g4.o(o4Var);
        }
        k0Var.zze.set(i, o0Var);
    }

    public final List<o0> A() {
        return this.zze;
    }

    public final int B() {
        return this.zze.size();
    }

    public final List<l0> C() {
        return this.zzf;
    }

    public final int D() {
        return this.zzf.size();
    }

    @Override // m0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (q0.a[i - 1]) {
            case 1:
                return new k0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzc", "zzd", "zze", o0.class, "zzf", l0.class, "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                a6<k0> a6Var = zzj;
                if (a6Var == null) {
                    synchronized (k0.class) {
                        a6Var = zzj;
                        if (a6Var == null) {
                            a6Var = new g4.c<>(zzi);
                            zzj = a6Var;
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

    public final o0 u(int i) {
        return this.zze.get(i);
    }

    public final boolean x() {
        return (this.zzc & 1) != 0;
    }

    public final int y() {
        return this.zzd;
    }

    public final l0 z(int i) {
        return this.zzf.get(i);
    }
}
