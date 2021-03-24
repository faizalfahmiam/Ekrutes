package o0.h.b.h.e.l;

import android.content.Context;
import java.io.File;
import o0.h.b.h.e.k.g;
import o0.h.b.h.e.k.t;

public class b {
    public static final c d = new c(null);
    public final Context a;
    public final AbstractC0088b b;
    public a c = d;

    /* renamed from: o0.h.b.h.e.l.b$b  reason: collision with other inner class name */
    public interface AbstractC0088b {
    }

    public static final class c implements a {
        public c(a aVar) {
        }

        @Override // o0.h.b.h.e.l.a
        public void a() {
        }

        @Override // o0.h.b.h.e.l.a
        public String b() {
            return null;
        }

        @Override // o0.h.b.h.e.l.a
        public byte[] c() {
            return null;
        }

        @Override // o0.h.b.h.e.l.a
        public void d() {
        }

        @Override // o0.h.b.h.e.l.a
        public void e(long j, String str) {
        }
    }

    public b(Context context, AbstractC0088b bVar) {
        this.a = context;
        this.b = bVar;
        a(null);
    }

    public final void a(String str) {
        this.c.a();
        this.c = d;
        if (str != null) {
            if (!g.i(this.a, "com.crashlytics.CollectCustomLogs", true)) {
                o0.h.b.h.e.b.a.b("Preferences requested no custom logs. Aborting log file creation.");
                return;
            }
            this.c = new e(new File(((t.j) this.b).a(), o0.b.a.a.a.i("crashlytics-userlog-", str, ".temp")), 65536);
        }
    }
}
