package o0.h.b.h.e.k;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import o0.h.a.b.h.e0;
import o0.h.a.b.h.h;
import o0.h.b.c;
import o0.h.b.h.e.s.d;
import o0.h.b.h.e.s.e;

public class g0 {
    public final Context a;
    public final c b;
    public final m0 c;
    public final long d = System.currentTimeMillis();
    public i0 e;
    public i0 f;
    public t g;
    public final r0 h;
    public final o0.h.b.h.e.j.a i;
    public final o0.h.b.h.e.i.a j;
    public ExecutorService k;
    public h l;
    public o0.h.b.h.e.a m;

    public class a implements Runnable {
        public final /* synthetic */ e f;

        public a(e eVar) {
            this.f = eVar;
        }

        public void run() {
            g0.a(g0.this, this.f);
        }
    }

    public class b implements Callable<Boolean> {
        public b() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
            try {
                boolean delete = g0.this.e.b().delete();
                bVar.b("Initialization marker file removed: " + delete);
                return Boolean.valueOf(delete);
            } catch (Exception e) {
                if (bVar.a(6)) {
                    Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
                }
                return Boolean.FALSE;
            }
        }
    }

    public g0(c cVar, r0 r0Var, o0.h.b.h.e.a aVar, m0 m0Var, o0.h.b.h.e.j.a aVar2, o0.h.b.h.e.i.a aVar3, ExecutorService executorService) {
        this.b = cVar;
        this.c = m0Var;
        cVar.a();
        this.a = cVar.a;
        this.h = r0Var;
        this.m = aVar;
        this.i = aVar2;
        this.j = aVar3;
        this.k = executorService;
        this.l = new h(executorService);
    }

    public static h a(g0 g0Var, e eVar) {
        e0 e0Var;
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        g0Var.l.a();
        g0Var.e.a();
        bVar.b("Initialization marker file created.");
        t tVar = g0Var.g;
        h hVar = tVar.e;
        hVar.b(new i(hVar, new o(tVar)));
        try {
            g0Var.i.a(new e0(g0Var));
            d dVar = (d) eVar;
            o0.h.b.h.e.s.i.e c2 = dVar.c();
            if (!c2.b().a) {
                bVar.b("Collection of crash reports disabled in Crashlytics settings.");
                RuntimeException runtimeException = new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                e0 e0Var2 = new e0();
                e0Var2.o(runtimeException);
                e0Var = e0Var2;
            } else {
                if (!g0Var.g.g(c2.a().a)) {
                    bVar.b("Could not finalize previous sessions.");
                }
                e0Var = g0Var.g.s(1.0f, dVar.a());
            }
        } catch (Exception e2) {
            if (bVar.a(6)) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e2);
            }
            e0 e0Var3 = new e0();
            e0Var3.o(e2);
            e0Var = e0Var3;
        } catch (Throwable th) {
            g0Var.c();
            throw th;
        }
        g0Var.c();
        return e0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0026, code lost:
        android.util.Log.e("FirebaseCrashlytics", r1, r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(o0.h.b.h.e.s.e r7) {
        /*
            r6 = this;
            java.lang.String r0 = "FirebaseCrashlytics"
            o0.h.b.h.e.b r1 = o0.h.b.h.e.b.a
            o0.h.b.h.e.k.g0$a r2 = new o0.h.b.h.e.k.g0$a
            r2.<init>(r7)
            java.util.concurrent.ExecutorService r7 = r6.k
            java.util.concurrent.Future r7 = r7.submit(r2)
            java.lang.String r2 = "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously."
            r1.b(r2)
            r2 = 4
            r4 = 6
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ InterruptedException -> 0x0034, ExecutionException -> 0x002a, TimeoutException -> 0x001d }
            r7.get(r2, r5)     // Catch:{ InterruptedException -> 0x0034, ExecutionException -> 0x002a, TimeoutException -> 0x001d }
            goto L_0x003e
        L_0x001d:
            r7 = move-exception
            boolean r1 = r1.a(r4)
            if (r1 == 0) goto L_0x003e
            java.lang.String r1 = "Crashlytics timed out during initialization."
        L_0x0026:
            android.util.Log.e(r0, r1, r7)
            goto L_0x003e
        L_0x002a:
            r7 = move-exception
            boolean r1 = r1.a(r4)
            if (r1 == 0) goto L_0x003e
            java.lang.String r1 = "Problem encountered during Crashlytics initialization."
            goto L_0x0026
        L_0x0034:
            r7 = move-exception
            boolean r1 = r1.a(r4)
            if (r1 == 0) goto L_0x003e
            java.lang.String r1 = "Crashlytics was interrupted during initialization."
            goto L_0x0026
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.h.e.k.g0.b(o0.h.b.h.e.s.e):void");
    }

    public void c() {
        this.l.b(new b());
    }
}
