package o0.a.a.d.i;

import com.csdev.ekrutes.data.model.infoLamaranUser;
import com.csdev.ekrutes.industriui.kirimlamaran.KirimLamaranViewModel;
import o0.a.a.e.g;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class a extends j implements l<o0.a.a.e.h.a<infoLamaranUser>, t> {
    public final /* synthetic */ KirimLamaranViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(KirimLamaranViewModel kirimLamaranViewModel) {
        super(1);
        this.g = kirimLamaranViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(o0.a.a.e.h.a<infoLamaranUser> aVar) {
        g<o0.a.a.b.c.a> gVar;
        o0.a.a.b.c.a aVar2;
        o0.a.a.e.h.a<infoLamaranUser> aVar3 = aVar;
        if (aVar3 != null) {
            if (aVar3.a) {
                this.g.e.i(aVar3.c);
                gVar = this.g.f;
                aVar2 = o0.a.a.b.c.a.g;
            } else {
                this.g.g.i(aVar3.b);
                gVar = this.g.f;
                aVar2 = o0.a.a.b.c.a.h;
            }
            gVar.i(aVar2);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
