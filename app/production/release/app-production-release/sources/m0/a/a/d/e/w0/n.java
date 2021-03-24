package m0.a.a.d.e.w0;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.ProfileEkspektasiActivity;
import java.util.Objects;
import m0.a.a.d.e.k0;
import m0.a.a.d.e.l0;
import m0.a.a.e.f;
import m0.b.a.a.a;
import n0.z.c.i;

public final class n implements TextView.OnEditorActionListener {
    public final /* synthetic */ ProfileEkspektasiActivity a;

    public n(ProfileEkspektasiActivity profileEkspektasiActivity) {
        this.a = profileEkspektasiActivity;
    }

    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        String H = a.H((EditText) this.a.y(2131362081), "et_gaji");
        EditProfileTalentViewModel z = this.a.z();
        int parseInt = Integer.parseInt(H);
        Objects.requireNonNull(z);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = a.J(z.t, sb);
        z.m.i(m0.a.a.b.c.a.f);
        v0.a.j.a i2 = z.i();
        m0.a.a.b.d.a aVar = z.t;
        if (J != null) {
            f.e(i2, aVar.a.a.y(J, parseInt), new k0(z), null, new l0(z), 4);
            return true;
        }
        i.f("token");
        throw null;
    }
}
