package b1.i0.a;

import b1.j;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Objects;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.x;
import y0.e0;
import y0.f0;
import y0.y;
import z0.f;
import z0.g;

public final class b<T> implements j<T, e0> {
    public static final y c = y.a.a("application/json; charset=UTF-8");
    public static final Charset d = Charset.forName("UTF-8");
    public final i a;
    public final x<T> b;

    static {
        y.a aVar = y.f;
    }

    public b(i iVar, x<T> xVar) {
        this.a = iVar;
        this.b = xVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // b1.j
    public e0 a(Object obj) {
        f fVar = new f();
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new g(fVar), d);
        Objects.requireNonNull(this.a);
        c cVar = new c(outputStreamWriter);
        cVar.m = false;
        this.b.b(cVar, obj);
        cVar.close();
        return new f0(fVar.b0(), c);
    }
}
