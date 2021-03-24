package o0.a.a.d.f.w0;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.ProfileEkspektasiActivity;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.a.a.d.f.k0;
import o0.a.a.d.f.l0;
import o0.a.a.e.f;
import o0.b.a.a.a;
import p0.z.c.i;

public final class n implements TextView.OnEditorActionListener {
    public final /* synthetic */ ProfileEkspektasiActivity a;

    public n(ProfileEkspektasiActivity profileEkspektasiActivity) {
        this.a = profileEkspektasiActivity;
    }

    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        String H = a.H((EditText) this.a.y(R.id.et_gaji), "et_gaji");
        EditProfileTalentViewModel z = this.a.z();
        int parseInt = Integer.parseInt(H);
        Objects.requireNonNull(z);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = a.J(z.t, sb);
        z.m.i(o0.a.a.b.c.a.f);
        x0.a.j.a i2 = z.i();
        o0.a.a.b.d.a aVar = z.t;
        if (J != null) {
            f.e(i2, aVar.a.a.y(J, parseInt), new k0(z), null, new l0(z), 4);
            return true;
        }
        i.f("token");
        throw null;
    }
}
