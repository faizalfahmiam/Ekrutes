package m0.a.a.d.i;

import android.view.View;
import com.csdev.ekrutes.data.model.ListLamaran;
import n0.z.b.p;

public final class b implements View.OnClickListener {
    public final /* synthetic */ ListLamaran f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public b(ListLamaran listLamaran, p pVar, int i) {
        this.f = listLamaran;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
