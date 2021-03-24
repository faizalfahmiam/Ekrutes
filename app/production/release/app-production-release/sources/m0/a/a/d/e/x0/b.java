package m0.a.a.d.e.x0;

import android.widget.Toast;
import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity;
import n0.z.c.i;
import s0.o.p;

public final class b<T> implements p<String> {
    public final /* synthetic */ ProfileInformasiPribadiActivity a;

    public b(ProfileInformasiPribadiActivity profileInformasiPribadiActivity) {
        this.a = profileInformasiPribadiActivity;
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
