package o0.a.a.d.f.z0;

import android.widget.Toast;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.ProfilePendidikanActivity;
import p0.z.c.i;
import u0.o.p;

public final class f<T> implements p<String> {
    public final /* synthetic */ ProfilePendidikanActivity a;

    public f(ProfilePendidikanActivity profilePendidikanActivity) {
        this.a = profilePendidikanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(String str) {
        String str2 = str;
        i.b(str2, "it");
        if (str2.length() > 0) {
            Toast.makeText(this.a, str2, 0).show();
        }
    }
}
