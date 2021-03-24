package m0.a.a.d.c;

import android.view.View;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.csdev.ekrutes.industriui.detaillowongan.DetailLowonganViewModel;
import java.util.Objects;
import m0.b.a.a.a;
import n0.z.c.i;

public final class f implements View.OnClickListener {
    public final /* synthetic */ DetaiLowonganActivity f;

    public f(DetaiLowonganActivity detaiLowonganActivity) {
        this.f = detaiLowonganActivity;
    }

    public final void onClick(View view) {
        DetaiLowonganActivity detaiLowonganActivity = this.f;
        int i = DetaiLowonganActivity.z;
        DetailLowonganViewModel z = detaiLowonganActivity.z();
        String valueOf = String.valueOf(this.f.v);
        Objects.requireNonNull(z);
        if (valueOf != null) {
            String J = a.J(z.h, a.s("Bearer "));
            z.f.i(m0.a.a.b.c.a.f);
            m0.a.a.e.f.e(z.i(), z.h.d(J, valueOf), new k(z), null, new l(z), 4);
            TextView textView = (TextView) this.f.y(2131362541);
            i.b(textView, "tv_lamar_sekarang");
            textView.setText("DIBATALKAN");
            TextView textView2 = (TextView) this.f.y(2131362541);
            i.b(textView2, "tv_lamar_sekarang");
            textView2.setEnabled(false);
            return;
        }
        i.f("idApply");
        throw null;
    }
}
