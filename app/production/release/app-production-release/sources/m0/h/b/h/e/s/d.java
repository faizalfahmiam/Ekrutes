package m0.h.b.h.e.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import m0.h.a.b.h.h;
import m0.h.a.b.h.i;
import m0.h.b.h.e.k.m0;
import m0.h.b.h.e.k.y0;
import m0.h.b.h.e.s.i.b;
import m0.h.b.h.e.s.i.e;
import m0.h.b.h.e.s.i.f;
import m0.h.b.h.e.s.i.g;
import m0.h.b.h.e.s.j.c;
import org.json.JSONObject;

public class d implements e {
    public final Context a;
    public final g b;
    public final f c;
    public final y0 d;
    public final a e;
    public final m0.h.b.h.e.s.j.d f;
    public final m0 g;
    public final AtomicReference<e> h;
    public final AtomicReference<i<b>> i = new AtomicReference<>(new i());

    public class a implements m0.h.a.b.h.g<Void, Void> {
        public a() {
        }

        /* Return type fixed from 'm0.h.a.b.h.h' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m0.h.a.b.h.g
        public h<Void> a(Void r11) {
            JSONObject jSONObject;
            Throwable th;
            FileWriter fileWriter;
            Exception e;
            d dVar = d.this;
            m0.h.b.h.e.s.j.d dVar2 = dVar.f;
            g gVar = dVar.b;
            c cVar = (c) dVar2;
            Objects.requireNonNull(cVar);
            FileWriter fileWriter2 = null;
            try {
                Map<String, String> f = cVar.f(gVar);
                m0.h.b.h.e.n.b c = cVar.c(f);
                cVar.d(c, gVar);
                cVar.f.b("Requesting settings from " + cVar.a);
                cVar.f.b("Settings query params were: " + f);
                m0.h.b.h.e.n.d a2 = c.a();
                cVar.f.b("Settings request ID: " + a2.c.f("X-REQUEST-ID"));
                jSONObject = cVar.g(a2);
            } catch (IOException e2) {
                if (cVar.f.a(6)) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e2);
                }
                jSONObject = null;
            }
            if (jSONObject != null) {
                f a3 = d.this.c.a(jSONObject);
                a aVar = d.this.e;
                long j = a3.d;
                Objects.requireNonNull(aVar);
                m0.h.b.h.e.b bVar = m0.h.b.h.e.b.a;
                bVar.b("Writing settings to cache file...");
                try {
                    jSONObject.put("expires_at", j);
                    fileWriter = new FileWriter(new File(new m0.h.b.h.e.o.h(aVar.a).a(), "com.crashlytics.settings.json"));
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e3) {
                        e = e3;
                    } catch (Throwable th2) {
                        th = th2;
                        m0.h.b.h.e.k.g.c(fileWriter, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileWriter = null;
                    try {
                        if (bVar.a(6)) {
                            Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        }
                        m0.h.b.h.e.k.g.c(fileWriter, "Failed to close settings writer.");
                        d.this.e(jSONObject, "Loaded settings: ");
                        d dVar3 = d.this;
                        String str = dVar3.b.f;
                        SharedPreferences.Editor edit = m0.h.b.h.e.k.g.n(dVar3.a).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        d.this.h.set(a3);
                        d.this.i.get().b(a3.a);
                        i<b> iVar = new i<>();
                        iVar.b(a3.a);
                        d.this.i.set(iVar);
                        return m0.h.a.b.b.p.d.d(null);
                    } catch (Throwable th3) {
                        th = th3;
                        fileWriter2 = fileWriter;
                        fileWriter = fileWriter2;
                        m0.h.b.h.e.k.g.c(fileWriter, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileWriter = fileWriter2;
                    m0.h.b.h.e.k.g.c(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
                m0.h.b.h.e.k.g.c(fileWriter, "Failed to close settings writer.");
                d.this.e(jSONObject, "Loaded settings: ");
                d dVar32 = d.this;
                String str2 = dVar32.b.f;
                SharedPreferences.Editor edit2 = m0.h.b.h.e.k.g.n(dVar32.a).edit();
                edit2.putString("existing_instance_identifier", str2);
                edit2.apply();
                d.this.h.set(a3);
                d.this.i.get().b(a3.a);
                i<b> iVar2 = new i<>();
                iVar2.b(a3.a);
                d.this.i.set(iVar2);
            }
            return m0.h.a.b.b.p.d.d(null);
        }
    }

    public d(Context context, g gVar, y0 y0Var, f fVar, a aVar, m0.h.b.h.e.s.j.d dVar, m0 m0Var) {
        AtomicReference<e> atomicReference = new AtomicReference<>();
        this.h = atomicReference;
        this.a = context;
        this.b = gVar;
        this.d = y0Var;
        this.c = fVar;
        this.e = aVar;
        this.f = dVar;
        this.g = m0Var;
        JSONObject jSONObject = new JSONObject();
        atomicReference.set(new f(b.b(y0Var, 3600, jSONObject), null, new m0.h.b.h.e.s.i.d(jSONObject.optInt("max_custom_exception_events", 8), 4), new m0.h.b.h.e.s.i.c(jSONObject.optBoolean("collect_reports", true)), 0, 3600));
    }

    public h<b> a() {
        return this.i.get().a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final m0.h.b.h.e.s.i.f b(m0.h.b.h.e.s.c r11) {
        /*
        // Method dump skipped, instructions count: 109
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.b.h.e.s.d.b(m0.h.b.h.e.s.c):m0.h.b.h.e.s.i.f");
    }

    public e c() {
        return this.h.get();
    }

    public h<Void> d(c cVar, Executor executor) {
        f b2;
        if ((!m0.h.b.h.e.k.g.n(this.a).getString("existing_instance_identifier", BuildConfig.FLAVOR).equals(this.b.f)) || (b2 = b(cVar)) == null) {
            f b3 = b(c.IGNORE_CACHE_EXPIRATION);
            if (b3 != null) {
                this.h.set(b3);
                this.i.get().b(b3.a);
            }
            return this.g.b().n(executor, new a());
        }
        this.h.set(b2);
        this.i.get().b(b2.a);
        return m0.h.a.b.b.p.d.d(null);
    }

    public final void e(JSONObject jSONObject, String str) {
        m0.h.b.h.e.b bVar = m0.h.b.h.e.b.a;
        StringBuilder s = m0.b.a.a.a.s(str);
        s.append(jSONObject.toString());
        bVar.b(s.toString());
    }
}
