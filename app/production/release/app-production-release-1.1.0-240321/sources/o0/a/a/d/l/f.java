package o0.a.a.d.l;

import android.view.View;
import com.csdev.ekrutes.data.model.LowonganEvent;
import p0.z.b.p;

public final class f implements View.OnClickListener {
    public final /* synthetic */ LowonganEvent f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public f(LowonganEvent lowonganEvent, p pVar, int i) {
        this.f = lowonganEvent;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
