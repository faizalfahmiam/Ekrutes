package m0.h.b.h.e.s.j;

import java.util.HashMap;
import java.util.Map;
import m0.h.b.h.e.b;
import m0.h.b.h.e.k.a;
import m0.h.b.h.e.k.r0;
import m0.h.b.h.e.n.d;
import m0.h.b.h.e.s.i.g;
import org.json.JSONObject;

public class c extends a implements d {
    public b f;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(java.lang.String r3, java.lang.String r4, m0.h.b.h.e.n.c r5) {
        /*
            r2 = this;
            m0.h.b.h.e.n.a r0 = m0.h.b.h.e.n.a.GET
            m0.h.b.h.e.b r1 = m0.h.b.h.e.b.a
            r2.<init>(r3, r4, r5, r0)
            r2.f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.b.h.e.s.j.c.<init>(java.lang.String, java.lang.String, m0.h.b.h.e.n.c):void");
    }

    public final m0.h.b.h.e.n.b d(m0.h.b.h.e.n.b bVar, g gVar) {
        e(bVar, "X-CRASHLYTICS-GOOGLE-APP-ID", gVar.a);
        e(bVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        e(bVar, "X-CRASHLYTICS-API-CLIENT-VERSION", "17.1.0");
        e(bVar, "Accept", "application/json");
        e(bVar, "X-CRASHLYTICS-DEVICE-MODEL", gVar.b);
        e(bVar, "X-CRASHLYTICS-OS-BUILD-VERSION", gVar.c);
        e(bVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", gVar.d);
        e(bVar, "X-CRASHLYTICS-INSTALLATION-ID", ((r0) gVar.e).b());
        return bVar;
    }

    public final void e(m0.h.b.h.e.n.b bVar, String str, String str2) {
        if (str2 != null) {
            bVar.d.put(str, str2);
        }
    }

    public final Map<String, String> f(g gVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", gVar.h);
        hashMap.put("display_version", gVar.g);
        hashMap.put("source", Integer.toString(gVar.i));
        String str = gVar.f;
        if (!m0.h.b.h.e.k.g.r(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public JSONObject g(d dVar) {
        int i = dVar.a;
        b bVar = this.f;
        bVar.b("Settings result was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str = dVar.b;
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                b bVar2 = this.f;
                StringBuilder s = m0.b.a.a.a.s("Failed to parse settings JSON from ");
                s.append(this.a);
                bVar2.c(s.toString(), e);
                m0.b.a.a.a.C("Settings response ", str, this.f);
                return null;
            }
        } else {
            b bVar3 = this.f;
            StringBuilder s2 = m0.b.a.a.a.s("Failed to retrieve settings from ");
            s2.append(this.a);
            bVar3.d(s2.toString());
            return null;
        }
    }
}
