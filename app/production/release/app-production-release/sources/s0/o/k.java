package s0.o;

import androidx.lifecycle.CompositeGeneratedAdaptersObserver;
import androidx.lifecycle.FullLifecycleObserverAdapter;
import androidx.lifecycle.ReflectiveGenericLifecycleObserver;
import androidx.lifecycle.SingleGeneratedAdapterObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import s0.c.a.b.b;
import s0.o.e;

public class k extends e {
    public s0.c.a.b.a<i, a> a = new s0.c.a.b.a<>();
    public e.b b;
    public final WeakReference<j> c;
    public int d = 0;
    public boolean e = false;
    public boolean f = false;
    public ArrayList<e.b> g = new ArrayList<>();

    public static class a {
        public e.b a;
        public h b;

        public a(i iVar, e.b bVar) {
            h hVar;
            Map<Class<?>, Integer> map = m.a;
            boolean z = iVar instanceof h;
            boolean z2 = iVar instanceof c;
            if (z && z2) {
                hVar = new FullLifecycleObserverAdapter((c) iVar, (h) iVar);
            } else if (z2) {
                hVar = new FullLifecycleObserverAdapter((c) iVar, null);
            } else if (z) {
                hVar = (h) iVar;
            } else {
                Class<?> cls = iVar.getClass();
                if (m.c(cls) == 2) {
                    List<Constructor<? extends d>> list = m.b.get(cls);
                    if (list.size() == 1) {
                        hVar = new SingleGeneratedAdapterObserver(m.a(list.get(0), iVar));
                    } else {
                        d[] dVarArr = new d[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            dVarArr[i] = m.a(list.get(i), iVar);
                        }
                        hVar = new CompositeGeneratedAdaptersObserver(dVarArr);
                    }
                } else {
                    hVar = new ReflectiveGenericLifecycleObserver(iVar);
                }
            }
            this.b = hVar;
            this.a = bVar;
        }

        public void a(j jVar, e.a aVar) {
            e.b c = k.c(aVar);
            this.a = k.e(this.a, c);
            this.b.d(jVar, aVar);
            this.a = c;
        }
    }

    public k(j jVar) {
        this.c = new WeakReference<>(jVar);
        this.b = e.b.INITIALIZED;
    }

    public static e.b c(e.a aVar) {
        int ordinal = aVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return e.b.RESUMED;
                }
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal == 5) {
                            return e.b.DESTROYED;
                        }
                        throw new IllegalArgumentException("Unexpected event value " + aVar);
                    }
                }
            }
            return e.b.STARTED;
        }
        return e.b.CREATED;
    }

    public static e.b e(e.b bVar, e.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    public static e.a i(e.b bVar) {
        int ordinal = bVar.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return e.a.ON_CREATE;
        }
        if (ordinal == 2) {
            return e.a.ON_START;
        }
        if (ordinal == 3) {
            return e.a.ON_RESUME;
        }
        if (ordinal != 4) {
            throw new IllegalArgumentException("Unexpected state value " + bVar);
        }
        throw new IllegalArgumentException();
    }

    @Override // s0.o.e
    public void a(i iVar) {
        j jVar;
        e.b bVar = this.b;
        e.b bVar2 = e.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = e.b.INITIALIZED;
        }
        a aVar = new a(iVar, bVar2);
        if (this.a.i(iVar, aVar) == null && (jVar = this.c.get()) != null) {
            boolean z = this.d != 0 || this.e;
            e.b b2 = b(iVar);
            this.d++;
            while (aVar.a.compareTo((Enum) b2) < 0 && this.a.j.containsKey(iVar)) {
                this.g.add(aVar.a);
                aVar.a(jVar, i(aVar.a));
                g();
                b2 = b(iVar);
            }
            if (!z) {
                h();
            }
            this.d--;
        }
    }

    public final e.b b(i iVar) {
        s0.c.a.b.a<i, a> aVar = this.a;
        e.b bVar = null;
        b.c<K, V> cVar = aVar.j.containsKey(iVar) ? aVar.j.get(iVar).i : null;
        e.b bVar2 = cVar != null ? cVar.g.a : null;
        if (!this.g.isEmpty()) {
            ArrayList<e.b> arrayList = this.g;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return e(e(this.b, bVar2), bVar);
    }

    public void d(e.a aVar) {
        f(c(aVar));
    }

    public final void f(e.b bVar) {
        if (this.b != bVar) {
            this.b = bVar;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            h();
            this.e = false;
        }
    }

    public final void g() {
        ArrayList<e.b> arrayList = this.g;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: s0.c.a.b.a<s0.o.i, s0.o.k$a> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: s0.c.a.b.a<s0.o.i, s0.o.k$a> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        e.a aVar;
        e.b bVar;
        j jVar = this.c.get();
        if (jVar != null) {
            while (true) {
                s0.c.a.b.a<i, a> aVar2 = this.a;
                boolean z = aVar2.i == 0 || (aVar2.f.g.a == (bVar = aVar2.g.g.a) && this.b == bVar);
                this.f = false;
                if (!z) {
                    if (this.b.compareTo((Enum) aVar2.f.g.a) < 0) {
                        s0.c.a.b.a<i, a> aVar3 = this.a;
                        b.C0208b bVar2 = new b.C0208b(aVar3.g, aVar3.f);
                        aVar3.h.put(bVar2, Boolean.FALSE);
                        while (bVar2.hasNext() && !this.f) {
                            Map.Entry entry = (Map.Entry) bVar2.next();
                            a aVar4 = (a) entry.getValue();
                            while (aVar4.a.compareTo((Enum) this.b) > 0 && !this.f && this.a.contains(entry.getKey())) {
                                e.b bVar3 = aVar4.a;
                                int ordinal = bVar3.ordinal();
                                if (ordinal == 0) {
                                    throw new IllegalArgumentException();
                                } else if (ordinal != 1) {
                                    if (ordinal == 2) {
                                        aVar = e.a.ON_DESTROY;
                                    } else if (ordinal == 3) {
                                        aVar = e.a.ON_STOP;
                                    } else if (ordinal == 4) {
                                        aVar = e.a.ON_PAUSE;
                                    } else {
                                        throw new IllegalArgumentException("Unexpected state value " + bVar3);
                                    }
                                    this.g.add(c(aVar));
                                    aVar4.a(jVar, aVar);
                                    g();
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                    b.c<K, V> cVar = this.a.g;
                    if (!this.f && cVar != null && this.b.compareTo((Enum) cVar.g.a) > 0) {
                        b<K, V>.d g2 = this.a.g();
                        while (g2.hasNext() && !this.f) {
                            Map.Entry entry2 = (Map.Entry) g2.next();
                            a aVar5 = (a) entry2.getValue();
                            while (aVar5.a.compareTo((Enum) this.b) < 0 && !this.f && this.a.contains(entry2.getKey())) {
                                this.g.add(aVar5.a);
                                aVar5.a(jVar, i(aVar5.a));
                                g();
                            }
                        }
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
    }
}
