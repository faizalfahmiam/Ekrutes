package o0.h.b.f.a.c;

import android.content.Context;
import android.os.Bundle;
import java.util.Objects;
import o0.h.a.b.e.e.h;
import o0.h.b.a;
import o0.h.b.c;
import o0.h.b.g.e;
import o0.h.b.g.f;
import o0.h.b.k.d;

public final /* synthetic */ class b implements f {
    public static final f a = new b();

    @Override // o0.h.b.g.f
    public final Object a(e eVar) {
        c cVar = (c) eVar.a(c.class);
        Context context = (Context) eVar.a(Context.class);
        d dVar = (d) eVar.a(d.class);
        Objects.requireNonNull(cVar, "null reference");
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(dVar, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (o0.h.b.f.a.b.c == null) {
            synchronized (o0.h.b.f.a.b.class) {
                if (o0.h.b.f.a.b.c == null) {
                    Bundle bundle = new Bundle(1);
                    if (cVar.g()) {
                        dVar.b(a.class, o0.h.b.f.a.d.a, o0.h.b.f.a.e.a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", cVar.f());
                    }
                    o0.h.b.f.a.b.c = new o0.h.b.f.a.b(h.a(context, null, null, null, bundle).d);
                }
            }
        }
        return o0.h.b.f.a.b.c;
    }
}
