package o0.h.b.h;

import android.os.Bundle;
import o0.h.b.f.a.a;
import o0.h.b.h.e.i.b;

public class a implements a.b {
    public b a;
    public b b;

    public void a(int i, Bundle bundle) {
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        bVar.b("Received Analytics message: " + i + " " + bundle);
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            b bVar2 = "clx".equals(bundle2.getString("_o")) ? this.a : this.b;
            if (bVar2 != null) {
                bVar2.b(string, bundle2);
            }
        }
    }
}
