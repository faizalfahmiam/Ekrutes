package o0.a.a.d.e;

import com.csdev.ekrutes.data.model.DetailWawancara;
import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraViewModel;
import o0.a.a.e.h.a;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class f extends j implements l<a<DetailWawancara>, t> {
    public final /* synthetic */ DetailWawancaraViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(DetailWawancaraViewModel detailWawancaraViewModel) {
        super(1);
        this.g = detailWawancaraViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(a<DetailWawancara> aVar) {
        a<DetailWawancara> aVar2 = aVar;
        if (aVar2 != null) {
            if (aVar2.a) {
                this.g.d.i(o0.a.a.b.c.a.g);
                this.g.f.i(aVar2.c);
            } else {
                this.g.g.i(aVar2.b);
                this.g.d.i(o0.a.a.b.c.a.h);
            }
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
