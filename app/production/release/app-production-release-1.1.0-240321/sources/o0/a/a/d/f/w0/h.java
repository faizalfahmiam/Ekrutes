package o0.a.a.d.f.w0;

import android.view.View;
import com.csdev.ekrutes.data.model.lokasiHarapan;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import o0.a.a.d.f.e;
import o0.a.a.e.f;
import o0.b.a.a.a;
import p0.z.c.i;

public final class h implements View.OnClickListener {
    public final /* synthetic */ EditProfileTalentViewModel f;
    public final /* synthetic */ lokasiHarapan g;

    public h(EditProfileTalentViewModel editProfileTalentViewModel, lokasiHarapan lokasiharapan) {
        this.f = editProfileTalentViewModel;
        this.g = lokasiharapan;
    }

    public final void onClick(View view) {
        EditProfileTalentViewModel editProfileTalentViewModel = this.f;
        Integer idUserLokasiHarapan = this.g.getIdUserLokasiHarapan();
        editProfileTalentViewModel.p.i(Boolean.FALSE);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = a.J(editProfileTalentViewModel.t, sb);
        editProfileTalentViewModel.m.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = editProfileTalentViewModel.i();
        o0.a.a.b.d.a aVar = editProfileTalentViewModel.t;
        if (idUserLokasiHarapan != null) {
            int intValue = idUserLokasiHarapan.intValue();
            if (J != null) {
                f.e(i, aVar.a.a.P(J, intValue), new e(editProfileTalentViewModel), null, new o0.a.a.d.f.f(editProfileTalentViewModel), 4);
            } else {
                i.f("token");
                throw null;
            }
        } else {
            i.e();
            throw null;
        }
    }
}
