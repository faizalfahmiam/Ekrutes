package m0.h.b.h.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import java.util.concurrent.Executor;
import m0.h.b.h.e.k.g;
import m0.h.b.h.e.k.m0;
import m0.h.b.h.e.k.o0;
import m0.h.b.h.e.k.r0;
import m0.h.b.h.e.n.c;
import m0.h.b.h.e.s.d;
import m0.h.b.h.e.s.i.a;
import m0.h.b.h.e.s.i.b;
import m0.h.b.h.e.s.j.e;

public class h {
    public final c a = new c();
    public final m0.h.b.c b;
    public final Context c;
    public PackageManager d;
    public String e;
    public PackageInfo f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public r0 l;
    public m0 m;

    public h(m0.h.b.c cVar, Context context, r0 r0Var, m0 m0Var) {
        this.b = cVar;
        this.c = context;
        this.l = r0Var;
        this.m = m0Var;
    }

    public static void a(h hVar, b bVar, String str, d dVar, Executor executor, boolean z) {
        Objects.requireNonNull(hVar);
        b bVar2 = b.a;
        m0.h.b.h.e.s.c cVar = m0.h.b.h.e.s.c.SKIP_CACHE_LOOKUP;
        if ("new".equals(bVar.a)) {
            if (!new m0.h.b.h.e.s.j.b(hVar.c(), bVar.b, hVar.a, "17.1.0").d(hVar.b(bVar.e, str), z)) {
                if (bVar2.a(6)) {
                    Log.e("FirebaseCrashlytics", "Failed to create app with Crashlytics service.", null);
                    return;
                }
                return;
            }
        } else if (!"configured".equals(bVar.a)) {
            if (bVar.f) {
                bVar2.b("Server says an update is required - forcing a full App update.");
                new e(hVar.c(), bVar.b, hVar.a, "17.1.0").d(hVar.b(bVar.e, str), z);
                return;
            }
            return;
        }
        dVar.d(cVar, executor);
    }

    public final a b(String str, String str2) {
        return new a(str, str2, this.l.c, this.h, this.g, g.e(g.k(this.c), str2, this.h, this.g), this.j, o0.f(this.i).f, this.k, "0");
    }

    public String c() {
        Context context = this.c;
        int m2 = g.m(context, "com.crashlytics.ApiEndpoint", "string");
        return m2 > 0 ? context.getString(m2) : BuildConfig.FLAVOR;
    }
}
