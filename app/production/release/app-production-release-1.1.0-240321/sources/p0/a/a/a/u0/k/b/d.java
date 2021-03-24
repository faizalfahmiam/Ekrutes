package p0.a.a.a.u0.k.b;

import java.util.ArrayList;
import java.util.List;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.x;
import p0.a.a.a.u0.e.b;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.e.q;
import p0.a.a.a.u0.e.s;
import p0.a.a.a.u0.e.u;
import p0.a.a.a.u0.h.h;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.j.s.g;
import p0.a.a.a.u0.k.a;
import p0.a.a.a.u0.k.b.y;
import p0.a.a.a.u0.m.d0;
import p0.v.l;
import p0.z.c.i;

public final class d implements c<c, g<?>> {
    public final e a;
    public final a b;

    public d(w wVar, x xVar, a aVar) {
        if (aVar != null) {
            this.b = aVar;
            this.a = new e(wVar, xVar);
            return;
        }
        i.f("protocol");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> a(s sVar, p0.a.a.a.u0.e.z.c cVar) {
        if (sVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar != null) {
            Iterable<b> iterable = (List) sVar.l(this.b.l);
            if (iterable == null) {
                iterable = l.f;
            }
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (b bVar : iterable) {
                arrayList.add(this.a.a(bVar, cVar));
            }
            return arrayList;
        } else {
            i.f("nameResolver");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> b(y yVar, n nVar) {
        if (nVar != null) {
            return l.f;
        }
        i.f("proto");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> c(y yVar, p pVar, b bVar) {
        if (pVar == null) {
            i.f("proto");
            throw null;
        } else if (bVar != null) {
            return l.f;
        } else {
            i.f("kind");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> d(y yVar, p pVar, b bVar, int i, u uVar) {
        if (yVar == null) {
            i.f("container");
            throw null;
        } else if (pVar == null) {
            i.f("callableProto");
            throw null;
        } else if (bVar == null) {
            i.f("kind");
            throw null;
        } else if (uVar != null) {
            Iterable<b> iterable = (List) uVar.l(this.b.j);
            if (iterable == null) {
                iterable = l.f;
            }
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (b bVar2 : iterable) {
                arrayList.add(this.a.a(bVar2, yVar.a));
            }
            return arrayList;
        } else {
            i.f("proto");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> e(y yVar, n nVar) {
        if (nVar != null) {
            return l.f;
        }
        i.f("proto");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> f(y.a aVar) {
        if (aVar != null) {
            Iterable<b> iterable = (List) aVar.g.l(this.b.c);
            if (iterable == null) {
                iterable = l.f;
            }
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (b bVar : iterable) {
                arrayList.add(this.a.a(bVar, aVar.a));
            }
            return arrayList;
        }
        i.f("container");
        throw null;
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> g(q qVar, p0.a.a.a.u0.e.z.c cVar) {
        if (qVar == null) {
            i.f("proto");
            throw null;
        } else if (cVar != null) {
            Iterable<b> iterable = (List) qVar.l(this.b.k);
            if (iterable == null) {
                iterable = l.f;
            }
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (b bVar : iterable) {
                arrayList.add(this.a.a(bVar, cVar));
            }
            return arrayList;
        } else {
            i.f("nameResolver");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> h(y yVar, p pVar, b bVar) {
        Object obj;
        h.d dVar;
        if (pVar == null) {
            i.f("proto");
            throw null;
        } else if (bVar != null) {
            if (pVar instanceof p0.a.a.a.u0.e.d) {
                dVar = (p0.a.a.a.u0.e.d) pVar;
                obj = this.b.b;
            } else if (pVar instanceof p0.a.a.a.u0.e.i) {
                dVar = (p0.a.a.a.u0.e.i) pVar;
                obj = this.b.d;
            } else if (pVar instanceof n) {
                int ordinal = bVar.ordinal();
                if (ordinal == 1) {
                    dVar = (n) pVar;
                    obj = this.b.e;
                } else if (ordinal == 2) {
                    dVar = (n) pVar;
                    obj = this.b.f;
                } else if (ordinal == 3) {
                    dVar = (n) pVar;
                    obj = this.b.g;
                } else {
                    throw new IllegalStateException("Unsupported callable kind with property proto".toString());
                }
            } else {
                throw new IllegalStateException(("Unknown message: " + pVar).toString());
            }
            Iterable<b> iterable = (List) dVar.l(obj);
            if (iterable == null) {
                iterable = l.f;
            }
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (b bVar2 : iterable) {
                arrayList.add(this.a.a(bVar2, yVar.a));
            }
            return arrayList;
        } else {
            i.f("kind");
            throw null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.a.a.a.u0.k.b.c
    public g<?> i(y yVar, n nVar, d0 d0Var) {
        if (yVar == null) {
            i.f("container");
            throw null;
        } else if (nVar != null) {
            b.C0170b.c cVar = (b.C0170b.c) o0.k.a.a.E0(nVar, this.b.i);
            if (cVar != null) {
                return this.a.c(d0Var, cVar, yVar.a);
            }
            return null;
        } else {
            i.f("proto");
            throw null;
        }
    }

    @Override // p0.a.a.a.u0.k.b.c
    public List<c> j(y yVar, p0.a.a.a.u0.e.g gVar) {
        if (yVar == null) {
            i.f("container");
            throw null;
        } else if (gVar != null) {
            Iterable<b> iterable = (List) gVar.l(this.b.h);
            if (iterable == null) {
                iterable = l.f;
            }
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(iterable, 10));
            for (b bVar : iterable) {
                arrayList.add(this.a.a(bVar, yVar.a));
            }
            return arrayList;
        } else {
            i.f("proto");
            throw null;
        }
    }
}
