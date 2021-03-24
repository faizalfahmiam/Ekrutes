package o0.a.a.d.c;

import android.view.View;
import com.csdev.ekrutes.data.model.PerusahaanEvent;
import p0.z.b.p;

public final class g implements View.OnClickListener {
    public final /* synthetic */ PerusahaanEvent f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public g(PerusahaanEvent perusahaanEvent, p pVar, int i) {
        this.f = perusahaanEvent;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
