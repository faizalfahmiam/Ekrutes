package m0.h.b.f;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import m0.h.a.b.b.p.c;
import m0.h.a.b.e.e.ec;
import m0.h.a.b.e.e.h;
import m0.h.a.b.e.e.j;
import m0.h.a.b.e.e.l;
import m0.h.a.b.e.e.m;
import m0.h.a.b.e.e.p;
import m0.h.a.b.e.e.q;
import m0.h.a.b.e.e.r;
import m0.h.a.b.e.e.s;
import m0.h.a.b.e.e.t;
import m0.h.a.b.e.e.u;
import m0.h.a.b.e.e.v;
import m0.h.a.b.e.e.y;
import m0.h.a.b.e.e.z;
import m0.h.a.b.f.b.d7;

public final class b implements d7 {
    public final /* synthetic */ h a;

    public b(h hVar) {
        this.a = hVar;
    }

    @Override // m0.h.a.b.f.b.d7
    public final String a() {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new v(hVar, ecVar));
        return ecVar.H(500);
    }

    @Override // m0.h.a.b.f.b.d7
    public final String b() {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new u(hVar, ecVar));
        return ecVar.H(500);
    }

    @Override // m0.h.a.b.f.b.d7
    public final String c() {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new t(hVar, ecVar));
        return ecVar.H(50);
    }

    @Override // m0.h.a.b.f.b.d7
    public final String d() {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new q(hVar, ecVar));
        return ecVar.H(500);
    }

    @Override // m0.h.a.b.f.b.d7
    public final long e() {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new s(hVar, ecVar));
        Long l = (Long) ec.G(ecVar.I(500), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long nanoTime = System.nanoTime();
        Objects.requireNonNull((c) hVar.b);
        long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
        int i = hVar.f + 1;
        hVar.f = i;
        return nextLong + ((long) i);
    }

    @Override // m0.h.a.b.f.b.d7
    public final void f(Bundle bundle) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        hVar.c.execute(new j(hVar, bundle));
    }

    @Override // m0.h.a.b.f.b.d7
    public final List<Bundle> g(String str, String str2) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new l(hVar, str, str2, ecVar));
        List<Bundle> list = (List) ec.G(ecVar.I(5000), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    @Override // m0.h.a.b.f.b.d7
    public final void h(String str) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        hVar.c.execute(new p(hVar, str));
    }

    @Override // m0.h.a.b.f.b.d7
    public final int i(String str) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new z(hVar, str, ecVar));
        Integer num = (Integer) ec.G(ecVar.I(10000), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // m0.h.a.b.f.b.d7
    public final void j(String str) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        hVar.c.execute(new r(hVar, str));
    }

    @Override // m0.h.a.b.f.b.d7
    public final Map<String, Object> k(String str, String str2, boolean z) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        ec ecVar = new ec();
        hVar.c.execute(new y(hVar, str, str2, z, ecVar));
        Bundle I = ecVar.I(5000);
        if (I == null || I.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap(I.size());
        for (String str3 : I.keySet()) {
            Object obj = I.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    @Override // m0.h.a.b.f.b.d7
    public final void l(String str, String str2, Bundle bundle) {
        h hVar = this.a;
        Objects.requireNonNull(hVar);
        hVar.c.execute(new m(hVar, str, str2, bundle));
    }

    @Override // m0.h.a.b.f.b.d7
    public final void m(String str, String str2, Bundle bundle) {
        this.a.c(str, str2, bundle);
    }
}
