package m0.d.a;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m0.d.a.l.q;
import m0.d.a.l.r;
import m0.d.a.l.t.e;
import m0.d.a.l.v.n;
import m0.d.a.l.v.o;
import m0.d.a.l.v.p;
import m0.d.a.l.v.r;
import m0.d.a.l.w.h.f;
import m0.d.a.o.a;
import m0.d.a.o.e;
import m0.d.a.o.f;
import m0.d.a.r.k.a;

public class f {
    public final p a;
    public final m0.d.a.o.a b;
    public final m0.d.a.o.e c;
    public final m0.d.a.o.f d;
    public final m0.d.a.l.t.f e;
    public final m0.d.a.l.w.h.f f;
    public final m0.d.a.o.b g;
    public final m0.d.a.o.d h = new m0.d.a.o.d();
    public final m0.d.a.o.c i = new m0.d.a.o.c();
    public final s0.h.i.c<List<Throwable>> j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public c(java.lang.Object r2) {
            /*
                r1 = this;
                java.lang.String r0 = "Failed to find any ModelLoaders registered for model class: "
                java.lang.StringBuilder r0 = m0.b.a.a.a.s(r0)
                java.lang.Class r2 = r2.getClass()
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: m0.d.a.f.c.<init>(java.lang.Object):void");
        }

        public <M> c(M m, List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + ((Object) m));
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public f() {
        a.c cVar = new a.c(new s0.h.i.e(20), new m0.d.a.r.k.b(), new m0.d.a.r.k.c());
        this.j = cVar;
        this.a = new p(cVar);
        this.b = new m0.d.a.o.a();
        m0.d.a.o.e eVar = new m0.d.a.o.e();
        this.c = eVar;
        this.d = new m0.d.a.o.f();
        this.e = new m0.d.a.l.t.f();
        this.f = new m0.d.a.l.w.h.f();
        this.g = new m0.d.a.o.b();
        List asList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.addAll(asList);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        synchronized (eVar) {
            ArrayList arrayList2 = new ArrayList(eVar.a);
            eVar.a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.a.add((String) it.next());
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!arrayList.contains(str)) {
                    eVar.a.add(str);
                }
            }
        }
    }

    public <Data> f a(Class<Data> cls, m0.d.a.l.d<Data> dVar) {
        m0.d.a.o.a aVar = this.b;
        synchronized (aVar) {
            aVar.a.add(new a.C0044a<>(cls, dVar));
        }
        return this;
    }

    public <TResource> f b(Class<TResource> cls, r<TResource> rVar) {
        m0.d.a.o.f fVar = this.d;
        synchronized (fVar) {
            fVar.a.add(new f.a<>(cls, rVar));
        }
        return this;
    }

    public <Model, Data> f c(Class<Model> cls, Class<Data> cls2, o<Model, Data> oVar) {
        p pVar = this.a;
        synchronized (pVar) {
            m0.d.a.l.v.r rVar = pVar.a;
            synchronized (rVar) {
                r.b<?, ?> bVar = new r.b<>(cls, cls2, oVar);
                List<r.b<?, ?>> list = rVar.a;
                list.add(list.size(), bVar);
            }
            pVar.b.a.clear();
        }
        return this;
    }

    public <Data, TResource> f d(String str, Class<Data> cls, Class<TResource> cls2, q<Data, TResource> qVar) {
        m0.d.a.o.e eVar = this.c;
        synchronized (eVar) {
            eVar.a(str).add(new e.a<>(cls, cls2, qVar));
        }
        return this;
    }

    public List<ImageHeaderParser> e() {
        List<ImageHeaderParser> list;
        m0.d.a.o.b bVar = this.g;
        synchronized (bVar) {
            list = bVar.a;
        }
        if (!list.isEmpty()) {
            return list;
        }
        throw new b();
    }

    public <Model> List<n<Model, ?>> f(Model model) {
        List<n<Model, ?>> list;
        p pVar = this.a;
        Objects.requireNonNull(pVar);
        Class<?> cls = model.getClass();
        synchronized (pVar) {
            p.a.C0038a<?> aVar = pVar.b.a.get(cls);
            list = aVar == null ? null : aVar.a;
            if (list == null) {
                list = Collections.unmodifiableList(pVar.a.c(cls));
                if (pVar.b.a.put(cls, new p.a.C0038a<>(list)) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            List<n<Model, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i2 = 0; i2 < size; i2++) {
                n<Model, ?> nVar = list.get(i2);
                if (nVar.b(model)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i2);
                        z = false;
                    }
                    emptyList.add(nVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new c(model, list);
        }
        throw new c(model);
    }

    public f g(e.a<?> aVar) {
        m0.d.a.l.t.f fVar = this.e;
        synchronized (fVar) {
            fVar.a.put(aVar.a(), aVar);
        }
        return this;
    }

    public <TResource, Transcode> f h(Class<TResource> cls, Class<Transcode> cls2, m0.d.a.l.w.h.e<TResource, Transcode> eVar) {
        m0.d.a.l.w.h.f fVar = this.f;
        synchronized (fVar) {
            fVar.a.add(new f.a<>(cls, cls2, eVar));
        }
        return this;
    }
}
