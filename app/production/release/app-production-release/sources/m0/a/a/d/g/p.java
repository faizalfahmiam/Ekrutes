package m0.a.a.d.g;

import android.view.View;
import com.csdev.ekrutes.data.model.Lowongan;

public final class p implements View.OnClickListener {
    public final /* synthetic */ Lowongan f;
    public final /* synthetic */ n0.z.b.p g;
    public final /* synthetic */ n0.z.b.p h;
    public final /* synthetic */ int i;

    public p(Lowongan lowongan, n0.z.b.p pVar, n0.z.b.p pVar2, int i2) {
        this.f = lowongan;
        this.g = pVar;
        this.h = pVar2;
        this.i = i2;
    }

    public final void onClick(View view) {
        this.h.h(this.f, Integer.valueOf(this.i));
    }
}
