package defpackage;

import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.KelolaBahasaActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity;

/* renamed from: f  reason: default package */
/* compiled from: java-style lambda group */
public final class f implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public f(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((ProfileBahasaActivity) this.g).finish();
        } else if (i == 1) {
            m0.a.a.e.f.g((ProfileBahasaActivity) this.g, KelolaBahasaActivity.class);
        } else {
            throw null;
        }
    }
}
