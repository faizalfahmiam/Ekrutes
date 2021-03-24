package p0.a.a.a.u0.b.a1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p0.a.a.a.u0.f.b;
import p0.z.c.i;

public final class l implements h {
    public final h f;
    public final boolean g = false;
    public final p0.z.b.l<b, Boolean> h;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: p0.z.b.l<? super p0.a.a.a.u0.f.b, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public l(h hVar, p0.z.b.l<? super b, Boolean> lVar) {
        this.f = hVar;
        this.h = lVar;
    }

    public final boolean f(c cVar) {
        b f2 = cVar.f();
        return f2 != null && this.h.i(f2).booleanValue();
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public boolean isEmpty() {
        boolean z;
        h hVar = this.f;
        if (!(hVar instanceof Collection) || !((Collection) hVar).isEmpty()) {
            Iterator it = hVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (f((c) it.next())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z = false;
        return this.g ? !z : z;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        h hVar = this.f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hVar) {
            if (f((c) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public c k(b bVar) {
        if (bVar == null) {
            i.f("fqName");
            throw null;
        } else if (this.h.i(bVar).booleanValue()) {
            return this.f.k(bVar);
        } else {
            return null;
        }
    }

    @Override // p0.a.a.a.u0.b.a1.h
    public boolean q(b bVar) {
        if (bVar == null) {
            i.f("fqName");
            throw null;
        } else if (this.h.i(bVar).booleanValue()) {
            return this.f.q(bVar);
        } else {
            return false;
        }
    }
}
