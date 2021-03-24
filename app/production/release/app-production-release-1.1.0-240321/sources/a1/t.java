package a1;

import a1.l0.c;
import a1.y;
import b1.f;
import b1.h;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p0.z.c.i;

public final class t extends e0 {
    public static final y d = y.a.a("application/x-www-form-urlencoded");
    public final List<String> b;
    public final List<String> c;

    public static final class a {
        public final List<String> a = new ArrayList();
        public final List<String> b = new ArrayList();
        public final Charset c = null;
    }

    static {
        y.a aVar = y.f;
    }

    public t(List<String> list, List<String> list2) {
        if (list == null) {
            i.f("encodedNames");
            throw null;
        } else if (list2 != null) {
            this.b = c.w(list);
            this.c = c.w(list2);
        } else {
            i.f("encodedValues");
            throw null;
        }
    }

    @Override // a1.e0
    public long a() {
        return d(null, true);
    }

    @Override // a1.e0
    public y b() {
        return d;
    }

    @Override // a1.e0
    public void c(h hVar) {
        if (hVar != null) {
            d(hVar, false);
        } else {
            i.f("sink");
            throw null;
        }
    }

    public final long d(h hVar, boolean z) {
        f fVar;
        if (z) {
            fVar = new f();
        } else if (hVar != null) {
            fVar = hVar.c();
        } else {
            i.e();
            throw null;
        }
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                fVar.l0(38);
            }
            fVar.q0(this.b.get(i));
            fVar.l0(61);
            fVar.q0(this.c.get(i));
        }
        if (!z) {
            return 0;
        }
        long j = fVar.g;
        fVar.b(j);
        return j;
    }
}
