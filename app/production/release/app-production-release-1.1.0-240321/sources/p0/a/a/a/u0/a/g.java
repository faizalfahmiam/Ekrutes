package p0.a.a.a.u0.a;

import com.karumi.dexter.R;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p0.a.a.a.u0.a.a;
import p0.a.a.a.u0.a.o.b;
import p0.a.a.a.u0.b.a1.h;
import p0.a.a.a.u0.b.b1.a;
import p0.a.a.a.u0.b.b1.c;
import p0.a.a.a.u0.b.c1.b0;
import p0.a.a.a.u0.b.f0;
import p0.a.a.a.u0.b.g0;
import p0.a.a.a.u0.b.h;
import p0.a.a.a.u0.b.h0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.b.y;
import p0.a.a.a.u0.b.z;
import p0.a.a.a.u0.j.w.i;
import p0.a.a.a.u0.l.b;
import p0.a.a.a.u0.l.j;
import p0.a.a.a.u0.m.a1;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.e0;
import p0.a.a.a.u0.m.f1;
import p0.a.a.a.u0.m.j1;
import p0.a.a.a.u0.m.k0;
import p0.a.a.a.u0.m.v0;
import p0.v.f;
import p0.z.b.l;

public abstract class g {
    public static final p0.a.a.a.u0.f.d e;
    public static final p0.a.a.a.u0.f.b f;
    public static final p0.a.a.a.u0.f.b g;
    public static final p0.a.a.a.u0.f.b h;
    public static final p0.a.a.a.u0.f.b i;
    public static final Set<p0.a.a.a.u0.f.b> j;
    public static final d k = new d();
    public static final p0.a.a.a.u0.f.d l = p0.a.a.a.u0.f.d.t("<built-ins module>");
    public b0 a;
    public final p0.a.a.a.u0.l.g<e> b;
    public final p0.a.a.a.u0.l.d<p0.a.a.a.u0.f.d, p0.a.a.a.u0.b.e> c;
    public final j d;

