package defpackage;

import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.KelolaLokasiActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.ProfileEkspektasiActivity;
import o0.a.a.e.f;

/* renamed from: c0  reason: default package */
/* compiled from: java-style lambda group */
public final class c0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public c0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((ProfileEkspektasiActivity) this.g).finish();
        } else if (i == 1) {
            f.g((ProfileEkspektasiActivity) this.g, KelolaLokasiActivity.class);
        } else {
            throw null;
        }
    }
}
