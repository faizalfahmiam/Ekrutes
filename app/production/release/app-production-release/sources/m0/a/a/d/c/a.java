package m0.a.a.d.c;

import android.widget.TextView;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import n0.z.c.i;
import s0.o.p;

public final class a<T> implements p<Boolean> {
    public final /* synthetic */ DetaiLowonganActivity a;

    public a(DetaiLowonganActivity detaiLowonganActivity) {
        this.a = detaiLowonganActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(Boolean bool) {
        if (i.a(bool, Boolean.TRUE)) {
            TextView textView = (TextView) this.a.y(2131362579);
            i.b(textView, "tv_simpan");
            textView.setText("DISIMPAN");
            ((TextView) this.a.y(2131362579)).setCompoundDrawablesWithIntrinsicBounds(2131230926, 0, 0, 0);
        }
    }
}
