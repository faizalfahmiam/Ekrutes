package o0.a.a.d.k;

import android.view.View;
import com.csdev.ekrutes.data.model.ListEvent;
import p0.z.b.p;

public final class f implements View.OnClickListener {
    public final /* synthetic */ ListEvent f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public f(ListEvent listEvent, p pVar, int i) {
        this.f = listEvent;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
