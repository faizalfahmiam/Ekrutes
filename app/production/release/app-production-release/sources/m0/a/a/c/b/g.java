package m0.a.a.c.b;

import com.csdev.ekrutes.data.model.InformasiPribadi;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import m0.a.a.e.h.a;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class g extends j implements l<a<InformasiPribadi>, t> {
    public final /* synthetic */ OnBoardingViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(OnBoardingViewModel onBoardingViewModel) {
        super(1);
        this.g = onBoardingViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(a<InformasiPribadi> aVar) {
        m0.a.a.e.g<m0.a.a.b.c.a> gVar;
        m0.a.a.b.c.a aVar2;
        a<InformasiPribadi> aVar3 = aVar;
        String str = null;
        if (aVar3 != null) {
            if (aVar3.a) {
                StringBuilder sb = new StringBuilder();
                T t = aVar3.c;
                sb.append(t != null ? t.getNamaDepan() : null);
                sb.append(" ");
                T t2 = aVar3.c;
                sb.append(t2 != null ? t2.getNamaBelakang() : null);
                this.g.j.f(sb.toString());
                m0.a.a.b.d.a aVar4 = this.g.j;
                T t3 = aVar3.c;
                if (t3 != null) {
                    str = t3.getUrlFotoProfile();
                }
                aVar4.e(String.valueOf(str));
                gVar = this.g.d;
                aVar2 = m0.a.a.b.c.a.g;
            } else {
                this.g.f.i(aVar3.b);
                gVar = this.g.d;
                aVar2 = m0.a.a.b.c.a.h;
            }
            gVar.i(aVar2);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
