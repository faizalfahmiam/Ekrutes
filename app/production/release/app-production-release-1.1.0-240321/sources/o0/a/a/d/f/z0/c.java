package o0.a.a.d.f.z0;

import android.widget.EditText;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.KelolaPendidikanActivity;
import com.karumi.dexter.R;
import o0.j.a.d;
import p0.z.c.r;

public final class c implements d.c {
    public final /* synthetic */ KelolaPendidikanActivity a;
    public final /* synthetic */ r b;

    public c(KelolaPendidikanActivity kelolaPendidikanActivity, r rVar) {
        this.a = kelolaPendidikanActivity;
        this.b = rVar;
    }

    @Override // o0.j.a.d.c
    public final void a(int i, int i2) {
        ((EditText) this.a.y(R.id.et_kelulusan)).setText(String.valueOf(i2));
        this.b.f = i2;
    }
}
