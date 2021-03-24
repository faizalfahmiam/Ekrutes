package com.google.firebase.crashlytics;

import java.util.Arrays;
import java.util.List;
import o0.h.b.c;
import o0.h.b.g.d;
import o0.h.b.g.g;
import o0.h.b.g.o;
import o0.h.b.h.b;
import o0.h.b.m.b.a;

public class CrashlyticsRegistrar implements g {
    @Override // o0.h.b.g.g
    public List<d<?>> getComponents() {
        d.b a = d.a(o0.h.b.h.d.class);
        a.a(new o(c.class, 1, 0));
        a.a(new o(a.class, 1, 1));
        a.a(new o(o0.h.b.f.a.a.class, 0, 0));
        a.a(new o(o0.h.b.h.e.a.class, 0, 0));
        a.c(new b(this));
        a.d(2);
        return Arrays.asList(a.b(), o0.h.a.c.a.d("fire-cls", "17.1.0"));
    }
}
