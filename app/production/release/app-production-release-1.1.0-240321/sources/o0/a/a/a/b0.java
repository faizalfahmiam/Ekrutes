package o0.a.a.a;

import c1.a.c.p.a;
import com.csdev.ekrutes.industriui.lamarantalent.LamaranViewModel;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;

public final class b0 extends j implements p<a, c1.a.c.m.a, LamaranViewModel> {
    public static final b0 g = new b0();

    public b0() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public LamaranViewModel h(a aVar, c1.a.c.m.a aVar2) {
        a aVar3 = aVar;
        c1.a.c.m.a aVar4 = aVar2;
        if (aVar3 == null) {
            i.f("$receiver");
            throw null;
        } else if (aVar4 != null) {
            return new LamaranViewModel((o0.a.a.b.d.a) aVar3.a(u.a(o0.a.a.b.d.a.class), null, null));
        } else {
            i.f("it");
            throw null;
        }
    }
}
