package m0.a.a.d.e.a1;

import android.widget.Toast;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity;
import n0.z.c.i;
import s0.o.p;

public final class h<T> implements p<String> {
    public final /* synthetic */ ProfilePengalamanActivity a;

    public h(ProfilePengalamanActivity profilePengalamanActivity) {
        this.a = profilePengalamanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(String str) {
        String str2 = str;
        i.b(str2, "it");
        if (str2.length() > 0) {
            Toast.makeText(this.a, str2, 0).show();
        }
    }
}
