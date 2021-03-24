package o0.a.a.d.d;

import android.widget.Toast;
import com.csdev.ekrutes.App;
import p0.z.c.i;
import u0.o.p;

public final class c<T> implements p<String> {
    public static final c a = new c();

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
