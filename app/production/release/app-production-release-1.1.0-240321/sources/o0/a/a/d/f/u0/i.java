package o0.a.a.d.f.u0;

import android.content.Intent;
import com.csdev.ekrutes.data.model.BahasaUser;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.KelolaBahasaActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity;
import p0.t;
import p0.z.b.p;
import p0.z.c.j;

public final class i extends j implements p<BahasaUser, Integer, t> {
    public final /* synthetic */ ProfileBahasaActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(ProfileBahasaActivity profileBahasaActivity) {
        super(2);
        this.g = profileBahasaActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(BahasaUser bahasaUser, Integer num) {
        BahasaUser bahasaUser2 = bahasaUser;
        num.intValue();
        if (bahasaUser2 != null) {
            Intent intent = new Intent(this.g, KelolaBahasaActivity.class);
            intent.putExtra("bahasa", bahasaUser2);
            intent.putExtra("is_update", true);
            this.g.startActivity(intent);
            return t.a;
        }
        p0.z.c.i.f("data");
        throw null;
    }
}
