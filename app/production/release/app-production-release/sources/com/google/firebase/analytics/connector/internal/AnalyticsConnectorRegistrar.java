package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;
import m0.h.b.c;
import m0.h.b.f.a.a;
import m0.h.b.f.a.c.b;
import m0.h.b.g.d;
import m0.h.b.g.g;
import m0.h.b.g.o;

@Keep
public class AnalyticsConnectorRegistrar implements g {
    @Override // m0.h.b.g.g
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<d<?>> getComponents() {
        d.b a = d.a(a.class);
        a.a(new o(c.class, 1, 0));
        a.a(new o(Context.class, 1, 0));
        a.a(new o(m0.h.b.k.d.class, 1, 0));
        a.c(b.a);
        a.d(2);
        return Arrays.asList(a.b(), m0.h.a.c.a.d("fire-analytics", "17.4.3"));
    }
}
