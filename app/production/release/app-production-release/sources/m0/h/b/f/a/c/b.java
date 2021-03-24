package m0.h.b.f.a.c;

import android.content.Context;
import android.os.Bundle;
import java.util.Objects;
import m0.h.a.b.e.e.h;
import m0.h.b.a;
import m0.h.b.c;
import m0.h.b.g.e;
import m0.h.b.g.f;
import m0.h.b.k.d;

public final /* synthetic */ class b implements f {
    public static final f a = new b();

    @Override // m0.h.b.g.f
    public final Object a(e eVar) {
        c cVar = (c) eVar.a(c.class);
        Context context = (Context) eVar.a(Context.class);
        d dVar = (d) eVar.a(d.class);
        Objects.requireNonNull(cVar, "null reference");
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(dVar, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (m0.h.b.f.a.b.c == null) {
            synchronized (m0.h.b.f.a.b.class) {
                if (m0.h.b.f.a.b.c == null) {
                    Bundle bundle = new Bundle(1);
                    if (cVar.g()) {
                        dVar.b(a.class, m0.h.b.f.a.d.a, m0.h.b.f.a.e.a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", cVar.f());
                    }
                    m0.h.b.f.a.b.c = new m0.h.b.f.a.b(h.a(context, null, null, null, bundle).d);
                }
            }
        }
        return m0.h.b.f.a.b.c;
    }
}
