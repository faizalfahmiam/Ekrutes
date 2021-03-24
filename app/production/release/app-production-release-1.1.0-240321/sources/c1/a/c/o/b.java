package c1.a.c.o;

import c1.a.c.i.f;
import c1.a.c.i.g;
import c1.a.c.k.c;
import c1.a.c.p.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p0.v.l;
import p0.z.c.i;

public final class b {
    public final HashMap<String, c1.a.c.p.b> a = new HashMap<>();
    public final HashMap<String, a> b = new HashMap<>();
    public a c;
    public final c1.a.c.a d;

    public b(c1.a.c.a aVar) {
        this.d = aVar;
    }

    public final void a() {
        String str;
        StringBuilder sb;
        c cVar;
        if (this.c == null) {
            c1.a.c.n.b bVar = c1.a.c.p.b.d;
            if (bVar == null) {
                i.f("qualifier");
                throw null;
            } else if (!this.b.containsKey("-Root-")) {
                c1.a.c.p.b bVar2 = this.a.get(bVar.getValue());
                if (bVar2 != null) {
                    a aVar = new a("-Root-", bVar2, this.d, null);
                    a aVar2 = this.c;
                    Collection<? extends a> c2 = aVar2 != null ? o0.k.a.a.c2(aVar2) : l.f;
                    a aVar3 = aVar.b;
                    HashSet<c1.a.c.h.a<?>> hashSet = aVar.f.c;
                    Objects.requireNonNull(aVar3);
                    if (hashSet != null) {
                        for (T t : hashSet) {
                            if (aVar3.b.b.e(c1.a.c.k.b.DEBUG)) {
                                if (aVar3.c.f.b) {
                                    cVar = aVar3.b.b;
                                    sb = new StringBuilder();
                                    str = "- ";
                                } else {
                                    cVar = aVar3.b.b;
                                    sb = new StringBuilder();
                                    sb.append(aVar3.c);
                                    str = " -> ";
                                }
                                sb.append(str);
                                sb.append((Object) t);
                                cVar.a(sb.toString());
                            }
                            aVar3.a(t, false);
                        }
                        aVar.a.addAll(c2);
                        this.b.put("-Root-", aVar);
                        this.c = aVar;
                        return;
                    }
                    i.f("definitions");
                    throw null;
                }
                StringBuilder s = o0.b.a.a.a.s("No Scope Definition found for qualifer '");
                s.append(bVar.getValue());
                s.append('\'');
                throw new f(s.toString());
            } else {
                throw new g("Scope with id '-Root-' is already created");
            }
        }
    }

    public final void b(c1.a.c.p.b bVar) {
        if (this.a.containsKey(bVar.a.getValue())) {
            c1.a.c.p.b bVar2 = this.a.get(bVar.a.getValue());
            if (bVar2 != null) {
                Iterator<T> it = bVar.c.iterator();
                while (it.hasNext()) {
                    c1.a.c.p.b.a(bVar2, it.next(), false, 2);
                }
            } else {
                throw new IllegalStateException(("Scope definition '" + bVar + "' not found in " + this.a).toString());
            }
        } else {
            HashMap<String, c1.a.c.p.b> hashMap = this.a;
            String value = bVar.a.getValue();
            c1.a.c.n.a aVar = bVar.a;
            boolean z = bVar.b;
            HashSet hashSet = new HashSet();
            c1.a.c.p.b bVar3 = new c1.a.c.p.b(aVar, z, hashSet);
            hashSet.addAll(bVar.c);
            hashMap.put(value, bVar3);
        }
        Collection<a> values = this.b.values();
        i.b(values, "_scopes.values");
        ArrayList arrayList = new ArrayList();
        for (T t : values) {
            if (i.a(t.f, bVar)) {
                arrayList.add(t);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a aVar2 = (a) it2.next();
            Objects.requireNonNull(aVar2);
            Iterator<T> it3 = bVar.c.iterator();
            while (true) {
                if (it3.hasNext()) {
                    T next = it3.next();
                    a aVar3 = aVar2.b;
                    if (next != null) {
                        aVar3.a(next, false);
                    } else {
                        i.f("definition");
                        throw null;
                    }
                }
            }
        }
    }

    public final void c(Iterable<c1.a.c.l.a> iterable) {
        for (c1.a.c.l.a aVar : iterable) {
            if (!aVar.b) {
                b(aVar.a);
                Iterator<T> it = aVar.c.iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
                aVar.b = true;
            } else {
                c cVar = this.d.b;
                cVar.c("module '" + aVar + "' already loaded!");
            }
        }
    }
}
