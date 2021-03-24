package m0.a.a.d.g;

import android.widget.Toast;
import n0.z.c.i;
import s0.o.p;

public final class g<T> implements p<String> {
    public final /* synthetic */ a a;

    public g(a aVar) {
        this.a = aVar;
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
