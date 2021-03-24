package m0.a.a.d.e.a1;

import android.widget.Toast;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import n0.z.c.i;
import s0.o.p;

public final class d<T> implements p<String> {
    public final /* synthetic */ KelolaPengalamanActivity a;

    public d(KelolaPengalamanActivity kelolaPengalamanActivity) {
        this.a = kelolaPengalamanActivity;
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
