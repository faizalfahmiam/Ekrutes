package o0.d.a.l.u;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import o0.d.a.d;
import o0.d.a.e;
import o0.d.a.f;
import o0.d.a.l.m;
import o0.d.a.l.o;
import o0.d.a.l.s;
import o0.d.a.l.u.d0.a;
import o0.d.a.l.u.i;
import o0.d.a.l.u.l;
import o0.d.a.l.v.n;
import o0.d.a.l.w.b;
import o0.d.a.l.w.h.f;
import o0.d.a.l.w.h.g;
import o0.d.a.o.a;
import o0.d.a.o.c;
import o0.d.a.o.e;

public final class h<Transcode> {
    public final List<n.a<?>> a = new ArrayList();
    public final List<m> b = new ArrayList();
    public d c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public i.d h;
    public o i;
    public Map<Class<?>, s<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public m n;
    public e o;
    public k p;
    public boolean q;
    public boolean r;

    public List<m> a() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List<n.a<?>> c2 = c();
            int size = c2.size();
            for (int i2 = 0; i2 < size; i2++) {
                n.a<?> aVar = c2.get(i2);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i3 = 0; i3 < aVar.b.size(); i3++) {
                    if (!this.b.contains(aVar.b.get(i3))) {
                        this.b.add(aVar.b.get(i3));
                    }
                }
            }
        }
        return this.b;
    }

    public a b() {
        return ((l.c) this.h).a();
    }

    public List<n.a<?>> c() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List f2 = this.c.b.f(this.d);
            int size = f2.size();
            for (int i2 = 0; i2 < size; i2++) {
                n.a<?> a2 = ((n) f2.get(i2)).a(this.d, this.e, this.f, this.i);
                if (a2 != null) {
                    this.a.add(a2);
                }
            }
        }
        return this.a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: java.lang.Class<Data> */
    /* JADX WARN: Multi-variable type inference failed */
    public <Data> u<Data, ?, Transcode> d(Class<Data> cls) {
        u<Data, ?, Transcode> uVar;
        ArrayList arrayList;
        o0.d.a.l.w.h.e eVar;
        f fVar = this.c.b;
        Class<?> cls2 = this.g;
        Class cls3 = (Class<Transcode>) this.k;
        c cVar = fVar.i;
        o0.d.a.r.i andSet = cVar.b.getAndSet(null);
        if (andSet == null) {
            andSet = new o0.d.a.r.i();
        }
        andSet.a = cls;
        andSet.b = cls2;
        andSet.c = cls3;
        synchronized (cVar.a) {
            uVar = (u<Data, ?, Transcode>) cVar.a.getOrDefault(andSet, null);
        }
        cVar.b.set(andSet);
        Objects.requireNonNull(fVar.i);
        if (c.c.equals(uVar)) {
            return null;
        }
        if (uVar != null) {
            return uVar;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) fVar.c.b(cls, cls2)).iterator();
        while (it.hasNext()) {
            Class<?> cls4 = (Class) it.next();
            Iterator it2 = ((ArrayList) fVar.f.a(cls4, cls3)).iterator();
            while (true) {
                if (it2.hasNext()) {
                    Class<?> cls5 = (Class) it2.next();
                    o0.d.a.o.e eVar2 = fVar.c;
                    synchronized (eVar2) {
                        arrayList = new ArrayList();
                        for (String str : eVar2.a) {
                            List<e.a<?, ?>> list = eVar2.b.get(str);
                            if (list != null) {
                                for (e.a<?, ?> aVar : list) {
                                    if (aVar.a(cls, cls4)) {
                                        arrayList.add(aVar.c);
                                    }
                                }
                            }
                        }
                    }
                    o0.d.a.l.w.h.f fVar2 = fVar.f;
                    synchronized (fVar2) {
                        if (cls5.isAssignableFrom(cls4)) {
                            eVar = g.a;
                        } else {
                            for (f.a<?, ?> aVar2 : fVar2.a) {
                                if (aVar2.a(cls4, cls5)) {
                                    eVar = aVar2.c;
                                }
                            }
                            throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                        }
                    }
                    arrayList2.add(new j(cls, cls4, cls5, arrayList, eVar, fVar.j));
                }
            }
        }
        u<Data, ?, Transcode> uVar2 = arrayList2.isEmpty() ? null : new u<>(cls, cls2, cls3, arrayList2, fVar.j);
        c cVar2 = fVar.i;
        synchronized (cVar2.a) {
            cVar2.a.put(new o0.d.a.r.i(cls, cls2, cls3), uVar2 != null ? uVar2 : c.c);
        }
        return uVar2;
    }

    public <X> o0.d.a.l.d<X> e(X x) {
        Object obj;
        o0.d.a.o.a aVar = this.c.b.b;
        Class<?> cls = x.getClass();
        synchronized (aVar) {
            Iterator<a.C0058a<?>> it = aVar.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = (o0.d.a.l.d<X>) null;
                    break;
                }
                a.C0058a<?> next = it.next();
                if (next.a.isAssignableFrom(cls)) {
                    obj = (o0.d.a.l.d<T>) next.b;
                    break;
                }
            }
        }
        if (obj != null) {
            return (o0.d.a.l.d<X>) obj;
        }
        throw new f.e(x.getClass());
    }

    public <Z> s<Z> f(Class<Z> cls) {
        s<Z> sVar = (s<Z>) this.j.get(cls);
        if (sVar == null) {
            Iterator<Map.Entry<Class<?>, s<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, s<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    sVar = (s<Z>) next.getValue();
                    break;
                }
            }
        }
        if (sVar != null) {
            return sVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return (b) b.b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Class<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean g(Class<?> cls) {
        return d(cls) != null;
    }
}
