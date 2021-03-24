package n0.a.a.a.u0.b.c1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n0.a.a.a.u0.b.a;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.c1.o0;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.k;
import n0.a.a.a.u0.b.m;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.v;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.x0;
import n0.a.a.a.u0.b.y0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.m.b1;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.o.l;
import n0.v.f;
import n0.z.c.i;

public abstract class s extends n implements n0.a.a.a.u0.b.s {
    public boolean A;
    public boolean B;
    public Collection<? extends n0.a.a.a.u0.b.s> C;
    public volatile n0.z.b.a<Collection<n0.a.a.a.u0.b.s>> D;
    public final n0.a.a.a.u0.b.s E;
    public final b.a F;
    public n0.a.a.a.u0.b.s G;
    public Map<a.AbstractC0123a<?>, Object> H;
    public List<r0> j;
    public List<w0> k;
    public d0 l;
    public i0 m;
    public i0 n;
    public v o;
    public z0 p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public class a implements n0.z.b.a<Collection<n0.a.a.a.u0.b.s>> {
        public final /* synthetic */ d1 f;

        public a(d1 d1Var) {
            s.this = r1;
            this.f = d1Var;
        }

        @Override // n0.z.b.a
        public Collection<n0.a.a.a.u0.b.s> invoke() {
            l lVar = new l();
            for (n0.a.a.a.u0.b.s sVar : s.this.g()) {
                lVar.add(sVar.e(this.f));
            }
            return lVar;
        }
    }

    public static class b implements n0.z.b.a<List<x0>> {
        public final /* synthetic */ List f;

        public b(List list) {
            this.f = list;
        }

        @Override // n0.z.b.a
        public List<x0> invoke() {
            return this.f;
        }
    }

    public class c implements s.a<n0.a.a.a.u0.b.s> {
        public b1 a;
        public k b;
        public v c;
        public z0 d;
        public n0.a.a.a.u0.b.s e;
        public b.a f;
        public List<w0> g;
        public i0 h;
        public i0 i;
        public d0 j;
        public d k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public List<r0> q;
        public h r;
        public boolean s;
        public Map<a.AbstractC0123a<?>, Object> t;
        public Boolean u;
        public boolean v;
        public final /* synthetic */ s w;

