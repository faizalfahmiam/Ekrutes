package m0.a.a.d.e.w0;

import android.view.View;
import com.csdev.ekrutes.data.model.lokasiHarapan;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import m0.a.a.d.e.e;
import m0.a.a.e.f;
import m0.b.a.a.a;
import n0.z.c.i;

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
        editProfileTalentViewModel.m.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = editProfileTalentViewModel.i();
        m0.a.a.b.d.a aVar = editProfileTalentViewModel.t;
        if (idUserLokasiHarapan != null) {
            int intValue = idUserLokasiHarapan.intValue();
            if (J != null) {
                f.e(i, aVar.a.a.M(J, intValue), new e(editProfileTalentViewModel), null, new m0.a.a.d.e.f(editProfileTalentViewModel), 4);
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
