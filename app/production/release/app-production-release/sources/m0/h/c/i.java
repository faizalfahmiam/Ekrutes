package m0.h.c;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import m0.h.c.a0.g;
import m0.h.c.a0.o;
import m0.h.c.a0.z.b;
import m0.h.c.a0.z.d;
import m0.h.c.a0.z.h;
import m0.h.c.a0.z.j;
import m0.h.c.a0.z.k;
import m0.h.c.a0.z.l;
import m0.h.c.a0.z.p;
import m0.h.c.a0.z.q;
import m0.h.c.c0.c;

public final class i {
    public static final m0.h.c.b0.a<?> i = new m0.h.c.b0.a<>(Object.class);
    public final ThreadLocal<Map<m0.h.c.b0.a<?>, a<?>>> a = new ThreadLocal<>();
    public final Map<m0.h.c.b0.a<?>, x<?>> b = new ConcurrentHashMap();
    public final g c;
    public final d d;
    public final List<y> e;
    public final Map<Type, j<?>> f;
    public final List<y> g;
    public final List<y> h;

    public static class a<T> extends x<T> {
        public x<T> a;

        @Override // m0.h.c.x
        public T a(m0.h.c.c0.a aVar) {
            x<T> xVar = this.a;
            if (xVar != null) {
                return xVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // m0.h.c.x
        public void b(c cVar, T t) {
            x<T> xVar = this.a;
            if (xVar != null) {
                xVar.b(cVar, t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public i() {
        o oVar = o.h;
        c cVar = c.IDENTITY;
        Map<Type, j<?>> emptyMap = Collections.emptyMap();
        List<y> emptyList = Collections.emptyList();
        List<y> emptyList2 = Collections.emptyList();
        List emptyList3 = Collections.emptyList();
        this.f = emptyMap;
        g gVar = new g(emptyMap);
        this.c = gVar;
        this.g = emptyList;
        this.h = emptyList2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(m0.h.c.a0.z.o.Y);
        arrayList.add(h.b);
        arrayList.add(oVar);
        arrayList.addAll(emptyList3);
        arrayList.add(m0.h.c.a0.z.o.D);
        arrayList.add(m0.h.c.a0.z.o.m);
        arrayList.add(m0.h.c.a0.z.o.g);
        arrayList.add(m0.h.c.a0.z.o.i);
        arrayList.add(m0.h.c.a0.z.o.k);
        x<Number> xVar = m0.h.c.a0.z.o.t;
        arrayList.add(new q(Long.TYPE, Long.class, xVar));
        arrayList.add(new q(Double.TYPE, Double.class, new e(this)));
        arrayList.add(new q(Float.TYPE, Float.class, new f(this)));
        arrayList.add(m0.h.c.a0.z.o.x);
        arrayList.add(m0.h.c.a0.z.o.o);
        arrayList.add(m0.h.c.a0.z.o.q);
        arrayList.add(new p(AtomicLong.class, new w(new g(xVar))));
        arrayList.add(new p(AtomicLongArray.class, new w(new h(xVar))));
        arrayList.add(m0.h.c.a0.z.o.s);
        arrayList.add(m0.h.c.a0.z.o.z);
        arrayList.add(m0.h.c.a0.z.o.F);
        arrayList.add(m0.h.c.a0.z.o.H);
        arrayList.add(new p(BigDecimal.class, m0.h.c.a0.z.o.B));
        arrayList.add(new p(BigInteger.class, m0.h.c.a0.z.o.C));
        arrayList.add(m0.h.c.a0.z.o.J);
        arrayList.add(m0.h.c.a0.z.o.L);
        arrayList.add(m0.h.c.a0.z.o.P);
        arrayList.add(m0.h.c.a0.z.o.R);
        arrayList.add(m0.h.c.a0.z.o.W);
        arrayList.add(m0.h.c.a0.z.o.N);
        arrayList.add(m0.h.c.a0.z.o.d);
        arrayList.add(m0.h.c.a0.z.c.b);
        arrayList.add(m0.h.c.a0.z.o.U);
        arrayList.add(l.b);
        arrayList.add(k.b);
        arrayList.add(m0.h.c.a0.z.o.S);
        arrayList.add(m0.h.c.a0.z.a.c);
        arrayList.add(m0.h.c.a0.z.o.b);
        arrayList.add(new b(gVar));
        arrayList.add(new m0.h.c.a0.z.g(gVar, false));
        d dVar = new d(gVar);
        this.d = dVar;
        arrayList.add(dVar);
        arrayList.add(m0.h.c.a0.z.o.Z);
        arrayList.add(new j(gVar, cVar, oVar, dVar));
        this.e = Collections.unmodifiableList(arrayList);
    }

    public static void a(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public <T> x<T> b(m0.h.c.b0.a<T> aVar) {
        x<T> xVar = (x<T>) this.b.get(aVar);
        if (xVar != null) {
            return xVar;
        }
        Map<m0.h.c.b0.a<?>, a<?>> map = this.a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.a.set(map);
            z = true;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            for (y yVar : this.e) {
                x<T> b2 = yVar.b(this, aVar);
                if (b2 != null) {
                    if (aVar3.a == null) {
                        aVar3.a = b2;
                        this.b.put(aVar, b2);
                        return b2;
                    }
                    throw new AssertionError();
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z) {
                this.a.remove();
            }
        }
    }

    public <T> x<T> c(y yVar, m0.h.c.b0.a<T> aVar) {
        if (!this.e.contains(yVar)) {
            yVar = this.d;
        }
        boolean z = false;
        for (y yVar2 : this.e) {
            if (z) {
                x<T> b2 = yVar2.b(this, aVar);
                if (b2 != null) {
                    return b2;
                }
            } else if (yVar2 == yVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public String toString() {
        return "{serializeNulls:" + false + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }
}
