package o0.h.b.j.i;

import o0.h.b.j.c;
import o0.h.b.j.d;
import o0.h.b.j.e;
import o0.h.b.j.i.e;

public final /* synthetic */ class a implements d {
    public static final a a = new a();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // o0.h.b.j.b
    public void a(Object obj, e eVar) {
        e.a aVar = e.e;
        StringBuilder s = o0.b.a.a.a.s("Couldn't find encoder for type ");
        s.append(obj.getClass().getCanonicalName());
        throw new c(s.toString());
    }
}
