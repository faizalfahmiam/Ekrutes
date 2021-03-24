package o0.h.a.b.e.e;

import java.util.List;
import java.util.Objects;
import o0.h.a.b.e.e.e1;
import o0.h.a.b.e.e.g4;

public final class d1 extends g4<d1, a> implements q5 {
    private static final d1 zzd;
    private static volatile a6<d1> zze;
    private o4<e1> zzc = b6.i;

    public static final class a extends g4.a<d1, a> implements q5 {
        public a() {
            super(d1.zzd);
        }

        public a(j1 j1Var) {
            super(d1.zzd);
        }

        public final a s(e1.a aVar) {
            if (this.h) {
                p();
                this.h = false;
            }
            d1.w((d1) this.g, (e1) ((g4) aVar.r()));
            return this;
        }
    }

    static {
        d1 d1Var = new d1();
        zzd = d1Var;
        g4.r(d1.class, d1Var);
    }

    public static void w(d1 d1Var, e1 e1Var) {
        Objects.requireNonNull(d1Var);
        o4<e1> o4Var = d1Var.zzc;
        if (!o4Var.a()) {
            d1Var.zzc = g4.o(o4Var);
        }
        d1Var.zzc.add(e1Var);
    }

    public static a x() {
        return (a) zzd.s();
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new d1();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", e1.class});
            case 4:
                return zzd;
            case 5:
                a6<d1> a6Var = zze;
                if (a6Var == null) {
                    synchronized (d1.class) {
                        a6Var = zze;
                        if (a6Var == null) {
                            a6Var = new g4.c<>(zzd);
                            zze = a6Var;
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

    public final e1 u() {
        return this.zzc.get(0);
    }

    public final List<e1> v() {
        return this.zzc;
    }
}
