package n0.a.a.a.u0.d.a.b0.o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.i.c;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.j0;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.l1.d;
import n0.a.a.a.u0.m.x;
import n0.a.a.a.u0.m.y0;
import n0.d0.g;
import n0.q;
import n0.v.f;
import n0.z.b.l;
import n0.z.b.p;
import n0.z.c.j;

public final class i extends x implements j0 {

    public static final class a extends j implements p<String, String, String> {
        public static final a g = new a();

        public a() {
            super(2);
        }

        /* renamed from: a */
        public final String h(String str, String str2) {
            String str3;
            if (str == null) {
                n0.z.c.i.f("$this$replaceArgs");
                throw null;
            } else if (str2 == null) {
                n0.z.c.i.f("newArgs");
                throw null;
            } else if (!g.b(str, '<', false, 2)) {
                return str;
            } else {
                StringBuilder sb = new StringBuilder();
                if (str != null) {
                    int k = g.k(str, '<', 0, false, 6);
                    if (k == -1) {
                        str3 = str;
                    } else {
                        str3 = str.substring(0, k);
                        n0.z.c.i.b(str3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    sb.append(str3);
                    sb.append('<');
                    sb.append(str2);
                    sb.append('>');
                    sb.append(g.F(str, '>', str));
                    return sb.toString();
                }
                n0.z.c.i.f("missingDelimiterValue");
                throw null;
            }
        }
    }

    public static final class b extends j implements l<String, String> {
        public static final b g = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public String i(String str) {
            String str2 = str;
            if (str2 != null) {
                return m0.b.a.a.a.h("(raw) ", str2);
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(k0 k0Var, k0 k0Var2) {
        super(k0Var, k0Var2);
        if (k0Var == null) {
            n0.z.c.i.f("lowerBound");
            throw null;
        } else if (k0Var2 != null) {
            d.a.d(k0Var, k0Var2);
        } else {
            n0.z.c.i.f("upperBound");
            throw null;
        }
    }

    public i(k0 k0Var, k0 k0Var2, boolean z) {
        super(k0Var, k0Var2);
        if (!z) {
            d.a.d(k0Var, k0Var2);
        }
    }

    @Override // n0.a.a.a.u0.m.i1
    public i1 a1(boolean z) {
        return new i(this.g.a1(z), this.h.a1(z));
    }

    @Override // n0.a.a.a.u0.m.i1
    public i1 c1(h hVar) {
        if (hVar != null) {
            return new i(this.g.e1(hVar), this.h.e1(hVar));
        }
        n0.z.c.i.f("newAnnotations");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.x
    public k0 d1() {
        return this.g;
    }

    @Override // n0.a.a.a.u0.m.x
    public String e1(c cVar, n0.a.a.a.u0.i.j jVar) {
        boolean z;
        a aVar = a.g;
        String w = cVar.w(this.g);
        String w2 = cVar.w(this.h);
        if (jVar.m()) {
            return "raw (" + w + ".." + w2 + ')';
        } else if (this.h.V0().isEmpty()) {
            return cVar.t(w, w2, n0.a.a.a.u0.m.o1.c.E(this));
        } else {
            k0 k0Var = this.g;
            if (k0Var != null) {
                List<y0> V0 = k0Var.V0();
                ArrayList arrayList = new ArrayList(m0.k.a.a.A(V0, 10));
                Iterator<T> it = V0.iterator();
                while (it.hasNext()) {
                    arrayList.add(cVar.x(it.next()));
                }
                k0 k0Var2 = this.h;
                if (k0Var2 != null) {
                    List<y0> V02 = k0Var2.V0();
                    ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(V02, 10));
                    Iterator<T> it2 = V02.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(cVar.x(it2.next()));
                    }
                    String x = f.x(arrayList, ", ", null, null, 0, null, b.g, 30);
                    ArrayList arrayList3 = (ArrayList) f.d0(arrayList, arrayList2);
                    boolean z2 = true;
                    if (!arrayList3.isEmpty()) {
                        Iterator it3 = arrayList3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            n0.l lVar = (n0.l) it3.next();
                            A a2 = lVar.f;
                            B b2 = lVar.g;
                            if (a2 == null) {
                                n0.z.c.i.f("first");
                                throw null;
                            } else if (b2 != null) {
                                if (n0.z.c.i.a(a2, g.u(b2, "out ")) || n0.z.c.i.a(b2, "*")) {
                                    z = true;
                                    continue;
                                } else {
                                    z = false;
                                    continue;
                                }
                                if (!z) {
                                    z2 = false;
                                    break;
                                }
                            } else {
                                n0.z.c.i.f("second");
                                throw null;
                            }
                        }
                    }
                    if (z2) {
                        w2 = aVar.h(w2, x);
                    }
                    String a3 = aVar.h(w, x);
                    return n0.z.c.i.a(a3, w2) ? a3 : cVar.t(a3, w2, n0.a.a.a.u0.m.o1.c.E(this));
                }
                n0.z.c.i.f("type");
                throw null;
            }
            n0.z.c.i.f("type");
            throw null;
        }
    }

    /* renamed from: f1 */
    public x b1(n0.a.a.a.u0.m.l1.f fVar) {
        if (fVar != null) {
            d0 g = fVar.g(this.g);
            if (g != null) {
                k0 k0Var = (k0) g;
                d0 g2 = fVar.g(this.h);
                if (g2 != null) {
                    return new i(k0Var, (k0) g2, true);
                }
                throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        }
        n0.z.c.i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // n0.a.a.a.u0.m.x, n0.a.a.a.u0.m.d0
    public n0.a.a.a.u0.j.w.i y() {
        n0.a.a.a.u0.b.h d = W0().d();
        if (!(d instanceof e)) {
            d = null;
        }
        e eVar = (e) d;
        if (eVar != null) {
            n0.a.a.a.u0.j.w.i B = eVar.B(h.d);
            n0.z.c.i.b(B, "classDescriptor.getMemberScope(RawSubstitution)");
            return B;
        }
        StringBuilder s = m0.b.a.a.a.s("Incorrect classifier: ");
        s.append(W0().d());
        throw new IllegalStateException(s.toString().toString());
    }
}
