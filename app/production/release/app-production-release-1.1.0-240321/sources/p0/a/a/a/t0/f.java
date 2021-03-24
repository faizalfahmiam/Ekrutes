package p0.a.a.a.t0;

import java.util.Map;
import p0.z.b.a;
import p0.z.c.i;
import p0.z.c.j;

public final class f extends j implements a<String> {
    public final /* synthetic */ Class g;
    public final /* synthetic */ Map h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(Class cls, Map map) {
        super(0);
        this.g = cls;
        this.h = map;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public String invoke() {
        StringBuilder q = o0.b.a.a.a.q('@');
        q.append(this.g.getCanonicalName());
        p0.v.f.v(this.h.entrySet(), q, ", ", "(", ")", 0, null, e.g, 48);
        String sb = q.toString();
        i.b(sb, "StringBuilder().apply(builderAction).toString()");
        return sb;
    }
}
