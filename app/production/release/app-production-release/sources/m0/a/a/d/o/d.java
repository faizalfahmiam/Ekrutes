package m0.a.a.d.o;

import android.widget.Toast;
import n0.z.c.i;
import s0.o.p;

public final class d<T> implements p<String> {
    public final /* synthetic */ b a;

    public d(b bVar) {
        this.a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(String str) {
        String str2 = str;
        i.b(str2, "it");
        if (str2.length() > 0) {
            Toast.makeText(this.a.h(), str2, 0).show();
        }
    }
}
