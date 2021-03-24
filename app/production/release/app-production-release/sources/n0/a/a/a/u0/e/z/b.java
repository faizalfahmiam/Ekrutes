package n0.a.a.a.u0.e.z;

import n0.a.a.a.u0.e.c;
import n0.a.a.a.u0.e.j;
import n0.a.a.a.u0.e.k;
import n0.a.a.a.u0.e.x;
import n0.a.a.a.u0.h.i;

public class b {
    public static final C0164b A;
    public static final C0164b B;
    public static final C0164b C;
    public static final C0164b D;
    public static final C0164b E;
    public static final C0164b F;
    public static final C0164b G;
    public static final C0164b H;
    public static final C0164b I;
    public static final C0164b J = d.c();
    public static final C0164b a = d.c();
    public static final C0164b b;
    public static final d<x> c;
    public static final d<k> d;
    public static final d<c.EnumC0160c> e;
    public static final C0164b f;
    public static final C0164b g;
    public static final C0164b h;
    public static final C0164b i;
    public static final C0164b j;
    public static final C0164b k;
    public static final d<j> l;
    public static final C0164b m;
    public static final C0164b n;
    public static final C0164b o;
    public static final C0164b p;
    public static final C0164b q;
    public static final C0164b r;
    public static final C0164b s;
    public static final C0164b t;
    public static final C0164b u;
    public static final C0164b v;
    public static final C0164b w;
    public static final C0164b x;
    public static final C0164b y;
    public static final C0164b z;

    /* renamed from: n0.a.a.a.u0.e.z.b$b  reason: collision with other inner class name */
    public static class C0164b extends d<Boolean> {
        public C0164b(int i) {
            super(i, 1, null);
        }

        /* renamed from: f */
        public Boolean d(int i) {
            Boolean valueOf = Boolean.valueOf((i & (1 << this.a)) != 0);
            if (valueOf != null) {
                return valueOf;
            }
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField", "get"));
        }

        /* renamed from: g */
        public int e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.a;
            }
            return 0;
        }
    }

    public static class c<E extends i.a> extends d<E> {
        public final E[] c;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public c(int r5, E[] r6) {
            /*
                r4 = this;
                r0 = 1
                if (r6 == 0) goto L_0x0033
                int r1 = r6.length
                int r1 = r1 - r0
                if (r1 != 0) goto L_0x0008
                goto L_0x0012
            L_0x0008:
                r2 = 31
            L_0x000a:
                if (r2 < 0) goto L_0x001c
                int r3 = r0 << r2
                r3 = r3 & r1
                if (r3 == 0) goto L_0x0019
                int r0 = r0 + r2
            L_0x0012:
                r1 = 0
                r4.<init>(r5, r0, r1)
                r4.c = r6
                return
            L_0x0019:
                int r2 = r2 + -1
                goto L_0x000a
            L_0x001c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "Empty enum: "
                java.lang.StringBuilder r0 = m0.b.a.a.a.s(r0)
                java.lang.Class r6 = r6.getClass()
                r0.append(r6)
                java.lang.String r6 = r0.toString()
                r5.<init>(r6)
                throw r5
            L_0x0033:
                r5 = 3
                java.lang.Object[] r5 = new java.lang.Object[r5]
                r6 = 0
                java.lang.String r1 = "enumEntries"
                r5[r6] = r1
                java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField"
                r5[r0] = r6
                r6 = 2
                java.lang.String r0 = "bitWidth"
                r5[r6] = r0
                java.lang.String r6 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r5 = java.lang.String.format(r6, r5)
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                r6.<init>(r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.e.z.b.c.<init>(int, n0.a.a.a.u0.h.i$a[]):void");
        }

        @Override // n0.a.a.a.u0.e.z.b.d
        public Object d(int i) {
            int i2 = this.a;
            int i3 = (i & (((1 << this.b) - 1) << i2)) >> i2;
            E[] eArr = this.c;
            for (E e : eArr) {
                if (e.g() == i3) {
                    return e;
                }
            }
            return null;
        }

        @Override // n0.a.a.a.u0.e.z.b.d
        public int e(Object obj) {
            return ((i.a) obj).g() << this.a;
        }
    }

    public static abstract class d<E> {
        public final int a;
        public final int b;

        public d(int i, int i2, a aVar) {
            this.a = i;
            this.b = i2;
        }

        public static <E extends i.a> d<E> a(d<?> dVar, E[] eArr) {
            return new c(dVar.a + dVar.b, eArr);
        }

        public static C0164b b(d<?> dVar) {
            return new C0164b(dVar.a + dVar.b);
        }

        public static C0164b c() {
            return new C0164b(0);
        }

        public abstract E d(int i);

        public abstract int e(E e);
    }

    static {
        C0164b c2 = d.c();
        b = c2;
        d<x> a2 = d.a(c2, x.values());
        c = a2;
        d<k> a3 = d.a(a2, k.values());
        d = a3;
        d<c.EnumC0160c> a4 = d.a(a3, c.EnumC0160c.values());
        e = a4;
        C0164b b2 = d.b(a4);
        f = b2;
        C0164b b3 = d.b(b2);
        g = b3;
        C0164b b4 = d.b(b3);
        h = b4;
        C0164b b5 = d.b(b4);
        i = b5;
        j = d.b(b5);
        k = d.b(a2);
        d<j> a5 = d.a(a3, j.values());
        l = a5;
        C0164b b6 = d.b(a5);
        m = b6;
        C0164b b7 = d.b(b6);
        n = b7;
        C0164b b8 = d.b(b7);
        o = b8;
        C0164b b9 = d.b(b8);
        p = b9;
        C0164b b10 = d.b(b9);
        q = b10;
        C0164b b11 = d.b(b10);
        r = b11;
        s = d.b(b11);
        C0164b b12 = d.b(a5);
        t = b12;
        C0164b b13 = d.b(b12);
        u = b13;
        C0164b b14 = d.b(b13);
        v = b14;
        C0164b b15 = d.b(b14);
        w = b15;
        C0164b b16 = d.b(b15);
        x = b16;
        C0164b b17 = d.b(b16);
        y = b17;
        C0164b b18 = d.b(b17);
        z = b18;
        C0164b b19 = d.b(b18);
        A = b19;
        B = d.b(b19);
        C0164b b20 = d.b(c2);
        C = b20;
        C0164b b21 = d.b(b20);
        D = b21;
        E = d.b(b21);
        C0164b b22 = d.b(a3);
        F = b22;
        C0164b b23 = d.b(b22);
        G = b23;
        H = d.b(b23);
        C0164b c3 = d.c();
        I = c3;
        d.b(c3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void a(int r5) {
        /*
        // Method dump skipped, instructions count: 112
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.e.z.b.a(int):void");
    }
}
