package a1.l0.f;

import a1.h;
import a1.l0.m.c;
import a1.u;
import java.security.cert.Certificate;
import java.util.List;
import p0.z.b.a;
import p0.z.c.i;
import p0.z.c.j;

public final class f extends j implements a<List<? extends Certificate>> {
    public final /* synthetic */ h g;
    public final /* synthetic */ u h;
    public final /* synthetic */ a1.a i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(h hVar, u uVar, a1.a aVar) {
        super(0);
        this.g = hVar;
        this.h = uVar;
        this.i = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public List<? extends Certificate> invoke() {
        c cVar = this.g.b;
        if (cVar != null) {
            return cVar.a(this.h.b(), this.i.a.e);
        }
        i.e();
        throw null;
    }
}
