package n0.a.a.a.u0.j;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.h0;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.o;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.j.h;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.l1.d;
import n0.a.a.a.u0.m.l1.e;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.o.m;
import n0.t;
import n0.v.f;
import n0.z.c.i;

public class l {
    public static final List<h> c = f.V(ServiceLoader.load(h.class, h.class.getClassLoader()));
    public static final l d;
    public static final d.a e;
    public final n0.a.a.a.u0.m.l1.f a;
    public final d.a b;

    public static class a implements d.a {
        public static /* synthetic */ void b(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.m.l1.d.a
        public boolean a(v0 v0Var, v0 v0Var2) {
            if (v0Var == null) {
                b(0);
                throw null;
            } else if (v0Var2 != null) {
                return v0Var.equals(v0Var2);
            } else {
                b(1);
                throw null;
            }
        }
    }

    public class b implements d.a {
        public final /* synthetic */ Map a;

        public b(Map map) {
            this.a = map;
        }

        public static /* synthetic */ void b(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$3";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // n0.a.a.a.u0.m.l1.d.a
        public boolean a(v0 v0Var, v0 v0Var2) {
            if (v0Var == null) {
                b(0);
                throw null;
            } else if (v0Var2 == null) {
                b(1);
                throw null;
            } else if (l.this.b.a(v0Var, v0Var2)) {
                return true;
            } else {
                v0 v0Var3 = (v0) this.a.get(v0Var);
                v0 v0Var4 = (v0) this.a.get(v0Var2);
                if ((v0Var3 == null || !v0Var3.equals(v0Var2)) && (v0Var4 == null || !v0Var4.equals(v0Var))) {
                    return false;
                }
                return true;
            }
        }
    }

    public static class c implements n0.z.b.l<n0.a.a.a.u0.b.b, n0.a.a.a.u0.b.a> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public n0.a.a.a.u0.b.a i(n0.a.a.a.u0.b.b bVar) {
            return bVar;
        }
    }

