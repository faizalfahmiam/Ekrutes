package o0.a.a.d.h;

import android.view.View;
import com.csdev.ekrutes.data.model.ListEvent;
import p0.z.b.p;

public final class a implements View.OnClickListener {
    public final /* synthetic */ ListEvent f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public a(ListEvent listEvent, p pVar, int i) {
        this.f = listEvent;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
