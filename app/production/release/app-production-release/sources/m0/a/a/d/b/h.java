package m0.a.a.d.b;

import com.csdev.ekrutes.data.model.BasicTes;
import com.csdev.ekrutes.industriui.daftartes.DaftarTesViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import m0.a.a.e.h.b;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class h extends j implements l<b<BasicTes>, t> {
    public final /* synthetic */ DaftarTesViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(DaftarTesViewModel daftarTesViewModel) {
        super(1);
        this.g = daftarTesViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(b<BasicTes> bVar) {
        g<a> gVar;
        a aVar;
        b<BasicTes> bVar2 = bVar;
        if (bVar2 != null) {
            if (bVar2.a) {
                this.g.d.i(bVar2.d);
                gVar = this.g.e;
                aVar = a.g;
            } else {
                this.g.f.i(bVar2.c);
                gVar = this.g.e;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
