package o0.d.a.l.v;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import o0.d.a.f;
import o0.d.a.l.o;
import o0.d.a.l.v.n;

public class r {
    public static final c e = new c();
    public static final n<Object, Object> f = new a();
    public final List<b<?, ?>> a = new ArrayList();
    public final c b;
    public final Set<b<?, ?>> c = new HashSet();
    public final u0.h.i.c<List<Throwable>> d;

    public static class a implements n<Object, Object> {
        @Override // o0.d.a.l.v.n
        public n.a<Object> a(Object obj, int i, int i2, o oVar) {
            return null;
        }

        @Override // o0.d.a.l.v.n
        public boolean b(Object obj) {
            return false;
        }
    }

    public static class b<Model, Data> {
        public final Class<Model> a;
        public final Class<Data> b;
        public final o<? extends Model, ? extends Data> c;

        public b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
            this.a = cls;
            this.b = cls2;
            this.c = oVar;
        }
    }

    public static class c {
    }

    public r(u0.h.i.c<List<Throwable>> cVar) {
        c cVar2 = e;
        this.d = cVar;
        this.b = cVar2;
    }

    /* JADX DEBUG: Type inference failed for r2v2. Raw type applied. Possible types: o0.d.a.l.v.n<? extends Model, ? extends Data>, java.lang.Object, o0.d.a.l.v.n<Model, Data> */
    public final <Model, Data> n<Model, Data> a(b<?, ?> bVar) {
        n nVar = (n<? extends Model, ? extends Data>) bVar.c.b(this);
        Objects.requireNonNull(nVar, "Argument must not be null");
        return nVar;
    }

    public synchronized <Model, Data> n<Model, Data> b(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.a) {
                if (this.c.contains(bVar)) {
                    z = true;
                } else if (bVar.a.isAssignableFrom(cls) && bVar.b.isAssignableFrom(cls2)) {
                    this.c.add(bVar);
                    arrayList.add(a(bVar));
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.b;
                u0.h.i.c<List<Throwable>> cVar2 = this.d;
                Objects.requireNonNull(cVar);
                return new q(arrayList, cVar2);
            } else if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            } else if (z) {
                return (n<Model, Data>) f;
            } else {
                throw new f.c((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    public synchronized <Model> List<n<Model, ?>> c(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.a) {
                if (!this.c.contains(bVar)) {
                    if (bVar.a.isAssignableFrom(cls)) {
                        this.c.add(bVar);
                        n<? extends Model, ? extends Data> b2 = bVar.c.b(this);
                        Objects.requireNonNull(b2, "Argument must not be null");
                        arrayList.add(b2);
                        this.c.remove(bVar);
                    }
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized List<Class<?>> d(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.a) {
            if (!arrayList.contains(bVar.b) && bVar.a.isAssignableFrom(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }
}
