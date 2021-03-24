package defpackage;

import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity;
import com.csdev.ekrutes.industriui.profiletalent.ProfileTalentFragment;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.h.b.c;
import s0.l.b.e;

/* renamed from: n  reason: default package */
/* compiled from: java-style lambda group */
public final class n implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public n(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            c.w((ProfileTalentFragment) this.g).g();
        } else if (i == 1) {
            e g0 = ((ProfileTalentFragment) this.g).g0();
            i.b(g0, "requireActivity()");
            f.g(g0, EditProfileTalentActivity.class);
        } else {
            throw null;
        }
    }
}
