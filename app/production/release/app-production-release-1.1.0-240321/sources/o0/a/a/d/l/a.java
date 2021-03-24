package o0.a.a.d.l;

import android.content.Intent;
import com.csdev.ekrutes.data.model.LowonganEvent;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.csdev.ekrutes.industriui.lowonganevent.LowonganEventActivity;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class a extends j implements p<LowonganEvent, Integer, t> {
    public final /* synthetic */ LowonganEventActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(LowonganEventActivity lowonganEventActivity) {
        super(2);
        this.g = lowonganEventActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(LowonganEvent lowonganEvent, Integer num) {
        LowonganEvent lowonganEvent2 = lowonganEvent;
        num.intValue();
        Integer num2 = null;
        if (lowonganEvent2 != null) {
            Intent intent = new Intent(this.g, DetaiLowonganActivity.class);
            String idLowongan = lowonganEvent2.getIdLowongan();
            if (idLowongan != null) {
                num2 = Integer.valueOf(Integer.parseInt(idLowongan));
            }
            intent.putExtra("id_lowongan", num2);
            intent.putExtra("is_hide", false);
            this.g.startActivity(intent);
            return t.a;
        }
        i.f("lowongan");
        throw null;
    }
}
