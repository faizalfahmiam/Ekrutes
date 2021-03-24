package m0.h.b.h.e.k;

import m0.h.b.h.e.s.i.b;

public enum n0 {
    NONE,
    JAVA_ONLY,
    ALL;

    public static n0 f(b bVar) {
        boolean z = false;
        boolean z2 = bVar.g == 2;
        if (bVar.h == 2) {
            z = true;
        }
        if (!z2) {
            return NONE;
        }
        return !z ? JAVA_ONLY : ALL;
    }
}
