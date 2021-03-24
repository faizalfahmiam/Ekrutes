package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;
import o0.h.b.c;
import o0.h.b.f.a.a;
import o0.h.b.f.a.c.b;
import o0.h.b.g.d;
import o0.h.b.g.g;
import o0.h.b.g.o;

@Keep
public class AnalyticsConnectorRegistrar implements g {
    @Override // o0.h.b.g.g
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<d<?>> getComponents() {
        d.b a = d.a(a.class);
        a.a(new o(c.class, 1, 0));
        a.a(new o(Context.class, 1, 0));
        a.a(new o(o0.h.b.k.d.class, 1, 0));
        a.c(b.a);
        a.d(2);
        return Arrays.asList(a.b(), o0.h.a.c.a.d("fire-analytics", "17.4.3"));
    }
}
