package n0.c0;

import java.util.Iterator;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class k extends j implements l<h<? extends T>, Iterator<? extends T>> {
    public static final k g = new k();

    public k() {
        super(1);
    }

    @Override // n0.z.b.l
    public Object i(Object obj) {
        h hVar = (h) obj;
        if (hVar != null) {
            return hVar.iterator();
        }
        i.f("it");
        throw null;
    }
}
