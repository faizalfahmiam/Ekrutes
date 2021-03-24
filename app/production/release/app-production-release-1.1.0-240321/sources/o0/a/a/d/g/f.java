package o0.a.a.d.g;

import com.csdev.ekrutes.data.model.Home;
import com.csdev.ekrutes.industriui.hometalent.HomeTalentViewModel;
import o0.a.a.e.g;
import o0.a.a.e.h.a;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class f extends j implements l<a<Home>, t> {
    public final /* synthetic */ HomeTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(HomeTalentViewModel homeTalentViewModel) {
        super(1);
        this.g = homeTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(a<Home> aVar) {
        g<o0.a.a.b.c.a> gVar;
        o0.a.a.b.c.a aVar2;
        a<Home> aVar3 = aVar;
        if (aVar3 != null) {
            if (aVar3.a) {
                this.g.d.i(aVar3.c);
                gVar = this.g.e;
                aVar2 = o0.a.a.b.c.a.g;
            } else {
                this.g.f.i(aVar3.b);
                gVar = this.g.e;
                aVar2 = o0.a.a.b.c.a.h;
            }
            gVar.i(aVar2);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
