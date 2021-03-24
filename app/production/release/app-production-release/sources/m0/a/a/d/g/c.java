package m0.a.a.d.g;

import android.content.Intent;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class c extends j implements p<Lowongan, Integer, t> {
    public final /* synthetic */ a g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(a aVar) {
        super(2);
        this.g = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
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
