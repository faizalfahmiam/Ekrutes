package y0.l0.g;

import y0.h0;
import y0.y;
import z0.i;

public final class h extends h0 {
    public final String h;
    public final long i;
    public final i j;

    public h(String str, long j2, i iVar) {
        this.h = str;
        this.i = j2;
        this.j = iVar;
    }

    @Override // y0.h0
    public long a() {
        return this.i;
    }

    @Override // y0.h0
    public y f() {
        String str = this.h;
        if (str == null) {
            return null;
        }
        y.a aVar = y.f;
        return y.a.b(str);
    }

    @Override // y0.h0
    public i g() {
        return this.j;
    }
}
