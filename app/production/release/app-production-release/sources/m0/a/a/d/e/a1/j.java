package m0.a.a.d.e.a1;

import android.content.Intent;
import com.csdev.ekrutes.data.model.Pengalaman;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class j extends n0.z.c.j implements p<Pengalaman, Integer, t> {
    public final /* synthetic */ ProfilePengalamanActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(ProfilePengalamanActivity profilePengalamanActivity) {
        super(2);
        this.g = profilePengalamanActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(Pengalaman pengalaman, Integer num) {
        Pengalaman pengalaman2 = pengalaman;
        num.intValue();
        if (pengalaman2 != null) {
            Intent intent = new Intent(this.g, KelolaPengalamanActivity.class);
            intent.putExtra("pengalaman", pengalaman2);
            intent.putExtra("is_update", true);
            this.g.startActivity(intent);
            return t.a;
        }
        i.f("data");
        throw null;
    }
}
