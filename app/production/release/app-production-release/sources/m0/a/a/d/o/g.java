package m0.a.a.d.o;

import com.csdev.ekrutes.data.model.HistoryTes;
import com.csdev.ekrutes.industriui.testtalent.TestTalentViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.h.c;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class g extends j implements l<c<HistoryTes>, t> {
    public final /* synthetic */ TestTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(TestTalentViewModel testTalentViewModel) {
        super(1);
        this.g = testTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(c<HistoryTes> cVar) {
        if (cVar != null) {
            this.g.e.i(a.h);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
