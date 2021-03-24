package com.google.firebase.iid;

import androidx.annotation.Keep;
import java.util.Arrays;
import java.util.List;
import o0.h.b.c;
import o0.h.b.g.d;
import o0.h.b.g.g;
import o0.h.b.g.o;
import o0.h.b.m.t;
import o0.h.b.m.u;
import o0.h.b.r.f;

@Keep
public final class Registrar implements g {

    public static class a implements o0.h.b.m.b.a {
        public final FirebaseInstanceId a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.a = firebaseInstanceId;
        }

        @Override // o0.h.b.m.b.a
        public final String d() {
            return this.a.a();
        }
    }

    @Override // o0.h.b.g.g
    @Keep
    public final List<d<?>> getComponents() {
        d.b a2 = d.a(FirebaseInstanceId.class);
        a2.a(new o(c.class, 1, 0));
        a2.a(new o(o0.h.b.k.d.class, 1, 0));
        a2.a(new o(f.class, 1, 0));
        a2.a(new o(o0.h.b.l.c.class, 1, 0));
        a2.a(new o(o0.h.b.o.g.class, 1, 0));
        a2.c(t.a);
        a2.d(1);
        d b = a2.b();
        d.b a3 = d.a(o0.h.b.m.b.a.class);
        a3.a(new o(FirebaseInstanceId.class, 1, 0));
        a3.c(u.a);
        return Arrays.asList(b, a3.b(), o0.h.a.c.a.d("fire-iid", "20.2.1"));
    }
}
