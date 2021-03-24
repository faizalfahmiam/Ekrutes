package m0.a.a.d.h;

import com.csdev.ekrutes.data.model.infoLamaranUser;
import com.csdev.ekrutes.industriui.kirimlamaran.KirimLamaranViewModel;
import m0.a.a.e.g;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class a extends j implements l<m0.a.a.e.h.a<infoLamaranUser>, t> {
    public final /* synthetic */ KirimLamaranViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(KirimLamaranViewModel kirimLamaranViewModel) {
        super(1);
        this.g = kirimLamaranViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(m0.a.a.e.h.a<infoLamaranUser> aVar) {
        g<m0.a.a.b.c.a> gVar;
        m0.a.a.b.c.a aVar2;
        m0.a.a.e.h.a<infoLamaranUser> aVar3 = aVar;
        if (aVar3 != null) {
            if (aVar3.a) {
                this.g.e.i(aVar3.c);
                gVar = this.g.f;
                aVar2 = m0.a.a.b.c.a.g;
            } else {
                this.g.g.i(aVar3.b);
                gVar = this.g.f;
                aVar2 = m0.a.a.b.c.a.h;
            }
            gVar.i(aVar2);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
