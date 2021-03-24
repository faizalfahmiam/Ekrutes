package o0.h.a.b.e.e;

import o0.h.a.b.e.e.g4;

public final class f1 extends g4<f1, b> implements q5 {
    private static final f1 zzf;
    private static volatile a6<f1> zzg;
    private int zzc;
    private int zzd = 1;
    private o4<b1> zze = b6.i;

    public enum a implements i4 {
        RADS(1),
        PROVISIONING(2);
        
        public final int f;

        /* access modifiers changed from: public */
        a(int i2) {
            this.f = i2;
        }

        @Override // o0.h.a.b.e.e.i4
        public final int a() {
            return this.f;
        }

        public final String toString() {
            return "<" + a.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f + " name=" + name() + '>';
        }
    }

    public static final class b extends g4.a<f1, b> implements q5 {
        public b(j1 j1Var) {
            super(f1.zzf);
        }
    }

    static {
        f1 f1Var = new f1();
        zzf = f1Var;
        g4.r(f1.class, f1Var);
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new f1();
            case 2:
                return new b(null);
            case 3:
                return new d6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zzc", "zzd", k1.a, "zze", b1.class});
            case 4:
                return zzf;
            case 5:
                a6<f1> a6Var = zzg;
                if (a6Var == null) {
                    synchronized (f1.class) {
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
