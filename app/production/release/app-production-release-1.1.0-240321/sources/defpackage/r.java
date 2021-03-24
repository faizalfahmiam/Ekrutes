package defpackage;

import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.KelolaPendidikanActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.ProfilePendidikanActivity;
import o0.a.a.e.f;

/* renamed from: r  reason: default package */
/* compiled from: java-style lambda group */
public final class r implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public r(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((ProfilePendidikanActivity) this.g).finish();
        } else if (i == 1) {
            f.g((ProfilePendidikanActivity) this.g, KelolaPendidikanActivity.class);
        } else {
            throw null;
        }
    }
}
