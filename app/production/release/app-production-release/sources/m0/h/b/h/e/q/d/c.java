package m0.h.b.h.e.q.d;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import m0.h.b.h.e.b;
import m0.h.b.h.e.k.a;
import m0.h.b.h.e.n.d;

public class c extends a implements b {
    public final String f;

    public c(String str, String str2, m0.h.b.h.e.n.c cVar, String str3) {
        super(str, str2, cVar, m0.h.b.h.e.n.a.POST);
        this.f = str3;
    }

    @Override // m0.h.b.h.e.q.d.b
    public boolean a(m0.h.b.h.e.q.c.a aVar, boolean z) {
        b bVar = b.a;
        if (z) {
            m0.h.b.h.e.n.b b = b();
            b.d.put("X-CRASHLYTICS-GOOGLE-APP-ID", aVar.b);
            b.d.put("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
            b.d.put("X-CRASHLYTICS-API-CLIENT-VERSION", this.f);
            for (Map.Entry<String, String> entry : aVar.c.c().entrySet()) {
                b.d.put(entry.getKey(), entry.getValue());
            }
            m0.h.b.h.e.q.c.c cVar = aVar.c;
            b.b("report[identifier]", cVar.f());
            if (cVar.d().length == 1) {
                StringBuilder s = m0.b.a.a.a.s("Adding single file ");
                s.append(cVar.e());
                s.append(" to report ");
                s.append(cVar.f());
                bVar.b(s.toString());
                b.c("report[file]", cVar.e(), "application/octet-stream", cVar.g());
            } else {
                File[] d = cVar.d();
                int i = 0;
                for (File file : d) {
                    StringBuilder s2 = m0.b.a.a.a.s("Adding file ");
                    s2.append(file.getName());
                    s2.append(" to report ");
                    s2.append(cVar.f());
                    bVar.b(s2.toString());
                    b.c("report[file" + i + "]", file.getName(), "application/octet-stream", file);
                    i++;
                }
            }
            StringBuilder s3 = m0.b.a.a.a.s("Sending report to: ");
            s3.append(this.a);
            bVar.b(s3.toString());
            try {
                d a = b.a();
                int i2 = a.a;
                bVar.b("Create report request ID: " + a.c.f("X-REQUEST-ID"));
                bVar.b("Result was: " + i2);
                if (m0.h.a.c.a.s(i2) == 0) {
                    return true;
                }
                return false;
            } catch (IOException e) {
                if (bVar.a(6)) {
                    Log.e("FirebaseCrashlytics", "Create report HTTP request failed.", e);
                }
                throw new RuntimeException(e);
            }
        } else {
            throw new RuntimeException("An invalid data collection token was used.");
        }
    }
}
