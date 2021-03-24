package o0.a.a.d.h;

import android.view.View;
import com.csdev.ekrutes.data.model.Lowongan;
import p0.z.b.p;

public final class s implements View.OnClickListener {
    public final /* synthetic */ Lowongan f;
    public final /* synthetic */ p g;
    public final /* synthetic */ p h;
    public final /* synthetic */ int i;

    public s(Lowongan lowongan, p pVar, p pVar2, int i2) {
        this.f = lowongan;
        this.g = pVar;
        this.h = pVar2;
        this.i = i2;
    }

    public final void onClick(View view) {
        this.h.h(this.f, Integer.valueOf(this.i));
    }
}
