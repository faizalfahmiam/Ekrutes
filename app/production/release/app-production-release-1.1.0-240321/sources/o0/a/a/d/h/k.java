package o0.a.a.d.h;

import android.widget.Toast;
import p0.z.c.i;
import u0.o.p;

public final class k<T> implements p<String> {
    public final /* synthetic */ c a;

    public k(c cVar) {
        this.a = cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(String str) {
        String str2 = str;
        i.b(str2, "it");
        if (str2.length() > 0) {
            Toast.makeText(this.a.h(), str2, 0).show();
        }
    }
}
