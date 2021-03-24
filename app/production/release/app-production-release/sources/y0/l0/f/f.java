package y0.l0.f;

import java.security.cert.Certificate;
import java.util.List;
import n0.z.b.a;
import n0.z.c.i;
import n0.z.c.j;
import y0.h;
import y0.l0.m.c;
import y0.u;

public final class f extends j implements a<List<? extends Certificate>> {
    public final /* synthetic */ h g;
    public final /* synthetic */ u h;
    public final /* synthetic */ y0.a i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(h hVar, u uVar, y0.a aVar) {
        super(0);
        this.g = hVar;
        this.h = uVar;
        this.i = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.a
    public List<? extends Certificate> invoke() {
        c cVar = this.g.b;
        if (cVar != null) {
            return cVar.a(this.h.b(), this.i.a.e);
        }
        i.e();
        throw null;
    }
}
