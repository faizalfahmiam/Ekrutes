package o0.a.a.d.t;

import com.csdev.ekrutes.data.model.ListWawancara;
import com.csdev.ekrutes.industriui.wawancaratalent.WawancaraViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import o0.a.a.e.h.b;
import p0.t;
import p0.z.b.l;
import p0.z.c.j;

public final class i extends j implements l<b<ListWawancara>, t> {
    public final /* synthetic */ WawancaraViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(WawancaraViewModel wawancaraViewModel) {
        super(1);
        this.g = wawancaraViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(b<ListWawancara> bVar) {
        g<a> gVar;
        a aVar;
        b<ListWawancara> bVar2 = bVar;
        if (bVar2 != null) {
            if (bVar2.a) {
                this.g.f.i(bVar2.d);
                gVar = this.g.d;
                aVar = a.g;
            } else {
                this.g.e.i(bVar2.c);
                gVar = this.g.d;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        p0.z.c.i.f("it");
        throw null;
    }
}
