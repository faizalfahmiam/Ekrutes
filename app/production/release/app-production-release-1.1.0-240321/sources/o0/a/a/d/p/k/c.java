package o0.a.a.d.p.k;

import android.view.View;
import com.csdev.ekrutes.data.model.PendidikanProfile;
import p0.z.b.p;

public final class c implements View.OnClickListener {
    public final /* synthetic */ PendidikanProfile f;
    public final /* synthetic */ p g;
    public final /* synthetic */ int h;

    public c(PendidikanProfile pendidikanProfile, p pVar, int i) {
        this.f = pendidikanProfile;
        this.g = pVar;
        this.h = i;
    }

    public final void onClick(View view) {
        this.g.h(this.f, Integer.valueOf(this.h));
    }
}
