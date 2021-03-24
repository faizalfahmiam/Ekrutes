package com.google.firebase.crashlytics;

import java.util.Arrays;
import java.util.List;
import m0.h.b.c;
import m0.h.b.g.d;
import m0.h.b.g.g;
import m0.h.b.g.o;
import m0.h.b.h.b;
import m0.h.b.m.b.a;

public class CrashlyticsRegistrar implements g {
    @Override // m0.h.b.g.g
    public List<d<?>> getComponents() {
        d.b a = d.a(m0.h.b.h.d.class);
        a.a(new o(c.class, 1, 0));
        a.a(new o(a.class, 1, 1));
        a.a(new o(m0.h.b.f.a.a.class, 0, 0));
        a.a(new o(m0.h.b.h.e.a.class, 0, 0));
        a.c(new b(this));
        a.d(2);
        return Arrays.asList(a.b(), m0.h.a.c.a.d("fire-cls", "17.1.0"));
    }
}
