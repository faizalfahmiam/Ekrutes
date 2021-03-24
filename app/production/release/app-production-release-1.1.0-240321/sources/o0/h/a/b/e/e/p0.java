package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import o0.h.a.b.e.e.g4;

public final class p0 extends g4<p0, a> implements q5 {
    private static final p0 zzh;
    private static volatile a6<p0> zzi;
    private int zzc;
    private int zzd;
    private String zze = BuildConfig.FLAVOR;
    private boolean zzf;
    private o4<String> zzg = b6.i;

    public static final class a extends g4.a<p0, a> implements q5 {
        public a(q0 q0Var) {
            super(p0.zzh);
        }
    }

    public enum b implements i4 {
        UNKNOWN_MATCH_TYPE(0),
        REGEXP(1),
        BEGINS_WITH(2),
        ENDS_WITH(3),
        PARTIAL(4),
        EXACT(5),
        IN_LIST(6);
        
        public final int f;

        /* access modifiers changed from: public */
        b(int i) {
            this.f = i;
        }

        public static b f(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN_MATCH_TYPE;
                case 1:
                    return REGEXP;
                case 2:
                    return BEGINS_WITH;
                case 3:
                    return ENDS_WITH;
                case 4:
                    return PARTIAL;
                case 5:
                    return EXACT;
                case 6:
                    return IN_LIST;
                default:
                    return null;
            }
        }

        @Override // o0.h.a.b.e.e.i4
        public final int a() {
            return this.f;
        }

        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f + " name=" + name() + '>';
        }
    }

    static {
        p0 p0Var = new p0();
        zzh = p0Var;
        g4.r(p0.class, p0Var);
    }

    public static p0 C() {
        return zzh;
    }

    public final List<String> A() {
        return this.zzg;
    }

    public final int B() {
        return this.zzg.size();
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (q0.a[i - 1]) {
            case 1:
                return new p0();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzc", "zzd", v0.a, "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                a6<p0> a6Var = zzi;
                if (a6Var == null) {
                    synchronized (p0.class) {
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

    public final boolean u() {
        return (this.zzc & 1) != 0;
    }

    public final b v() {
        b f = b.f(this.zzd);
        return f == null ? b.UNKNOWN_MATCH_TYPE : f;
    }

    public final boolean w() {
        return (this.zzc & 2) != 0;
    }

    public final String x() {
        return this.zze;
    }

    public final boolean y() {
        return (this.zzc & 4) != 0;
    }

    public final boolean z() {
        return this.zzf;
    }
}
