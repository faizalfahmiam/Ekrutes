package o0.a.a.d.j;

import android.widget.Toast;
import com.csdev.ekrutes.industriui.lamarantalent.LamaranTalentFragment;
import p0.z.c.i;
import u0.o.p;

public final class h<T> implements p<String> {
    public final /* synthetic */ LamaranTalentFragment a;

    public h(LamaranTalentFragment lamaranTalentFragment) {
        this.a = lamaranTalentFragment;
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