    public class a implements p0.z.b.a<Collection<p0.a.a.a.u0.b.b0>> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public Collection<p0.a.a.a.u0.b.b0> invoke() {
            return Arrays.asList(g.this.a.n0(g.f), g.this.a.n0(g.h), g.this.a.n0(g.i), g.this.a.n0(g.g));
        }
    }

    public class b implements p0.z.b.a<e> {
        public b() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public e invoke() {
            EnumMap enumMap = new EnumMap(i.class);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            i[] values = i.values();
            for (int i = 0; i < 8; i++) {
                i iVar = values[i];
                k0 b = g.b(g.this, iVar.l().j());
                k0 b2 = g.b(g.this, iVar.j().j());
                enumMap.put((Object) iVar, (Object) b2);
                hashMap.put(b, b2);
                hashMap2.put(b2, b);
            }
            return new e(enumMap, hashMap, hashMap2, null);
        }
    }

    public class c implements l<p0.a.a.a.u0.f.d, p0.a.a.a.u0.b.e> {
        public c() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public p0.a.a.a.u0.b.e i(p0.a.a.a.u0.f.d dVar) {
            p0.a.a.a.u0.f.d dVar2 = dVar;
            b0 b0Var = g.this.a;
            p0.a.a.a.u0.f.b bVar = g.f;
            i y = b0Var.n0(bVar).y();
            if (y != null) {
                h b = y.b(dVar2, p0.a.a.a.u0.c.a.d.g);
                if (b == null) {
                    StringBuilder s = o0.b.a.a.a.s("Built-in class ");
                    s.append(bVar.c(dVar2));
                    s.append(" is not found");
                    throw new AssertionError(s.toString());
                } else if (b instanceof p0.a.a.a.u0.b.e) {
                    return (p0.a.a.a.u0.b.e) b;
                } else {
                    throw new AssertionError("Must be a class descriptor " + dVar2 + ", but was " + b);
                }
            } else {
                g.a(10);
                throw null;
            }
        }
    }

    public static class d {
        public final p0.a.a.a.u0.f.b A;
        public final p0.a.a.a.u0.f.b B;
        public final p0.a.a.a.u0.f.b C;
        public final p0.a.a.a.u0.f.b D;
        public final p0.a.a.a.u0.f.b E;
        public final p0.a.a.a.u0.f.b F;
        public final p0.a.a.a.u0.f.b G;
        public final p0.a.a.a.u0.f.b H;
        public final p0.a.a.a.u0.f.b I;
        public final p0.a.a.a.u0.f.b J;
        public final p0.a.a.a.u0.f.b K;
        public final p0.a.a.a.u0.f.b L;
        public final p0.a.a.a.u0.f.b M;
        public final p0.a.a.a.u0.f.b N;
        public final p0.a.a.a.u0.f.b O;
        public final p0.a.a.a.u0.f.b P;
        public final p0.a.a.a.u0.f.b Q;
        public final p0.a.a.a.u0.f.b R;
        public final p0.a.a.a.u0.f.b S;
        public final p0.a.a.a.u0.f.b T;
        public final p0.a.a.a.u0.f.b U;
        public final p0.a.a.a.u0.f.b V;
        public final p0.a.a.a.u0.f.c W;
        public final p0.a.a.a.u0.f.c X;
        public final p0.a.a.a.u0.f.a Y;
        public final p0.a.a.a.u0.f.b Z;
        public final p0.a.a.a.u0.f.c a = e("Any");
        public final p0.a.a.a.u0.f.b a0;
        public final p0.a.a.a.u0.f.c b = e("Nothing");
        public final p0.a.a.a.u0.f.b b0;
        public final p0.a.a.a.u0.f.c c = e("Cloneable");
        public final p0.a.a.a.u0.f.b c0;
        public final p0.a.a.a.u0.f.c d;
        public final p0.a.a.a.u0.f.a d0;
        public final p0.a.a.a.u0.f.c e;
        public final p0.a.a.a.u0.f.a e0;
        public final p0.a.a.a.u0.f.c f;
        public final p0.a.a.a.u0.f.a f0;
        public final p0.a.a.a.u0.f.c g;
        public final p0.a.a.a.u0.f.a g0;
        public final p0.a.a.a.u0.f.c h;
        public final Set<p0.a.a.a.u0.f.d> h0;
        public final p0.a.a.a.u0.f.c i;
        public final Set<p0.a.a.a.u0.f.d> i0;
        public final p0.a.a.a.u0.f.c j;
        public final Map<p0.a.a.a.u0.f.c, i> j0;
        public final p0.a.a.a.u0.f.c k;
        public final Map<p0.a.a.a.u0.f.c, i> k0;
        public final p0.a.a.a.u0.f.c l;
        public final p0.a.a.a.u0.f.c m;
        public final p0.a.a.a.u0.f.c n;
        public final p0.a.a.a.u0.f.c o;
        public final p0.a.a.a.u0.f.c p;
        public final p0.a.a.a.u0.f.c q;
        public final p0.a.a.a.u0.f.b r;
        public final p0.a.a.a.u0.f.b s;
        public final p0.a.a.a.u0.f.b t;
        public final p0.a.a.a.u0.f.b u;
        public final p0.a.a.a.u0.f.b v;
        public final p0.a.a.a.u0.f.b w;
        public final p0.a.a.a.u0.f.b x;
        public final p0.a.a.a.u0.f.b y;
        public final p0.a.a.a.u0.f.b z;

        public d() {
            d("Suppress");
            this.d = e("Unit");
            this.e = e("CharSequence");
            this.f = e("String");
            this.g = e("Array");
            this.h = e("Boolean");
            this.i = e("Char");
            this.j = e("Byte");
            this.k = e("Short");
            this.l = e("Int");
            this.m = e("Long");
            this.n = e("Float");
            this.o = e("Double");
            this.p = e("Number");
            this.q = e("Enum");
            e("Function");
            this.r = d("Throwable");
            this.s = d("Comparable");
            f("IntRange");
            f("LongRange");
            this.t = d("Deprecated");
            this.u = d("DeprecationLevel");
            this.v = d("ReplaceWith");
            this.w = d("ExtensionFunctionType");
            this.x = d("ParameterName");
            this.y = d("Annotation");
            this.z = b("Target");
            this.A = b("AnnotationTarget");
            this.B = b("AnnotationRetention");
            this.C = b("Retention");
            this.D = b("Repeatable");
            this.E = b("MustBeDocumented");
            this.F = d("UnsafeVariance");
            d("PublishedApi");
            this.G = c("Iterator");
            this.H = c("Iterable");
            this.I = c("Collection");
            this.J = c("List");
            this.K = c("ListIterator");
            this.L = c("Set");
            p0.a.a.a.u0.f.b c2 = c("Map");
            this.M = c2;
            this.N = c2.c(p0.a.a.a.u0.f.d.n("Entry"));
            this.O = c("MutableIterator");
            this.P = c("MutableIterable");
            this.Q = c("MutableCollection");
            this.R = c("MutableList");
            this.S = c("MutableListIterator");
            this.T = c("MutableSet");
            p0.a.a.a.u0.f.b c3 = c("MutableMap");
            this.U = c3;
            this.V = c3.c(p0.a.a.a.u0.f.d.n("MutableEntry"));
            this.W = g("KClass");
            g("KCallable");
            g("KProperty0");
            g("KProperty1");
            g("KProperty2");
            g("KMutableProperty0");
            g("KMutableProperty1");
            g("KMutableProperty2");
            p0.a.a.a.u0.f.c g2 = g(k.b);
            this.X = g2;
            g(k.c);
            this.Y = p0.a.a.a.u0.f.a.l(g2.i());
            g("KDeclarationContainer");
            p0.a.a.a.u0.f.b d2 = d("UByte");
            this.Z = d2;
            p0.a.a.a.u0.f.b d3 = d("UShort");
            this.a0 = d3;
            p0.a.a.a.u0.f.b d4 = d("UInt");
            this.b0 = d4;
            p0.a.a.a.u0.f.b d5 = d("ULong");
            this.c0 = d5;
            this.d0 = p0.a.a.a.u0.f.a.l(d2);
            this.e0 = p0.a.a.a.u0.f.a.l(d3);
            this.f0 = p0.a.a.a.u0.f.a.l(d4);
            this.g0 = p0.a.a.a.u0.f.a.l(d5);
            i.values();
            this.h0 = new HashSet(p0.a.a.a.u0.m.o1.c.m(8));
            i.values();
            this.i0 = new HashSet(p0.a.a.a.u0.m.o1.c.m(8));
            i.values();
            this.j0 = p0.a.a.a.u0.m.o1.c.a0(8);
            i.values();
            this.k0 = p0.a.a.a.u0.m.o1.c.a0(8);
            i[] values = i.values();
            for (int i2 = 0; i2 < 8; i2++) {
                i iVar = values[i2];
                this.h0.add(iVar.l());
                this.i0.add(iVar.j());
                this.j0.put(e(iVar.l().j()), iVar);
                this.k0.put(e(iVar.j().j()), iVar);
            }
        }

        public static /* synthetic */ void a(int i2) {
            String str = (i2 == 1 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i2 == 1 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11) ? 2 : 3)];
            if (i2 == 1 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames";
            } else {
                objArr[0] = "simpleName";
            }
            if (i2 == 1) {
                objArr[1] = "fqNameUnsafe";
            } else if (i2 == 3) {
                objArr[1] = "fqName";
            } else if (i2 == 5) {
                objArr[1] = "collectionsFqName";
            } else if (i2 == 7) {
                objArr[1] = "rangesFqName";
            } else if (i2 == 9) {
                objArr[1] = "reflect";
            } else if (i2 != 11) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$FqNames";
            } else {
                objArr[1] = "annotationName";
            }
            switch (i2) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                    break;
                case 2:
                    objArr[2] = "fqName";
                    break;
                case 4:
                    objArr[2] = "collectionsFqName";
                    break;
                case 6:
                    objArr[2] = "rangesFqName";
                    break;
                case 8:
                    objArr[2] = "reflect";
                    break;
                case 10:
                    objArr[2] = "annotationName";
                    break;
                default:
                    objArr[2] = "fqNameUnsafe";
                    break;
            }
            String format = String.format(str, objArr);
            if (i2 == 1 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 9 || i2 == 11) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        public static p0.a.a.a.u0.f.b b(String str) {
            return g.g.c(p0.a.a.a.u0.f.d.n(str));
        }

        public static p0.a.a.a.u0.f.b c(String str) {
            return g.h.c(p0.a.a.a.u0.f.d.n(str));
        }

        public static p0.a.a.a.u0.f.b d(String str) {
            if (str != null) {
                return g.f.c(p0.a.a.a.u0.f.d.n(str));
            }
            a(2);
            throw null;
        }

        public static p0.a.a.a.u0.f.c e(String str) {
            if (str != null) {
                p0.a.a.a.u0.f.c i2 = d(str).i();
                if (i2 != null) {
                    return i2;
                }
                a(1);
                throw null;
            }
            a(0);
            throw null;
        }

        public static p0.a.a.a.u0.f.c f(String str) {
            p0.a.a.a.u0.f.c i2 = g.i.c(p0.a.a.a.u0.f.d.n(str)).i();
            if (i2 != null) {
                return i2;
            }
            a(7);
            throw null;
        }

        public static p0.a.a.a.u0.f.c g(String str) {
            p0.a.a.a.u0.f.c i2 = k.a.c(p0.a.a.a.u0.f.d.n(str)).i();
            if (i2 != null) {
                return i2;
            }
            a(9);
            throw null;
        }
    }

    public static class e {
        public final Map<i, k0> a;
        public final Map<d0, k0> b;
        public final Map<k0, k0> c;

        public e(Map map, Map map2, Map map3, a aVar) {
            this.a = map;
            this.b = map2;
            this.c = map3;
        }
    }

    static {
        p0.a.a.a.u0.f.d n = p0.a.a.a.u0.f.d.n("kotlin");
        e = n;
        p0.a.a.a.u0.f.b j2 = p0.a.a.a.u0.f.b.j(n);
        f = j2;
        p0.a.a.a.u0.f.b c2 = j2.c(p0.a.a.a.u0.f.d.n("annotation"));
        g = c2;
        p0.a.a.a.u0.f.b c3 = j2.c(p0.a.a.a.u0.f.d.n("collections"));
        h = c3;
        p0.a.a.a.u0.f.b c4 = j2.c(p0.a.a.a.u0.f.d.n("ranges"));
        i = c4;
        j2.c(p0.a.a.a.u0.f.d.n("text"));
        j = f.M(j2, c3, c4, c2, k.a, j2.c(p0.a.a.a.u0.f.d.n("internal")), p0.a.a.a.u0.j.g.c);
    }

    public g(j jVar) {
        this.d = jVar;
        jVar.a(new a());
        this.b = jVar.a(new b());
        this.c = jVar.g(new c());
    }

    public static boolean A(d0 d0Var) {
        if (d0Var != null) {
            return C(d0Var, k.g);
        }
        a(84);
        throw null;
    }

    public static boolean B(k kVar) {
        if (kVar != null) {
            return p0.a.a.a.u0.j.g.k(kVar, b.class, false) != null;
        }
        a(8);
        throw null;
    }

    public static boolean C(d0 d0Var, p0.a.a.a.u0.f.c cVar) {
        if (d0Var == null) {
            a(93);
            throw null;
        } else if (cVar != null) {
            return M(d0Var.W0(), cVar);
        } else {
            a(94);
            throw null;
        }
    }

    public static boolean D(d0 d0Var, p0.a.a.a.u0.f.c cVar) {
        if (d0Var == null) {
            a(125);
            throw null;
        } else if (cVar != null) {
            return C(d0Var, cVar) && !d0Var.X0();
        } else {
            a(126);
            throw null;
        }
    }

    public static boolean E(k kVar) {
        if (kVar.a().r().q(k.t)) {
            return true;
        }
        if (!(kVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) kVar;
        boolean O = f0Var.O();
        g0 q = f0Var.q();
        h0 L0 = f0Var.L0();
        if (q != null && E(q)) {
            if (O) {
                return L0 != null && E(L0);
            }
            return true;
        }
    }

    public static boolean F(d0 d0Var, p0.a.a.a.u0.f.c cVar) {
        if (d0Var == null) {
            a(R.styleable.AppCompatTheme_textAppearanceListItem);
            throw null;
        } else if (cVar != null) {
            return !d0Var.X0() && C(d0Var, cVar);
        } else {
            a(R.styleable.AppCompatTheme_textAppearanceListItemSecondary);
            throw null;
        }
    }

    public static boolean G(d0 d0Var) {
        if (d0Var != null) {
            return C(d0Var, k.b) && !f1.g(d0Var);
        }
        a(127);
        throw null;
    }

    public static boolean H(d0 d0Var) {
        if (d0Var != null) {
            return z(d0Var) && d0Var.X0();
        }
        a(131);
        throw null;
    }

    public static boolean I(p0.a.a.a.u0.b.e eVar) {
        if (eVar != null) {
            return v(eVar) != null;
        }
        a(92);
        throw null;
    }

    public static boolean J(d0 d0Var) {
        if (d0Var.X0()) {
            return false;
        }
        h d2 = d0Var.W0().d();
        return (d2 instanceof p0.a.a.a.u0.b.e) && I((p0.a.a.a.u0.b.e) d2);
    }

    public static boolean K(p0.a.a.a.u0.b.e eVar) {
        if (eVar != null) {
            d dVar = k;
            return c(eVar, dVar.a) || c(eVar, dVar.b);
        }
        a(R.styleable.AppCompatTheme_textAppearanceListItemSmall);
        throw null;
    }

    public static boolean L(d0 d0Var) {
        return F(d0Var, k.f);
    }

    public static boolean M(v0 v0Var, p0.a.a.a.u0.f.c cVar) {
        if (v0Var == null) {
            a(97);
            throw null;
        } else if (cVar != null) {
            h d2 = v0Var.d();
            return (d2 instanceof p0.a.a.a.u0.b.e) && c(d2, cVar);
        } else {
            a(98);
            throw null;
        }
    }

    public static boolean N(k kVar) {
        while (kVar != null) {
            if (kVar instanceof y) {
                return ((y) kVar).f().h(e);
            }
            kVar = kVar.c();
        }
        return false;
    }

    public static boolean O(d0 d0Var) {
        if (d0Var != null) {
            return F(d0Var, k.d);
        }
        a(133);
        throw null;
    }

    public static /* synthetic */ void a(int i2) {
        String str;
        int i3;
        switch (i2) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case R.styleable.AppCompatTheme_dividerHorizontal:
            case R.styleable.AppCompatTheme_dividerVertical:
            case R.styleable.AppCompatTheme_dropDownListViewStyle:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
            case R.styleable.AppCompatTheme_editTextColor:
            case R.styleable.AppCompatTheme_editTextStyle:
            case R.styleable.AppCompatTheme_homeAsUpIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 45:
            case 52:
            case R.styleable.AppCompatTheme_editTextBackground:
            case R.styleable.AppCompatTheme_imageButtonStyle:
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
            case R.styleable.AppCompatTheme_listDividerAlertDialog:
            case R.styleable.AppCompatTheme_listMenuViewStyle:
            case R.styleable.AppCompatTheme_listPopupWindowStyle:
            case R.styleable.AppCompatTheme_listPreferredItemHeight:
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge:
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i2) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case R.styleable.AppCompatTheme_dividerHorizontal:
            case R.styleable.AppCompatTheme_dividerVertical:
            case R.styleable.AppCompatTheme_dropDownListViewStyle:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
            case R.styleable.AppCompatTheme_editTextColor:
            case R.styleable.AppCompatTheme_editTextStyle:
            case R.styleable.AppCompatTheme_homeAsUpIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart:
                i3 = 2;
                break;
            case 8:
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 45:
            case 52:
            case R.styleable.AppCompatTheme_editTextBackground:
            case R.styleable.AppCompatTheme_imageButtonStyle:
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
            case R.styleable.AppCompatTheme_listDividerAlertDialog:
            case R.styleable.AppCompatTheme_listMenuViewStyle:
            case R.styleable.AppCompatTheme_listPopupWindowStyle:
            case R.styleable.AppCompatTheme_listPreferredItemHeight:
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge:
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft:
            default:
                i3 = 3;
                break;
        }
        Object[] objArr = new Object[i3];
        switch (i2) {
            case 1:
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator:
                objArr[0] = "module";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case R.styleable.AppCompatTheme_dividerHorizontal:
            case R.styleable.AppCompatTheme_dividerVertical:
            case R.styleable.AppCompatTheme_dropDownListViewStyle:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
            case R.styleable.AppCompatTheme_editTextColor:
            case R.styleable.AppCompatTheme_editTextStyle:
            case R.styleable.AppCompatTheme_homeAsUpIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 8:
            case 9:
            case R.styleable.AppCompatTheme_listPopupWindowStyle:
            case R.styleable.AppCompatTheme_listPreferredItemHeight:
            case R.styleable.AppCompatTheme_panelMenuListTheme:
            case R.styleable.AppCompatTheme_ratingBarStyleSmall:
            case R.styleable.AppCompatTheme_switchStyle:
            case R.styleable.AppCompatTheme_textAppearanceListItemSmall:
            case R.styleable.AppCompatTheme_textAppearancePopupMenuHeader:
            case 136:
            case 137:
            case 139:
            case 147:
            case 148:
            case 149:
                objArr[0] = "descriptor";
                break;
            case 11:
            case R.styleable.AppCompatTheme_seekBarStyle:
            case R.styleable.AppCompatTheme_selectableItemBackgroundBorderless:
            case R.styleable.AppCompatTheme_spinnerStyle:
            case R.styleable.AppCompatTheme_textAppearanceLargePopupMenu:
            case R.styleable.AppCompatTheme_textAppearanceListItemSecondary:
            case 126:
                objArr[0] = "fqName";
                break;
            case 13:
                objArr[0] = "simpleName";
                break;
            case 15:
            case 16:
            case 52:
            case R.styleable.AppCompatTheme_panelBackground:
            case R.styleable.AppCompatTheme_panelMenuListWidth:
            case R.styleable.AppCompatTheme_popupMenuStyle:
            case R.styleable.AppCompatTheme_popupWindowStyle:
            case R.styleable.AppCompatTheme_radioButtonStyle:
            case R.styleable.AppCompatTheme_ratingBarStyle:
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator:
            case R.styleable.AppCompatTheme_searchViewStyle:
            case R.styleable.AppCompatTheme_selectableItemBackground:
            case R.styleable.AppCompatTheme_textAppearanceListItem:
            case R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle:
            case R.styleable.AppCompatTheme_textAppearanceSearchResultTitle:
            case R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu:
            case R.styleable.AppCompatTheme_textColorSearchUrl:
            case R.styleable.AppCompatTheme_toolbarNavigationButtonStyle:
            case R.styleable.AppCompatTheme_toolbarStyle:
            case R.styleable.AppCompatTheme_tooltipForegroundColor:
            case R.styleable.AppCompatTheme_tooltipFrameBackground:
            case R.styleable.AppCompatTheme_viewInflaterClass:
            case R.styleable.AppCompatTheme_windowActionBar:
            case R.styleable.AppCompatTheme_windowActionBarOverlay:
            case R.styleable.AppCompatTheme_windowActionModeOverlay:
            case R.styleable.AppCompatTheme_windowFixedHeightMajor:
            case R.styleable.AppCompatTheme_windowFixedHeightMinor:
            case R.styleable.AppCompatTheme_windowFixedWidthMajor:
            case R.styleable.AppCompatTheme_windowFixedWidthMinor:
            case R.styleable.AppCompatTheme_windowMinWidthMajor:
            case R.styleable.AppCompatTheme_windowMinWidthMinor:
            case R.styleable.AppCompatTheme_windowNoTitle:
            case 125:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 138:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 145:
            case 146:
            case 151:
                objArr[0] = "type";
                break;
            case 45:
                objArr[0] = "classSimpleName";
                break;
            case R.styleable.AppCompatTheme_editTextBackground:
                objArr[0] = "arrayType";
                break;
            case R.styleable.AppCompatTheme_imageButtonStyle:
                objArr[0] = "notNullArrayType";
                break;
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
            case 152:
                objArr[0] = "primitiveType";
                break;
            case R.styleable.AppCompatTheme_listDividerAlertDialog:
                objArr[0] = "kotlinType";
                break;
            case R.styleable.AppCompatTheme_listMenuViewStyle:
                objArr[0] = "arrayFqName";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge:
                objArr[0] = "projectionType";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft:
                objArr[0] = "argument";
                break;
            case R.styleable.AppCompatTheme_spinnerDropDownItemStyle:
                objArr[0] = "typeConstructor";
                break;
            case R.styleable.AppCompatTheme_textColorAlertDialogListItem:
                objArr[0] = "classDescriptor";
                break;
            case 150:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i2) {
            case 2:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 3:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 4:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 5:
                objArr[1] = "getStorageManager";
                break;
            case 6:
                objArr[1] = "getBuiltInsModule";
                break;
            case 7:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 8:
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 45:
            case 52:
            case R.styleable.AppCompatTheme_editTextBackground:
            case R.styleable.AppCompatTheme_imageButtonStyle:
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
            case R.styleable.AppCompatTheme_listDividerAlertDialog:
            case R.styleable.AppCompatTheme_listMenuViewStyle:
            case R.styleable.AppCompatTheme_listPopupWindowStyle:
            case R.styleable.AppCompatTheme_listPreferredItemHeight:
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge:
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 10:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 12:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 17:
                objArr[1] = "getFunctionName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKClass";
                break;
            case 20:
                objArr[1] = "getKDeclarationContainer";
                break;
            case 21:
                objArr[1] = "getKCallable";
                break;
            case 22:
                objArr[1] = "getKProperty";
                break;
            case 23:
                objArr[1] = "getKProperty0";
                break;
            case 24:
                objArr[1] = "getKProperty1";
                break;
            case 25:
                objArr[1] = "getKProperty2";
                break;
            case 26:
                objArr[1] = "getKMutableProperty0";
                break;
            case 27:
                objArr[1] = "getKMutableProperty1";
                break;
            case 28:
                objArr[1] = "getKMutableProperty2";
                break;
            case 29:
                objArr[1] = "getIterator";
                break;
            case 30:
                objArr[1] = "getIterable";
                break;
            case 31:
                objArr[1] = "getMutableIterable";
                break;
            case 32:
                objArr[1] = "getMutableIterator";
                break;
            case 33:
                objArr[1] = "getCollection";
                break;
            case 34:
                objArr[1] = "getMutableCollection";
                break;
            case 35:
                objArr[1] = "getList";
                break;
            case 36:
                objArr[1] = "getMutableList";
                break;
            case 37:
                objArr[1] = "getSet";
                break;
            case 38:
                objArr[1] = "getMutableSet";
                break;
            case 39:
                objArr[1] = "getMap";
                break;
            case 40:
                objArr[1] = "getMutableMap";
                break;
            case 41:
                objArr[1] = "getMapEntry";
                break;
            case 42:
                objArr[1] = "getMutableMapEntry";
                break;
            case 43:
                objArr[1] = "getListIterator";
                break;
            case 44:
                objArr[1] = "getMutableListIterator";
                break;
            case 46:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 47:
                objArr[1] = "getNothingType";
                break;
            case 48:
                objArr[1] = "getNullableNothingType";
                break;
            case 49:
                objArr[1] = "getAnyType";
                break;
            case 50:
                objArr[1] = "getNullableAnyType";
                break;
            case 51:
                objArr[1] = "getDefaultBound";
                break;
            case 53:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 54:
                objArr[1] = "getNumberType";
                break;
            case 55:
                objArr[1] = "getByteType";
                break;
            case 56:
                objArr[1] = "getShortType";
                break;
            case 57:
                objArr[1] = "getIntType";
                break;
            case 58:
                objArr[1] = "getLongType";
                break;
            case 59:
                objArr[1] = "getFloatType";
                break;
            case 60:
                objArr[1] = "getDoubleType";
                break;
            case 61:
                objArr[1] = "getCharType";
                break;
            case R.styleable.AppCompatTheme_dividerHorizontal:
                objArr[1] = "getBooleanType";
                break;
            case R.styleable.AppCompatTheme_dividerVertical:
                objArr[1] = "getUnitType";
                break;
            case R.styleable.AppCompatTheme_dropDownListViewStyle:
                objArr[1] = "getStringType";
                break;
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
                objArr[1] = "getIterableType";
                break;
            case R.styleable.AppCompatTheme_editTextColor:
            case R.styleable.AppCompatTheme_editTextStyle:
            case R.styleable.AppCompatTheme_homeAsUpIndicator:
                objArr[1] = "getArrayElementType";
                break;
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
                objArr[1] = "getArrayType";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
                objArr[1] = "getEnumType";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i2) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case R.styleable.AppCompatTheme_dividerHorizontal:
            case R.styleable.AppCompatTheme_dividerVertical:
            case R.styleable.AppCompatTheme_dropDownListViewStyle:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
            case R.styleable.AppCompatTheme_editTextColor:
            case R.styleable.AppCompatTheme_editTextStyle:
            case R.styleable.AppCompatTheme_homeAsUpIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart:
                break;
            case 8:
                objArr[2] = "isBuiltIn";
                break;
            case 9:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 11:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 13:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 15:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 16:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 45:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 52:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case R.styleable.AppCompatTheme_editTextBackground:
                objArr[2] = "getArrayElementType";
                break;
            case R.styleable.AppCompatTheme_imageButtonStyle:
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case R.styleable.AppCompatTheme_listDividerAlertDialog:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case R.styleable.AppCompatTheme_listMenuViewStyle:
            case R.styleable.AppCompatTheme_popupMenuStyle:
                objArr[2] = "isPrimitiveArray";
                break;
            case R.styleable.AppCompatTheme_listPopupWindowStyle:
            case R.styleable.AppCompatTheme_radioButtonStyle:
                objArr[2] = "getPrimitiveType";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemHeight:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge:
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall:
                objArr[2] = "getArrayType";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft:
                objArr[2] = "getEnumType";
                break;
            case R.styleable.AppCompatTheme_panelBackground:
                objArr[2] = "isArray";
                break;
            case R.styleable.AppCompatTheme_panelMenuListTheme:
            case R.styleable.AppCompatTheme_panelMenuListWidth:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case R.styleable.AppCompatTheme_popupWindowStyle:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case R.styleable.AppCompatTheme_ratingBarStyle:
                objArr[2] = "isPrimitiveType";
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleSmall:
                objArr[2] = "isPrimitiveClass";
                break;
            case R.styleable.AppCompatTheme_searchViewStyle:
            case R.styleable.AppCompatTheme_seekBarStyle:
            case R.styleable.AppCompatTheme_selectableItemBackground:
            case R.styleable.AppCompatTheme_selectableItemBackgroundBorderless:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case R.styleable.AppCompatTheme_spinnerDropDownItemStyle:
            case R.styleable.AppCompatTheme_spinnerStyle:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case R.styleable.AppCompatTheme_switchStyle:
            case R.styleable.AppCompatTheme_textAppearanceLargePopupMenu:
                objArr[2] = "classFqNameEquals";
                break;
            case R.styleable.AppCompatTheme_textAppearanceListItem:
            case R.styleable.AppCompatTheme_textAppearanceListItemSecondary:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case R.styleable.AppCompatTheme_textAppearanceListItemSmall:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case R.styleable.AppCompatTheme_textAppearancePopupMenuHeader:
            case R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle:
                objArr[2] = "isAny";
                break;
            case R.styleable.AppCompatTheme_textAppearanceSearchResultTitle:
            case R.styleable.AppCompatTheme_textColorAlertDialogListItem:
                objArr[2] = "isBoolean";
                break;
            case R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case R.styleable.AppCompatTheme_textColorSearchUrl:
                objArr[2] = "isNumber";
                break;
            case R.styleable.AppCompatTheme_toolbarNavigationButtonStyle:
                objArr[2] = "isChar";
                break;
            case R.styleable.AppCompatTheme_toolbarStyle:
                objArr[2] = "isCharOrNullableChar";
                break;
            case R.styleable.AppCompatTheme_tooltipForegroundColor:
                objArr[2] = "isInt";
                break;
            case R.styleable.AppCompatTheme_tooltipFrameBackground:
                objArr[2] = "isByte";
                break;
            case R.styleable.AppCompatTheme_viewInflaterClass:
                objArr[2] = "isLong";
                break;
            case R.styleable.AppCompatTheme_windowActionBar:
                objArr[2] = "isLongOrNullableLong";
                break;
            case R.styleable.AppCompatTheme_windowActionBarOverlay:
                objArr[2] = "isShort";
                break;
            case R.styleable.AppCompatTheme_windowActionModeOverlay:
                objArr[2] = "isFloat";
                break;
            case R.styleable.AppCompatTheme_windowFixedHeightMajor:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case R.styleable.AppCompatTheme_windowFixedHeightMinor:
                objArr[2] = "isDouble";
                break;
            case R.styleable.AppCompatTheme_windowFixedWidthMajor:
                objArr[2] = "isUByte";
                break;
            case R.styleable.AppCompatTheme_windowFixedWidthMinor:
                objArr[2] = "isUShort";
                break;
            case R.styleable.AppCompatTheme_windowMinWidthMajor:
                objArr[2] = "isUInt";
                break;
            case R.styleable.AppCompatTheme_windowMinWidthMinor:
                objArr[2] = "isULong";
                break;
            case R.styleable.AppCompatTheme_windowNoTitle:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 125:
            case 126:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 127:
                objArr[2] = "isNothing";
                break;
            case 128:
                objArr[2] = "isNullableNothing";
                break;
            case 129:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 130:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 131:
                objArr[2] = "isNullableAny";
                break;
            case 132:
                objArr[2] = "isDefaultBound";
                break;
            case 133:
                objArr[2] = "isUnit";
                break;
            case 134:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 135:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 136:
                objArr[2] = "isMemberOfAny";
                break;
            case 137:
            case 138:
                objArr[2] = "isEnum";
                break;
            case 139:
            case 140:
                objArr[2] = "isComparable";
                break;
            case 141:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 142:
                objArr[2] = "isListOrNullableList";
                break;
            case 143:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 144:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 145:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 146:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 147:
                objArr[2] = "isKClass";
                break;
            case 148:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 149:
                objArr[2] = "isCloneable";
                break;
            case 150:
                objArr[2] = "isDeprecated";
                break;
            case 151:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            case 152:
                objArr[2] = "getPrimitiveFqName";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i2) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 12:
            case 14:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case R.styleable.AppCompatTheme_dividerHorizontal:
            case R.styleable.AppCompatTheme_dividerVertical:
            case R.styleable.AppCompatTheme_dropDownListViewStyle:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
            case R.styleable.AppCompatTheme_editTextColor:
            case R.styleable.AppCompatTheme_editTextStyle:
            case R.styleable.AppCompatTheme_homeAsUpIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart:
                throw new IllegalStateException(format);
            case 8:
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 45:
            case 52:
            case R.styleable.AppCompatTheme_editTextBackground:
            case R.styleable.AppCompatTheme_imageButtonStyle:
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator:
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated:
            case R.styleable.AppCompatTheme_listDividerAlertDialog:
            case R.styleable.AppCompatTheme_listMenuViewStyle:
            case R.styleable.AppCompatTheme_listPopupWindowStyle:
            case R.styleable.AppCompatTheme_listPreferredItemHeight:
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge:
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static k0 b(g gVar, String str) {
        Objects.requireNonNull(gVar);
        if (str != null) {
            k0 p = gVar.j(str).p();
            if (p != null) {
                return p;
            }
            a(46);
            throw null;
        }
        a(45);
        throw null;
    }

    public static boolean c(h hVar, p0.a.a.a.u0.f.c cVar) {
        if (hVar == null) {
            a(99);
            throw null;
        } else if (cVar != null) {
            return hVar.d().equals(cVar.h()) && cVar.equals(p0.a.a.a.u0.j.g.g(hVar));
        } else {
            a(100);
            throw null;
        }
    }

    public static String m(int i2) {
        String c2 = o0.b.a.a.a.c("Function", i2);
        if (c2 != null) {
            return c2;
        }
        a(17);
        throw null;
    }

    public static i s(k kVar) {
        d dVar = k;
        if (dVar.i0.contains(kVar.d())) {
            return dVar.k0.get(p0.a.a.a.u0.j.g.g(kVar));
        }
        return null;
    }

    public static p0.a.a.a.u0.f.b t(i iVar) {
        if (iVar != null) {
            return f.c(iVar.l());
        }
        a(152);
        throw null;
    }

    public static i v(k kVar) {
        if (kVar != null) {
            d dVar = k;
            if (dVar.h0.contains(kVar.d())) {
                return dVar.j0.get(p0.a.a.a.u0.j.g.g(kVar));
            }
            return null;
        }
        a(76);
        throw null;
    }

    public static boolean z(d0 d0Var) {
        if (d0Var != null) {
            return C(d0Var, k.a);
        }
        a(130);
        throw null;
    }

    public void d(boolean z) {
        b0 b0Var = new b0(l, this.d, this, null, null, null, 48);
        this.a = b0Var;
        Objects.requireNonNull(a.a);
        z a2 = ((a) a.C0133a.a.getValue()).a(this.d, this.a, k(), q(), e(), z);
        if (a2 != null) {
            b0Var.j = a2;
            b0 b0Var2 = this.a;
            b0Var2.J0(b0Var2);
            return;
        }
        p0.z.c.i.f("providerForModuleContent");
        throw null;
    }

    public p0.a.a.a.u0.b.b1.a e() {
        return a.C0139a.a;
    }

    public k0 f() {
        k0 p = j("Any").p();
        if (p != null) {
            return p;
        }
        a(49);
        throw null;
    }

    public d0 g(d0 d0Var) {
        p0.a.a.a.u0.f.a g2;
        p0.a.a.a.u0.f.a aVar;
        p0.a.a.a.u0.b.e h0;
        k0 k0Var = null;
        if (d0Var == null) {
            a(66);
            throw null;
        } else if (!A(d0Var)) {
            d0 i2 = f1.i(d0Var);
            k0 k0Var2 = ((e) this.b.invoke()).c.get(i2);
            if (k0Var2 != null) {
                return k0Var2;
            }
            if (i2 != null) {
                h d2 = i2.W0().d();
                w e2 = d2 == null ? null : p0.a.a.a.u0.j.g.e(d2);
                if (e2 != null) {
                    h d3 = i2.W0().d();
                    if (d3 != null) {
                        n nVar = n.e;
                        p0.a.a.a.u0.f.d d4 = d3.d();
                        if (d4 == null) {
                            p0.z.c.i.f("name");
                            throw null;
                        } else if (!(!n.d.contains(d4) || (g2 = p0.a.a.a.u0.j.u.b.g(d3)) == null || (aVar = n.b.get(g2)) == null || (h0 = o0.k.a.a.h0(e2, aVar)) == null)) {
                            k0Var = h0.p();
                        }
                    }
                    if (k0Var != null) {
                        return k0Var;
                    }
                }
                throw new IllegalStateException("not array: " + d0Var);
            }
            p0.a.a.a.u0.j.g.a(18);
            throw null;
        } else if (d0Var.V0().size() == 1) {
            d0 b2 = d0Var.V0().get(0).b();
            if (b2 != null) {
                return b2;
            }
            a(67);
            throw null;
        } else {
            throw new IllegalStateException();
        }
    }

    public k0 h(j1 j1Var, d0 d0Var) {
        if (d0Var != null) {
            List singletonList = Collections.singletonList(new a1(j1Var, d0Var));
            Objects.requireNonNull(p0.a.a.a.u0.b.a1.h.c);
            return e0.d(h.a.a, j("Array"), singletonList);
        }
        a(79);
        throw null;
    }

    public p0.a.a.a.u0.b.e i(p0.a.a.a.u0.f.b bVar) {
        if (bVar != null) {
            p0.a.a.a.u0.b.e A2 = o0.k.a.a.A2(this.a, bVar, p0.a.a.a.u0.c.a.d.g);
            if (A2 != null) {
                return A2;
            }
            a(12);
            throw null;
        }
        a(11);
        throw null;
    }

    public final p0.a.a.a.u0.b.e j(String str) {
        if (str != null) {
            p0.a.a.a.u0.b.e eVar = (p0.a.a.a.u0.b.e) ((b.m) this.c).i(p0.a.a.a.u0.f.d.n(str));
            if (eVar != null) {
                return eVar;
            }
            a(14);
            throw null;
        }
        a(13);
        throw null;
    }

    public Iterable<p0.a.a.a.u0.b.b1.b> k() {
        List singletonList = Collections.singletonList(new p0.a.a.a.u0.a.o.a(this.d, this.a));
        if (singletonList != null) {
            return singletonList;
        }
        a(4);
        throw null;
    }

    public k0 l() {
        k0 p = p();
        if (p != null) {
            return p;
        }
        a(51);
        throw null;
    }

    public k0 n() {
        k0 u = u(i.INT);
        if (u != null) {
            return u;
        }
        a(57);
        throw null;
    }

    public k0 o() {
        k0 p = j("Nothing").p();
        if (p != null) {
            return p;
        }
        a(47);
        throw null;
    }

    public k0 p() {
        k0 d12 = f().a1(true);
        if (d12 != null) {
            return d12;
        }
        a(50);
        throw null;
    }

    public p0.a.a.a.u0.b.b1.c q() {
        return c.b.a;
    }

    public k0 r(i iVar) {
        if (iVar != null) {
            k0 k0Var = ((e) this.b.invoke()).a.get(iVar);
            if (k0Var != null) {
                return k0Var;
            }
            a(73);
            throw null;
        }
        a(72);
        throw null;
    }

    public k0 u(i iVar) {
        if (iVar == null) {
            a(52);
            throw null;
        } else if (iVar != null) {
            k0 p = j(iVar.l().j()).p();
            if (p != null) {
                return p;
            }
            a(53);
            throw null;
        } else {
            a(15);
            throw null;
        }
    }

    public k0 w() {
        k0 p = j("String").p();
        if (p != null) {
            return p;
        }
        a(64);
        throw null;
    }

    public p0.a.a.a.u0.b.e x(int i2) {
        p0.a.a.a.u0.b.e i3 = i(p0.a.a.a.u0.j.g.c.c(p0.a.a.a.u0.f.d.n(b.EnumC0136b.SuspendFunction.g + i2)));
        if (i3 != null) {
            return i3;
        }
        a(18);
        throw null;
    }

    public k0 y() {
        k0 p = j("Unit").p();
        if (p != null) {
            return p;
        }
        a(63);
        throw null;
    }
}
