package m0.h.b.h.e.s;

import java.util.Objects;
import m0.h.b.h.e.k.y0;
import m0.h.b.h.e.s.i.c;
import m0.h.b.h.e.s.i.d;
import m0.h.b.h.e.s.i.f;
import org.json.JSONObject;

public class b implements g {
    public static long b(y0 y0Var, long j, JSONObject jSONObject) {
        if (jSONObject.has("expires_at")) {
            return jSONObject.optLong("expires_at");
        }
        Objects.requireNonNull(y0Var);
        return (j * 1000) + System.currentTimeMillis();
    }

    @Override // m0.h.b.h.e.s.g
    public f a(y0 y0Var, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        JSONObject jSONObject2 = jSONObject.getJSONObject("app");
        return new f(b(y0Var, (long) optInt2, jSONObject), new m0.h.b.h.e.s.i.b(jSONObject2.getString("status"), jSONObject2.getString("url"), jSONObject2.getString("reports_url"), jSONObject2.getString("ndk_reports_url"), jSONObject2.optBoolean("update_required", false)), new d(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8), 4), new c(jSONObject.getJSONObject("features").optBoolean("collect_reports", true)), optInt, optInt2);
    }
}
