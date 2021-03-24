package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.Objects;
import o0.h.a.b.e.e.h;
import o0.h.a.b.e.e.n;
import o0.h.a.b.f.b.d7;
import o0.h.b.f.b;

public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics b;
    public final h a;

    public FirebaseAnalytics(h hVar) {
        Objects.requireNonNull(hVar, "null reference");
        this.a = hVar;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (b == null) {
            synchronized (FirebaseAnalytics.class) {
                if (b == null) {
                    b = new FirebaseAnalytics(h.a(context, null, null, null, null));
                }
            }
        }
        return b;
    }

    @Keep
    public static d7 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        h a2 = h.a(context, null, null, null, bundle);
        if (a2 == null) {
            return null;
        }
        return new b(a2);
    }

    @Keep
    public final String getFirebaseInstanceId() {
        return FirebaseInstanceId.b().a();
    }

    @Keep
    public final void setCurrentScreen(Activity activity, String str, String str2) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        hVar.c.execute(new n(hVar, activity, str, str2));
    }
}
