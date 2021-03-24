package m0.a.a.d.g;

import android.view.View;
import android.widget.ImageView;
import com.csdev.ekrutes.data.model.Lowongan;
import m0.d.a.b;
import n0.z.b.p;

public final class o implements View.OnClickListener {
    public final /* synthetic */ View f;
    public final /* synthetic */ Lowongan g;
    public final /* synthetic */ p h;
    public final /* synthetic */ p i;

    public o(View view, Lowongan lowongan, p pVar, p pVar2, int i2) {
        this.f = view;
        this.g = lowongan;
        this.h = pVar;
        this.i = pVar2;
    }

    public final void onClick(View view) {
        p pVar;
        Boolean bool;
        Lowongan lowongan;
        Integer isBookmark = this.g.isBookmark();
        if (isBookmark != null && isBookmark.intValue() == 1) {
            this.g.setBookmark(0);
            b.e(this.f.getContext()).n(2131230927).B((ImageView) this.f.findViewById(2131362193));
            pVar = this.h;
            lowongan = this.g;
            bool = Boolean.FALSE;
        } else {
            this.g.setBookmark(1);
            b.e(this.f.getContext()).n(2131230925).B((ImageView) this.f.findViewById(2131362193));
            pVar = this.h;
            lowongan = this.g;
            bool = Boolean.TRUE;
        }
        pVar.h(lowongan, bool);
    }
}
