package o0.h.a.b.f.b;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class g7 implements Runnable {
    public final h7 f;
    public final int g;
    public final Exception h;
    public final byte[] i;
    public final Map j;

    public g7(h7 h7Var, int i2, Exception exc, byte[] bArr, Map map) {
        this.f = h7Var;
        this.g = i2;
        this.h = exc;
        this.i = bArr;
        this.j = map;
    }

    public final void run() {
        List<ResolveInfo> queryIntentActivities;
        h7 h7Var = this.f;
        int i2 = this.g;
        Exception exc = this.h;
        byte[] bArr = this.i;
        a5 a5Var = h7Var.g.a;
        boolean z = true;
        if (!((i2 == 200 || i2 == 204 || i2 == 304) && exc == null)) {
            a5Var.j().i.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), exc);
            return;
        }
        a5Var.q().x.a(true);
        if (bArr.length == 0) {
            a5Var.j().m.a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String optString = jSONObject.optString("deeplink", BuildConfig.FLAVOR);
            String optString2 = jSONObject.optString("gclid", BuildConfig.FLAVOR);
            double optDouble = jSONObject.optDouble("timestamp", 0.0d);
            if (TextUtils.isEmpty(optString)) {
                a5Var.j().m.a("Deferred Deep Link is empty.");
                return;
            }
            s9 t = a5Var.t();
            Objects.requireNonNull(t.a);
            if (TextUtils.isEmpty(optString) || (queryIntentActivities = t.a.a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) == null || queryIntentActivities.isEmpty()) {
                z = false;
            }
            if (!z) {
                a5Var.j().i.c("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gclid", optString2);
            bundle.putString("_cis", "ddp");
            a5Var.p.B("auto", "_cmp", bundle);
            s9 t2 = a5Var.t();
            if (!TextUtils.isEmpty(optString) && t2.V(optString, optDouble)) {
                t2.a.a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
            }
        } catch (JSONException e) {
            a5Var.j().f.b("Failed to parse the Deferred Deep Link response. exception", e);
        }
    }
}
