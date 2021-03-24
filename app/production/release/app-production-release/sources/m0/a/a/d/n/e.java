package m0.a.a.d.n;

import com.csdev.ekrutes.industriui.registertalent.RegisterTalentViewModel;
import m0.a.a.b.c.a;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class e extends j implements l<m0.a.a.e.h.e, t> {
    public final /* synthetic */ RegisterTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(RegisterTalentViewModel registerTalentViewModel) {
        super(1);
        this.g = registerTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(m0.a.a.e.h.e eVar) {
        m0.a.a.e.h.e eVar2 = eVar;
        if (eVar2 != null) {
            if (eVar2.a) {
                this.g.d.i(a.g);
                this.g.e.i(eVar2.b);
            } else {
                this.g.e.i(eVar2.b);
                this.g.d.i(a.h);
            }
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
