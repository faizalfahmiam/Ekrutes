package m0.a.a.c.b;

import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import m0.a.a.e.h.e;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class m extends j implements l<e, t> {
    public final /* synthetic */ OnBoardingViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(OnBoardingViewModel onBoardingViewModel) {
        super(1);
        this.g = onBoardingViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(e eVar) {
        g<a> gVar;
        a aVar;
        e eVar2 = eVar;
        if (eVar2 != null) {
            if (eVar2.a) {
                this.g.f.i(eVar2.b);
                gVar = this.g.d;
                aVar = a.g;
            } else {
                this.g.f.i(eVar2.b);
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
