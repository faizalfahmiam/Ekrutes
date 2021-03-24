package m0.d.a.m;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import m0.d.a.p.h.h;
import m0.d.a.r.j;

public final class p implements i {
    public final Set<h<?>> f = Collections.newSetFromMap(new WeakHashMap());

    @Override // m0.d.a.m.i
    public void d() {
        Iterator it = ((ArrayList) j.e(this.f)).iterator();
        while (it.hasNext()) {
            ((h) it.next()).d();
        }
    }

    @Override // m0.d.a.m.i
    public void i() {
        Iterator it = ((ArrayList) j.e(this.f)).iterator();
        while (it.hasNext()) {
            ((h) it.next()).i();
        }
    }

    @Override // m0.d.a.m.i
    public void k() {
        Iterator it = ((ArrayList) j.e(this.f)).iterator();
        while (it.hasNext()) {
            ((h) it.next()).k();
        }
    }
}
