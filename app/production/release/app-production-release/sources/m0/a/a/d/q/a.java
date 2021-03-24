package m0.a.a.d.q;

import android.view.View;
import com.csdev.ekrutes.data.model.ListWawancara;
import m0.a.a.d.q.b;
import n0.z.b.p;

public final class a implements View.OnClickListener {
    public final /* synthetic */ ListWawancara f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public a(b.a aVar, ListWawancara listWawancara, p pVar, int i) {
        this.f = listWawancara;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