        public c(s sVar, b1 b1Var, k kVar, v vVar, z0 z0Var, b.a aVar, List<w0> list, i0 i0Var, d0 d0Var, d dVar) {
            if (b1Var == null) {
                a(0);
                throw null;
            } else if (kVar == null) {
                a(1);
                throw null;
            } else if (vVar == null) {
                a(2);
                throw null;
            } else if (z0Var == null) {
                a(3);
                throw null;
            } else if (aVar == null) {
                a(4);
                throw null;
            } else if (list == null) {
                a(5);
                throw null;
            } else if (d0Var != null) {
                this.w = sVar;
                this.e = null;
                this.i = sVar.n;
                this.l = true;
                this.m = false;
                this.n = false;
                this.o = false;
                this.p = sVar.x;
                this.q = null;
                this.r = null;
                this.s = sVar.y;
                this.t = new LinkedHashMap();
                this.u = null;
                this.v = false;
                this.a = b1Var;
                this.b = kVar;
                this.c = vVar;
                this.d = z0Var;
                this.f = aVar;
                this.g = list;
                this.h = i0Var;
                this.j = d0Var;
                this.k = null;
            } else {
                a(6);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i2) {
            String str;
            int i3;
            switch (i2) {
                case 8:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                case 19:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 33:
                case 35:
                case 37:
                case 38:
                case 39:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 9:
                case 11:
                case 13:
                case 16:
                case 18:
                case 20:
                case 22:
                case 32:
                case 34:
                case 36:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i2) {
                case 8:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                case 19:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 33:
                case 35:
                case 37:
                case 38:
                case 39:
                    i3 = 2;
                    break;
                case 9:
                case 11:
                case 13:
                case 16:
                case 18:
                case 20:
                case 22:
                case 32:
                case 34:
                case 36:
                default:
                    i3 = 3;
                    break;
            }
            Object[] objArr = new Object[i3];
            switch (i2) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 13:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newReturnType";
                    break;
                case 7:
                    objArr[0] = "owner";
                    break;
                case 8:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                case 19:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 33:
                case 35:
                case 37:
                case 38:
                case 39:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 9:
                    objArr[0] = "modality";
                    break;
                case 11:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "name";
                    break;
                case 18:
                case 20:
                    objArr[0] = "parameters";
                    break;
                case 22:
                    objArr[0] = "type";
                    break;
                case 32:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 34:
                default:
                    objArr[0] = "substitution";
                    break;
                case 36:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i2) {
                case 8:
                    objArr[1] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 16:
                case 18:
                case 20:
                case 22:
                case 32:
                case 34:
                case 36:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[1] = "setModality";
                    break;
                case 12:
                    objArr[1] = "setVisibility";
                    break;
                case 14:
                    objArr[1] = "setKind";
                    break;
                case 15:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 17:
                    objArr[1] = "setName";
                    break;
                case 19:
                    objArr[1] = "setValueParameters";
                    break;
                case 21:
                    objArr[1] = "setTypeParameters";
                    break;
                case 23:
                    objArr[1] = "setReturnType";
                    break;
                case 24:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 25:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 26:
                    objArr[1] = "setOriginal";
                    break;
                case 27:
                    objArr[1] = "setSignatureChange";
                    break;
                case 28:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 29:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 30:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 31:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 33:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 35:
                    objArr[1] = "setSubstitution";
                    break;
                case 37:
                    objArr[1] = "putUserData";
                    break;
                case 38:
                    objArr[1] = "getSubstitution";
                    break;
                case 39:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i2) {
                case 7:
                    objArr[2] = "setOwner";
                    break;
                case 8:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                case 19:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 33:
                case 35:
                case 37:
                case 38:
                case 39:
                    break;
                case 9:
                    objArr[2] = "setModality";
                    break;
                case 11:
                    objArr[2] = "setVisibility";
                    break;
                case 13:
                    objArr[2] = "setKind";
                    break;
                case 16:
                    objArr[2] = "setName";
                    break;
                case 18:
                    objArr[2] = "setValueParameters";
                    break;
                case 20:
                    objArr[2] = "setTypeParameters";
                    break;
                case 22:
                    objArr[2] = "setReturnType";
                    break;
                case 32:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 34:
                    objArr[2] = "setSubstitution";
                    break;
                case 36:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String format = String.format(str, objArr);
            switch (i2) {
                case 8:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                case 19:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 33:
                case 35:
                case 37:
                case 38:
                case 39:
                    throw new IllegalStateException(format);
                case 9:
                case 11:
                case 13:
                case 16:
                case 18:
                case 20:
                case 22:
                case 32:
                case 34:
                case 36:
                default:
                    throw new IllegalArgumentException(format);
            }
        }

        @Override // n0.a.a.a.u0.b.s.a
        public n0.a.a.a.u0.b.s g() {
            return this.w.P0(this);
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> h(List list) {
            this.g = list;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> i(z0 z0Var) {
            if (z0Var != null) {
                this.d = z0Var;
                return this;
            }
            a(11);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> j(b1 b1Var) {
            if (b1Var != null) {
                this.a = b1Var;
                return this;
            }
            a(34);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> k(List list) {
            this.q = list;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> l(k kVar) {
            if (kVar != null) {
                this.b = kVar;
                return this;
            }
            a(7);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> m() {
            this.p = true;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> n(v vVar) {
            if (vVar != null) {
                this.c = vVar;
                return this;
            }
            a(9);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> o(b.a aVar) {
            if (aVar != null) {
                this.f = aVar;
                return this;
            }
            a(13);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> p(i0 i0Var) {
            this.i = i0Var;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> q() {
            this.n = true;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> r(h hVar) {
            if (hVar != null) {
                this.r = hVar;
                return this;
            }
            a(32);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> s(d0 d0Var) {
            if (d0Var != null) {
                this.j = d0Var;
                return this;
            }
            a(22);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> t(d dVar) {
            if (dVar != null) {
                this.k = dVar;
                return this;
            }
            a(16);
            throw null;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> u(n0.a.a.a.u0.b.b bVar) {
            this.e = (n0.a.a.a.u0.b.s) bVar;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> v() {
            this.s = true;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> w(boolean z) {
            this.l = z;
            return this;
        }

        @Override // n0.a.a.a.u0.b.s.a
        public s.a<n0.a.a.a.u0.b.s> x() {
            this.m = true;
            return this;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(k kVar, n0.a.a.a.u0.b.s sVar, h hVar, d dVar, b.a aVar, m0 m0Var) {
        super(kVar, hVar, dVar, m0Var);
        if (kVar == null) {
            Z(0);
            throw null;
        } else if (hVar == null) {
            Z(1);
            throw null;
        } else if (dVar == null) {
            Z(2);
            throw null;
        } else if (aVar == null) {
            Z(3);
            throw null;
        } else if (m0Var != null) {
            this.p = y0.i;
            this.q = false;
            this.r = false;
            this.s = false;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.z = false;
            this.A = true;
            this.B = false;
            this.C = null;
            this.D = null;
            this.G = null;
            this.H = null;
            this.E = sVar == null ? this : sVar;
            this.F = aVar;
        } else {
            Z(4);
            throw null;
        }
    }

    public static List<w0> R0(n0.a.a.a.u0.b.s sVar, List<w0> list, d1 d1Var, boolean z2, boolean z3, boolean[] zArr) {
        if (list == null) {
            Z(28);
            throw null;
        } else if (d1Var != null) {
            ArrayList arrayList = new ArrayList(list.size());
            for (w0 w0Var : list) {
                d0 b2 = w0Var.b();
                j1 j1Var = j1.IN_VARIANCE;
                d0 k2 = d1Var.k(b2, j1Var);
                d0 P = w0Var.P();
                d0 k3 = P == null ? null : d1Var.k(P, j1Var);
                if (k2 == null) {
                    return null;
                }
                if (!((k2 == w0Var.b() && P == k3) || zArr == null)) {
                    zArr[0] = true;
                }
                b bVar = w0Var instanceof o0.a ? new b((List) ((o0.a) w0Var).q.getValue()) : null;
                w0 w0Var2 = z2 ? null : w0Var;
                int s2 = w0Var.s();
                h r2 = w0Var.r();
                d d = w0Var.d();
                boolean h0 = w0Var.h0();
                boolean D2 = w0Var.D();
                boolean H0 = w0Var.H0();
                m0 v2 = z3 ? w0Var.v() : m0.a;
                if (sVar == null) {
                    i.f("containingDeclaration");
                    throw null;
                } else if (r2 == null) {
                    i.f("annotations");
                    throw null;
                } else if (d == null) {
                    i.f("name");
                    throw null;
                } else if (v2 != null) {
                    arrayList.add(bVar == null ? new o0(sVar, w0Var2, s2, r2, d, k2, h0, D2, H0, k3, v2) : new o0.a(sVar, w0Var2, s2, r2, d, k2, h0, D2, H0, k3, v2, bVar));
                } else {
                    i.f("source");
                    throw null;
                }
            }
            return arrayList;
        } else {
            Z(29);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 11:
            case 15:
            case 20:
            case 22:
            case 23:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                i2 = 2;
                break;
            case 9:
            case 10:
            case 11:
            case 15:
            case 20:
            case 22:
            case 23:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "typeParameters";
                break;
            case 6:
            case 26:
            case 28:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 7:
            case 9:
                objArr[0] = "visibility";
                break;
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 10:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 11:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 15:
                objArr[0] = "overriddenDescriptors";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
            case 27:
            case 29:
                objArr[0] = "substitutor";
                break;
            case 23:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 8:
                objArr[1] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 15:
            case 20:
            case 22:
            case 23:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 12:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 13:
                objArr[1] = "getModality";
                break;
            case 14:
                objArr[1] = "getVisibility";
                break;
            case 16:
                objArr[1] = "getTypeParameters";
                break;
            case 17:
                objArr[1] = "getValueParameters";
                break;
            case 18:
                objArr[1] = "getOriginal";
                break;
            case 19:
                objArr[1] = "getKind";
                break;
            case 21:
                objArr[1] = "newCopyBuilder";
                break;
            case 24:
                objArr[1] = "copy";
                break;
            case 25:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
                objArr[2] = "initialize";
                break;
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setReturnType";
                break;
            case 11:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 15:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "newCopyBuilder";
                break;
            case 23:
                objArr[2] = "doSubstitute";
                break;
            case 26:
            case 27:
            case 28:
            case 29:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 8:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 25:
                throw new IllegalStateException(format);
            case 9:
            case 10:
            case 11:
            case 15:
            case 20:
            case 22:
            case 23:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // n0.a.a.a.u0.b.a
    public List<r0> A() {
        List<r0> list = this.j;
        if (list != null) {
            return list;
        }
        Z(16);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.s
    public boolean C0() {
        return this.y;
    }

    @Override // n0.a.a.a.u0.b.s
    public n0.a.a.a.u0.b.s E() {
        return this.G;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean H() {
        return this.s;
    }

    @Override // n0.a.a.a.u0.b.a
    public i0 I() {
        return this.n;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean I0() {
        return this.w;
    }

    public abstract s J0(k kVar, n0.a.a.a.u0.b.s sVar, b.a aVar, d dVar, h hVar, m0 m0Var);

    @Override // n0.a.a.a.u0.b.a
    public <V> V N(a.AbstractC0123a<V> aVar) {
        Map<a.AbstractC0123a<?>, Object> map = this.H;
        if (map == null) {
            return null;
        }
        return (V) map.get(aVar);
    }

    @Override // n0.a.a.a.u0.b.s
    public boolean N0() {
        if (this.r) {
            return true;
        }
        for (n0.a.a.a.u0.b.s sVar : g0().g()) {
            if (sVar.N0()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: n0.a.a.a.u0.b.i0 */
    /* JADX WARN: Multi-variable type inference failed */
    public n0.a.a.a.u0.b.s P0(c cVar) {
        m0 m0Var;
        i0 i0Var;
        i0 i0Var2;
        d0 k2;
        n0.z.b.a<Collection<n0.a.a.a.u0.b.s>> aVar;
        n0.a.a.a.u0.b.s sVar;
        boolean[] zArr = new boolean[1];
        h C2 = cVar.r != null ? m0.k.a.a.C(r(), cVar.r) : r();
        k kVar = cVar.b;
        n0.a.a.a.u0.b.s sVar2 = cVar.e;
        b.a aVar2 = cVar.f;
        d dVar = cVar.k;
        if (cVar.n) {
            if (sVar2 != null) {
                sVar = sVar2;
            } else {
                sVar = g0();
            }
            m0Var = sVar.v();
        } else {
            m0Var = m0.a;
        }
        if (m0Var != null) {
            s J0 = J0(kVar, sVar2, aVar2, dVar, C2, m0Var);
            List<r0> list = cVar.q;
            if (list == null) {
                list = A();
            }
            zArr[0] = zArr[0] | (!list.isEmpty());
            ArrayList arrayList = new ArrayList(list.size());
            d1 S2 = m0.k.a.a.S2(list, cVar.a, J0, arrayList, zArr);
            if (S2 == null) {
                return null;
            }
            i0 i0Var3 = cVar.h;
            if (i0Var3 != null) {
                d0 k3 = S2.k(i0Var3.b(), j1.IN_VARIANCE);
                if (k3 == null) {
                    return null;
                }
                i0 i0Var4 = new i0(J0, new n0.a.a.a.u0.j.w.o.b(J0, k3, cVar.h.getValue()), cVar.h.r());
                zArr[0] = (k3 != cVar.h.b()) | zArr[0];
                i0Var = i0Var4;
            } else {
                i0Var = null;
            }
            i0 i0Var5 = cVar.i;
            if (i0Var5 != 0) {
                i0 e = i0Var5.e(S2);
                if (e == null) {
                    return null;
                }
                zArr[0] = zArr[0] | (e != cVar.i);
                i0Var2 = e;
            } else {
                i0Var2 = null;
            }
            List<w0> R0 = R0(J0, cVar.g, S2, cVar.o, cVar.n, zArr);
            if (R0 == null || (k2 = S2.k(cVar.j, j1.OUT_VARIANCE)) == null) {
                return null;
            }
            zArr[0] = zArr[0] | (k2 != cVar.j);
            if (!zArr[0] && cVar.v) {
                return this;
            }
            J0.V0(i0Var, i0Var2, arrayList, R0, k2, cVar.c, cVar.d);
            J0.q = this.q;
            J0.r = this.r;
            J0.s = this.s;
            J0.t = this.t;
            J0.u = this.u;
            J0.z = this.z;
            J0.v = this.v;
            J0.w = this.w;
            J0.Y0(this.A);
            J0.x = cVar.p;
            J0.y = cVar.s;
            Boolean bool = cVar.u;
            J0.Z0(bool != null ? bool.booleanValue() : this.B);
            if (!cVar.t.isEmpty() || this.H != null) {
                Map<a.AbstractC0123a<?>, Object> map = cVar.t;
                Map<a.AbstractC0123a<?>, Object> map2 = this.H;
                if (map2 != null) {
                    for (Map.Entry<a.AbstractC0123a<?>, Object> entry : map2.entrySet()) {
                        if (!map.containsKey(entry.getKey())) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (map.size() == 1) {
                    map = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
                }
                J0.H = map;
            }
            if (cVar.m || this.G != null) {
                n0.a.a.a.u0.b.s sVar3 = this.G;
                if (sVar3 == null) {
                    sVar3 = this;
                }
                J0.G = sVar3.e(S2);
            }
            if (cVar.l && !g0().g().isEmpty()) {
                if (cVar.a.f()) {
                    aVar = this.D;
                    if (aVar == null) {
                        J0.r0(g());
                    }
                } else {
                    aVar = new a(S2);
                }
                J0.D = aVar;
            }
            return J0;
        }
        Z(25);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a
    public i0 S() {
        return this.m;
    }

    public s V0(i0 i0Var, i0 i0Var2, List<? extends r0> list, List<w0> list2, d0 d0Var, v vVar, z0 z0Var) {
        if (list == null) {
            Z(5);
            throw null;
        } else if (list2 == null) {
            Z(6);
            throw null;
        } else if (z0Var != null) {
            this.j = f.V(list);
            this.k = f.V(list2);
            this.l = d0Var;
            this.o = vVar;
            this.p = z0Var;
            this.m = i0Var;
            this.n = i0Var2;
            for (int i = 0; i < list.size(); i++) {
                r0 r0Var = (r0) list.get(i);
                if (r0Var.s() != i) {
                    throw new IllegalStateException(r0Var + " index is " + r0Var.s() + " but position is " + i);
                }
            }
            for (int i2 = 0; i2 < list2.size(); i2++) {
                w0 w0Var = list2.get(i2);
                if (w0Var.s() != i2 + 0) {
                    throw new IllegalStateException(w0Var + "index is " + w0Var.s() + " but position is " + i2);
                }
            }
            return this;
        } else {
            Z(7);
            throw null;
        }
    }

    public c W0(d1 d1Var) {
        if (d1Var != null) {
            return new c(this, d1Var.g(), c(), m(), h(), o(), j(), this.m, i(), null);
        }
        Z(22);
        throw null;
    }

    public <V> void X0(a.AbstractC0123a<V> aVar, Object obj) {
        if (this.H == null) {
            this.H = new LinkedHashMap();
        }
        this.H.put(aVar, obj);
    }

    @Override // n0.a.a.a.u0.b.a
    public boolean Y() {
        return this.B;
    }

    public void Y0(boolean z2) {
        this.A = z2;
    }

    public void Z0(boolean z2) {
        this.B = z2;
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.c1.n, n0.a.a.a.u0.b.c1.m, n0.a.a.a.u0.b.b, n0.a.a.a.u0.b.a, n0.a.a.a.u0.b.k
    /* renamed from: a */
    public n0.a.a.a.u0.b.s g0() {
        n0.a.a.a.u0.b.s sVar = this.E;
        n0.a.a.a.u0.b.s a2 = sVar == this ? this : sVar.a();
        if (a2 != null) {
            return a2;
        }
        Z(18);
        throw null;
    }

    public void a1(d0 d0Var) {
        if (d0Var != null) {
            this.l = d0Var;
        } else {
            Z(10);
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.o0
    public n0.a.a.a.u0.b.a e(d1 d1Var) {
        if (d1Var == null) {
            Z(20);
            throw null;
        } else if (d1Var.h()) {
            return this;
        } else {
            c W0 = W0(d1Var);
            W0.e = g0();
            W0.n = true;
            W0.v = true;
            return W0.g();
        }
    }

    @Override // n0.a.a.a.u0.b.s, n0.a.a.a.u0.b.b, n0.a.a.a.u0.b.a
    public Collection<? extends n0.a.a.a.u0.b.s> g() {
        n0.z.b.a<Collection<n0.a.a.a.u0.b.s>> aVar = this.D;
        if (aVar != null) {
            this.C = aVar.invoke();
            this.D = null;
        }
        Collection<? extends n0.a.a.a.u0.b.s> collection = this.C;
        if (collection == null) {
            collection = Collections.emptyList();
        }
        if (collection != null) {
            return collection;
        }
        Z(12);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.o, n0.a.a.a.u0.b.u
    public z0 h() {
        z0 z0Var = this.p;
        if (z0Var != null) {
            return z0Var;
        }
        Z(14);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.a
    public d0 i() {
        return this.l;
    }

    @Override // n0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        return mVar.c(this, d);
    }

    @Override // n0.a.a.a.u0.b.a
    public List<w0> j() {
        List<w0> list = this.k;
        if (list != null) {
            return list;
        }
        Z(17);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.u
    public boolean j0() {
        return this.v;
    }

    @Override // n0.a.a.a.u0.b.u
    public v m() {
        v vVar = this.o;
        if (vVar != null) {
            return vVar;
        }
        Z(13);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.b
    public b.a o() {
        b.a aVar = this.F;
        if (aVar != null) {
            return aVar;
        }
        Z(19);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.s
    public boolean p0() {
        return this.x;
    }

    @Override // n0.a.a.a.u0.b.s
    public boolean q0() {
        return this.z;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends n0.a.a.a.u0.b.b> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // n0.a.a.a.u0.b.b
    public void r0(Collection<? extends n0.a.a.a.u0.b.b> collection) {
        if (collection != 0) {
            this.C = collection;
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((n0.a.a.a.u0.b.s) it.next()).C0()) {
                    this.y = true;
                    return;
                }
            }
            return;
        }
        Z(15);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.s
    public boolean s0() {
        return this.u;
    }

    @Override // n0.a.a.a.u0.b.s
    public boolean t0() {
        if (this.q) {
            return true;
        }
        for (n0.a.a.a.u0.b.s sVar : g0().g()) {
            if (sVar.t0()) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.a.a.a.u0.b.s
    public boolean u() {
        return this.t;
    }

    /* renamed from: v0 */
    public n0.a.a.a.u0.b.s O0(k kVar, v vVar, z0 z0Var, b.a aVar, boolean z2) {
        n0.a.a.a.u0.b.s g = w().l(kVar).n(vVar).i(z0Var).o(aVar).w(z2).g();
        if (g != null) {
            return g;
        }
        Z(24);
        throw null;
    }

    @Override // n0.a.a.a.u0.b.s
    public s.a<? extends n0.a.a.a.u0.b.s> w() {
        return W0(d1.b);
    }
}
