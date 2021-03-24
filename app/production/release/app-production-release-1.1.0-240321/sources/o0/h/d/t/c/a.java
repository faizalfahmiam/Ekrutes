package o0.h.d.t.c;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;
import o0.h.d.p;
import o0.h.d.s.f;
import o0.h.d.s.i;

public final class a {
    public final o0.h.d.s.b a;
    public final o0.h.d.s.k.a b;

    public static final class b {
        public final p a;
        public final p b;
        public final int c;

        public b(p pVar, p pVar2, int i, C0113a aVar) {
            this.a = pVar;
            this.b = pVar2;
            this.c = i;
        }

        public String toString() {
            return this.a + "/" + this.b + '/' + this.c;
        }
    }

    public static final class c implements Serializable, Comparator<b> {
        public c(C0113a aVar) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(b bVar, b bVar2) {
            return bVar.c - bVar2.c;
        }
    }

    public a(o0.h.d.s.b bVar) {
        this.a = bVar;
        this.b = new o0.h.d.s.k.a(bVar, 10, bVar.f / 2, bVar.g / 2);
    }

    public static int a(p pVar, p pVar2) {
        return o0.h.a.c.a.y(o0.h.a.c.a.h(pVar.a, pVar.b, pVar2.a, pVar2.b));
    }

    public static void b(Map<p, Integer> map, p pVar) {
        Integer num = map.get(pVar);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(pVar, Integer.valueOf(i));
    }

    public static o0.h.d.s.b d(o0.h.d.s.b bVar, p pVar, p pVar2, p pVar3, p pVar4, int i, int i2) {
        float f = ((float) i) - 0.5f;
        float f2 = ((float) i2) - 0.5f;
        return f.a.a(bVar, i, i2, i.a(0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, pVar.a, pVar.b, pVar4.a, pVar4.b, pVar3.a, pVar3.b, pVar2.a, pVar2.b));
    }

    public final boolean c(p pVar) {
        float f = pVar.a;
        if (f < 0.0f) {
            return false;
        }
        o0.h.d.s.b bVar = this.a;
        if (f >= ((float) bVar.f)) {
            return false;
        }
        float f2 = pVar.b;
        return f2 > 0.0f && f2 < ((float) bVar.g);
    }

    public final b e(p pVar, p pVar2) {
        a aVar = this;
        int i = (int) pVar.a;
        int i2 = (int) pVar.b;
        int i3 = (int) pVar2.a;
        int i4 = (int) pVar2.b;
        int i5 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i2 = i;
            i = i2;
            i4 = i3;
            i3 = i4;
        }
        int abs = Math.abs(i3 - i);
        int abs2 = Math.abs(i4 - i2);
        int i6 = (-abs) / 2;
        int i7 = i2 < i4 ? 1 : -1;
        if (i >= i3) {
            i5 = -1;
        }
        boolean c2 = aVar.a.c(z ? i2 : i, z ? i : i2);
        int i8 = 0;
        while (i != i3) {
            boolean c3 = aVar.a.c(z ? i2 : i, z ? i : i2);
            if (c3 != c2) {
                i8++;
                c2 = c3;
            }
            i6 += abs2;
            if (i6 > 0) {
                if (i2 == i4) {
                    break;
                }
                i2 += i7;
                i6 -= abs;
            }
            i += i5;
            aVar = this;
        }
        return new b(pVar, pVar2, i8, null);
    }
}
