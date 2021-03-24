package y0.l0.g;

import java.util.List;
import n0.z.c.i;
import y0.d0;
import y0.f;
import y0.g0;
import y0.j;
import y0.l0.f.c;
import y0.l0.f.l;
import y0.x;

public final class g implements x.a {
    public int a;
    public final List<x> b;
    public final l c;
    public final c d;
    public final int e;
    public final d0 f;
    public final f g;
    public final int h;
    public final int i;
    public final int j;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends y0.x> */
    /* JADX WARN: Multi-variable type inference failed */
    public g(List<? extends x> list, l lVar, c cVar, int i2, d0 d0Var, f fVar, int i3, int i4, int i5) {
        if (list == 0) {
            i.f("interceptors");
            throw null;
        } else if (lVar == null) {
            i.f("transmitter");
            throw null;
        } else if (d0Var == null) {
            i.f("request");
            throw null;
        } else if (fVar != null) {
            this.b = list;
            this.c = lVar;
            this.d = cVar;
            this.e = i2;
            this.f = d0Var;
            this.g = fVar;
            this.h = i3;
            this.i = i4;
            this.j = i5;
        } else {
            i.f("call");
            throw null;
        }
    }

    @Override // y0.x.a
    public int a() {
        return this.i;
    }

    @Override // y0.x.a
    public int b() {
        return this.j;
    }

    public j c() {
        c cVar = this.d;
        if (cVar != null) {
            return cVar.b();
        }
        return null;
    }

    public g0 d(d0 d0Var) {
        if (d0Var != null) {
            return e(d0Var, this.c, this.d);
        }
        i.f("request");
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0109  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final y0.g0 e(y0.d0 r16, y0.l0.f.l r17, y0.l0.f.c r18) {
        /*
        // Method dump skipped, instructions count: 320
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.g.g.e(y0.d0, y0.l0.f.l, y0.l0.f.c):y0.g0");
    }
}
