package o0.a.a.d.s;

import android.view.View;
import android.widget.Toast;
import com.csdev.ekrutes.data.model.UndanganTes;
import p0.z.b.p;
import p0.z.c.i;

public final class h implements View.OnClickListener {
    public final /* synthetic */ View f;
    public final /* synthetic */ UndanganTes g;
    public final /* synthetic */ p h;
    public final /* synthetic */ int i;

    public h(View view, UndanganTes undanganTes, p pVar, int i2) {
        this.f = view;
        this.g = undanganTes;
        this.h = pVar;
        this.i = i2;
    }

    public final void onClick(View view) {
        if (i.a(this.g.getStatusTes(), "1")) {
            Toast.makeText(this.f.getContext(), "Undangan tes sudah selesai", 0).show();
        } else {
            this.h.h(this.g, Integer.valueOf(this.i));
        }
    }
}
