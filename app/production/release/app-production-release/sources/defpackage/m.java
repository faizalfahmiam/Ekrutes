package defpackage;

import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.cv.ProfileCvActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.ProfileEkspektasiActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.ProfileKeahlianActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.ProfilePendidikanActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity;
import m0.a.a.e.f;

/* renamed from: m  reason: default package */
/* compiled from: java-style lambda group */
public final class m implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public m(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                f.g((EditProfileTalentActivity) this.g, ProfilePengalamanActivity.class);
                return;
            case 1:
                f.g((EditProfileTalentActivity) this.g, ProfilePendidikanActivity.class);
                return;
            case 2:
                f.g((EditProfileTalentActivity) this.g, ProfileKeahlianActivity.class);
                return;
            case 3:
                f.g((EditProfileTalentActivity) this.g, ProfileBahasaActivity.class);
                return;
            case 4:
                f.g((EditProfileTalentActivity) this.g, ProfileEkspektasiActivity.class);
                return;
            case 5:
                f.g((EditProfileTalentActivity) this.g, ProfileInformasiPribadiActivity.class);
                return;
            case 6:
                f.g((EditProfileTalentActivity) this.g, ProfileCvActivity.class);
                return;
            case 7:
                ((EditProfileTalentActivity) this.g).finish();
                return;
            default:
                throw null;
        }
    }
}
