package m0.d.a.l.u;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m0.b.a.a.a;
import m0.d.a.f;
import m0.d.a.l.m;
import m0.d.a.l.s;
import m0.d.a.l.t.d;
import m0.d.a.l.u.g;
import m0.d.a.l.v.n;
import m0.d.a.l.v.p;
import m0.d.a.r.i;

public class x implements g, d.a<Object> {
    public final g.a f;
    public final h<?> g;
    public int h;
    public int i = -1;
    public m j;
    public List<n<File, ?>> k;
    public int l;
    public volatile n.a<?> m;
    public File n;
    public y o;

    public x(h<?> hVar, g.a aVar) {
        this.g = hVar;
        this.f = aVar;
    }

    @Override // m0.d.a.l.u.g
    public boolean a() {
        List<Class<?>> orDefault;
        List<Class<?>> d;
        List<m> a = this.g.a();
        if (a.isEmpty()) {
            return false;
        }
        h<?> hVar = this.g;
        f fVar = hVar.c.b;
        Class<?> cls = hVar.d.getClass();
        Class<?> cls2 = hVar.g;
        Class cls3 = (Class<Transcode>) hVar.k;
        m0.d.a.o.d dVar = fVar.h;
        i andSet = dVar.a.getAndSet(null);
        if (andSet == null) {
            andSet = new i(cls, cls2, cls3);
        } else {
            andSet.a = cls;
            andSet.b = cls2;
            andSet.c = cls3;
        }
        synchronized (dVar.b) {
            orDefault = dVar.b.getOrDefault(andSet, null);
        }
        dVar.a.set(andSet);
        ArrayList arrayList = orDefault;
        if (orDefault == null) {
            ArrayList arrayList2 = new ArrayList();
            p pVar = fVar.a;
            synchronized (pVar) {
                d = pVar.a.d(cls);
            }
            Iterator it = ((ArrayList) d).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ArrayList) fVar.c.b((Class) it.next(), cls2)).iterator();
                while (it2.hasNext()) {
                    Class cls4 = (Class) it2.next();
                    if (!((ArrayList) fVar.f.a(cls4, cls3)).isEmpty() && !arrayList2.contains(cls4)) {
                        arrayList2.add(cls4);
                    }
                }
            }
            m0.d.a.o.d dVar2 = fVar.h;
            List<Class<?>> unmodifiableList = Collections.unmodifiableList(arrayList2);
            synchronized (dVar2.b) {
                dVar2.b.put(new i(cls, cls2, cls3), unmodifiableList);
            }
            arrayList = arrayList2;
        }
        if (!arrayList.isEmpty()) {
            while (true) {
                List<n<File, ?>> list = this.k;
                if (list != null) {
                    if (this.l < list.size()) {
                        this.m = null;
                        boolean z = false;
                        while (!z) {
                            if (!(this.l < this.k.size())) {
                                break;
                            }
                            List<n<File, ?>> list2 = this.k;
                            int i2 = this.l;
                            this.l = i2 + 1;
                            File file = this.n;
                            h<?> hVar2 = this.g;
                            this.m = list2.get(i2).a(file, hVar2.e, hVar2.f, hVar2.i);
                            if (this.m != null && this.g.g(this.m.c.a())) {
                                this.m.c.f(this.g.o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                }
                int i3 = this.i + 1;
                this.i = i3;
                if (i3 >= arrayList.size()) {
                    int i4 = this.h + 1;
                    this.h = i4;
                    if (i4 >= a.size()) {
                        return false;
                    }
                    this.i = 0;
                }
                m mVar = a.get(this.h);
                Class<?> cls5 = arrayList.get(this.i);
                s<Z> f2 = this.g.f(cls5);
                h<?> hVar3 = this.g;
                this.o = new y(hVar3.c.a, mVar, hVar3.n, hVar3.e, hVar3.f, f2, cls5, hVar3.i);
                File b = hVar3.b().b(this.o);
                this.n = b;
                if (b != null) {
                    this.j = mVar;
                    this.k = this.g.c.b.f(b);
                    this.l = 0;
                }
            }
        } else if (File.class.equals(this.g.k)) {
            return false;
        } else {
            StringBuilder s = a.s("Failed to find any load path from ");
            s.append(this.g.d.getClass());
            s.append(" to ");
            s.append(this.g.k);
            throw new IllegalStateException(s.toString());
        }
    }

    @Override // m0.d.a.l.t.d.a
    public void c(Exception exc) {
        this.f.j(this.o, exc, this.m.c, m0.d.a.l.a.RESOURCE_DISK_CACHE);
    }

    @Override // m0.d.a.l.u.g
    public void cancel() {
        n.a<?> aVar = this.m;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // m0.d.a.l.t.d.a
    public void d(Object obj) {
        this.f.l(this.j, obj, this.m.c, m0.d.a.l.a.RESOURCE_DISK_CACHE, this.o);
    }
}
