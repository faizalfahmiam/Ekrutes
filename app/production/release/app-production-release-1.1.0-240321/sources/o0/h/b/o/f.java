package o0.h.b.o;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import o0.h.a.b.h.e0;
import o0.h.a.b.h.h;
import o0.h.a.b.h.i;
import o0.h.b.c;
import o0.h.b.o.o.a;
import o0.h.b.o.o.b;
import o0.h.b.o.o.c;
import o0.h.b.o.o.d;
import o0.h.b.o.p.b;
import o0.h.b.o.p.d;
import o0.h.b.o.p.e;
import org.json.JSONException;
import org.json.JSONObject;

public class f implements g {
    public static final Object l = new Object();
    public static final ThreadFactory m = new a();
    public final c a;
    public final o0.h.b.o.p.c b;
    public final o0.h.b.o.o.c c;
    public final n d;
    public final b e;
    public final l f;
    public final Object g = new Object();
    public final ExecutorService h;
    public final ExecutorService i;
    public String j = null;
    public final List<m> k = new ArrayList();

    public class a implements ThreadFactory {
        public final AtomicInteger f = new AtomicInteger(1);

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f.getAndIncrement())));
        }
    }

    public f(c cVar, o0.h.b.r.f fVar, o0.h.b.l.c cVar2) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ThreadFactory threadFactory = m;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30, timeUnit, linkedBlockingQueue, threadFactory);
        cVar.a();
        o0.h.b.o.p.c cVar3 = new o0.h.b.o.p.c(cVar.a, fVar, cVar2);
        o0.h.b.o.o.c cVar4 = new o0.h.b.o.o.c(cVar);
        n nVar = new n();
        b bVar = new b(cVar);
        l lVar = new l();
        this.a = cVar;
        this.b = cVar3;
        this.c = cVar4;
        this.d = nVar;
        this.e = bVar;
        this.f = lVar;
        this.h = threadPoolExecutor;
        this.i = new ThreadPoolExecutor(0, 1, 30, timeUnit, new LinkedBlockingQueue(), threadFactory);
    }

    @Override // o0.h.b.o.g
    public h<k> a(boolean z) {
        i();
        i iVar = new i();
        j jVar = new j(this.d, iVar);
        synchronized (this.g) {
            this.k.add(jVar);
        }
        e0<TResult> e0Var = iVar.a;
        this.h.execute(new c(this, z));
        return e0Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r7) {
        /*
        // Method dump skipped, instructions count: 176
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.o.f.b(boolean):void");
    }

    public final d c(d dVar) {
        e e2;
        e.b bVar;
        b.C0104b bVar2;
        o0.h.b.o.p.c cVar = this.b;
        String e3 = e();
        o0.h.b.o.o.a aVar = (o0.h.b.o.o.a) dVar;
        String str = aVar.b;
        String h2 = h();
        String str2 = aVar.e;
        Objects.requireNonNull(cVar);
        int i2 = 0;
        URL url = new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", String.format("projects/%s/installations/%s/authTokens:generate", h2, str)));
        while (i2 <= 1) {
            HttpURLConnection b2 = cVar.b(url, e3);
            try {
                b2.setRequestMethod("POST");
                b2.addRequestProperty("Authorization", "FIS_v2 " + str2);
                cVar.g(b2);
                int responseCode = b2.getResponseCode();
                if (responseCode == 200) {
                    e2 = cVar.e(b2);
                } else {
                    o0.h.b.o.p.c.a(b2, null, e3, h2);
                    if (responseCode == 401) {
                        e.a a2 = e.a();
                        bVar = e.b.AUTH_ERROR;
                        bVar2 = (b.C0104b) a2;
                    } else if (responseCode == 404) {
                        e.a a22 = e.a();
                        bVar = e.b.AUTH_ERROR;
                        bVar2 = (b.C0104b) a22;
                    } else {
                        if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                e.a a3 = e.a();
                                bVar = e.b.BAD_CONFIG;
                                bVar2 = (b.C0104b) a3;
                            }
                        }
                        i2++;
                    }
                    bVar2.c = bVar;
                    e2 = bVar2.a();
                }
                b2.disconnect();
                o0.h.b.o.p.b bVar3 = (o0.h.b.o.p.b) e2;
                int ordinal = bVar3.c.ordinal();
                if (ordinal == 0) {
                    String str3 = bVar3.a;
                    long j2 = bVar3.b;
                    long a4 = this.d.a();
                    a.b bVar4 = (a.b) dVar.j();
                    bVar4.c = str3;
                    bVar4.e = Long.valueOf(j2);
                    bVar4.f = Long.valueOf(a4);
                    return bVar4.a();
                } else if (ordinal == 1) {
                    a.b bVar5 = (a.b) dVar.j();
                    bVar5.g = "BAD CONFIG";
                    bVar5.b(c.a.REGISTER_ERROR);
                    return bVar5.a();
                } else if (ordinal == 2) {
                    this.j = null;
                    d.a j3 = dVar.j();
                    j3.b(c.a.NOT_GENERATED);
                    return j3.a();
                } else {
                    throw new IOException();
                }
            } finally {
                b2.disconnect();
            }
        }
        throw new IOException();
    }

    @Override // o0.h.b.o.g
    public h<String> d() {
        i();
        e0 e0Var = new e0();
        TResult tresult = (TResult) this.j;
        if (tresult == null) {
            d g2 = g();
            this.i.execute(new d(this));
            tresult = (TResult) g2.c();
        }
        synchronized (e0Var.a) {
            if (!e0Var.c) {
                e0Var.c = true;
                e0Var.e = tresult;
                e0Var.b.a(e0Var);
            }
        }
        return e0Var;
    }

    public String e() {
        o0.h.b.c cVar = this.a;
        cVar.a();
        return cVar.c.a;
    }

    public String f() {
        o0.h.b.c cVar = this.a;
        cVar.a();
        return cVar.c.b;
    }

    public final d g() {
        d b2;
        synchronized (l) {
            o0.h.b.c cVar = this.a;
            cVar.a();
            b a2 = b.a(cVar.a, "generatefid.lock");
            try {
                b2 = this.c.b();
                if (b2.i()) {
                    String j2 = j(b2);
                    o0.h.b.o.o.c cVar2 = this.c;
                    a.b bVar = (a.b) b2.j();
                    bVar.a = j2;
                    bVar.b(c.a.UNREGISTERED);
                    b2 = bVar.a();
                    cVar2.a(b2);
                }
            } finally {
                if (a2 != null) {
                    a2.b();
                }
            }
        }
        return b2;
    }

    public String h() {
        o0.h.b.c cVar = this.a;
        cVar.a();
        return cVar.c.g;
    }

    public final void i() {
        o0.g.a.a.c.e(f());
        o0.g.a.a.c.e(h());
        o0.g.a.a.c.e(e());
        String f2 = f();
        Pattern pattern = n.b;
        o0.g.a.a.c.b(f2.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        o0.g.a.a.c.b(n.b.matcher(e()).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public final String j(d dVar) {
        String string;
        o0.h.b.c cVar = this.a;
        cVar.a();
        if (cVar.b.equals("CHIME_ANDROID_SDK") || this.a.g()) {
            if (((o0.h.b.o.o.a) dVar).c == c.a.ATTEMPT_MIGRATION) {
                o0.h.b.o.o.b bVar = this.e;
                synchronized (bVar.a) {
                    synchronized (bVar.a) {
                        string = bVar.a.getString("|S|id", null);
                    }
                    if (string == null) {
                        string = bVar.a();
                    }
                }
                return TextUtils.isEmpty(string) ? this.f.a() : string;
            }
        }
        return this.f.a();
    }

    public final d k(d dVar) {
        o0.h.b.o.p.d d2;
        o0.h.b.o.o.a aVar = (o0.h.b.o.o.a) dVar;
        String str = null;
        int i2 = 0;
        if (aVar.b.length() == 11) {
            o0.h.b.o.o.b bVar = this.e;
            synchronized (bVar.a) {
                String[] strArr = o0.h.b.o.o.b.c;
                int length = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    String str2 = strArr[i3];
                    String str3 = bVar.b;
                    String string = bVar.a.getString("|T|" + str3 + "|" + str2, null);
                    if (string == null || string.isEmpty()) {
                        i3++;
                    } else if (string.startsWith("{")) {
                        try {
                            str = new JSONObject(string).getString("token");
                        } catch (JSONException unused) {
                        }
                    } else {
                        str = string;
                    }
                }
            }
        }
        o0.h.b.o.p.c cVar = this.b;
        String e2 = e();
        String str4 = aVar.b;
        String h2 = h();
        String f2 = f();
        Objects.requireNonNull(cVar);
        URL url = new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", String.format("projects/%s/installations", h2)));
        while (i2 <= 1) {
            HttpURLConnection b2 = cVar.b(url, e2);
            try {
                b2.setRequestMethod("POST");
                b2.setDoOutput(true);
                if (str != null) {
                    b2.addRequestProperty("x-goog-fis-android-iid-migration-auth", str);
                }
                cVar.f(b2, str4, f2);
                int responseCode = b2.getResponseCode();
                if (responseCode == 200) {
                    d2 = cVar.d(b2);
                } else {
                    o0.h.b.o.p.c.a(b2, f2, e2, h2);
                    if (responseCode != 429) {
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            d2 = new o0.h.b.o.p.a(null, null, null, null, d.a.BAD_CONFIG, null);
                        }
                    }
                    i2++;
                }
                b2.disconnect();
                o0.h.b.o.p.a aVar2 = (o0.h.b.o.p.a) d2;
                int ordinal = aVar2.e.ordinal();
                if (ordinal == 0) {
                    String str5 = aVar2.b;
                    String str6 = aVar2.c;
                    long a2 = this.d.a();
                    String c2 = aVar2.d.c();
                    long d3 = aVar2.d.d();
                    a.b bVar2 = (a.b) dVar.j();
                    bVar2.a = str5;
                    bVar2.b(c.a.REGISTERED);
                    bVar2.c = c2;
                    bVar2.d = str6;
                    bVar2.e = Long.valueOf(d3);
                    bVar2.f = Long.valueOf(a2);
                    return bVar2.a();
                } else if (ordinal == 1) {
                    a.b bVar3 = (a.b) dVar.j();
                    bVar3.g = "BAD CONFIG";
                    bVar3.b(c.a.REGISTER_ERROR);
                    return bVar3.a();
                } else {
                    throw new IOException();
                }
            } finally {
                b2.disconnect();
            }
        }
        throw new IOException();
    }

    public final void l(o0.h.b.o.o.d dVar, Exception exc) {
        synchronized (this.g) {
            Iterator<m> it = this.k.iterator();
            while (it.hasNext()) {
                if (it.next().a(dVar, exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void m(o0.h.b.o.o.d dVar) {
        synchronized (this.g) {
            Iterator<m> it = this.k.iterator();
            while (it.hasNext()) {
                if (it.next().b(dVar)) {
                    it.remove();
                }
            }
        }
    }
}
