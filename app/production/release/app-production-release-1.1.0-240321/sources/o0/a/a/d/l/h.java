package o0.a.a.d.l;

import com.csdev.ekrutes.data.model.LowonganEvent;
import com.csdev.ekrutes.industriui.lowonganevent.LowonganEventViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import o0.a.a.e.h.b;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class h extends j implements l<b<LowonganEvent>, t> {
    public final /* synthetic */ LowonganEventViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(LowonganEventViewModel lowonganEventViewModel) {
        super(1);
        this.g = lowonganEventViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(b<LowonganEvent> bVar) {
        g<a> gVar;
        a aVar;
        b<LowonganEvent> bVar2 = bVar;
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
