package o0.a.a.d.p;

import android.widget.Toast;
import com.csdev.ekrutes.industriui.profiletalent.ProfileTalentFragment;
import p0.z.c.i;
import u0.o.p;

public final class g<T> implements p<String> {
    public final /* synthetic */ ProfileTalentFragment a;

    public g(ProfileTalentFragment profileTalentFragment) {
        this.a = profileTalentFragment;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(String str) {
        String str2 = str;
        i.b(str2, "it");
        if (str2.length() > 0) {
            Toast.makeText(this.a.e(), str2, 0).show();
        }
    }
}
