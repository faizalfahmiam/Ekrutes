package com.google.firebase.installations;

import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;
import m0.h.a.c.a;
import m0.h.b.c;
import m0.h.b.g.d;
import m0.h.b.g.e;
import m0.h.b.g.g;
import m0.h.b.g.o;
import m0.h.b.o.f;
import m0.h.b.o.i;

@Keep
public class FirebaseInstallationsRegistrar implements g {
    public static /* synthetic */ m0.h.b.o.g lambda$getComponents$0(e eVar) {
        return new f((c) eVar.a(c.class), (m0.h.b.r.f) eVar.a(m0.h.b.r.f.class), (m0.h.b.l.c) eVar.a(m0.h.b.l.c.class));
    }

    @Override // m0.h.b.g.g
    public List<d<?>> getComponents() {
        d.b a = d.a(m0.h.b.o.g.class);
        a.a(new o(c.class, 1, 0));
        a.a(new o(m0.h.b.l.c.class, 1, 0));
        a.a(new o(m0.h.b.r.f.class, 1, 0));
        a.c(i.a);
        return Arrays.asList(a.b(), a.d("fire-installations", "16.3.2"));
    }
}
