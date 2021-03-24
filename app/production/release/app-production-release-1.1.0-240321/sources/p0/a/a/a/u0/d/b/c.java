package p0.a.a.a.u0.d.b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.b.x;
import p0.a.a.a.u0.d.b.l;
import p0.a.a.a.u0.e.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.j.s.g;
import p0.a.a.a.u0.j.s.h;
import p0.a.a.a.u0.j.s.k;
import p0.a.a.a.u0.j.s.l;
import p0.a.a.a.u0.j.s.s;
import p0.a.a.a.u0.k.b.e;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.d0;
import p0.v.f;
import p0.z.c.i;

public final class c extends a<p0.a.a.a.u0.b.a1.c, g<?>> {
    public final e d;
    public final w e;
    public final x f;

    public static final class a implements l.a {
        public final HashMap<d, g<?>> a = new HashMap<>();
        public final /* synthetic */ c b;
        public final /* synthetic */ p0.a.a.a.u0.b.e c;
        public final /* synthetic */ List d;
        public final /* synthetic */ m0 e;

        /* renamed from: p0.a.a.a.u0.d.b.c$a$a  reason: collision with other inner class name */
        public static final class C0157a implements l.a {
            public final /* synthetic */ l.a a;
            public final /* synthetic */ a b;
            public final /* synthetic */ l.a c;
            public final /* synthetic */ d d;
            public final /* synthetic */ ArrayList e;

            public C0157a(a aVar, l.a aVar2, d dVar, ArrayList arrayList) {
                this.b = aVar;
                this.c = aVar2;
                this.d = dVar;
                this.e = arrayList;
                this.a = aVar2;
            }

            @Override // p0.a.a.a.u0.d.b.l.a
            public void a() {
                this.c.a();
                this.b.a.put(this.d, new p0.a.a.a.u0.j.s.a((p0.a.a.a.u0.b.a1.c) f.O(this.e)));
            }

            @Override // p0.a.a.a.u0.d.b.l.a
            public void b(d dVar, p0.a.a.a.u0.j.s.f fVar) {
                if (dVar != null) {
                    this.a.b(dVar, fVar);
                } else {
                    i.f("name");
                    throw null;
                }
            }

            @Override // p0.a.a.a.u0.d.b.l.a
            public l.a c(d dVar, p0.a.a.a.u0.f.a aVar) {
                if (dVar != null) {
                    return this.a.c(dVar, aVar);
                }
                i.f("name");
                throw null;
            }

            @Override // p0.a.a.a.u0.d.b.l.a
            public void d(d dVar, Object obj) {
                this.a.d(dVar, obj);
            }

            @Override // p0.a.a.a.u0.d.b.l.a
            public void e(d dVar, p0.a.a.a.u0.f.a aVar, d dVar2) {
                if (dVar != null) {
                    this.a.e(dVar, aVar, dVar2);
                } else {
                    i.f("name");
                    throw null;
                }
            }

            @Override // p0.a.a.a.u0.d.b.l.a
            public l.b f(d dVar) {
                if (dVar != null) {
                    return this.a.f(dVar);
                }
                i.f("name");
                throw null;
            }
        }

        public static final class b implements l.b {
            public final ArrayList<g<?>> a = new ArrayList<>();
            public final /* synthetic */ a b;
            public final /* synthetic */ d c;

            public b(a aVar, d dVar) {
                this.b = aVar;
                this.c = dVar;
            }

            @Override // p0.a.a.a.u0.d.b.l.b
            public void a() {
                w0 p02 = o0.k.a.a.p0(this.c, this.b.c);
                if (p02 != null) {
                    HashMap<d, g<?>> hashMap = this.b.a;
                    d dVar = this.c;
                    List q = p0.a.a.a.u0.m.o1.c.q(this.a);
                    d0 b2 = p02.b();
                    i.b(b2, "parameter.type");
                    hashMap.put(dVar, new p0.a.a.a.u0.j.s.b(q, new h(b2)));
                }
            }

            @Override // p0.a.a.a.u0.d.b.l.b
            public void b(p0.a.a.a.u0.j.s.f fVar) {
                this.a.add(new s(fVar));
            }

            @Override // p0.a.a.a.u0.d.b.l.b
            public void c(Object obj) {
                this.a.add(this.b.g(this.c, obj));
            }

            @Override // p0.a.a.a.u0.d.b.l.b
            public void d(p0.a.a.a.u0.f.a aVar, d dVar) {
                this.a.add(new k(aVar, dVar));
            }
        }

        public a(c cVar, p0.a.a.a.u0.b.e eVar, List list, m0 m0Var) {
            this.b = cVar;
            this.c = eVar;
            this.d = list;
            this.e = m0Var;
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void a() {
            this.d.add(new p0.a.a.a.u0.b.a1.d(this.c.p(), this.a, this.e));
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void b(d dVar, p0.a.a.a.u0.j.s.f fVar) {
            if (dVar != null) {
                this.a.put(dVar, new s(fVar));
            } else {
                i.f("name");
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public l.a c(d dVar, p0.a.a.a.u0.f.a aVar) {
            if (dVar != null) {
                ArrayList arrayList = new ArrayList();
                c cVar = this.b;
                m0 m0Var = m0.a;
                i.b(m0Var, "SourceElement.NO_SOURCE");
                return new C0157a(this, cVar.s(aVar, m0Var, arrayList), dVar, arrayList);
            }
            i.f("name");
            throw null;
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void d(d dVar, Object obj) {
            if (dVar != null) {
                this.a.put(dVar, g(dVar, obj));
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public void e(d dVar, p0.a.a.a.u0.f.a aVar, d dVar2) {
            if (dVar != null) {
                this.a.put(dVar, new k(aVar, dVar2));
            } else {
                i.f("name");
                throw null;
            }
        }

        @Override // p0.a.a.a.u0.d.b.l.a
        public l.b f(d dVar) {
            if (dVar != null) {
                return new b(this, dVar);
            }
            i.f("name");
            throw null;
        }

        public final g<?> g(d dVar, Object obj) {
            g<?> b2 = p0.a.a.a.u0.j.s.i.b(obj);
            if (b2 != null) {
                return b2;
            }
            String str = "Unsupported annotation argument: " + dVar;
            if (str != null) {
                return new l.a(str);
            }
            i.f("message");
            throw null;
        }
    }

    public c(w wVar, x xVar, j jVar, k kVar) {
        super(jVar, kVar);
        this.e = wVar;
        this.f = xVar;
        this.d = new e(wVar, xVar);
    }

    @Override // p0.a.a.a.u0.d.b.a
    public l.a s(p0.a.a.a.u0.f.a aVar, m0 m0Var, List<p0.a.a.a.u0.b.a1.c> list) {
        if (aVar == null) {
            i.f("annotationClassId");
            throw null;
        } else if (m0Var == null) {
            i.f("source");
            throw null;
        } else if (list != null) {
            return new a(this, o0.k.a.a.k0(this.e, aVar, this.f), list, m0Var);
        } else {
            i.f("result");
            throw null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.a.a.a.u0.d.b.a
    public p0.a.a.a.u0.b.a1.c u(b bVar, p0.a.a.a.u0.e.z.c cVar) {
        return this.d.a(bVar, cVar);
    }
}
