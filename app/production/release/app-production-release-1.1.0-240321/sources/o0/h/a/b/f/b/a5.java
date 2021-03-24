package o0.h.a.b.f.b;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import o0.h.a.b.b.p.b;
import o0.h.a.b.b.p.c;
import o0.h.a.b.b.p.d;
import o0.h.a.b.e.e.c2;
import o0.h.a.b.e.e.f;
import o0.h.a.b.e.e.i2;
import o0.h.a.b.e.e.n1;
import o0.h.a.b.e.e.v1;
import o0.h.a.b.e.e.z1;

public class a5 implements x5 {
    public static volatile a5 G;
    public volatile Boolean A;
    public Boolean B;
    public Boolean C;
    public int D;
    public AtomicInteger E = new AtomicInteger(0);
    public final long F;
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final ga f;
    public final ha g;
    public final j4 h;
    public final w3 i;
    public final x4 j;
    public final w8 k;
    public final s9 l;
    public final u3 m;
    public final b n;
    public final j7 o;
    public final f6 p;
    public final a q;
    public final f7 r;
    public s3 s;
    public s7 t;
    public h u;
    public t3 v;
    public s4 w;
    public boolean x = false;
    public Boolean y;
    public long z;

    public a5(g6 g6Var) {
        long j2;
        String str;
        y3 y3Var;
        Context context;
        Bundle bundle;
        boolean z2 = false;
        Context context2 = g6Var.a;
        ga gaVar = new ga();
        this.f = gaVar;
        d.f = gaVar;
        this.a = context2;
        this.b = g6Var.b;
        this.c = g6Var.c;
        this.d = g6Var.d;
        this.e = g6Var.h;
        this.A = g6Var.e;
        f fVar = g6Var.g;
        if (!(fVar == null || (bundle = fVar.l) == null)) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = fVar.l.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        synchronized (z1.f) {
            Context applicationContext = context2.getApplicationContext();
            applicationContext = applicationContext == null ? context2 : applicationContext;
            if (z1.g != applicationContext) {
                n1.c();
                i2.b();
                synchronized (v1.class) {
                    v1 v1Var = v1.c;
                    if (!(v1Var == null || (context = v1Var.a) == null || v1Var.b == null)) {
                        context.getContentResolver().unregisterContentObserver(v1.c.b);
                    }
                    v1.c = null;
                }
                z1.h = d.v(c2.f);
                z1.g = applicationContext;
                z1.i.incrementAndGet();
            }
        }
        this.n = c.a;
        Long l2 = g6Var.i;
        if (l2 != null) {
            j2 = l2.longValue();
        } else {
            j2 = System.currentTimeMillis();
        }
        this.F = j2;
        this.g = new ha(this);
        j4 j4Var = new j4(this);
        j4Var.o();
        this.h = j4Var;
        w3 w3Var = new w3(this);
        w3Var.o();
        this.i = w3Var;
        s9 s9Var = new s9(this);
        s9Var.o();
        this.l = s9Var;
        u3 u3Var = new u3(this);
        u3Var.o();
        this.m = u3Var;
        this.q = new a(this);
        j7 j7Var = new j7(this);
        j7Var.v();
        this.o = j7Var;
        f6 f6Var = new f6(this);
        f6Var.v();
        this.p = f6Var;
        w8 w8Var = new w8(this);
        w8Var.v();
        this.k = w8Var;
        f7 f7Var = new f7(this);
        f7Var.o();
        this.r = f7Var;
        x4 x4Var = new x4(this);
        x4Var.o();
        this.j = x4Var;
        f fVar2 = g6Var.g;
        if (!(fVar2 == null || fVar2.g == 0)) {
            z2 = true;
        }
        boolean z3 = !z2;
        if (context2.getApplicationContext() instanceof Application) {
            f6 s2 = s();
            if (s2.a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) s2.a.a.getApplicationContext();
                if (s2.c == null) {
                    s2.c = new a7(s2, null);
                }
                if (z3) {
                    application.unregisterActivityLifecycleCallbacks(s2.c);
                    application.registerActivityLifecycleCallbacks(s2.c);
                    y3Var = s2.j().n;
                    str = "Registered activity lifecycle callback";
                }
            }
            x4Var.v(new d5(this, g6Var));
        }
        y3Var = j().i;
        str = "Application context is not an Application";
        y3Var.a(str);
        x4Var.v(new d5(this, g6Var));
    }

    public static a5 a(Context context, f fVar, Long l2) {
        Bundle bundle;
        if (fVar != null && (fVar.j == null || fVar.k == null)) {
            fVar = new f(fVar.f, fVar.g, fVar.h, fVar.i, null, null, fVar.l);
        }
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (G == null) {
            synchronized (a5.class) {
                if (G == null) {
                    G = new a5(new g6(context, fVar, l2));
                }
            }
        } else if (!(fVar == null || (bundle = fVar.l) == null || !bundle.containsKey("dataCollectionDefaultEnabled"))) {
            G.A = Boolean.valueOf(fVar.l.getBoolean("dataCollectionDefaultEnabled"));
        }
        return G;
    }

    public static void b(v5 v5Var) {
        if (v5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static void o(c5 c5Var) {
        if (c5Var == null) {
            throw new IllegalStateException("Component not created");
        } else if (!c5Var.b) {
            String valueOf = String.valueOf(c5Var.getClass());
            StringBuilder sb = new StringBuilder(valueOf.length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    public static void p(y5 y5Var) {
        if (y5Var == null) {
            throw new IllegalStateException("Component not created");
        } else if (!y5Var.r()) {
            String valueOf = String.valueOf(y5Var.getClass());
            StringBuilder sb = new StringBuilder(valueOf.length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final a A() {
        a aVar = this.q;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Component not created");
    }

    public final boolean c() {
        return this.A != null && this.A.booleanValue();
    }

    public final boolean d() {
        return e() == 0;
    }

    public final int e() {
        h().b();
        if (this.g.x()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        Boolean x2 = q().x();
        if (x2 != null) {
            return x2.booleanValue() ? 0 : 3;
        }
        ha haVar = this.g;
        ga gaVar = haVar.a.f;
        Boolean u2 = haVar.u("firebase_analytics_collection_enabled");
        if (u2 == null) {
            Boolean bool2 = this.B;
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    return 0;
                }
                return 5;
            } else if (o0.h.a.b.b.l.c.c.a("isMeasurementExplicitlyDisabled").c) {
                return 6;
            } else {
                if (!this.g.o(p.T) || this.A == null || this.A.booleanValue()) {
                    return 0;
                }
                return 7;
            }
        } else if (u2.booleanValue()) {
            return 0;
        } else {
            return 4;
        }
    }

    @Override // o0.h.a.b.f.b.x5
    public final ga f() {
        return this.f;
    }

    public final void g() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    @Override // o0.h.a.b.f.b.x5
    public final x4 h() {
        p(this.j);
        return this.j;
    }

    @Override // o0.h.a.b.f.b.x5
    public final b i() {
        return this.n;
    }

    @Override // o0.h.a.b.f.b.x5
    public final w3 j() {
        p(this.i);
        return this.i;
    }

    @Override // o0.h.a.b.f.b.x5
    public final Context k() {
        return this.a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c1, code lost:
        if (android.text.TextUtils.isEmpty(r0.l) == false) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r6.z) > 1000) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean l() {
        /*
        // Method dump skipped, instructions count: 217
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.a5.l():boolean");
    }

    public final f7 m() {
        p(this.r);
        return this.r;
    }

    public final ha n() {
        return this.g;
    }

    public final j4 q() {
        b(this.h);
        return this.h;
    }

    public final w8 r() {
        o(this.k);
        return this.k;
    }

    public final f6 s() {
        o(this.p);
        return this.p;
    }

    public final s9 t() {
        b(this.l);
        return this.l;
    }

    public final u3 u() {
        b(this.m);
        return this.m;
    }

    public final boolean v() {
        return TextUtils.isEmpty(this.b);
    }

    public final j7 w() {
        o(this.o);
        return this.o;
    }

    public final s7 x() {
        o(this.t);
        return this.t;
    }

    public final h y() {
        p(this.u);
        return this.u;
    }

    public final t3 z() {
        o(this.v);
        return this.v;
    }
}
