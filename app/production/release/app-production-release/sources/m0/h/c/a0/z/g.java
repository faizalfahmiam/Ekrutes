package m0.h.c.a0.z;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import m0.h.c.a0.q;
import m0.h.c.a0.t;
import m0.h.c.c0.a;
import m0.h.c.c0.b;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.k;
import m0.h.c.n;
import m0.h.c.o;
import m0.h.c.p;
import m0.h.c.s;
import m0.h.c.v;
import m0.h.c.x;
import m0.h.c.y;

public final class g implements y {
    public final m0.h.c.a0.g f;
    public final boolean g;

    public final class a<K, V> extends x<Map<K, V>> {
        public final x<K> a;
        public final x<V> b;
        public final t<? extends Map<K, V>> c;

        public a(i iVar, Type type, x<K> xVar, Type type2, x<V> xVar2, t<? extends Map<K, V>> tVar) {
            this.a = new n(iVar, xVar, type);
            this.b = new n(iVar, xVar2, type2);
            this.c = tVar;
        }

        @Override // m0.h.c.x
        public Object a(m0.h.c.c0.a aVar) {
            int i;
            b g0 = aVar.g0();
            if (g0 == b.NULL) {
                aVar.c0();
                return null;
            }
            Map map = (Map) this.c.a();
            if (g0 == b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.N()) {
                    aVar.a();
                    K a2 = this.a.a(aVar);
                    if (map.put(a2, this.b.a(aVar)) == null) {
                        aVar.i();
                    } else {
                        throw new v("duplicate key: " + ((Object) a2));
                    }
                }
                aVar.i();
            } else {
                aVar.f();
                while (aVar.N()) {
                    Objects.requireNonNull((a.C0096a) q.a);
                    if (aVar instanceof e) {
                        e eVar = (e) aVar;
                        eVar.n0(b.NAME);
                        Map.Entry entry = (Map.Entry) ((Iterator) eVar.o0()).next();
                        eVar.q0(entry.getValue());
                        eVar.q0(new s((String) entry.getKey()));
                    } else {
                        int i2 = aVar.m;
                        if (i2 == 0) {
                            i2 = aVar.h();
                        }
                        if (i2 == 13) {
                            i = 9;
                        } else if (i2 == 12) {
                            i = 8;
                        } else if (i2 == 14) {
                            i = 10;
                        } else {
                            StringBuilder s = m0.b.a.a.a.s("Expected a name but was ");
                            s.append(aVar.g0());
                            s.append(aVar.V());
                            throw new IllegalStateException(s.toString());
                        }
                        aVar.m = i;
                    }
                    K a3 = this.a.a(aVar);
                    if (map.put(a3, this.b.a(aVar)) != null) {
                        throw new v("duplicate key: " + ((Object) a3));
                    }
                }
                aVar.l();
            }
            return map;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: m0.h.c.x<V> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v16, resolved type: m0.h.c.x<V> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // m0.h.c.x
        public void b(c cVar, Object obj) {
            String str;
            Map map = (Map) obj;
            if (map == null) {
                cVar.N();
                return;
            }
            if (!g.this.g) {
                cVar.g();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.u(String.valueOf(entry.getKey()));
                    this.b.b(cVar, entry.getValue());
                }
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    x<K> xVar = this.a;
                    K key = entry2.getKey();
                    Objects.requireNonNull(xVar);
                    try {
                        f fVar = new f();
                        xVar.b(fVar, key);
                        if (fVar.p.isEmpty()) {
                            n nVar = fVar.r;
                            arrayList.add(nVar);
                            arrayList2.add(entry2.getValue());
                            Objects.requireNonNull(nVar);
                            z |= (nVar instanceof k) || (nVar instanceof m0.h.c.q);
                        } else {
                            throw new IllegalStateException("Expected one JSON element but was " + fVar.p);
                        }
                    } catch (IOException e) {
                        throw new o(e);
                    }
                }
                if (z) {
                    cVar.f();
                    int size = arrayList.size();
                    while (i < size) {
                        cVar.f();
                        o.X.b(cVar, (n) arrayList.get(i));
                        this.b.b(cVar, arrayList2.get(i));
                        cVar.i();
                        i++;
                    }
                    cVar.i();
                    return;
                }
                cVar.g();
                int size2 = arrayList.size();
                while (i < size2) {
                    n nVar2 = (n) arrayList.get(i);
                    Objects.requireNonNull(nVar2);
                    if (nVar2 instanceof s) {
                        s f = nVar2.f();
                        Object obj2 = f.a;
                        if (obj2 instanceof Number) {
                            str = String.valueOf(f.h());
                        } else if (obj2 instanceof Boolean) {
                            str = Boolean.toString(f.g());
                        } else if (obj2 instanceof String) {
                            str = f.i();
                        } else {
                            throw new AssertionError();
                        }
                    } else if (nVar2 instanceof p) {
                        str = "null";
                    } else {
                        throw new AssertionError();
                    }
                    cVar.u(str);
                    this.b.b(cVar, arrayList2.get(i));
                    i++;
                }
            }
            cVar.l();
        }
    }

    public g(m0.h.c.a0.g gVar, boolean z) {
        this.f = gVar;
        this.g = z;
    }

    @Override // m0.h.c.y
    public <T> x<T> b(i iVar, m0.h.c.b0.a<T> aVar) {
        Type[] typeArr;
        Type type = aVar.b;
        if (!Map.class.isAssignableFrom(aVar.a)) {
            return null;
        }
        Class<?> e = m0.h.c.a0.a.e(type);
        if (type == Properties.class) {
            typeArr = new Type[]{String.class, String.class};
        } else {
            Type f2 = m0.h.c.a0.a.f(type, e, Map.class);
            typeArr = f2 instanceof ParameterizedType ? ((ParameterizedType) f2).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = typeArr[0];
        return new a(iVar, typeArr[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? o.f : iVar.b(new m0.h.c.b0.a<>(type2)), typeArr[1], iVar.b(new m0.h.c.b0.a<>(typeArr[1])), this.f.a(aVar));
    }
}
