package o0.a.a.d.d;

import android.widget.TextView;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.karumi.dexter.R;
import p0.z.c.i;
import u0.o.p;

public final class a<T> implements p<Boolean> {
    public final /* synthetic */ DetaiLowonganActivity a;

    public a(DetaiLowonganActivity detaiLowonganActivity) {
        this.a = detaiLowonganActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(Boolean bool) {
        if (i.a(bool, Boolean.TRUE)) {
            TextView textView = (TextView) this.a.y(R.id.tv_simpan);
            i.b(textView, "tv_simpan");
            textView.setText("DISIMPAN");
            ((TextView) this.a.y(R.id.tv_simpan)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_bookmark_green, 0, 0, 0);
        }
    }
}
