package androidx.media;

import java.util.Objects;
import s0.r.c;
import s0.z.a;

public final class AudioAttributesImplBaseParcelizer {
    public static c read(a aVar) {
        c cVar = new c();
        cVar.a = aVar.k(cVar.a, 1);
        cVar.b = aVar.k(cVar.b, 2);
        cVar.c = aVar.k(cVar.c, 3);
        cVar.d = aVar.k(cVar.d, 4);
        return cVar;
    }

    public static void write(c cVar, a aVar) {
        Objects.requireNonNull(aVar);
        int i = cVar.a;
        aVar.p(1);
        aVar.t(i);
        int i2 = cVar.b;
        aVar.p(2);
        aVar.t(i2);
        int i3 = cVar.c;
        aVar.p(3);
        aVar.t(i3);
        int i4 = cVar.d;
        aVar.p(4);
        aVar.t(i4);
    }
}
