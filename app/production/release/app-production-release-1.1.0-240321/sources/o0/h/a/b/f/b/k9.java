package o0.h.a.b.f.b;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import o0.h.a.b.b.p.b;
import o0.h.a.b.b.p.c;
import o0.h.a.b.e.e.a1;
import o0.h.a.b.e.e.c1;
import o0.h.a.b.e.e.ca;
import o0.h.a.b.e.e.d1;
import o0.h.a.b.e.e.e1;
import o0.h.a.b.e.e.g4;
import o0.h.a.b.e.e.i1;
import o0.h.a.b.e.e.x9;

public class k9 implements x5 {
    public static volatile k9 x;
    public v4 a;
    public e4 b;
    public e c;
    public h4 d;
    public h9 e;
    public x9 f;
    public final o9 g;
    public i7 h;
    public final a5 i;
    public boolean j = false;
    public boolean k;
    public long l;
    public List<Runnable> m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public FileLock s;
    public FileChannel t;
    public List<Long> u;
    public List<Long> v;
    public long w;

    public class a {
        public e1 a;
        public List<Long> b;
        public List<a1> c;
        public long d;

        public a(k9 k9Var, j9 j9Var) {
        }

        public final void a(e1 e1Var) {
            this.a = e1Var;
        }

        public final boolean b(long j, a1 a1Var) {
            if (this.c == null) {
                this.c = new ArrayList();
            }
            if (this.b == null) {
                this.b = new ArrayList();
            }
            if (this.c.size() > 0 && ((this.c.get(0).H() / 1000) / 60) / 60 != ((a1Var.H() / 1000) / 60) / 60) {
                return false;
            }
            long e = this.d + ((long) a1Var.e());
            if (e >= ((long) Math.max(0, p.i.a(null).intValue()))) {
                return false;
            }
            this.d = e;
            this.c.add(a1Var);
            this.b.add(Long.valueOf(j));
            if (this.c.size() >= Math.max(1, p.j.a(null).intValue())) {
                return false;
            }
            return true;
        }
    }

    public k9(p9 p9Var) {
        a5 a2 = a5.a(p9Var.a, null, null);
        this.i = a2;
        this.w = -1;
        o9 o9Var = new o9(this);
        o9Var.n();
        this.g = o9Var;
        e4 e4Var = new e4(this);
        e4Var.n();
        this.b = e4Var;
        v4 v4Var = new v4(this);
        v4Var.n();
        this.a = v4Var;
        a2.h().v(new j9(this, p9Var));
    }

    public static k9 a(Context context) {
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (x == null) {
            synchronized (k9.class) {
                if (x == null) {
                    x = new k9(new p9(context));
                }
            }
        }
        return x;
    }

    public static void c(a1.a aVar, int i2, String str) {
        List<c1> y = aVar.y();
        for (int i3 = 0; i3 < y.size(); i3++) {
            if ("_err".equals(y.get(i3).B())) {
                return;
            }
        }
        c1.a Q = c1.Q();
        Q.v("_err");
        Q.t(Long.valueOf((long) i2).longValue());
        c1 c1Var = (c1) ((g4) Q.r());
        c1.a Q2 = c1.Q();
        Q2.v("_ev");
        Q2.w(str);
        c1 c1Var2 = (c1) ((g4) Q2.r());
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        a1.A((a1) aVar.g, c1Var);
        if (aVar.h) {
            aVar.p();
            aVar.h = false;
        }
        a1.A((a1) aVar.g, c1Var2);
    }

    public static void d(a1.a aVar, String str) {
        List<c1> y = aVar.y();
        for (int i2 = 0; i2 < y.size(); i2++) {
            if (str.equals(y.get(i2).B())) {
                aVar.A(i2);
                return;
            }
        }
    }

    public static void e(e1.a aVar) {
        aVar.G(RecyclerView.FOREVER_NS);
        aVar.K(Long.MIN_VALUE);
        for (int i2 = 0; i2 < aVar.E(); i2++) {
            a1 F = aVar.F(i2);
            if (F.H() < aVar.X()) {
                aVar.G(F.H());
            }
            if (F.H() > aVar.b0()) {
                aVar.K(F.H());
            }
        }
    }

