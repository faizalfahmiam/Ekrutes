package o0.a.a.d.d;

import android.view.View;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.csdev.ekrutes.industriui.detaillowongan.DetailLowonganViewModel;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.b.a.a.a;
import p0.z.c.i;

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
            z.f.i(o0.a.a.b.c.a.f);
            o0.a.a.e.f.e(z.i(), z.h.d(J, valueOf), new k(z), null, new l(z), 4);
            TextView textView = (TextView) this.f.y(R.id.tv_lamar_sekarang);
            i.b(textView, "tv_lamar_sekarang");
            textView.setText("DIBATALKAN");
            TextView textView2 = (TextView) this.f.y(R.id.tv_lamar_sekarang);
            i.b(textView2, "tv_lamar_sekarang");
            textView2.setEnabled(false);
            return;
        }
        i.f("idApply");
        throw null;
    }
}
