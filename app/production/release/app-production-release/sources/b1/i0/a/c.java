package b1.i0.a;

import b1.j;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Objects;
import m0.h.c.c0.b;
import m0.h.c.i;
import m0.h.c.o;
import m0.h.c.x;
import n0.d0.a;
import y0.h0;
import y0.y;

public final class c<T> implements j<h0, T> {
    public final i a;
    public final x<T> b;

    public c(i iVar, x<T> xVar) {
        this.a = iVar;
        this.b = xVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // b1.j
    public Object a(h0 h0Var) {
        Charset charset;
        h0 h0Var2 = h0Var;
        i iVar = this.a;
        Reader reader = h0Var2.f;
        if (reader == null) {
            z0.i g = h0Var2.g();
            y f = h0Var2.f();
            if (f == null || (charset = f.a(a.a)) == null) {
                charset = a.a;
            }
            reader = new h0.a(g, charset);
            h0Var2.f = reader;
        }
        Objects.requireNonNull(iVar);
        m0.h.c.c0.a aVar = new m0.h.c.c0.a(reader);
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
