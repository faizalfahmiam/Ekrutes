package m0.a.a.d.i;

import com.csdev.ekrutes.data.model.ListLamaran;
import com.csdev.ekrutes.industriui.lamarantalent.LamaranViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import m0.a.a.e.h.b;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class k extends j implements l<b<ListLamaran>, t> {
    public final /* synthetic */ LamaranViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(LamaranViewModel lamaranViewModel) {
        super(1);
        this.g = lamaranViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(b<ListLamaran> bVar) {
        g<a> gVar;
        a aVar;
        b<ListLamaran> bVar2 = bVar;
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
        i.f("it");
        throw null;
    }
}
