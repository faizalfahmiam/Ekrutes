package p0.c0;

import java.util.Iterator;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class k extends j implements l<h<? extends T>, Iterator<? extends T>> {
    public static final k g = new k();

    public k() {
        super(1);
    }

    @Override // p0.z.b.l
    public Object i(Object obj) {
        h hVar = (h) obj;
        if (hVar != null) {
            return hVar.iterator();
        }
        i.f("it");
        throw null;
    }
}
