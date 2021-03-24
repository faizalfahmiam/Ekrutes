package m0.a.a.d.o;

import com.csdev.ekrutes.data.model.TesTerbuka;
import com.csdev.ekrutes.industriui.testtalent.TestTalentViewModel;
import m0.a.a.e.h.a;
import n0.t;
import n0.z.b.l;
import n0.z.c.j;

public final class i extends j implements l<a<TesTerbuka>, t> {
    public final /* synthetic */ TestTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(TestTalentViewModel testTalentViewModel) {
        super(1);
        this.g = testTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(a<TesTerbuka> aVar) {
        a<TesTerbuka> aVar2 = aVar;
        if (aVar2 != null) {
            if (aVar2.a) {
                this.g.d.i(m0.a.a.b.c.a.g);
                this.g.g.i(aVar2.c);
            } else {
                this.g.f.i(aVar2.b);
                this.g.d.i(m0.a.a.b.c.a.h);
            }
            return t.a;
        }
        n0.z.c.i.f("it");
        throw null;
    }
}
