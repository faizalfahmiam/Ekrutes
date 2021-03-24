package o0.h.a.b.f.b;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class f4 implements Runnable {
    public final g4 f;
    public final int g;
    public final Throwable h;
    public final byte[] i;
    public final String j;
    public final Map<String, List<String>> k;

    public f4(String str, g4 g4Var, int i2, Throwable th, byte[] bArr, Map map, d4 d4Var) {
        Objects.requireNonNull(g4Var, "null reference");
        this.f = g4Var;
        this.g = i2;
        this.h = th;
        this.i = bArr;
        this.j = str;
        this.k = map;
    }

    public final void run() {
        this.f.a(this.j, this.g, this.h, this.i, this.k);
    }
}
