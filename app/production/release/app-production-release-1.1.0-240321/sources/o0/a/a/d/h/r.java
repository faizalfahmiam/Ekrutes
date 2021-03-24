package o0.a.a.d.h;

import android.view.View;
import android.widget.ImageView;
import com.csdev.ekrutes.data.model.Lowongan;
import com.karumi.dexter.R;
import o0.d.a.b;
import p0.z.b.p;

public final class r implements View.OnClickListener {
    public final /* synthetic */ View f;
    public final /* synthetic */ Lowongan g;
    public final /* synthetic */ p h;
    public final /* synthetic */ p i;

    public r(View view, Lowongan lowongan, p pVar, p pVar2, int i2) {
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
            b.e(this.f.getContext()).n(Integer.valueOf((int) R.drawable.icon_bookmark_grey)).B((ImageView) this.f.findViewById(R.id.iv_bookmark));
            pVar = this.h;
            lowongan = this.g;
            bool = Boolean.FALSE;
        } else {
            this.g.setBookmark(1);
            b.e(this.f.getContext()).n(Integer.valueOf((int) R.drawable.icon_bookmark_active)).B((ImageView) this.f.findViewById(R.id.iv_bookmark));
            pVar = this.h;
            lowongan = this.g;
            bool = Boolean.TRUE;
        }
        pVar.h(lowongan, bool);
    }
}
