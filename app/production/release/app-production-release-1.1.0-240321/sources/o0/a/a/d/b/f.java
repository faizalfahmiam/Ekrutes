package o0.a.a.d.b;

import android.view.View;
import com.csdev.ekrutes.data.model.BasicTes;
import p0.z.b.p;

public final class f implements View.OnClickListener {
    public final /* synthetic */ BasicTes f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public f(BasicTes basicTes, p pVar, int i) {
        this.f = basicTes;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
