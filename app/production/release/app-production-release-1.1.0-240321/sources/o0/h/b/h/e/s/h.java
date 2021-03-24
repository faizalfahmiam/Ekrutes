package o0.h.b.h.e.s;

import java.util.Locale;
import java.util.Objects;
import o0.h.b.h.e.k.y0;
import o0.h.b.h.e.s.i.b;
import o0.h.b.h.e.s.i.c;
import o0.h.b.h.e.s.i.d;
import o0.h.b.h.e.s.i.f;
import org.json.JSONObject;

public class h implements g {
    @Override // o0.h.b.h.e.s.g
    public f a(y0 y0Var, JSONObject jSONObject) {
        String str;
        long j;
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        JSONObject jSONObject2 = jSONObject.getJSONObject("fabric");
        JSONObject jSONObject3 = jSONObject.getJSONObject("app");
        String string = jSONObject3.getString("status");
        boolean equals = "new".equals(string);
        String string2 = jSONObject2.getString("bundle_id");
        String string3 = jSONObject2.getString("org_id");
        if (equals) {
            str = "https://update.crashlytics.com/spi/v1/platforms/android/apps";
        } else {
            str = String.format(Locale.US, "https://update.crashlytics.com/spi/v1/platforms/android/apps/%s", string2);
        }
        Locale locale = Locale.US;
        b bVar = new b(string, str, String.format(locale, "https://reports.crashlytics.com/spi/v1/platforms/android/apps/%s/reports", string2), String.format(locale, "https://reports.crashlytics.com/sdk-api/v1/platforms/android/apps/%s/minidumps", string2), string2, string3, jSONObject3.optBoolean("update_required", false), jSONObject3.optInt("report_upload_variant", 0), jSONObject3.optInt("native_report_upload_variant", 0));
        d dVar = new d(8, 4);
        c cVar = new c(jSONObject.getJSONObject("features").optBoolean("collect_reports", true));
        long j2 = (long) optInt2;
        if (jSONObject.has("expires_at")) {
            j = jSONObject.optLong("expires_at");
        } else {
            Objects.requireNonNull(y0Var);
            j = (j2 * 1000) + System.currentTimeMillis();
        }
        return new f(j, bVar, dVar, cVar, optInt, optInt2);
    }
}
