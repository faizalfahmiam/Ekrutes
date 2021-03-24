package m0.a.a.d.e.y0;

import android.content.Intent;
import com.csdev.ekrutes.data.model.KeahlianUser;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.KelolaKeahlianActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.ProfileKeahlianActivity;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class h extends j implements p<KeahlianUser, Integer, t> {
    public final /* synthetic */ ProfileKeahlianActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(ProfileKeahlianActivity profileKeahlianActivity) {
        super(2);
        this.g = profileKeahlianActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(KeahlianUser keahlianUser, Integer num) {
        KeahlianUser keahlianUser2 = keahlianUser;
        num.intValue();
        if (keahlianUser2 != null) {
            Intent intent = new Intent(this.g, KelolaKeahlianActivity.class);
            intent.putExtra("keahlian", keahlianUser2);
            intent.putExtra("is_update", true);
            this.g.startActivity(intent);
            return t.a;
        }
        i.f("data");
        throw null;
    }
}