    public static class d {
        public static final d b = new d(a.OVERRIDABLE, "SUCCESS");
        public final a a;

        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public d(a aVar, String str) {
            if (str != null) {
                this.a = aVar;
            } else {
                a(4);
                throw null;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x0038  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x003b  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0045  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0049  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x005a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static /* synthetic */ void a(int r10) {
            /*
            // Method dump skipped, instructions count: 134
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.l.d.a(int):void");
        }

        public static d b(String str) {
            return new d(a.CONFLICT, str);
        }

        public static d d(String str) {
            return new d(a.INCOMPATIBLE, str);
        }

        public a c() {
            a aVar = this.a;
            if (aVar != null) {
                return aVar;
            }
            a(5);
            throw null;
        }
    }

    static {
        a aVar = new a();
        e = aVar;
        d = new l(aVar, f.a.a);
    }

    public l(d.a aVar, n0.a.a.a.u0.m.l1.f fVar) {
        if (aVar == null) {
            a(2);
            throw null;
        } else if (fVar != null) {
            this.b = aVar;
            this.a = fVar;
        } else {
            a(3);
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x01a3  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01bb  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01c1  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01c9  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x01d7  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0201  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0206  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x020b  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0218  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0223  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0233  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0034 A[FALL_THROUGH] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0057 A[FALL_THROUGH] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0162 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void a(int r24) {
        /*
        // Method dump skipped, instructions count: 1282
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.l.a(int):void");
    }

    public static void c(n0.a.a.a.u0.b.b bVar, Set<n0.a.a.a.u0.b.b> set) {
        if (bVar == null) {
            a(13);
            throw null;
        } else if (set == null) {
            a(14);
            throw null;
        } else if (bVar.o().f()) {
            set.add(bVar);
        } else if (!bVar.g().isEmpty()) {
            for (n0.a.a.a.u0.b.b bVar2 : bVar.g()) {
                c(bVar2, set);
            }
        } else {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + bVar);
        }
    }

    public static List<d0> d(n0.a.a.a.u0.b.a aVar) {
        i0 S = aVar.S();
        ArrayList arrayList = new ArrayList();
        if (S != null) {
            arrayList.add(S.b());
        }
        for (w0 w0Var : aVar.j()) {
            arrayList.add(w0Var.b());
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006b, code lost:
        r2 = r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(java.util.Collection<n0.a.a.a.u0.b.b> r15, n0.a.a.a.u0.b.e r16, n0.a.a.a.u0.j.k r17) {
        /*
        // Method dump skipped, instructions count: 436
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.l.e(java.util.Collection, n0.a.a.a.u0.b.e, n0.a.a.a.u0.j.k):void");
    }

    public static <H> Collection<H> g(H h, Collection<H> collection, n0.z.b.l<H, n0.a.a.a.u0.b.a> lVar, n0.z.b.l<H, t> lVar2) {
        if (h == null) {
            a(94);
            throw null;
        } else if (collection != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(h);
            n0.a.a.a.u0.b.a i = lVar.i(h);
            Iterator<H> it = collection.iterator();
            while (it.hasNext()) {
                H next = it.next();
                n0.a.a.a.u0.b.a i2 = lVar.i(next);
                if (h != next) {
                    d.a j = j(i, i2);
                    if (j == d.a.OVERRIDABLE) {
                        arrayList.add(next);
                    } else if (j == d.a.CONFLICT) {
                        lVar2.i(next);
                    }
                }
                it.remove();
            }
            return arrayList;
        } else {
            a(95);
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x007c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x007d A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static n0.a.a.a.u0.j.l.d i(n0.a.a.a.u0.b.a r5, n0.a.a.a.u0.b.a r6) {
        /*
        // Method dump skipped, instructions count: 138
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.l.i(n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.a):n0.a.a.a.u0.j.l$d");
    }

    public static d.a j(n0.a.a.a.u0.b.a aVar, n0.a.a.a.u0.b.a aVar2) {
        l lVar = d;
        d.a c2 = lVar.l(aVar2, aVar, null).c();
        d.a c3 = lVar.l(aVar, aVar2, null).c();
        d.a aVar3 = d.a.OVERRIDABLE;
        if (c2 == aVar3 && c3 == aVar3) {
            return aVar3;
        }
        d.a aVar4 = d.a.CONFLICT;
        return (c2 == aVar4 || c3 == aVar4) ? aVar4 : d.a.INCOMPATIBLE;
    }

    public static boolean k(n0.a.a.a.u0.b.a aVar, n0.a.a.a.u0.b.a aVar2) {
        if (aVar == null) {
            a(63);
            throw null;
        } else if (aVar2 != null) {
            d0 i = aVar.i();
            d0 i2 = aVar2.i();
            if (!p(aVar, aVar2)) {
                return false;
            }
            if (aVar instanceof s) {
                return o(aVar, i, aVar2, i2);
            }
            if (aVar instanceof f0) {
                f0 f0Var = (f0) aVar;
                f0 f0Var2 = (f0) aVar2;
                h0 L0 = f0Var.L0();
                h0 L02 = f0Var2.L0();
                if (!((L0 == null || L02 == null) ? true : p(L0, L02))) {
                    return false;
                }
                if (f0Var.O() && f0Var2.O()) {
                    return ((e) d.f(aVar.A(), aVar2.A())).b(i, i2);
                }
                if ((f0Var.O() || !f0Var2.O()) && o(aVar, i, aVar2, i2)) {
                    return true;
                }
                return false;
            }
            StringBuilder s = m0.b.a.a.a.s("Unexpected callable: ");
            s.append(aVar.getClass());
            throw new IllegalArgumentException(s.toString());
        } else {
            a(64);
            throw null;
        }
    }

    public static boolean o(n0.a.a.a.u0.b.a aVar, d0 d0Var, n0.a.a.a.u0.b.a aVar2, d0 d0Var2) {
        if (d0Var == null) {
            a(70);
            throw null;
        } else if (d0Var2 != null) {
            return ((e) d.f(aVar.A(), aVar2.A())).d(d0Var, d0Var2);
        } else {
            a(72);
            throw null;
        }
    }

    public static boolean p(o oVar, o oVar2) {
        Integer b2 = y0.b(oVar.h(), oVar2.h());
        return b2 == null || b2.intValue() >= 0;
    }

    public static <D extends n0.a.a.a.u0.b.a> boolean q(D d2, D d3, boolean z) {
        e eVar = e.a;
        if (d2 == null) {
            a(9);
            throw null;
        } else if (d3 == null) {
            a(10);
            throw null;
        } else if (!d2.equals(d3) && eVar.a(d2.a(), d3.a(), z)) {
            return true;
        } else {
            n0.a.a.a.u0.b.a a2 = d3.a();
            n0.a.a.a.u0.f.d dVar = g.a;
            LinkedHashSet<n0.a.a.a.u0.b.a> linkedHashSet = new LinkedHashSet();
            g.b(d2.a(), linkedHashSet);
            for (n0.a.a.a.u0.b.a aVar : linkedHashSet) {
                if (eVar.a(a2, aVar, z)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00f6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void r(n0.a.a.a.u0.b.b r6, n0.z.b.l<n0.a.a.a.u0.b.b, n0.t> r7) {
        /*
        // Method dump skipped, instructions count: 293
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.l.r(n0.a.a.a.u0.b.b, n0.z.b.l):void");
    }

    public static <H> H s(Collection<H> collection, n0.z.b.l<H, n0.a.a.a.u0.b.a> lVar) {
        H h;
        boolean z;
        if (collection.size() == 1) {
            H h2 = (H) n0.v.f.n(collection);
            if (h2 != null) {
                return h2;
            }
            a(75);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(collection, 10));
        for (H h3 : collection) {
            arrayList2.add(lVar.i(h3));
        }
        H h4 = (H) n0.v.f.n(collection);
        n0.a.a.a.u0.b.a i = lVar.i(h4);
        for (H h5 : collection) {
            n0.a.a.a.u0.b.a i2 = lVar.i(h5);
            if (i2 != null) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!k(i2, (n0.a.a.a.u0.b.a) it.next())) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    arrayList.add(h5);
                }
                if (k(i2, i) && !k(i, i2)) {
                    h4 = h5;
                }
            } else {
                a(67);
                throw null;
            }
        }
        if (arrayList.isEmpty()) {
            if (h4 != null) {
                return h4;
            }
            a(76);
            throw null;
        } else if (arrayList.size() == 1) {
            H h6 = (H) n0.v.f.n(arrayList);
            if (h6 != null) {
                return h6;
            }
            a(77);
            throw null;
        } else {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    h = null;
                    break;
                }
                h = (H) it2.next();
                if (!m0.k.a.a.C1(lVar.i(h).i())) {
                    break;
                }
            }
            if (h != null) {
                return h;
            }
            H h7 = (H) n0.v.f.n(arrayList);
            if (h7 != null) {
                return h7;
            }
            a(79);
            throw null;
        }
    }

    public final boolean b(d0 d0Var, d0 d0Var2, n0.a.a.a.u0.m.l1.d dVar) {
        if (d0Var == null) {
            a(42);
            throw null;
        } else if (d0Var2 == null) {
            a(43);
            throw null;
        } else if (dVar != null) {
            if (m0.k.a.a.A1(d0Var) && m0.k.a.a.A1(d0Var2)) {
                return true;
            }
            return dVar.b(this.a.g(d0Var), this.a.g(d0Var2));
        } else {
            a(44);
            throw null;
        }
    }

    public final n0.a.a.a.u0.m.l1.d f(List<r0> list, List<r0> list2) {
        if (list == null) {
            a(38);
            throw null;
        } else if (list2 == null) {
            a(39);
            throw null;
        } else if (list.isEmpty()) {
            return e.f(this.b);
        } else {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < list.size(); i++) {
                hashMap.put(list.get(i).l(), list2.get(i).l());
            }
            return e.f(new b(hashMap));
        }
    }

    public void h(n0.a.a.a.u0.f.d dVar, Collection<? extends n0.a.a.a.u0.b.b> collection, Collection<? extends n0.a.a.a.u0.b.b> collection2, n0.a.a.a.u0.b.e eVar, k kVar) {
        Integer b2;
        if (dVar == null) {
            a(48);
            throw null;
        } else if (collection == null) {
            a(49);
            throw null;
        } else if (collection2 == null) {
            a(50);
            throw null;
        } else if (eVar != null) {
            LinkedHashSet<n0.a.a.a.u0.b.b> linkedHashSet = new LinkedHashSet(collection);
            Iterator<? extends n0.a.a.a.u0.b.b> it = collection2.iterator();
            while (true) {
                boolean z = true;
                if (it.hasNext()) {
                    n0.a.a.a.u0.b.b bVar = (n0.a.a.a.u0.b.b) it.next();
                    if (bVar != null) {
                        ArrayList arrayList = new ArrayList(collection.size());
                        m mVar = new m(null);
                        for (n0.a.a.a.u0.b.b bVar2 : collection) {
                            d.a c2 = l(bVar2, bVar, eVar).c();
                            boolean z2 = !y0.e(bVar2.h()) && y0.f(bVar2, bVar);
                            int ordinal = c2.ordinal();
                            if (ordinal != 0) {
                                if (ordinal == 2) {
                                    if (z2) {
                                        ((j) kVar).d(bVar2, bVar);
                                    }
                                }
                            } else if (z2) {
                                mVar.add(bVar2);
                            }
                            arrayList.add(bVar2);
                        }
                        kVar.c(bVar, mVar);
                        linkedHashSet.removeAll(arrayList);
                    } else {
                        a(55);
                        throw null;
                    }
                } else {
                    if (linkedHashSet.size() >= 2) {
                        k c3 = ((n0.a.a.a.u0.b.b) linkedHashSet.iterator().next()).c();
                        if (!linkedHashSet.isEmpty()) {
                            Iterator it2 = linkedHashSet.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!Boolean.valueOf(((n0.a.a.a.u0.b.b) it2.next()).c() == c3).booleanValue()) {
                                        z = false;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    if (z) {
                        for (n0.a.a.a.u0.b.b bVar3 : linkedHashSet) {
                            e(Collections.singleton(bVar3), eVar, kVar);
                        }
                        return;
                    }
                    LinkedList<n0.a.a.a.u0.b.b> linkedList = new LinkedList(linkedHashSet);
                    while (!linkedList.isEmpty()) {
                        linkedList.isEmpty();
                        n0.a.a.a.u0.b.b bVar4 = null;
                        for (n0.a.a.a.u0.b.b bVar5 : linkedList) {
                            if (bVar4 == null || ((b2 = y0.b(bVar4.h(), bVar5.h())) != null && b2.intValue() < 0)) {
                                bVar4 = bVar5;
                            }
                        }
                        if (bVar4 != null) {
                            e(g(bVar4, linkedList, new n(), new o(kVar, bVar4)), eVar, kVar);
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                    return;
                }
            }
        } else {
            a(51);
            throw null;
        }
    }

    public d l(n0.a.a.a.u0.b.a aVar, n0.a.a.a.u0.b.a aVar2, n0.a.a.a.u0.b.e eVar) {
        if (aVar == null) {
            a(15);
            throw null;
        } else if (aVar2 != null) {
            return m(aVar, aVar2, eVar, false);
        } else {
            a(16);
            throw null;
        }
    }

    public d m(n0.a.a.a.u0.b.a aVar, n0.a.a.a.u0.b.a aVar2, n0.a.a.a.u0.b.e eVar, boolean z) {
        h.a aVar3 = h.a.CONFLICTS_ONLY;
        if (aVar == null) {
            a(18);
            throw null;
        } else if (aVar2 != null) {
            d n = n(aVar, aVar2, z);
            boolean z2 = n.c() == d.a.OVERRIDABLE;
            for (h hVar : c) {
                if (hVar.b() != aVar3 && (!z2 || hVar.b() != h.a.SUCCESS_ONLY)) {
                    int ordinal = hVar.a(aVar, aVar2, eVar).ordinal();
                    if (ordinal == 0) {
                        z2 = true;
                    } else if (ordinal == 1) {
                        return d.b("External condition failed");
                    } else {
                        if (ordinal == 2) {
                            return d.d("External condition");
                        }
                    }
                }
            }
            if (!z2) {
                return n;
            }
            for (h hVar2 : c) {
                if (hVar2.b() == aVar3) {
                    int ordinal2 = hVar2.a(aVar, aVar2, eVar).ordinal();
                    if (ordinal2 == 0) {
                        StringBuilder s = m0.b.a.a.a.s("Contract violation in ");
                        s.append(hVar2.getClass().getName());
                        s.append(" condition. It's not supposed to end with success");
                        throw new IllegalStateException(s.toString());
                    } else if (ordinal2 == 1) {
                        return d.b("External condition failed");
                    } else {
                        if (ordinal2 == 2) {
                            return d.d("External condition");
                        }
                    }
                }
            }
            d dVar = d.b;
            if (dVar != null) {
                return dVar;
            }
            d.a(0);
            throw null;
        } else {
            a(19);
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c7 A[LOOP:1: B:18:0x0061->B:39:0x00c7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x00c0 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public n0.a.a.a.u0.j.l.d n(n0.a.a.a.u0.b.a r18, n0.a.a.a.u0.b.a r19, boolean r20) {
        /*
        // Method dump skipped, instructions count: 365
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.l.n(n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.a, boolean):n0.a.a.a.u0.j.l$d");
    }
}
