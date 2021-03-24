package m0.h.b.h.e.s.j;

import android.util.Log;
import java.io.IOException;
import m0.h.b.h.e.b;
import m0.h.b.h.e.k.g;
import m0.h.b.h.e.n.c;
import m0.h.b.h.e.n.d;

public abstract class a extends m0.h.b.h.e.k.a {
    public final String f;

    public a(String str, String str2, c cVar, m0.h.b.h.e.n.a aVar, String str3) {
        super(str, str2, cVar, aVar);
        this.f = str3;
    }

    public boolean d(m0.h.b.h.e.s.i.a aVar, boolean z) {
        b bVar = b.a;
        if (z) {
            m0.h.b.h.e.n.b b = b();
            b.d.put("X-CRASHLYTICS-ORG-ID", aVar.a);
            b.d.put("X-CRASHLYTICS-GOOGLE-APP-ID", aVar.b);
            b.d.put("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
            b.d.put("X-CRASHLYTICS-API-CLIENT-VERSION", this.f);
            b.b("org_id", aVar.a);
            b.b("app[identifier]", aVar.c);
            b.b("app[name]", aVar.g);
            b.b("app[display_version]", aVar.d);
            b.b("app[build_version]", aVar.e);
            b.b("app[source]", Integer.toString(aVar.h));
            b.b("app[minimum_sdk_version]", aVar.i);
            b.b("app[built_sdk_version]", "0");
            if (!g.r(aVar.f)) {
                b.b("app[instance_identifier]", aVar.f);
            }
            StringBuilder s = m0.b.a.a.a.s("Sending app info to ");
            s.append(this.a);
            bVar.b(s.toString());
            try {
                d a = b.a();
                int i = a.a;
                String str = "POST".equalsIgnoreCase(b.a.name()) ? "Create" : "Update";
                bVar.b(str + " app request ID: " + a.c.f("X-REQUEST-ID"));
                StringBuilder sb = new StringBuilder();
                sb.append("Result was ");
                sb.append(i);
                bVar.b(sb.toString());
                return m0.h.a.c.a.s(i) == 0;
            } catch (IOException e) {
                if (bVar.a(6)) {
                    Log.e("FirebaseCrashlytics", "HTTP request failed.", e);
                }
                throw new RuntimeException(e);
            }
        } else {
            throw new RuntimeException("An invalid data collection token was used.");
        }
    }
}
