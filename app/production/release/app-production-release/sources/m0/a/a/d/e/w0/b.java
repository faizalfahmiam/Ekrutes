package m0.a.a.d.e.w0;

import android.widget.Toast;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.KelolaLokasiActivity;
import n0.z.c.i;
import s0.o.p;

public final class b<T> implements p<String> {
    public final /* synthetic */ KelolaLokasiActivity a;

    public b(KelolaLokasiActivity kelolaLokasiActivity) {
        this.a = kelolaLokasiActivity;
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
