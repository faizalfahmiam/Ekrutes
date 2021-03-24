package o0.a.a.d.d;

import com.csdev.ekrutes.industriui.detaillowongan.DetailLowonganViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.h.e;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class g extends j implements l<e, t> {
    public final /* synthetic */ DetailLowonganViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(DetailLowonganViewModel detailLowonganViewModel) {
        super(1);
        this.g = detailLowonganViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(e eVar) {
        o0.a.a.e.g<a> gVar;
        a aVar;
        e eVar2 = eVar;
        if (eVar2 != null) {
            if (eVar2.a) {
                this.g.e.i(Boolean.TRUE);
                this.g.g.i(eVar2.b);
                gVar = this.g.f;
                aVar = a.g;
            } else {
                this.g.e.i(Boolean.FALSE);
                this.g.g.i(eVar2.b);
                gVar = this.g.f;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
