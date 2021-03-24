package o0.a.a.d.t;

import android.content.Intent;
import com.csdev.ekrutes.data.model.ListWawancara;
import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraActivity;
import com.csdev.ekrutes.industriui.wawancaratalent.WawancaraTalentFragment;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class d extends j implements p<ListWawancara, Integer, t> {
    public final /* synthetic */ WawancaraTalentFragment g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(WawancaraTalentFragment wawancaraTalentFragment) {
        super(2);
        this.g = wawancaraTalentFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(ListWawancara listWawancara, Integer num) {
        ListWawancara listWawancara2 = listWawancara;
        num.intValue();
        if (listWawancara2 != null) {
            Intent intent = new Intent(this.g.e(), DetailWawancaraActivity.class);
            intent.putExtra("idUndangan", listWawancara2.getIdUndangan());
            intent.putExtra("statusUndangan", listWawancara2.getStatusUndangan());
            this.g.r0(intent);
            return t.a;
        }
        i.f("wawancara");
        throw null;
    }
}
