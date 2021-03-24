package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import o0.h.a.b.e.e.g4;

public final class n0 extends g4<n0, b> implements q5 {
    private static final n0 zzi;
    private static volatile a6<n0> zzj;
    private int zzc;
    private int zzd;
    private boolean zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;

    public enum a implements i4 {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);
        
        public final int f;

        /* access modifiers changed from: public */
        a(int i) {
            this.f = i;
        }

        public static a f(int i) {
            if (i == 0) {
                return UNKNOWN_COMPARISON_TYPE;
            }
            if (i == 1) {
                return LESS_THAN;
            }
            if (i == 2) {
                return GREATER_THAN;
            }
            if (i == 3) {
                return EQUAL;
            }
            if (i != 4) {
                return null;
            }
            return BETWEEN;
        }

        @Override // o0.h.a.b.e.e.i4
        public final int a() {
            return this.f;
        }

        public final String toString() {
            return "<" + a.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f + " name=" + name() + '>';
        }
    }

    public static final class b extends g4.a<n0, b> implements q5 {
        public b(q0 q0Var) {
            super(n0.zzi);
        }
    }

    static {
        n0 n0Var = new n0();
        zzi = n0Var;
        g4.r(n0.class, n0Var);
    }

    public static n0 E() {
        return zzi;
    }

    public final boolean A() {
        return (this.zzc & 8) != 0;
    }

    public final String B() {
        return this.zzg;
    }

    public final boolean C() {
        return (this.zzc & 16) != 0;
    }

    public final String D() {
        return this.zzh;
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (q0.a[i - 1]) {
            case 1:
                return new n0();
            case 2:
                return new b(null);
            case 3:
                return new d6(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzc", "zzd", r0.a, "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                a6<n0> a6Var = zzj;
                if (a6Var == null) {
                    synchronized (n0.class) {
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

    public final boolean u() {
        return (this.zzc & 1) != 0;
    }

    public final a v() {
        a f = a.f(this.zzd);
        return f == null ? a.UNKNOWN_COMPARISON_TYPE : f;
    }

    public final boolean w() {
        return (this.zzc & 2) != 0;
    }

    public final boolean x() {
        return this.zze;
    }

    public final boolean y() {
        return (this.zzc & 4) != 0;
    }

    public final String z() {
        return this.zzf;
    }
}
