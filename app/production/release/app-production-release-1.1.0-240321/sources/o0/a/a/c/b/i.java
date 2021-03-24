package o0.a.a.c.b;

import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import o0.a.a.e.h.d;
import p0.t;
import p0.z.b.l;
import p0.z.c.j;

public final class i extends j implements l<d, t> {
    public final /* synthetic */ OnBoardingViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(OnBoardingViewModel onBoardingViewModel) {
        super(1);
        this.g = onBoardingViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(d dVar) {
        g<a> gVar;
        a aVar;
        d dVar2 = dVar;
        if (dVar2 != null) {
            if (dVar2.a) {
                this.g.g.i(dVar2.b);
                gVar = this.g.e;
                aVar = a.g;
            } else {
                this.g.g.i(dVar2.b);
                gVar = this.g.e;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        p0.z.c.i.f("it");
        throw null;
    }
}
