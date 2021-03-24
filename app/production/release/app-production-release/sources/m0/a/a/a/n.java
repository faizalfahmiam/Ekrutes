package m0.a.a.a;

import a1.a.c.p.a;
import com.csdev.ekrutes.industriui.kirimlamaran.KirimLamaranViewModel;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;

public final class n extends j implements p<a, a1.a.c.m.a, KirimLamaranViewModel> {
    public static final n g = new n();

    public n() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public KirimLamaranViewModel h(a aVar, a1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        a1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            return new KirimLamaranViewModel((m0.a.a.b.d.a) aVar3.a(u.a(m0.a.a.b.d.a.class), null, null));
        } else {
            i.f("it");
            throw null;
        }
    }
}
