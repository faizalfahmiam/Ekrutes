package o0.a.a.d.j;

import com.csdev.ekrutes.data.model.ListLamaran;
import com.csdev.ekrutes.industriui.lamarantalent.LamaranTalentFragment;
import com.csdev.ekrutes.industriui.lamarantalent.LamaranViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class e extends j implements p<ListLamaran, Integer, t> {
    public final /* synthetic */ LamaranTalentFragment g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(LamaranTalentFragment lamaranTalentFragment) {
        super(2);
        this.g = lamaranTalentFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(ListLamaran listLamaran, Integer num) {
        ListLamaran listLamaran2 = listLamaran;
        num.intValue();
        if (listLamaran2 != null) {
            LamaranTalentFragment lamaranTalentFragment = this.g;
            int i = LamaranTalentFragment.a0;
            LamaranViewModel w02 = lamaranTalentFragment.w0();
            String idLowongan = listLamaran2.getIdLowongan();
            if (idLowongan != null) {
                w02.d.i(a.f);
                f.e(w02.i(), w02.i.d(w02.h, idLowongan), new m(w02), null, new n(w02), 4);
                return t.a;
            }
            i.f("idApply");
            throw null;
        }
        i.f("lamaran");
        throw null;
    }
}
