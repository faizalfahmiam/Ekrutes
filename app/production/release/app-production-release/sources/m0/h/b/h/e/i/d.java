package m0.h.b.h.e.i;

import android.os.Bundle;
import java.util.Objects;
import m0.h.b.h.e.b;
import m0.h.b.h.e.j.a;
import m0.h.b.h.e.k.e0;
import m0.h.b.h.e.k.g0;
import m0.h.b.h.e.k.m;
import m0.h.b.h.e.k.t;
import org.json.JSONException;
import org.json.JSONObject;

public class d implements b, a {
    public e0 a;

    public static String c(String str, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // m0.h.b.h.e.j.a
    public void a(e0 e0Var) {
        this.a = e0Var;
        b.a.b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // m0.h.b.h.e.i.b
    public void b(String str, Bundle bundle) {
        e0 e0Var = this.a;
        if (e0Var != null) {
            try {
                String str2 = "$A$:" + c(str, bundle);
                g0 g0Var = e0Var.a;
                Objects.requireNonNull(g0Var);
                long currentTimeMillis = System.currentTimeMillis() - g0Var.d;
                t tVar = g0Var.g;
                tVar.e.b(new m(tVar, currentTimeMillis, str2));
            } catch (JSONException unused) {
                b.a.f("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
