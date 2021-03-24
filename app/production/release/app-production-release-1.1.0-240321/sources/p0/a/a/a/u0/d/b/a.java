package p0.a.a.a.u0.d.b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.d.a.t;
import p0.a.a.a.u0.d.b.l;
import p0.a.a.a.u0.e.a0.a;
import p0.a.a.a.u0.e.a0.b.e;
import p0.a.a.a.u0.e.a0.b.h;
import p0.a.a.a.u0.e.c;
import p0.a.a.a.u0.e.g;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.e.s;
import p0.a.a.a.u0.e.z.e;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.k.b.y;
import p0.a.a.a.u0.l.b;
import p0.v.f;
import p0.z.c.i;
import p0.z.c.j;

public abstract class a<A, C> implements p0.a.a.a.u0.k.b.c<A, C> {
    public static final Set<p0.a.a.a.u0.f.a> c;
    public final p0.a.a.a.u0.l.d<l, b<A, C>> a;
    public final k b;

    /* renamed from: p0.a.a.a.u0.d.b.a$a  reason: collision with other inner class name */
    public enum EnumC0155a {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD
    }

    public static final class b<A, C> {
        public final Map<o, List<A>> a;
        public final Map<o, C> b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<p0.a.a.a.u0.d.b.o, ? extends java.util.List<? extends A>> */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<p0.a.a.a.u0.d.b.o, ? extends C> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Map<o, ? extends List<? extends A>> map, Map<o, ? extends C> map2) {
            this.a = map;
            this.b = map2;
        }
    }

    public static final class c implements l.c {
        public final /* synthetic */ a a;
        public final /* synthetic */ ArrayList b;

        public c(a aVar, ArrayList arrayList) {
            this.a = aVar;
            this.b = arrayList;
        }

        @Override // p0.a.a.a.u0.d.b.l.c
        public l.a a(p0.a.a.a.u0.f.a aVar, m0 m0Var) {
            return a.k(this.a, aVar, m0Var, this.b);
        }
    }

    public static final class d extends j implements p0.z.b.l<l, b<? extends A, ? extends C>> {
        public final /* synthetic */ a g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(a aVar) {
            super(1);
            this.g = aVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public Object i(l lVar) {
            l lVar2 = lVar;
            if (lVar2 != null) {
                a aVar = this.g;
                Objects.requireNonNull(aVar);
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                lVar2.d(new b(aVar, hashMap, hashMap2), null);
                return new b(hashMap, hashMap2);
            }
            i.f("kotlinClass");
            throw null;
        }
    }

    static {
        List<p0.a.a.a.u0.f.b> B = f.B(t.a, t.c, t.d, new p0.a.a.a.u0.f.b("java.lang.annotation.Target"), new p0.a.a.a.u0.f.b("java.lang.annotation.Retention"), new p0.a.a.a.u0.f.b("java.lang.annotation.Documented"));
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(B, 10));
        for (p0.a.a.a.u0.f.b bVar : B) {
            arrayList.add(p0.a.a.a.u0.f.a.l(bVar));
        }
        c = f.b0(arrayList);
    }

    public a(p0.a.a.a.u0.l.j jVar, k kVar) {
        this.b = kVar;
        this.a = jVar.g(new d(this));
    }

    public static final l.a k(a aVar, p0.a.a.a.u0.f.a aVar2, m0 m0Var, List list) {
        Objects.requireNonNull(aVar);
        if (c.contains(aVar2)) {
            return null;
        }
        return aVar.s(aVar2, m0Var, list);
    }

    public static /* synthetic */ List m(a aVar, y yVar, o oVar, boolean z, boolean z2, Boolean bool, boolean z3, int i, Object obj) {
        return aVar.l(yVar, oVar, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? false : z3);
    }

    public static /* synthetic */ o o(a aVar, p pVar, p0.a.a.a.u0.e.z.c cVar, e eVar, p0.a.a.a.u0.k.b.b bVar, boolean z, int i, Object obj) {
        return aVar.n(pVar, cVar, eVar, bVar, (i & 16) != 0 ? false : z);
    }

    public static /* synthetic */ o q(a aVar, n nVar, p0.a.a.a.u0.e.z.c cVar, e eVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        return aVar.p(nVar, cVar, eVar, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? true : z3);
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> a(s sVar, p0.a.a.a.u0.e.z.c cVar) {
        if (sVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar != null) {
            Object l = sVar.l(p0.a.a.a.u0.e.a0.a.h);
            i.b(l, "proto.getExtension(JvmPr….typeParameterAnnotation)");
            Iterable<p0.a.a.a.u0.e.b> iterable = (Iterable) l;
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (p0.a.a.a.u0.e.b bVar : iterable) {
                i.b(bVar, "it");
                arrayList.add(u(bVar, cVar));
            }
            return arrayList;
        } else {
            i.f("nameResolver");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> b(y yVar, n nVar) {
        if (nVar != null) {
            return t(yVar, nVar, EnumC0155a.BACKING_FIELD);
        }
        i.f("proto");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> c(y yVar, p pVar, p0.a.a.a.u0.k.b.b bVar) {
        if (pVar == null) {
            i.f("proto");
            throw null;
        } else if (bVar != null) {
            o o = o(this, pVar, yVar.a, yVar.b, bVar, false, 16, null);
            if (o == null) {
                return p0.v.l.f;
            }
            return m(this, yVar, new o(o.a + '@' + 0, null), false, false, null, false, 60, null);
        } else {
            i.f("kind");
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (o0.k.a.a.j1((p0.a.a.a.u0.e.i) r12) != false) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0032, code lost:
        if (o0.k.a.a.k1((p0.a.a.a.u0.e.n) r12) != false) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0046, code lost:
        if (r12.f != false) goto L_0x004a;
     */
    @Override // p0.a.a.a.u0.k.b.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<A> d(p0.a.a.a.u0.k.b.y r11, p0.a.a.a.u0.h.p r12, p0.a.a.a.u0.k.b.b r13, int r14, p0.a.a.a.u0.e.u r15) {
        /*
        // Method dump skipped, instructions count: 166
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.b.a.d(p0.a.a.a.u0.k.b.y, p0.a.a.a.u0.h.p, p0.a.a.a.u0.k.b.b, int, p0.a.a.a.u0.e.u):java.util.List");
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> e(y yVar, n nVar) {
        if (nVar != null) {
            return t(yVar, nVar, EnumC0155a.DELEGATE_FIELD);
        }
        i.f("proto");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> f(y.a aVar) {
        if (aVar != null) {
            l v = v(aVar);
            if (v != null) {
                ArrayList arrayList = new ArrayList(1);
                v.b(new c(this, arrayList), null);
                return arrayList;
            }
            StringBuilder s = o0.b.a.a.a.s("Class for loading annotations is not found: ");
            p0.a.a.a.u0.f.b b2 = aVar.d.b();
            i.b(b2, "classId.asSingleFqName()");
            s.append(b2);
            throw new IllegalStateException(s.toString().toString());
        }
        i.f("container");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> g(q qVar, p0.a.a.a.u0.e.z.c cVar) {
        if (qVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar != null) {
            Object l = qVar.l(p0.a.a.a.u0.e.a0.a.f);
            i.b(l, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
            Iterable<p0.a.a.a.u0.e.b> iterable = (Iterable) l;
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (p0.a.a.a.u0.e.b bVar : iterable) {
                i.b(bVar, "it");
                arrayList.add(u(bVar, cVar));
            }
            return arrayList;
        } else {
            i.f("nameResolver");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> h(y yVar, p pVar, p0.a.a.a.u0.k.b.b bVar) {
        if (pVar == null) {
            i.f("proto");
            throw null;
        } else if (bVar == null) {
            i.f("kind");
            throw null;
        } else if (bVar == p0.a.a.a.u0.k.b.b.PROPERTY) {
            return t(yVar, (n) pVar, EnumC0155a.PROPERTY);
        } else {
            o o = o(this, pVar, yVar.a, yVar.b, bVar, false, 16, null);
            return o != null ? m(this, yVar, o, false, false, null, false, 60, null) : p0.v.l.f;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d9 A[RETURN] */
    @Override // p0.a.a.a.u0.k.b.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C i(p0.a.a.a.u0.k.b.y r9, p0.a.a.a.u0.e.n r10, p0.a.a.a.u0.m.d0 r11) {
        /*
        // Method dump skipped, instructions count: 230
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.b.a.i(p0.a.a.a.u0.k.b.y, p0.a.a.a.u0.e.n, p0.a.a.a.u0.m.d0):java.lang.Object");
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<A> j(y yVar, g gVar) {
        if (yVar == null) {
            i.f("container");
            throw null;
        } else if (gVar != null) {
            String a2 = yVar.a.a(gVar.i);
            String c2 = ((y.a) yVar).d.c();
            i.b(c2, "(container as ProtoConta…Class).classId.asString()");
            String a3 = p0.a.a.a.u0.e.a0.b.b.a(c2);
            if (a2 == null) {
                i.f("name");
                throw null;
            } else if (a3 != null) {
                return m(this, yVar, new o(o0.b.a.a.a.L(a2, '#', a3), null), false, false, null, false, 60, null);
            } else {
                i.f("desc");
                throw null;
            }
        } else {
            i.f("proto");
            throw null;
        }
    }

    public final List<A> l(y yVar, o oVar, boolean z, boolean z2, Boolean bool, boolean z3) {
        List<A> list;
        p0.v.l lVar = p0.v.l.f;
        l r = r(yVar, z, z2, bool, z3);
        if (r == null) {
            r = yVar instanceof y.a ? v((y.a) yVar) : null;
        }
        return (r == null || (list = ((b) ((b.m) this.a).i(r)).a.get(oVar)) == null) ? lVar : list;
    }

    public final o n(p pVar, p0.a.a.a.u0.e.z.c cVar, e eVar, p0.a.a.a.u0.k.b.b bVar, boolean z) {
        e.b bVar2;
        o oVar;
        if (pVar instanceof p0.a.a.a.u0.e.d) {
            bVar2 = h.b.a((p0.a.a.a.u0.e.d) pVar, cVar, eVar);
            if (bVar2 == null) {
                return null;
            }
        } else if (pVar instanceof p0.a.a.a.u0.e.i) {
            bVar2 = h.b.c((p0.a.a.a.u0.e.i) pVar, cVar, eVar);
            if (bVar2 == null) {
                return null;
            }
        } else if (!(pVar instanceof n)) {
            return null;
        } else {
            h.f<n, a.d> fVar = p0.a.a.a.u0.e.a0.a.d;
            i.b(fVar, "propertySignature");
            a.d dVar = (a.d) o0.k.a.a.E0((h.d) pVar, fVar);
            if (dVar == null) {
                return null;
            }
            int ordinal = bVar.ordinal();
            if (ordinal == 1) {
                return p((n) pVar, cVar, eVar, true, true, z);
            }
            if (ordinal != 2) {
                if (ordinal != 3 || !dVar.i()) {
                    return null;
                }
                a.c cVar2 = dVar.k;
                i.b(cVar2, "signature.setter");
                if (cVar != null) {
                    String a2 = cVar.a(cVar2.h);
                    String a3 = cVar.a(cVar2.i);
                    if (a2 == null) {
                        i.f("name");
                        throw null;
                    } else if (a3 != null) {
                        oVar = new o(o0.b.a.a.a.h(a2, a3), null);
                    } else {
                        i.f("desc");
                        throw null;
                    }
                } else {
                    i.f("nameResolver");
                    throw null;
                }
            } else if (!dVar.h()) {
                return null;
            } else {
                a.c cVar3 = dVar.j;
                i.b(cVar3, "signature.getter");
                if (cVar != null) {
                    String a4 = cVar.a(cVar3.h);
                    String a5 = cVar.a(cVar3.i);
                    if (a4 == null) {
                        i.f("name");
                        throw null;
                    } else if (a5 != null) {
                        oVar = new o(o0.b.a.a.a.h(a4, a5), null);
                    } else {
                        i.f("desc");
                        throw null;
                    }
                } else {
                    i.f("nameResolver");
                    throw null;
                }
            }
            return oVar;
        }
        return o.b(bVar2);
    }

    public final o p(n nVar, p0.a.a.a.u0.e.z.c cVar, p0.a.a.a.u0.e.z.e eVar, boolean z, boolean z2, boolean z3) {
        h.f<n, a.d> fVar = p0.a.a.a.u0.e.a0.a.d;
        i.b(fVar, "propertySignature");
        a.d dVar = (a.d) o0.k.a.a.E0(nVar, fVar);
        if (dVar != null) {
            if (z) {
                e.a b2 = p0.a.a.a.u0.e.a0.b.h.b.b(nVar, cVar, eVar, z3);
                if (b2 != null) {
                    return o.b(b2);
                }
                return null;
            } else if (z2) {
                if ((dVar.g & 2) == 2) {
                    a.c cVar2 = dVar.i;
                    i.b(cVar2, "signature.syntheticMethod");
                    if (cVar != null) {
                        String a2 = cVar.a(cVar2.h);
                        String a3 = cVar.a(cVar2.i);
                        if (a2 == null) {
                            i.f("name");
                            throw null;
                        } else if (a3 != null) {
                            return new o(o0.b.a.a.a.h(a2, a3), null);
                        } else {
                            i.f("desc");
                            throw null;
                        }
                    } else {
                        i.f("nameResolver");
                        throw null;
                    }
                }
            }
        }
        return null;
    }

    public final l r(y yVar, boolean z, boolean z2, Boolean bool, boolean z3) {
        y.a aVar;
        c.EnumC0174c cVar;
        String str;
        p0.a.a.a.u0.f.a aVar2;
        k kVar;
        c.EnumC0174c cVar2 = c.EnumC0174c.INTERFACE;
        if (z) {
            if (bool != null) {
                if (yVar instanceof y.a) {
                    y.a aVar3 = (y.a) yVar;
                    if (aVar3.e == cVar2) {
                        kVar = this.b;
                        aVar2 = aVar3.d.d(p0.a.a.a.u0.f.d.n("DefaultImpls"));
                        str = "container.classId.create…EFAULT_IMPLS_CLASS_NAME))";
                        i.b(aVar2, str);
                        return o0.k.a.a.j0(kVar, aVar2);
                    }
                }
                if (bool.booleanValue() && (yVar instanceof y.b)) {
                    m0 m0Var = yVar.c;
                    if (!(m0Var instanceof g)) {
                        m0Var = null;
                    }
                    g gVar = (g) m0Var;
                    p0.a.a.a.u0.j.v.b bVar = gVar != null ? gVar.c : null;
                    if (bVar != null) {
                        kVar = this.b;
                        String e = bVar.e();
                        i.b(e, "facadeClassName.internalName");
                        aVar2 = p0.a.a.a.u0.f.a.l(new p0.a.a.a.u0.f.b(p0.d0.g.v(e, '/', '.', false, 4)));
                        str = "ClassId.topLevel(FqName(…lName.replace('/', '.')))";
                        i.b(aVar2, str);
                        return o0.k.a.a.j0(kVar, aVar2);
                    }
                }
            } else {
                throw new IllegalStateException(("isConst should not be null for property (container=" + yVar + ')').toString());
            }
        }
        if (z2 && (yVar instanceof y.a)) {
            y.a aVar4 = (y.a) yVar;
            if (aVar4.e == c.EnumC0174c.COMPANION_OBJECT && (aVar = aVar4.h) != null && ((cVar = aVar.e) == c.EnumC0174c.CLASS || cVar == c.EnumC0174c.ENUM_CLASS || (z3 && (cVar == cVar2 || cVar == c.EnumC0174c.ANNOTATION_CLASS)))) {
                return v(aVar);
            }
        }
        if (yVar instanceof y.b) {
            m0 m0Var2 = yVar.c;
            if (m0Var2 instanceof g) {
                if (m0Var2 != null) {
                    g gVar2 = (g) m0Var2;
                    l lVar = gVar2.d;
                    return lVar != null ? lVar : o0.k.a.a.j0(this.b, gVar2.d());
                }
                throw new p0.q("null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            }
        }
        return null;
    }

    public abstract l.a s(p0.a.a.a.u0.f.a aVar, m0 m0Var, List<A> list);

    public final List<A> t(y yVar, n nVar, EnumC0155a aVar) {
        p0.v.l lVar = p0.v.l.f;
        boolean F = o0.b.a.a.a.F(p0.a.a.a.u0.e.z.b.w, nVar.i, "Flags.IS_CONST.get(proto.flags)");
        boolean d2 = p0.a.a.a.u0.e.a0.b.h.d(nVar);
        if (aVar == EnumC0155a.PROPERTY) {
            o q = q(this, nVar, yVar.a, yVar.b, false, true, false, 40, null);
            return q != null ? m(this, yVar, q, true, false, Boolean.valueOf(F), d2, 8, null) : lVar;
        }
        o q2 = q(this, nVar, yVar.a, yVar.b, true, false, false, 48, null);
        if (q2 == null) {
            return lVar;
        }
        boolean z = false;
        boolean c2 = p0.d0.g.c(q2.a, "$delegate", false, 2);
        if (aVar == EnumC0155a.DELEGATE_FIELD) {
            z = true;
        }
        return c2 != z ? lVar : l(yVar, q2, true, true, Boolean.valueOf(F), d2);
    }

    public abstract A u(p0.a.a.a.u0.e.b bVar, p0.a.a.a.u0.e.z.c cVar);

    public final l v(y.a aVar) {
        m0 m0Var = aVar.c;
        if (!(m0Var instanceof n)) {
            m0Var = null;
        }
        n nVar = (n) m0Var;
        if (nVar != null) {
            return nVar.b;
        }
        return null;
    }
}
