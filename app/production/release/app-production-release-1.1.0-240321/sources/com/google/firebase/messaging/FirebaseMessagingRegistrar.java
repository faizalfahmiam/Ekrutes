package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.Arrays;
import java.util.List;
import o0.h.a.a.c;
import o0.h.a.a.e;
import o0.h.a.a.f;
import o0.h.a.a.h;
import o0.h.b.g.d;
import o0.h.b.g.g;
import o0.h.b.g.o;
import o0.h.b.q.q;
import o0.h.b.q.r;

@Keep
public class FirebaseMessagingRegistrar implements g {

    public static class a<T> implements f<T> {
        public a(r rVar) {
        }

        @Override // o0.h.a.a.f
        public final void a(c<T> cVar) {
        }

        @Override // o0.h.a.a.f
        public final void b(c<T> cVar, h hVar) {
            ((o0.h.b.h.e.r.a) hVar).a(null);
        }
    }

    public static class b implements o0.h.a.a.g {
        @Override // o0.h.a.a.g
        public final <T> f<T> a(String str, Class<T> cls, o0.h.a.a.b bVar, e<T, byte[]> eVar) {
            return new a(null);
        }
    }

    @Override // o0.h.b.g.g
    @Keep
    public List<d<?>> getComponents() {
        d.b a2 = d.a(FirebaseMessaging.class);
        a2.a(new o(o0.h.b.c.class, 1, 0));
        a2.a(new o(FirebaseInstanceId.class, 1, 0));
        a2.a(new o(o0.h.b.r.f.class, 1, 0));
        a2.a(new o(o0.h.b.l.c.class, 1, 0));
        a2.a(new o(o0.h.a.a.g.class, 0, 0));
        a2.a(new o(o0.h.b.o.g.class, 1, 0));
        a2.c(q.a);
        a2.d(1);
        return Arrays.asList(a2.b(), o0.h.a.c.a.d("fire-fcm", "20.2.1"));
    }
}
