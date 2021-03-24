package m0.a.a.d.p;

import com.csdev.ekrutes.data.model.UndanganTes;
import com.csdev.ekrutes.industriui.undangantes.UndanganTesViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.h.c;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class f extends j implements l<c<UndanganTes>, t> {
    public final /* synthetic */ UndanganTesViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(UndanganTesViewModel undanganTesViewModel) {
        super(1);
        this.g = undanganTesViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(c<UndanganTes> cVar) {
        if (cVar != null) {
            this.g.e.i(a.h);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
