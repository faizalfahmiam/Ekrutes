package o0.a.a.d.j;

import com.csdev.ekrutes.industriui.lamarantalent.LamaranViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import o0.a.a.e.h.e;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class m extends j implements l<e, t> {
    public final /* synthetic */ LamaranViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(LamaranViewModel lamaranViewModel) {
        super(1);
        this.g = lamaranViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(e eVar) {
        g<a> gVar;
        a aVar;
        e eVar2 = eVar;
        if (eVar2 != null) {
            if (eVar2.a) {
                this.g.g.i(Boolean.TRUE);
                this.g.e.i(eVar2.b);
                gVar = this.g.d;
                aVar = a.g;
            } else {
                this.g.e.i(eVar2.b);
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
