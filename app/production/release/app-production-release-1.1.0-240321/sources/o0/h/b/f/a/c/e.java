package o0.h.b.f.a.c;

import android.os.Bundle;
import o0.h.a.b.f.b.d6;
import o0.h.b.h.a;

public final class e implements d6 {
    public final /* synthetic */ f a;

    public e(f fVar) {
        this.a = fVar;
    }

    @Override // o0.h.a.b.f.b.d6
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (str != null && !str.equals("crash") && (!a.a.contains(str2))) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j);
            bundle2.putBundle("params", bundle);
            ((a) this.a.a).a(3, bundle2);
        }
    }
}
