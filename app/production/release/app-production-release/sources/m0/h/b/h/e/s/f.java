package m0.h.b.h.e.s;

import m0.h.b.h.e.k.y0;
import org.json.JSONObject;

public class f {
    public final y0 a;

    public f(y0 y0Var) {
        this.a = y0Var;
    }

    public m0.h.b.h.e.s.i.f a(JSONObject jSONObject) {
        return (jSONObject.getInt("settings_version") != 3 ? new b() : new h()).a(this.a, jSONObject);
    }
}