    public static void w(i9 i9Var) {
        if (i9Var == null) {
            throw new IllegalStateException("Upload Component not created");
        } else if (!i9Var.c) {
            String valueOf = String.valueOf(i9Var.getClass());
            StringBuilder sb = new StringBuilder(valueOf.length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x0280  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x028e  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02ab  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0227  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0272  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.a.b.f.b.c4 A(o0.h.a.b.f.b.w9 r11) {
        /*
        // Method dump skipped, instructions count: 691
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.A(o0.h.a.b.f.b.w9):o0.h.a.b.f.b.c4");
    }

    public final v4 B() {
        w(this.a);
        return this.a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:183:0x064d, code lost:
        if (android.text.TextUtils.isEmpty(r30.w) == false) goto L_0x064f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0662, code lost:
        if (android.text.TextUtils.isEmpty(r30.w) == false) goto L_0x064f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x08cf, code lost:
        if (r8.e < ((long) r28.i.n().r(r4.a))) goto L_0x08d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x08d1, code lost:
        r6 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0321  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0670  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x06ab  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x06c4  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x076b  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0778  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0791  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x0810  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0821  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x0839 A[LOOP:0: B:237:0x0833->B:239:0x0839, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x0880  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x08d8  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C(o0.h.a.b.f.b.n r29, o0.h.a.b.f.b.w9 r30) {
        /*
        // Method dump skipped, instructions count: 2353
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.C(o0.h.a.b.f.b.n, o0.h.a.b.f.b.w9):void");
    }

    public final e4 D() {
        w(this.b);
        return this.b;
    }

    public final e E() {
        w(this.c);
        return this.c;
    }

    public final boolean F(w9 w9Var) {
        return (!x9.b() || !this.i.g.s(w9Var.f, p.f17o0)) ? !TextUtils.isEmpty(w9Var.g) || !TextUtils.isEmpty(w9Var.w) : !TextUtils.isEmpty(w9Var.g) || !TextUtils.isEmpty(w9Var.A) || !TextUtils.isEmpty(w9Var.w);
    }

    public final x9 G() {
        w(this.f);
        return this.f;
    }

    public final o9 H() {
        w(this.g);
        return this.g;
    }

    public final u3 I() {
        return this.i.u();
    }

    public final void J() {
        if (!this.j) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final void K() {
        String str;
        y3 y3Var;
        c4 U;
        String str2;
        O();
        J();
        this.r = true;
        try {
            a5 a5Var = this.i;
            ga gaVar = a5Var.f;
            Boolean bool = a5Var.x().e;
            if (bool == null) {
                y3Var = this.i.j().i;
                str = "Upload data called on the client side before use of service was decided";
            } else if (bool.booleanValue()) {
                y3Var = this.i.j().f;
                str = "Upload called in the client side when service should be used";
            } else {
                if (this.l <= 0) {
                    O();
                    if (this.u != null) {
                        y3Var = this.i.j().n;
                        str = "Uploading requested multiple times";
                    } else if (!D().u()) {
                        this.i.j().n.a("Network not connected, ignoring upload request");
                    } else {
                        Objects.requireNonNull((c) this.i.n);
                        long currentTimeMillis = System.currentTimeMillis();
                        int q2 = this.i.g.q(null, p.Q);
                        long longValue = currentTimeMillis - p.d.a(null).longValue();
                        for (int i2 = 0; i2 < q2 && q(longValue); i2++) {
                        }
                        long a2 = this.i.q().e.a();
                        if (a2 != 0) {
                            this.i.j().m.b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(currentTimeMillis - a2)));
                        }
                        String u2 = E().u();
                        if (!TextUtils.isEmpty(u2)) {
                            if (this.w == -1) {
                                this.w = E().R();
                            }
                            List<Pair<e1, Long>> D = E().D(u2, this.i.g.q(u2, p.g), Math.max(0, this.i.g.q(u2, p.h)));
                            if (!D.isEmpty()) {
                                Iterator<Pair<e1, Long>> it = D.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        str2 = null;
                                        break;
                                    }
                                    e1 e1Var = (e1) it.next().first;
                                    if (!TextUtils.isEmpty(e1Var.J())) {
                                        str2 = e1Var.J();
                                        break;
                                    }
                                }
                                if (str2 != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= D.size()) {
                                            break;
                                        }
                                        e1 e1Var2 = (e1) D.get(i3).first;
                                        if (!(TextUtils.isEmpty(e1Var2.J()) || e1Var2.J().equals(str2))) {
                                            D = D.subList(0, i3);
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                d1.a x2 = d1.x();
                                int size = D.size();
                                ArrayList arrayList = new ArrayList(D.size());
                                boolean equals = "1".equals(this.i.g.c.g(u2, "gaia_collection_enabled"));
                                for (int i4 = 0; i4 < size; i4++) {
                                    e1.a aVar = (e1.a) ((e1) D.get(i4).first).t();
                                    arrayList.add((Long) D.get(i4).second);
                                    this.i.g.w();
                                    if (aVar.h) {
                                        aVar.p();
                                        aVar.h = false;
                                    }
                                    e1.T0((e1) aVar.g, 29000);
                                    if (aVar.h) {
                                        aVar.p();
                                        aVar.h = false;
                                    }
                                    e1.y((e1) aVar.g, currentTimeMillis);
                                    ga gaVar2 = this.i.f;
                                    if (aVar.h) {
                                        aVar.p();
                                        aVar.h = false;
                                    }
                                    e1.m0((e1) aVar.g, false);
                                    if (!equals) {
                                        if (aVar.h) {
                                            aVar.p();
                                            aVar.h = false;
                                        }
                                        e1.O0((e1) aVar.g);
                                    }
                                    if (this.i.g.s(u2, p.Z)) {
                                        long t2 = H().t(((e1) ((g4) aVar.r())).g());
                                        if (aVar.h) {
                                            aVar.p();
                                            aVar.h = false;
                                        }
                                        e1.j1((e1) aVar.g, t2);
                                    }
                                    x2.s(aVar);
                                }
                                String z = this.i.j().x(2) ? H().z((d1) ((g4) x2.r())) : null;
                                H();
                                byte[] g2 = ((d1) ((g4) x2.r())).g();
                                String a3 = p.q.a(null);
                                try {
                                    URL url = new URL(a3);
                                    o0.g.a.a.c.a(!arrayList.isEmpty());
                                    if (this.u != null) {
                                        this.i.j().f.a("Set uploading progress before finishing the previous upload");
                                    } else {
                                        this.u = new ArrayList(arrayList);
                                    }
                                    this.i.q().f.b(currentTimeMillis);
                                    String str3 = "?";
                                    if (size > 0) {
                                        str3 = ((d1) x2.g).u().A1();
                                    }
                                    this.i.j().n.d("Uploading data. app, uncompressed size, data", str3, Integer.valueOf(g2.length), z);
                                    this.q = true;
                                    e4 D2 = D();
                                    m9 m9Var = new m9(this, u2);
                                    D2.b();
                                    D2.m();
                                    D2.h().w(new i4(D2, u2, url, g2, null, m9Var));
                                } catch (MalformedURLException unused) {
                                    this.i.j().f.c("Failed to parse upload URL. Not uploading. appId", w3.s(u2), a3);
                                }
                            }
                        } else {
                            this.w = -1;
                            String B = E().B(currentTimeMillis - p.d.a(null).longValue());
                            if (!TextUtils.isEmpty(B) && (U = E().U(B)) != null) {
                                m(U);
                            }
                        }
                    }
                }
                R();
            }
            y3Var.a(str);
        } finally {
            this.r = false;
            s();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0182  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L() {
        /*
        // Method dump skipped, instructions count: 427
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.L():void");
    }

    public final h4 M() {
        h4 h4Var = this.d;
        if (h4Var != null) {
            return h4Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final h9 N() {
        w(this.e);
        return this.e;
    }

    public final void O() {
        this.i.h().b();
    }

    public final long P() {
        Objects.requireNonNull((c) this.i.n);
        long currentTimeMillis = System.currentTimeMillis();
        j4 q2 = this.i.q();
        q2.n();
        q2.b();
        long a2 = q2.i.a();
        if (a2 == 0) {
            a2 = 1 + ((long) q2.e().w0().nextInt(86400000));
            q2.i.b(a2);
        }
        return ((((currentTimeMillis + a2) / 1000) / 60) / 60) / 24;
    }

    public final boolean Q() {
        O();
        J();
        return ((E().T("select count(1) > 0 from raw_events", null) > 0 ? 1 : (E().T("select count(1) > 0 from raw_events", null) == 0 ? 0 : -1)) != 0) || !TextUtils.isEmpty(E().u());
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x035d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R() {
        /*
        // Method dump skipped, instructions count: 961
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.R():void");
    }

    public final w9 b(String str) {
        c4 U = E().U(str);
        if (U == null || TextUtils.isEmpty(U.M())) {
            this.i.j().m.b("No app data available; dropping", str);
            return null;
        }
        Boolean t2 = t(U);
        if (t2 == null || t2.booleanValue()) {
            return new w9(str, U.v(), U.M(), U.N(), U.O(), U.P(), U.Q(), (String) null, U.T(), false, U.H(), U.g(), 0L, 0, U.h(), U.i(), false, U.y(), U.j(), U.S(), U.k(), (!x9.b() || !this.i.g.s(str, p.f17o0)) ? null : U.B());
        }
        this.i.j().f.b("App version does not match; dropping. appId", w3.s(str));
        return null;
    }

    @Override // o0.h.a.b.f.b.x5
    public final ga f() {
        return this.i.f;
    }

    public final void g(e1.a aVar, long j2, boolean z) {
        t9 t9Var;
        boolean z2;
        String str = z ? "_se" : "_lte";
        t9 Z = E().Z(aVar.n0(), str);
        if (Z == null || Z.e == null) {
            String n0 = aVar.n0();
            Objects.requireNonNull((c) this.i.n);
            t9Var = new t9(n0, "auto", str, System.currentTimeMillis(), Long.valueOf(j2));
        } else {
            String n02 = aVar.n0();
            Objects.requireNonNull((c) this.i.n);
            t9Var = new t9(n02, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) Z.e).longValue() + j2));
        }
        i1.a L = i1.L();
        L.t(str);
        Objects.requireNonNull((c) this.i.n);
        L.s(System.currentTimeMillis());
        L.v(((Long) t9Var.e).longValue());
        i1 i1Var = (i1) ((g4) L.r());
        int s2 = o9.s(aVar, str);
        if (s2 >= 0) {
            if (aVar.h) {
                aVar.p();
                aVar.h = false;
            }
            e1.x((e1) aVar.g, s2, i1Var);
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if (aVar.h) {
                aVar.p();
                aVar.h = false;
            }
            e1.A((e1) aVar.g, i1Var);
        }
        if (j2 > 0) {
            E().M(t9Var);
            this.i.j().n.c("Updated engagement user property. scope, value", z ? "session-scoped" : "lifetime", t9Var.e);
        }
    }

    @Override // o0.h.a.b.f.b.x5
    public final x4 h() {
        return this.i.h();
    }

    @Override // o0.h.a.b.f.b.x5
    public final b i() {
        return this.i.n;
    }

    @Override // o0.h.a.b.f.b.x5
    public final w3 j() {
        return this.i.j();
    }

    @Override // o0.h.a.b.f.b.x5
    public final Context k() {
        return this.i.a;
    }

    public final void l(n nVar, w9 w9Var) {
        List<fa> list;
        List<fa> list2;
        List<fa> list3;
        y3 y3Var;
        String str;
        Object s2;
        String y;
        Object obj;
        List<String> list4;
        n nVar2 = nVar;
        Objects.requireNonNull(w9Var, "null reference");
        o0.g.a.a.c.e(w9Var.f);
        O();
        J();
        String str2 = w9Var.f;
        long j2 = nVar2.i;
        H();
        if (o9.O(nVar, w9Var)) {
            if (!w9Var.m) {
                A(w9Var);
                return;
            }
            if (this.i.g.s(str2, p.c0) && (list4 = w9Var.z) != null) {
                if (list4.contains(nVar2.f)) {
                    Bundle h2 = nVar2.g.h();
                    h2.putLong("ga_safelisted", 1);
                    nVar2 = new n(nVar2.f, new m(h2), nVar2.h, nVar2.i);
                } else {
                    this.i.j().m.d("Dropping non-safelisted event. appId, event name, origin", str2, nVar2.f, nVar2.h);
                    return;
                }
            }
            E().d0();
            try {
                e E = E();
                o0.g.a.a.c.e(str2);
                E.b();
                E.m();
                int i2 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
                if (i2 < 0) {
                    E.j().i.c("Invalid time querying timed out conditional properties", w3.s(str2), Long.valueOf(j2));
                    list = Collections.emptyList();
                } else {
                    list = E.F("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j2)});
                }
                for (fa faVar : list) {
                    if (faVar != null) {
                        this.i.j().n.d("User property timed out", faVar.f, this.i.u().y(faVar.h.g), faVar.h.g());
                        n nVar3 = faVar.l;
                        if (nVar3 != null) {
                            C(new n(nVar3, j2), w9Var);
                        }
                        E().b0(str2, faVar.h.g);
                    }
                }
                e E2 = E();
                o0.g.a.a.c.e(str2);
                E2.b();
                E2.m();
                if (i2 < 0) {
                    E2.j().i.c("Invalid time querying expired conditional properties", w3.s(str2), Long.valueOf(j2));
                    list2 = Collections.emptyList();
                } else {
                    list2 = E2.F("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j2)});
                }
                ArrayList arrayList = new ArrayList(list2.size());
                for (fa faVar2 : list2) {
                    if (faVar2 != null) {
                        this.i.j().n.d("User property expired", faVar2.f, this.i.u().y(faVar2.h.g), faVar2.h.g());
                        E().W(str2, faVar2.h.g);
                        n nVar4 = faVar2.p;
                        if (nVar4 != null) {
                            arrayList.add(nVar4);
                        }
                        E().b0(str2, faVar2.h.g);
                    }
                }
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    C(new n((n) obj2, j2), w9Var);
                }
                e E3 = E();
                String str3 = nVar2.f;
                o0.g.a.a.c.e(str2);
                o0.g.a.a.c.e(str3);
                E3.b();
                E3.m();
                if (i2 < 0) {
                    E3.j().i.d("Invalid time querying triggered conditional properties", w3.s(str2), E3.d().u(str3), Long.valueOf(j2));
                    list3 = Collections.emptyList();
                } else {
                    list3 = E3.F("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j2)});
                }
                ArrayList arrayList2 = new ArrayList(list3.size());
                for (fa faVar3 : list3) {
                    if (faVar3 != null) {
                        r9 r9Var = faVar3.h;
                        t9 t9Var = new t9(faVar3.f, faVar3.g, r9Var.g, j2, r9Var.g());
                        if (E().M(t9Var)) {
                            y3Var = this.i.j().n;
                            str = "User property triggered";
                            s2 = faVar3.f;
                            y = this.i.u().y(t9Var.c);
                            obj = t9Var.e;
                        } else {
                            y3Var = this.i.j().f;
                            str = "Too many active user properties, ignoring";
                            s2 = w3.s(faVar3.f);
                            y = this.i.u().y(t9Var.c);
                            obj = t9Var.e;
                        }
                        y3Var.d(str, s2, y, obj);
                        n nVar5 = faVar3.n;
                        if (nVar5 != null) {
                            arrayList2.add(nVar5);
                        }
                        faVar3.h = new r9(t9Var);
                        faVar3.j = true;
                        E().N(faVar3);
                    }
                }
                C(nVar2, w9Var);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    C(new n((n) obj3, j2), w9Var);
                }
                E().s();
            } finally {
                E().h0();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009b, code lost:
        if (android.text.TextUtils.isEmpty(r2) != false) goto L_0x009d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(o0.h.a.b.f.b.c4 r13) {
        /*
        // Method dump skipped, instructions count: 383
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.m(o0.h.a.b.f.b.c4):void");
    }

    public final void n(r9 r9Var, w9 w9Var) {
        O();
        J();
        if (F(w9Var)) {
            if (!w9Var.m) {
                A(w9Var);
                return;
            }
            int n0 = this.i.t().n0(r9Var.g);
            int i2 = 0;
            if (n0 != 0) {
                this.i.t();
                String D = s9.D(r9Var.g, 24, true);
                String str = r9Var.g;
                if (str != null) {
                    i2 = str.length();
                }
                this.i.t().e0(n0, "_ev", D, i2);
                return;
            }
            int g0 = this.i.t().g0(r9Var.g, r9Var.g());
            if (g0 != 0) {
                this.i.t();
                String D2 = s9.D(r9Var.g, 24, true);
                Object g2 = r9Var.g();
                if (g2 != null && ((g2 instanceof String) || (g2 instanceof CharSequence))) {
                    i2 = String.valueOf(g2).length();
                }
                this.i.t().e0(g0, "_ev", D2, i2);
                return;
            }
            Object o02 = this.i.t().o0(r9Var.g, r9Var.g());
            if (o02 != null) {
                if ("_sid".equals(r9Var.g)) {
                    long j2 = r9Var.h;
                    String str2 = r9Var.k;
                    long j3 = 0;
                    t9 Z = E().Z(w9Var.f, "_sno");
                    if (Z != null) {
                        Object obj = Z.e;
                        if (obj instanceof Long) {
                            j3 = ((Long) obj).longValue();
                            n(new r9("_sno", j2, Long.valueOf(j3 + 1), str2), w9Var);
                        }
                    }
                    if (Z != null) {
                        this.i.j().i.b("Retrieved last session number from database does not contain a valid (long) value", Z.e);
                    }
                    j z = E().z(w9Var.f, "_s");
                    if (z != null) {
                        j3 = z.c;
                        this.i.j().n.b("Backfill the session number. Last used session number", Long.valueOf(j3));
                    }
                    n(new r9("_sno", j2, Long.valueOf(j3 + 1), str2), w9Var);
                }
                t9 t9Var = new t9(w9Var.f, r9Var.k, r9Var.g, r9Var.h, o02);
                this.i.j().n.c("Setting user property", this.i.u().y(t9Var.c), o02);
                E().d0();
                try {
                    A(w9Var);
                    boolean M = E().M(t9Var);
                    E().s();
                    if (!M) {
                        this.i.j().f.c("Too many unique user properties are set. Ignoring user property", this.i.u().y(t9Var.c), t9Var.e);
                        this.i.t().e0(9, null, null, 0);
                    }
                } finally {
                    E().h0();
                }
            }
        }
    }

    public final void o(fa faVar, w9 w9Var) {
        y3 y3Var;
        String str;
        Object s2;
        String y;
        Object g2;
        y3 y3Var2;
        String str2;
        Object s3;
        String y2;
        Object obj;
        n nVar;
        boolean z;
        Objects.requireNonNull(faVar, "null reference");
        o0.g.a.a.c.e(faVar.f);
        Objects.requireNonNull(faVar.g, "null reference");
        Objects.requireNonNull(faVar.h, "null reference");
        o0.g.a.a.c.e(faVar.h.g);
        O();
        J();
        if (F(w9Var)) {
            if (!w9Var.m) {
                A(w9Var);
                return;
            }
            fa faVar2 = new fa(faVar);
            boolean z2 = false;
            faVar2.j = false;
            E().d0();
            try {
                fa a0 = E().a0(faVar2.f, faVar2.h.g);
                if (a0 != null && !a0.g.equals(faVar2.g)) {
                    this.i.j().i.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.i.u().y(faVar2.h.g), faVar2.g, a0.g);
                }
                if (a0 != null && (z = a0.j)) {
                    faVar2.g = a0.g;
                    faVar2.i = a0.i;
                    faVar2.m = a0.m;
                    faVar2.k = a0.k;
                    faVar2.n = a0.n;
                    faVar2.j = z;
                    r9 r9Var = faVar2.h;
                    faVar2.h = new r9(r9Var.g, a0.h.h, r9Var.g(), a0.h.k);
                } else if (TextUtils.isEmpty(faVar2.k)) {
                    r9 r9Var2 = faVar2.h;
                    faVar2.h = new r9(r9Var2.g, faVar2.i, r9Var2.g(), faVar2.h.k);
                    faVar2.j = true;
                    z2 = true;
                }
                if (faVar2.j) {
                    r9 r9Var3 = faVar2.h;
                    t9 t9Var = new t9(faVar2.f, faVar2.g, r9Var3.g, r9Var3.h, r9Var3.g());
                    if (E().M(t9Var)) {
                        y3Var2 = this.i.j().m;
                        str2 = "User property updated immediately";
                        s3 = faVar2.f;
                        y2 = this.i.u().y(t9Var.c);
                        obj = t9Var.e;
                    } else {
                        y3Var2 = this.i.j().f;
                        str2 = "(2)Too many active user properties, ignoring";
                        s3 = w3.s(faVar2.f);
                        y2 = this.i.u().y(t9Var.c);
                        obj = t9Var.e;
                    }
                    y3Var2.d(str2, s3, y2, obj);
                    if (z2 && (nVar = faVar2.n) != null) {
                        C(new n(nVar, faVar2.i), w9Var);
                    }
                }
                if (E().N(faVar2)) {
                    y3Var = this.i.j().m;
                    str = "Conditional property added";
                    s2 = faVar2.f;
                    y = this.i.u().y(faVar2.h.g);
                    g2 = faVar2.h.g();
                } else {
                    y3Var = this.i.j().f;
                    str = "Too many conditional properties, ignoring";
                    s2 = w3.s(faVar2.f);
                    y = this.i.u().y(faVar2.h.g);
                    g2 = faVar2.h.g();
                }
                y3Var.d(str, s2, y, g2);
                E().s();
            } finally {
                E().h0();
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0126 A[Catch:{ all -> 0x0171 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0134 A[Catch:{ all -> 0x0171 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(java.lang.String r8, int r9, java.lang.Throwable r10, byte[] r11, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r12) {
        /*
        // Method dump skipped, instructions count: 385
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.p(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x004d, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0050, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0051, code lost:
        r8 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0064, code lost:
        r29 = "_si";
        r28 = "_npa";
        r27 = com.karumi.dexter.BuildConfig.FLAVOR;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:518:0x0f7c, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0242, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0243, code lost:
        r29 = "_si";
        r28 = "_npa";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0248, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0249, code lost:
        r29 = "_si";
        r28 = "_npa";
        r27 = com.karumi.dexter.BuildConfig.FLAVOR;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0252, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0253, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0257, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0258, code lost:
        r29 = "_si";
        r28 = "_npa";
        r27 = com.karumi.dexter.BuildConfig.FLAVOR;
        r8 = r0;
        r2 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0265, code lost:
        r8 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0288, code lost:
        r8 = r2;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x004c A[ExcHandler: all (r0v7 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:4:0x002b] */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x03dc  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x03e8  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x05ba  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x0691  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x0857  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x0878  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x088f  */
    /* JADX WARNING: Removed duplicated region for block: B:397:0x0bb6  */
    /* JADX WARNING: Removed duplicated region for block: B:398:0x0bc9  */
    /* JADX WARNING: Removed duplicated region for block: B:400:0x0bcc  */
    /* JADX WARNING: Removed duplicated region for block: B:402:0x0bf2  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0123 A[Catch:{ SQLiteException -> 0x0242, all -> 0x0252 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x013a A[Catch:{ SQLiteException -> 0x0242, all -> 0x0252 }] */
    /* JADX WARNING: Removed duplicated region for block: B:513:0x0f65  */
    /* JADX WARNING: Removed duplicated region for block: B:518:0x0f7c  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0252 A[ExcHandler: all (r0v8 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r8 
      PHI: (r8v67 android.database.Cursor) = (r8v70 android.database.Cursor), (r8v71 android.database.Cursor), (r8v82 android.database.Cursor), (r8v82 android.database.Cursor), (r8v82 android.database.Cursor) binds: [B:42:0x0105, B:52:0x0165, B:22:0x008e, B:28:0x009b, B:29:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:22:0x008e] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0288  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0290  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x029c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q(long r46) {
        /*
        // Method dump skipped, instructions count: 3981
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.q(long):boolean");
    }

    public final boolean r(a1.a aVar, a1.a aVar2) {
        o0.g.a.a.c.a("_e".equals(aVar.B()));
        H();
        c1 w2 = o9.w((a1) ((g4) aVar.r()), "_sc");
        String str = null;
        String G = w2 == null ? null : w2.G();
        H();
        c1 w3 = o9.w((a1) ((g4) aVar2.r()), "_pc");
        if (w3 != null) {
            str = w3.G();
        }
        if (str == null || !str.equals(G)) {
            return false;
        }
        u(aVar, aVar2);
        return true;
    }

    public final void s() {
        O();
        if (this.p || this.q || this.r) {
            this.i.j().n.d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.p), Boolean.valueOf(this.q), Boolean.valueOf(this.r));
            return;
        }
        this.i.j().n.a("Stopping uploading service(s)");
        List<Runnable> list = this.m;
        if (list != null) {
            for (Runnable runnable : list) {
                runnable.run();
            }
            this.m.clear();
        }
    }

    public final Boolean t(c4 c4Var) {
        Boolean bool = Boolean.TRUE;
        try {
            if (c4Var.N() != -2147483648L) {
                if (c4Var.N() == ((long) o0.h.a.b.b.q.b.a(this.i.a).b(c4Var.o(), 0).versionCode)) {
                    return bool;
                }
            } else {
                String str = o0.h.a.b.b.q.b.a(this.i.a).b(c4Var.o(), 0).versionName;
                if (c4Var.M() != null && c4Var.M().equals(str)) {
                    return bool;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final void u(a1.a aVar, a1.a aVar2) {
        o0.g.a.a.c.a("_e".equals(aVar.B()));
        H();
        c1 w2 = o9.w((a1) ((g4) aVar.r()), "_et");
        if (w2.I() && w2.J() > 0) {
            long J = w2.J();
            H();
            c1 w3 = o9.w((a1) ((g4) aVar2.r()), "_et");
            if (w3 != null && w3.J() > 0) {
                J += w3.J();
            }
            H().E(aVar2, "_et", Long.valueOf(J));
            H().E(aVar, "_fr", 1L);
        }
    }

    public final void v(n nVar, w9 w9Var) {
        if (ca.b() && this.i.g.o(p.O0)) {
            a4 b2 = a4.b(nVar);
            this.i.t().G(b2.d, E().i0(w9Var.f));
            this.i.t().P(b2, this.i.g.m(w9Var.f));
            nVar = b2.a();
        }
        l(nVar, w9Var);
    }

    public final void x(r9 r9Var, w9 w9Var) {
        O();
        J();
        if (F(w9Var)) {
            if (!w9Var.m) {
                A(w9Var);
            } else if (!"_npa".equals(r9Var.g) || w9Var.x == null) {
                this.i.j().m.b("Removing user property", this.i.u().y(r9Var.g));
                E().d0();
                try {
                    A(w9Var);
                    E().W(w9Var.f, r9Var.g);
                    E().s();
                    this.i.j().m.b("User property removed", this.i.u().y(r9Var.g));
                } finally {
                    E().h0();
                }
            } else {
                this.i.j().m.a("Falling back to manifest metadata value for ad personalization");
                Objects.requireNonNull((c) this.i.n);
                n(new r9("_npa", System.currentTimeMillis(), Long.valueOf(w9Var.x.booleanValue() ? 1 : 0), "auto"), w9Var);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: android.content.pm.PackageInfo */
    /* JADX DEBUG: Multi-variable search result rejected for r14v16, resolved type: android.content.pm.ApplicationInfo */
    /* JADX DEBUG: Multi-variable search result rejected for r14v17, resolved type: android.content.pm.ApplicationInfo */
    /* JADX DEBUG: Multi-variable search result rejected for r0v34, resolved type: android.content.pm.PackageInfo */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x03b6  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0489  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0125 A[Catch:{ all -> 0x04b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0236  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0243  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0253  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(o0.h.a.b.f.b.w9 r23) {
        /*
        // Method dump skipped, instructions count: 1212
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.f.b.k9.y(o0.h.a.b.f.b.w9):void");
    }

    public final void z(fa faVar, w9 w9Var) {
        Objects.requireNonNull(faVar, "null reference");
        o0.g.a.a.c.e(faVar.f);
        Objects.requireNonNull(faVar.h, "null reference");
        o0.g.a.a.c.e(faVar.h.g);
        O();
        J();
        if (F(w9Var)) {
            if (!w9Var.m) {
                A(w9Var);
                return;
            }
            E().d0();
            try {
                A(w9Var);
                fa a0 = E().a0(faVar.f, faVar.h.g);
                if (a0 != null) {
                    this.i.j().m.c("Removing conditional user property", faVar.f, this.i.u().y(faVar.h.g));
                    E().b0(faVar.f, faVar.h.g);
                    if (a0.j) {
                        E().W(faVar.f, faVar.h.g);
                    }
                    n nVar = faVar.p;
                    if (nVar != null) {
                        Bundle bundle = null;
                        m mVar = nVar.g;
                        if (mVar != null) {
                            bundle = mVar.h();
                        }
                        s9 t2 = this.i.t();
                        String str = faVar.f;
                        n nVar2 = faVar.p;
                        C(t2.A(str, nVar2.f, bundle, a0.g, nVar2.i), w9Var);
                    }
                } else {
                    this.i.j().i.c("Conditional user property doesn't exist", w3.s(faVar.f), this.i.u().y(faVar.h.g));
                }
                E().s();
            } finally {
                E().h0();
            }
        }
    }
}
