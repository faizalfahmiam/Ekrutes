package o0.a.a.d.h;

import android.content.Intent;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class e extends j implements p<Lowongan, Integer, t> {
    public final /* synthetic */ c g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(c cVar) {
        super(2);
        this.g = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(Lowongan lowongan, Integer num) {
        Lowongan lowongan2 = lowongan;
        num.intValue();
        if (lowongan2 != null) {
            Intent intent = new Intent(this.g.e(), DetaiLowonganActivity.class);
            intent.putExtra("id_lowongan", lowongan2.getIdLowongan());
            intent.putExtra("is_hide", false);
            this.g.r0(intent);
            return t.a;
        }
        i.f("lowongan");
        throw null;
    }
}
