package defpackage;

import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity;
import m0.a.a.e.f;

/* renamed from: o  reason: default package */
/* compiled from: java-style lambda group */
public final class o implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public o(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((ProfilePengalamanActivity) this.g).finish();
        } else if (i == 1) {
            f.g((ProfilePengalamanActivity) this.g, KelolaPengalamanActivity.class);
        } else {
            throw null;
        }
    }
}
