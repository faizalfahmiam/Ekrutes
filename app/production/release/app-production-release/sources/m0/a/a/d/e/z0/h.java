package m0.a.a.d.e.z0;

import android.content.Intent;
import com.csdev.ekrutes.data.model.Pendidikan;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.KelolaPendidikanActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.ProfilePendidikanActivity;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class h extends j implements p<Pendidikan, Integer, t> {
    public final /* synthetic */ ProfilePendidikanActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(ProfilePendidikanActivity profilePendidikanActivity) {
        super(2);
        this.g = profilePendidikanActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(Pendidikan pendidikan, Integer num) {
        Pendidikan pendidikan2 = pendidikan;
        num.intValue();
        if (pendidikan2 != null) {
            Intent intent = new Intent(this.g, KelolaPendidikanActivity.class);
            intent.putExtra("pendidikan", pendidikan2);
            intent.putExtra("is_update", true);
            this.g.startActivity(intent);
            return t.a;
        }
        i.f("pendidikan");
        throw null;
    }
}
