package o0.h.b.h.e.q.d;

import java.io.File;
import java.io.IOException;
import o0.h.b.h.e.k.a;
import o0.h.b.h.e.n.b;
import o0.h.b.h.e.n.c;

public class d extends a implements b {
    public final String f;

    public d(String str, String str2, c cVar, String str3) {
        super(str, str2, cVar, o0.h.b.h.e.n.a.POST);
        this.f = str3;
    }

    @Override // o0.h.b.h.e.q.d.b
    public boolean a(o0.h.b.h.e.q.c.a aVar, boolean z) {
        String str;
        String str2;
        if (z) {
            b b = b();
            String str3 = aVar.b;
            b.d.put("User-Agent", "Crashlytics Android SDK/17.1.0");
            b.d.put("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
            b.d.put("X-CRASHLYTICS-API-CLIENT-VERSION", this.f);
            b.d.put("X-CRASHLYTICS-GOOGLE-APP-ID", str3);
            String str4 = aVar.a;
            o0.h.b.h.e.q.c.c cVar = aVar.c;
            if (str4 != null) {
                b.b("org_id", str4);
            }
            b.b("report_id", cVar.f());
            File[] d = cVar.d();
            for (File file : d) {
                if (file.getName().equals("minidump")) {
                    str2 = file.getName();
                    str = "minidump_file";
                } else if (file.getName().equals("metadata")) {
                    str2 = file.getName();
                    str = "crash_meta_file";
                } else if (file.getName().equals("binaryImages")) {
                    str2 = file.getName();
                    str = "binary_images_file";
                } else if (file.getName().equals("session")) {
                    str2 = file.getName();
                    str = "session_meta_file";
                } else if (file.getName().equals("app")) {
                    str2 = file.getName();
                    str = "app_meta_file";
                } else if (file.getName().equals("device")) {
                    str2 = file.getName();
                    str = "device_meta_file";
                } else if (file.getName().equals("os")) {
                    str2 = file.getName();
                    str = "os_meta_file";
                } else if (file.getName().equals("user")) {
                    str2 = file.getName();
                    str = "user_meta_file";
                } else if (file.getName().equals("logs")) {
                    str2 = file.getName();
                    str = "logs_file";
                } else if (file.getName().equals("keys")) {
                    str2 = file.getName();
                    str = "keys_file";
                }
                b.c(str, str2, "application/octet-stream", file);
            }
            o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
            StringBuilder s = o0.b.a.a.a.s("Sending report to: ");
            s.append(this.a);
            bVar.b(s.toString());
            try {
                int i = b.a().a;
                bVar.b("Result was: " + i);
                if (o0.h.a.c.a.s(i) == 0) {
                    return true;
                }
                return false;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new RuntimeException("An invalid data collection token was used.");
        }
    }
}
