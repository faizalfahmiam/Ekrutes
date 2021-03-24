package d1.i0.a;

import a1.h0;
import a1.y;
import d1.j;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Objects;
import o0.h.c.c0.b;
import o0.h.c.i;
import o0.h.c.o;
import o0.h.c.x;
import p0.d0.a;

public final class c<T> implements j<h0, T> {
    public final i a;
    public final x<T> b;

    public c(i iVar, x<T> xVar) {
        this.a = iVar;
        this.b = xVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // d1.j
    public Object a(h0 h0Var) {
        Charset charset;
        h0 h0Var2 = h0Var;
        i iVar = this.a;
        Reader reader = h0Var2.f;
        if (reader == null) {
            b1.i g = h0Var2.g();
            y f = h0Var2.f();
            if (f == null || (charset = f.a(a.a)) == null) {
                charset = a.a;
            }
            reader = new h0.a(g, charset);
            h0Var2.f = reader;
        }
        Objects.requireNonNull(iVar);
        o0.h.c.c0.a aVar = new o0.h.c.c0.a(reader);
        aVar.g = false;
        try {
            T a2 = this.b.a(aVar);
            if (aVar.g0() == b.END_DOCUMENT) {
                return a2;
            }
            throw new o("JSON document was not fully consumed.");
        } finally {
            h0Var2.close();
        }
    }
}
