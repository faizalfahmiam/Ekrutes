package defpackage;

import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.KelolaKeahlianActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.ProfileKeahlianActivity;
import m0.a.a.e.f;

/* renamed from: l  reason: default package */
/* compiled from: java-style lambda group */
public final class l implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public l(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((ProfileKeahlianActivity) this.g).finish();
        } else if (i == 1) {
            f.g((ProfileKeahlianActivity) this.g, KelolaKeahlianActivity.class);
        } else {
            throw null;
        }
    }
}
