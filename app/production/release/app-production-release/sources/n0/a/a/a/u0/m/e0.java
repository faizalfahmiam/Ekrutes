package n0.a.a.a.u0.m;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.c1.w;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.q0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.j.s.o;
import n0.a.a.a.u0.m.l1.f;
import n0.a.a.a.u0.m.u0;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class e0 {
    public static final e0 a = new e0();

    public static final class a {
        public final k0 a;
        public final v0 b;

        public a(k0 k0Var, v0 v0Var) {
            this.a = k0Var;
            this.b = v0Var;
        }
    }

    public static final class b extends j implements l<f, k0> {
        public final /* synthetic */ v0 g;
        public final /* synthetic */ List h;
        public final /* synthetic */ h i;
        public final /* synthetic */ boolean j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(v0 v0Var, List list, h hVar, boolean z) {
            super(1);
            this.g = v0Var;
            this.h = list;
            this.i = hVar;
            this.j = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public k0 i(f fVar) {
            a aVar;
            n0.a.a.a.u0.b.h e;
            f fVar2 = fVar;
            if (fVar2 != null) {
                v0 v0Var = this.g;
                List list = this.h;
                n0.a.a.a.u0.b.h d = v0Var.d();
                if (d == null || (e = fVar2.e(d)) == null) {
                    aVar = null;
                } else if (e instanceof q0) {
                    aVar = new a(e0.a((q0) e, list), null);
                } else {
                    v0 a = e.l().a(fVar2);
                    i.b(a, "descriptor.typeConstruct…refine(kotlinTypeRefiner)");
                    aVar = new a(null, a);
                }
                if (aVar == null) {
                    return null;
                }
                k0 k0Var = aVar.a;
                if (k0Var != null) {
                    return k0Var;
                }
                h hVar = this.i;
                v0 v0Var2 = aVar.b;
                if (v0Var2 != null) {
                    return e0.e(hVar, v0Var2, this.h, this.j, fVar2);
                }
                i.e();
                throw null;
            }
            i.f("refiner");
            throw null;
        }
    }

    public static final class c extends j implements l<f, k0> {
        public final /* synthetic */ v0 g;
        public final /* synthetic */ List h;
        public final /* synthetic */ h i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ n0.a.a.a.u0.j.w.i k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(v0 v0Var, List list, h hVar, boolean z, n0.a.a.a.u0.j.w.i iVar) {
            super(1);
            this.g = v0Var;
            this.h = list;
            this.i = hVar;
            this.j = z;
            this.k = iVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public k0 i(f fVar) {
            a aVar;
            n0.a.a.a.u0.b.h e;
            f fVar2 = fVar;
            if (fVar2 != null) {
                v0 v0Var = this.g;
                List list = this.h;
                n0.a.a.a.u0.b.h d = v0Var.d();
                if (d == null || (e = fVar2.e(d)) == null) {
                    aVar = null;
                } else if (e instanceof q0) {
                    aVar = new a(e0.a((q0) e, list), null);
                } else {
                    v0 a = e.l().a(fVar2);
                    i.b(a, "descriptor.typeConstruct…refine(kotlinTypeRefiner)");
                    aVar = new a(null, a);
                }
                if (aVar == null) {
                    return null;
                }
                k0 k0Var = aVar.a;
                if (k0Var != null) {
                    return k0Var;
                }
                h hVar = this.i;
                v0 v0Var2 = aVar.b;
                if (v0Var2 != null) {
                    return e0.f(hVar, v0Var2, this.h, this.j, this.k);
                }
                i.e();
                throw null;
            }
            i.f("kotlinTypeRefiner");
            throw null;
        }
    }

    public static final k0 a(q0 q0Var, List<? extends y0> list) {
        if (list != null) {
            s0 s0Var = new s0(u0.a.a, false);
            v0 l = q0Var.l();
            i.b(l, "typeAliasDescriptor.typeConstructor");
            List<r0> f = l.f();
            i.b(f, "typeAliasDescriptor.typeConstructor.parameters");
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(f, 10));
            for (T t : f) {
                i.b(t, "it");
                arrayList.add(t.a());
            }
            t0 t0Var = new t0(null, q0Var, list, n0.v.f.W(n0.v.f.d0(arrayList, list)), null);
            Objects.requireNonNull(h.c);
            h hVar = h.a.a;
            if (hVar != null) {
                return s0Var.c(t0Var, hVar, false, 0, true);
            }
            i.f("annotations");
            throw null;
        }
        i.f("arguments");
        throw null;
    }

    public static final i1 b(k0 k0Var, k0 k0Var2) {
        if (k0Var == null) {
            i.f("lowerBound");
            throw null;
        } else if (k0Var2 != null) {
            return i.a(k0Var, k0Var2) ? k0Var : new y(k0Var, k0Var2);
        } else {
            i.f("upperBound");
            throw null;
        }
    }

    public static final k0 c(h hVar, o oVar, boolean z) {
        if (hVar != null) {
            n0.v.l lVar = n0.v.l.f;
            n0.a.a.a.u0.j.w.i c2 = w.c("Scope for integer literal type", true);
            i.b(c2, "ErrorUtils.createErrorSc…eger literal type\", true)");
            return f(hVar, oVar, lVar, z, c2);
        }
        i.f("annotations");
        throw null;
    }

    public static final k0 d(h hVar, e eVar, List<? extends y0> list) {
        if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (eVar == null) {
            i.f("descriptor");
            throw null;
        } else if (list != null) {
            v0 l = eVar.l();
            i.b(l, "descriptor.typeConstructor");
            return e(hVar, l, list, false, null);
        } else {
            i.f("arguments");
            throw null;
        }
    }

    public static final k0 e(h hVar, v0 v0Var, List<? extends y0> list, boolean z, f fVar) {
        n0.a.a.a.u0.j.w.i c2;
        w wVar = null;
        if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (v0Var == null) {
            i.f("constructor");
            throw null;
        } else if (list == null) {
            i.f("arguments");
            throw null;
        } else if (!hVar.isEmpty() || !list.isEmpty() || z || v0Var.d() == null) {
            n0.a.a.a.u0.b.h d = v0Var.d();
            if (d instanceof r0) {
                c2 = d.p().y();
            } else if (d instanceof e) {
                if (fVar == null) {
                    fVar = n0.a.a.a.u0.j.u.b.j(n0.a.a.a.u0.j.u.b.k(d));
                }
                e eVar = (e) d;
                if (!list.isEmpty()) {
                    b1 b2 = x0.b.b(v0Var, list);
                    if (eVar != null) {
                        if (eVar instanceof w) {
                            wVar = eVar;
                        }
                        w wVar2 = wVar;
                        if (wVar2 == null || (c2 = wVar2.Z(b2, fVar)) == null) {
                            c2 = eVar.B(b2);
                            i.b(c2, "this.getMemberScope(\n   …ubstitution\n            )");
                        }
                    } else {
                        i.f("$this$getRefinedMemberScopeIfPossible");
                        throw null;
                    }
                } else if (eVar != null) {
                    if (eVar instanceof w) {
                        wVar = eVar;
                    }
                    w wVar3 = (w) wVar;
                    if (wVar3 == null || (c2 = wVar3.b0(fVar)) == null) {
                        c2 = eVar.F0();
                        i.b(c2, "this.unsubstitutedMemberScope");
                    }
                } else {
                    i.f("$this$getRefinedUnsubstitutedMemberScopeIfPossible");
                    throw null;
                }
            } else if (d instanceof q0) {
                StringBuilder s = m0.b.a.a.a.s("Scope for abbreviation: ");
                s.append(((q0) d).d());
                c2 = w.c(s.toString(), true);
                i.b(c2, "ErrorUtils.createErrorSc…{descriptor.name}\", true)");
            } else {
                throw new IllegalStateException("Unsupported classifier: " + d + " for constructor: " + v0Var);
            }
            return g(hVar, v0Var, list, z, c2, new b(v0Var, list, hVar, z));
        } else {
            n0.a.a.a.u0.b.h d2 = v0Var.d();
            if (d2 != null) {
                i.b(d2, "constructor.declarationDescriptor!!");
                k0 p = d2.p();
                i.b(p, "constructor.declarationDescriptor!!.defaultType");
                return p;
            }
            i.e();
            throw null;
        }
    }

    public static final k0 f(h hVar, v0 v0Var, List<? extends y0> list, boolean z, n0.a.a.a.u0.j.w.i iVar) {
        if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (v0Var == null) {
            i.f("constructor");
            throw null;
        } else if (list == null) {
            i.f("arguments");
            throw null;
        } else if (iVar != null) {
            l0 l0Var = new l0(v0Var, list, z, iVar, new c(v0Var, list, hVar, z, iVar));
            return hVar.isEmpty() ? l0Var : new m(l0Var, hVar);
        } else {
            i.f("memberScope");
            throw null;
        }
    }

    public static final k0 g(h hVar, v0 v0Var, List<? extends y0> list, boolean z, n0.a.a.a.u0.j.w.i iVar, l<? super f, ? extends k0> lVar) {
        if (hVar == null) {
            i.f("annotations");
            throw null;
        } else if (iVar == null) {
            i.f("memberScope");
            throw null;
        } else if (lVar != null) {
            l0 l0Var = new l0(v0Var, list, z, iVar, lVar);
            return hVar.isEmpty() ? l0Var : new m(l0Var, hVar);
        } else {
            i.f("refinedTypeFactory");
            throw null;
        }
    }
}
