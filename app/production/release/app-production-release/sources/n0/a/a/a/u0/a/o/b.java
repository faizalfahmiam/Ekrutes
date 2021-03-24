package n0.a.a.a.u0.a.o;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;
import n0.a.a.a.u0.a.g;
import n0.a.a.a.u0.a.k;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.c1.n0;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.p0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.l.j;
import n0.a.a.a.u0.m.a1;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.v0;
import n0.b0.c;
import n0.t;
import n0.v.f;
import n0.v.l;
import n0.v.r;
import n0.z.c.i;

public final class b extends n0.a.a.a.u0.b.c1.b {
    public static final n0.a.a.a.u0.f.a q = new n0.a.a.a.u0.f.a(g.f, d.n("Function"));
    public static final n0.a.a.a.u0.f.a r = new n0.a.a.a.u0.f.a(k.a, d.n(k.d));
    public final a j;
    public final c k;
    public final List<r0> l;
    public final j m;
    public final y n;
    public final EnumC0122b o;
    public final int p;

    public final class a extends n0.a.a.a.u0.m.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            super(b.this.m);
        }

        @Override // n0.a.a.a.u0.m.v0
        public boolean b() {
            return true;
        }

        @Override // n0.a.a.a.u0.m.b, n0.a.a.a.u0.m.h, n0.a.a.a.u0.m.v0
        public h d() {
            return b.this;
        }

        @Override // n0.a.a.a.u0.m.v0
        public List<r0> f() {
            return b.this.l;
        }

        @Override // n0.a.a.a.u0.m.h
        public Collection<d0> h() {
            List<n0.a.a.a.u0.f.a> list;
            Iterable<r0> iterable;
            int ordinal = b.this.o.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                list = m0.k.a.a.c2(b.q);
            } else if (ordinal == 2) {
                list = f.B(b.r, new n0.a.a.a.u0.f.a(g.f, EnumC0122b.Function.f(b.this.p)));
            } else if (ordinal == 3) {
                list = f.B(b.r, new n0.a.a.a.u0.f.a(n0.a.a.a.u0.j.g.c, EnumC0122b.SuspendFunction.f(b.this.p)));
            } else {
                throw new n0.j();
            }
            w c2 = b.this.n.c();
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(list, 10));
            for (n0.a.a.a.u0.f.a aVar : list) {
                e h0 = m0.k.a.a.h0(c2, aVar);
                if (h0 != null) {
                    List<r0> list2 = b.this.l;
                    v0 l = h0.l();
                    i.b(l, "descriptor.typeConstructor");
                    int size = l.f().size();
                    if (list2 == null) {
                        i.f("$this$takeLast");
                        throw null;
                    } else if (size >= 0) {
                        if (size == 0) {
                            iterable = l.f;
                        } else {
                            int size2 = list2.size();
                            if (size >= size2) {
                                iterable = f.V(list2);
                            } else if (size == 1) {
                                iterable = m0.k.a.a.c2(f.z(list2));
                            } else {
                                ArrayList arrayList2 = new ArrayList(size);
                                if (list2 instanceof RandomAccess) {
                                    for (int i = size2 - size; i < size2; i++) {
                                        arrayList2.add(list2.get(i));
                                    }
                                } else {
                                    ListIterator<r0> listIterator = list2.listIterator(size2 - size);
                                    while (listIterator.hasNext()) {
                                        arrayList2.add(listIterator.next());
                                    }
                                }
                                iterable = arrayList2;
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(m0.k.a.a.A(iterable, 10));
                        for (r0 r0Var : iterable) {
                            arrayList3.add(new a1(r0Var.p()));
                        }
                        Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
                        arrayList.add(e0.d(h.a.a, h0, arrayList3));
                    } else {
                        throw new IllegalArgumentException(("Requested element count " + size + " is less than zero.").toString());
                    }
                } else {
                    throw new IllegalStateException(("Built-in class " + aVar + " not found").toString());
                }
            }
            return f.V(arrayList);
        }

        @Override // n0.a.a.a.u0.m.h
        public p0 k() {
            return p0.a.a;
        }

        @Override // n0.a.a.a.u0.m.b
        public e o() {
            return b.this;
        }

        public String toString() {
            return b.this.toString();
        }
    }

    /* JADX WARN: Init of enum h can be incorrect */
    /* JADX WARN: Init of enum i can be incorrect */
    /* JADX WARN: Init of enum j can be incorrect */
    /* JADX WARN: Init of enum k can be incorrect */
    /* renamed from: n0.a.a.a.u0.a.o.b$b  reason: collision with other inner class name */
    public enum EnumC0122b {
        Function(r2, "Function"),
        SuspendFunction(r2, "SuspendFunction"),
        j(r2, k.d),
        k(r2, k.e);
        
        public static final a m = new a(null);
        public final n0.a.a.a.u0.f.b f;
        public final String g;

        /* renamed from: n0.a.a.a.u0.a.o.b$b$a */
        public static final class a {
            public a(n0.z.c.f fVar) {
            }
        }

        /* access modifiers changed from: public */
        static {
            i.b(g.f, "BUILT_INS_PACKAGE_FQ_NAME");
            i.b(n0.a.a.a.u0.j.g.c, "COROUTINES_PACKAGE_FQ_NAME_RELEASE");
            n0.a.a.a.u0.f.b bVar = k.a;
        }

        /* access modifiers changed from: public */
        EnumC0122b(n0.a.a.a.u0.f.b bVar, String str) {
            this.f = bVar;
            this.g = str;
        }

        public final d f(int i) {
            d n = d.n(this.g + i);
            i.b(n, "Name.identifier(\"$classNamePrefix$arity\")");
            return n;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(j jVar, y yVar, EnumC0122b bVar, int i) {
        super(jVar, bVar.f(i));
        if (jVar == null) {
            i.f("storageManager");
            throw null;
        } else if (yVar == null) {
            i.f("containingDeclaration");
            throw null;
        } else if (bVar != null) {
            this.m = jVar;
            this.n = yVar;
            this.o = bVar;
            this.p = i;
            this.j = new a();
            this.k = new c(jVar, this);
            ArrayList arrayList = new ArrayList();
            c cVar = new c(1, i);
            ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(cVar, 10));
            Iterator<Integer> it = cVar.iterator();
            while (((n0.b0.b) it).g) {
                int b = ((r) it).b();
                j1 j1Var = j1.IN_VARIANCE;
                StringBuilder sb = new StringBuilder();
                sb.append('P');
                sb.append(b);
                String sb2 = sb.toString();
                if (sb2 != null) {
                    Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
                    arrayList.add(n0.W0(this, h.a.a, false, j1Var, d.n(sb2), arrayList.size(), this.m));
                    arrayList2.add(t.a);
                } else {
                    i.f("name");
                    throw null;
                }
            }
            j1 j1Var2 = j1.OUT_VARIANCE;
            Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
            arrayList.add(n0.W0(this, h.a.a, false, j1Var2, d.n("R"), arrayList.size(), this.m));
            this.l = f.V(arrayList);
        } else {
            i.f("functionKind");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.e
    public /* bridge */ /* synthetic */ e A0() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean H() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean I0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.e
    public boolean L() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.e
    public boolean S0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.c1.w
    public n0.a.a.a.u0.j.w.i b0(n0.a.a.a.u0.m.l1.f fVar) {
        if (fVar != null) {
            return this.k;
        }
        i.f("kotlinTypeRefiner");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.l, n0.a.a.a.u0.b.e, n0.a.a.a.u0.b.k
    public n0.a.a.a.u0.b.k c() {
        return this.n;
    }

    @Override // n0.a.a.a.u0.b.e
    public /* bridge */ /* synthetic */ Collection d0() {
        return l.f;
    }

    @Override // n0.a.a.a.u0.b.o, n0.a.a.a.u0.b.u, n0.a.a.a.u0.b.e
    public z0 h() {
        z0 z0Var = y0.e;
        i.b(z0Var, "Visibilities.PUBLIC");
        return z0Var;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean j0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.i
    public boolean k0() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.h
    public v0 l() {
        return this.j;
    }

    @Override // n0.a.a.a.u0.b.u, n0.a.a.a.u0.b.e
    public v m() {
        return v.ABSTRACT;
    }

    @Override // n0.a.a.a.u0.b.e
    public /* bridge */ /* synthetic */ Collection n() {
        return l.f;
    }

    @Override // n0.a.a.a.u0.b.e
    public n0.a.a.a.u0.b.f o() {
        return n0.a.a.a.u0.b.f.INTERFACE;
    }

    @Override // n0.a.a.a.u0.b.a1.a
    public n0.a.a.a.u0.b.a1.h r() {
        Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
        return h.a.a;
    }

    public String toString() {
        String j2 = d().j();
        i.b(j2, "name.asString()");
        return j2;
    }

    @Override // n0.a.a.a.u0.b.e
    public boolean u() {
        return false;
    }

    @Override // n0.a.a.a.u0.b.n
    public m0 v() {
        m0 m0Var = m0.a;
        i.b(m0Var, "SourceElement.NO_SOURCE");
        return m0Var;
    }

    @Override // n0.a.a.a.u0.b.e
    public /* bridge */ /* synthetic */ n0.a.a.a.u0.b.d w0() {
        return null;
    }

    @Override // n0.a.a.a.u0.b.e
    public n0.a.a.a.u0.j.w.i x0() {
        return i.b.b;
    }

    @Override // n0.a.a.a.u0.b.e, n0.a.a.a.u0.b.i
    public List<r0> z() {
        return this.l;
    }
}
