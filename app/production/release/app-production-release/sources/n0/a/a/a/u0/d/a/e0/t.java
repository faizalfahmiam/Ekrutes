package n0.a.a.a.u0.d.a.e0;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.j.v.c;
import n0.l;
import n0.v.f;
import n0.v.h;
import n0.v.o;
import n0.v.p;
import n0.v.q;
import n0.z.c.i;

public final class t {
    public final Map<String, j> a = new LinkedHashMap();

    public final class a {
        public final String a;
        public final /* synthetic */ t b;

        /* renamed from: n0.a.a.a.u0.d.a.e0.t$a$a  reason: collision with other inner class name */
        public final class C0139a {
            public final List<l<String, x>> a = new ArrayList();
            public l<String, x> b = new l<>("V", null);
            public final String c;

            public C0139a(String str) {
                this.c = str;
            }

            public final void a(String str, d... dVarArr) {
                x xVar = null;
                if (str != null) {
                    List<l<String, x>> list = this.a;
                    if (!(dVarArr.length == 0)) {
                        p pVar = new p(new h(dVarArr));
                        int h2 = m0.k.a.a.h2(m0.k.a.a.A(pVar, 10));
                        if (h2 < 16) {
                            h2 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(h2);
                        Iterator it = pVar.iterator();
                        while (true) {
                            q qVar = (q) it;
                            if (!qVar.hasNext()) {
                                break;
                            }
                            o oVar = (o) qVar.next();
                            linkedHashMap.put(Integer.valueOf(oVar.a), oVar.b);
                        }
                        xVar = new x(linkedHashMap);
                    }
                    list.add(new l<>(str, xVar));
                    return;
                }
                i.f("type");
                throw null;
            }

            public final void b(String str, d... dVarArr) {
                if (str != null) {
                    p pVar = new p(new h(dVarArr));
                    int h2 = m0.k.a.a.h2(m0.k.a.a.A(pVar, 10));
                    if (h2 < 16) {
                        h2 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(h2);
                    Iterator it = pVar.iterator();
                    while (true) {
                        q qVar = (q) it;
                        if (qVar.hasNext()) {
                            o oVar = (o) qVar.next();
                            linkedHashMap.put(Integer.valueOf(oVar.a), oVar.b);
                        } else {
                            this.b = new l<>(str, new x(linkedHashMap));
                            return;
                        }
                    }
                } else {
                    i.f("type");
                    throw null;
                }
            }

            public final void c(c cVar) {
                if (cVar != null) {
                    this.b = new l<>(cVar.m(), null);
                } else {
                    i.f("type");
                    throw null;
                }
            }
        }

        public a(t tVar, String str) {
            if (str != null) {
                this.b = tVar;
                this.a = str;
                return;
            }
            i.f("className");
            throw null;
        }

        public final void a(String str, n0.z.b.l<? super C0139a, n0.t> lVar) {
            Map<String, j> map = this.b.a;
            C0139a aVar = new C0139a(str);
            lVar.i(aVar);
            String str2 = a.this.a;
            String str3 = aVar.c;
            List<l<String, x>> list = aVar.a;
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f);
            }
            A a2 = aVar.b.f;
            if (str3 == null) {
                i.f("name");
                throw null;
            } else if (a2 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append('(');
                sb.append(f.x(arrayList, BuildConfig.FLAVOR, null, null, 0, null, n0.a.a.a.u0.d.b.q.g, 30));
                sb.append(')');
                if (a2.length() > 1) {
                    a2 = 'L' + ((String) a2) + ';';
                }
                sb.append(a2);
                String sb2 = sb.toString();
                if (str2 == null) {
                    i.f("internalName");
                    throw null;
                } else if (sb2 != null) {
                    String L = m0.b.a.a.a.L(str2, '.', sb2);
                    B b2 = aVar.b.g;
                    List<l<String, x>> list2 = aVar.a;
                    ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(it2.next().g);
                    }
                    map.put(L, new j(b2, arrayList2));
                } else {
                    i.f("jvmDescriptor");
                    throw null;
                }
            } else {
                i.f("ret");
                throw null;
            }
        }
    }
}
