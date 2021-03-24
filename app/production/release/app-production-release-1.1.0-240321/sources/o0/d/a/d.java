package o0.d.a;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;
import o0.d.a.b;
import o0.d.a.l.u.c0.b;
import o0.d.a.l.u.l;
import o0.d.a.p.e;
import o0.d.a.p.h.f;

public class d extends ContextWrapper {
    public static final i<?, ?> k = new a();
    public final b a;
    public final f b;
    public final f c;
    public final b.a d;
    public final List<o0.d.a.p.d<Object>> e;
    public final Map<Class<?>, i<?, ?>> f;
    public final l g;
    public final boolean h;
    public final int i;
    public e j;

    public d(Context context, o0.d.a.l.u.c0.b bVar, f fVar, f fVar2, b.a aVar, Map<Class<?>, i<?, ?>> map, List<o0.d.a.p.d<Object>> list, l lVar, boolean z, int i2) {
        super(context.getApplicationContext());
        this.a = bVar;
        this.b = fVar;
        this.c = fVar2;
        this.d = aVar;
        this.e = list;
        this.f = map;
        this.g = lVar;
        this.h = z;
        this.i = i2;
    }
}
