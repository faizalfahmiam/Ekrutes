package com.google.android.gms.measurement.module;

import android.content.Context;
import androidx.annotation.Keep;
import java.util.Objects;
import o0.h.a.b.f.b.a5;

public class Analytics {
    public static volatile Analytics a;

    public Analytics(a5 a5Var) {
        Objects.requireNonNull(a5Var, "null reference");
    }

    @Keep
    public static Analytics getInstance(Context context) {
        if (a == null) {
            synchronized (Analytics.class) {
                if (a == null) {
                    a = new Analytics(a5.a(context, null, null));
                }
            }
        }
        return a;
    }
}
