package o0.a.a.d.i;

import android.widget.Toast;
import com.csdev.ekrutes.App;
import p0.z.c.i;
import u0.o.p;

public final class g<T> implements p<String> {
    public static final g a = new g();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(String str) {
        String str2 = str;
        i.b(str2, "it");
        if (str2.length() > 0) {
            Toast.makeText(App.f, str2, 0).show();
        }
    }
}
