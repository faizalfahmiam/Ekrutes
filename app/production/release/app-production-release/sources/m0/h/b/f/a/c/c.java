package m0.h.b.f.a.c;

import android.os.Bundle;
import java.util.Set;
import m0.h.a.b.b.p.d;
import m0.h.a.b.f.b.d6;
import m0.h.a.b.f.b.z5;
import m0.h.b.h.a;

public final class c implements d6 {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // m0.h.a.b.f.b.d6
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (this.a.a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            Set<String> set = a.a;
            String A = d.A(str2, z5.b, z5.a);
            if (A != null) {
                str2 = A;
            }
            bundle2.putString("events", str2);
            ((a) this.a.b).a(2, bundle2);
        }
    }
}
