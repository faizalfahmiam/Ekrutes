package o0.h.a.b.e.e;

import com.karumi.dexter.BuildConfig;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import o0.h.a.b.e.e.c1;
import o0.h.a.b.e.e.g4;

public final class a1 extends g4<a1, a> implements q5 {
    private static final a1 zzi;
    private static volatile a6<a1> zzj;
    private int zzc;
    private o4<c1> zzd = b6.i;
    private String zze = BuildConfig.FLAVOR;
    private long zzf;
    private long zzg;
    private int zzh;

    public static final class a extends g4.a<a1, a> implements q5 {
        public a() {
            super(a1.zzi);
        }

        public a(j1 j1Var) {
            super(a1.zzi);
        }

        public final a A(int i) {
            if (this.h) {
                p();
                this.h = false;
            }
            a1.x((a1) this.g, i);
            return this;
        }

        public final String B() {
            return ((a1) this.g).F();
        }

        public final long C() {
            return ((a1) this.g).H();
        }

        public final long E() {
            return ((a1) this.g).J();
        }

        public final a s(int i, c1 c1Var) {
            if (this.h) {
                p();
                this.h = false;
            }
            a1.y((a1) this.g, i, c1Var);
            return this;
        }

        public final a t(long j) {
            if (this.h) {
                p();
                this.h = false;
            }
            a1.z((a1) this.g, j);
            return this;
        }

        public final a v(c1.a aVar) {
            if (this.h) {
                p();
                this.h = false;
            }
            a1.A((a1) this.g, (c1) ((g4) aVar.r()));
            return this;
        }

        public final a w(String str) {
            if (this.h) {
                p();
                this.h = false;
            }
            a1.C((a1) this.g, str);
            return this;
        }

        public final c1 x(int i) {
            return ((a1) this.g).u(i);
        }

        public final List<c1> y() {
            return Collections.unmodifiableList(((a1) this.g).v());
        }

        public final int z() {
            return ((a1) this.g).D();
        }
    }

    static {
        a1 a1Var = new a1();
        zzi = a1Var;
        g4.r(a1.class, a1Var);
    }

    public static void A(a1 a1Var, c1 c1Var) {
        Objects.requireNonNull(a1Var);
        c1Var.getClass();
        a1Var.O();
        a1Var.zzd.add(c1Var);
    }

    public static void B(a1 a1Var, Iterable iterable) {
        a1Var.O();
        x2.f(iterable, a1Var.zzd);
    }

    public static void C(a1 a1Var, String str) {
        Objects.requireNonNull(a1Var);
        str.getClass();
        a1Var.zzc |= 1;
        a1Var.zze = str;
    }

    public static void E(a1 a1Var, long j) {
        a1Var.zzc |= 4;
        a1Var.zzg = j;
    }

    public static a M() {
        return (a) zzi.s();
    }

    public static void w(a1 a1Var) {
        Objects.requireNonNull(a1Var);
        a1Var.zzd = b6.i;
    }

    public static void x(a1 a1Var, int i) {
        a1Var.O();
        a1Var.zzd.remove(i);
    }

    public static void y(a1 a1Var, int i, c1 c1Var) {
        Objects.requireNonNull(a1Var);
        c1Var.getClass();
        a1Var.O();
        a1Var.zzd.set(i, c1Var);
    }

    public static void z(a1 a1Var, long j) {
        a1Var.zzc |= 2;
        a1Var.zzf = j;
    }

    public final int D() {
        return this.zzd.size();
    }

    public final String F() {
        return this.zze;
    }

    public final boolean G() {
        return (this.zzc & 2) != 0;
    }

    public final long H() {
        return this.zzf;
    }

    public final boolean I() {
        return (this.zzc & 4) != 0;
    }

    public final long J() {
        return this.zzg;
    }

    public final boolean K() {
        return (this.zzc & 8) != 0;
    }

    public final int L() {
        return this.zzh;
    }

    public final void O() {
        o4<c1> o4Var = this.zzd;
        if (!o4Var.a()) {
            this.zzd = g4.o(o4Var);
        }
    }

    @Override // o0.h.a.b.e.e.g4
    public final Object p(int i, Object obj, Object obj2) {
        switch (j1.a[i - 1]) {
            case 1:
                return new a1();
            case 2:
                return new a(null);
            case 3:
                return new d6(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", c1.class, "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                a6<a1> a6Var = zzj;
                if (a6Var == null) {
                    synchronized (a1.class) {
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

    public final c1 u(int i) {
        return this.zzd.get(i);
    }

    public final List<c1> v() {
        return this.zzd;
    }
}
