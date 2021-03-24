package o0.a.a.d.d;

import android.view.View;
import android.widget.Toast;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.csdev.ekrutes.industriui.detaillowongan.DetailLowonganViewModel;
import java.util.Objects;
import o0.a.a.e.f;
import o0.b.a.a.a;
import p0.z.c.i;

public final class e implements View.OnClickListener {
    public final /* synthetic */ DetaiLowonganActivity f;
    public final /* synthetic */ Integer g;

    public e(DetaiLowonganActivity detaiLowonganActivity, Integer num) {
        this.f = detaiLowonganActivity;
        this.g = num;
    }

    public final void onClick(View view) {
        Integer num = this.g;
        if (num != null && num.intValue() == 0) {
            DetaiLowonganActivity detaiLowonganActivity = this.f;
            int i = DetaiLowonganActivity.z;
            DetailLowonganViewModel z = detaiLowonganActivity.z();
            String valueOf = String.valueOf(this.f.v);
            Objects.requireNonNull(z);
            if (valueOf != null) {
                String J = a.J(z.h, a.s("Bearer "));
                z.f.i(o0.a.a.b.c.a.f);
                f.e(z.i(), z.h.a(J, valueOf), new g(z), null, new h(z), 4);
                return;
            }
            i.f("id_lowongan");
            throw null;
        }
        Toast.makeText(this.f, "Sudah Ditambahkan", 1).show();
    }
}
