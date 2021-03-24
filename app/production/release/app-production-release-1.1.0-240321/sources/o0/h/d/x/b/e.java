package o0.h.d.x.b;

import java.util.Map;
import o0.h.d.d;
import o0.h.d.f;
import o0.h.d.s.b;
import o0.h.d.s.l.a;
import o0.h.d.s.l.c;

public final class e {
    public final c a = new c(a.l);

    public o0.h.d.s.e a(b bVar, Map<o0.h.d.e, ?> map) {
        d dVar;
        f e;
        a aVar = new a(bVar);
        try {
            return b(aVar, map);
        } catch (f e2) {
            e = e2;
            dVar = null;
            try {
                aVar.e();
                aVar.b = null;
                aVar.c = null;
                aVar.d = true;
                aVar.d();
                aVar.c();
                aVar.b();
                o0.h.d.s.e b = b(aVar, map);
                b.f = new i(true);
                return b;
            } catch (d | f unused) {
                if (e != null) {
                    throw e;
                }
                throw dVar;
            }
        } catch (d e3) {
            dVar = e3;
            e = null;
            aVar.e();
            aVar.b = null;
            aVar.c = null;
            aVar.d = true;
            aVar.d();
            aVar.c();
            aVar.b();
            o0.h.d.s.e b2 = b(aVar, map);
            b2.f = new i(true);
            return b2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:138:0x0257 A[Catch:{ IllegalArgumentException -> 0x0348 }] */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x0343 A[LOOP:19: B:102:0x0204->B:196:0x0343, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0329 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o0.h.d.s.e b(o0.h.d.x.b.a r28, java.util.Map<o0.h.d.e, ?> r29) {
        /*
        // Method dump skipped, instructions count: 860
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.d.x.b.e.b(o0.h.d.x.b.a, java.util.Map):o0.h.d.s.e");
    }
}
