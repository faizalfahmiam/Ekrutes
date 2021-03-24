package a1.a.c.p;

import a1.a.c.n.a;
import java.util.HashSet;
import java.util.Iterator;
import n0.q;
import n0.z.c.i;

public final class b {
    public static final a1.a.c.n.b d = new a1.a.c.n.b("-Root-");
    public static final b e = null;
    public final a a;
    public final boolean b;
    public final HashSet<a1.a.c.h.a<?>> c;

    public b(a aVar, boolean z, HashSet<a1.a.c.h.a<?>> hashSet) {
        if (aVar == null) {
            i.f("qualifier");
            throw null;
        } else if (hashSet != null) {
            this.a = aVar;
            this.b = z;
            this.c = hashSet;
        } else {
            i.f("_definitions");
            throw null;
        }
    }

    public static void a(b bVar, a1.a.c.h.a aVar, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        T t = null;
        if (aVar != null) {
            if (bVar.c.contains(aVar)) {
                if (aVar.g.b || z) {
                    bVar.c.remove(aVar);
                } else {
                    Iterator<T> it = bVar.c.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        T next = it.next();
                        if (i.a(next, aVar)) {
                            t = next;
                            break;
                        }
                    }
                    throw new a1.a.c.i.b("Definition '" + aVar + "' try to override existing definition. Please use override option or check for definition '" + ((Object) t) + '\'');
                }
            }
            bVar.c.add(aVar);
            return;
        }
        i.f("beanDefinition");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!i.a(b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            b bVar = (b) obj;
            return !(i.a(this.a, bVar.a) ^ true) && this.b == bVar.b;
        }
        throw new q("null cannot be cast to non-null type org.koin.core.scope.ScopeDefinition");
    }

    public int hashCode() {
        return Boolean.valueOf(this.b).hashCode() + (this.a.hashCode() * 31);
    }
}
