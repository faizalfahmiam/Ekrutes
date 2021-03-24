package p0.a.a.a;

import com.karumi.dexter.BuildConfig;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p0.a.a.a.u0.b.a1.a;
import p0.a.a.a.u0.b.a1.c;
import p0.a.a.a.u0.b.d1.a.j;
import p0.a.a.a.u0.b.d1.b.u;
import p0.a.a.a.u0.b.i0;
import p0.a.a.a.u0.b.k;
import p0.a.a.a.u0.b.m0;
import p0.a.a.a.u0.b.w;
import p0.a.a.a.u0.e.n;
import p0.a.a.a.u0.e.s;
import p0.a.a.a.u0.e.z.e;
import p0.a.a.a.u0.e.z.g;
import p0.a.a.a.u0.f.b;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.h.p;
import p0.a.a.a.u0.j.s.s;
import p0.a.a.a.u0.k.b.l;
import p0.a.a.a.u0.k.b.v;
import p0.q;
import p0.v.f;
import p0.z.c.h;
import p0.z.c.i;

public final class r0 {
    public static final b a = new b("kotlin.jvm.JvmStatic");

    public static final b a(Object obj) {
        b bVar = null;
        b bVar2 = (b) (!(obj instanceof b) ? null : obj);
        if (bVar2 != null) {
            return bVar2;
        }
        if (!(obj instanceof h)) {
            obj = null;
        }
        h hVar = (h) obj;
        p0.a.b a2 = hVar != null ? hVar.a() : null;
        if (a2 instanceof b) {
            bVar = a2;
        }
        return bVar;
    }

    public static final List<Annotation> b(a aVar) {
        Annotation annotation;
        if (aVar != null) {
            p0.a.a.a.u0.b.a1.h<c> r = aVar.r();
            ArrayList arrayList = new ArrayList();
            for (c cVar : r) {
                m0 v = cVar.v();
                if (v instanceof p0.a.a.a.u0.b.d1.a.b) {
                    annotation = ((p0.a.a.a.u0.b.d1.a.b) v).b;
                } else if (v instanceof j.a) {
                    u uVar = ((j.a) v).b;
                    if (!(uVar instanceof p0.a.a.a.u0.b.d1.b.c)) {
                        uVar = null;
                    }
                    p0.a.a.a.u0.b.d1.b.c cVar2 = (p0.a.a.a.u0.b.d1.b.c) uVar;
                    annotation = cVar2 != null ? cVar2.a : null;
                } else {
                    annotation = f(cVar);
                }
                if (annotation != null) {
                    arrayList.add(annotation);
                }
            }
            return arrayList;
        }
        i.f("$this$computeAnnotations");
        throw null;
    }

    public static final <M extends p, D extends p0.a.a.a.u0.b.a> D c(Class<?> cls, M m, p0.a.a.a.u0.e.z.c cVar, e eVar, p0.a.a.a.u0.e.z.a aVar, p0.z.b.p<? super v, ? super M, ? extends D> pVar) {
        List<s> list;
        if (cls == null) {
            i.f("moduleAnchor");
            throw null;
        } else if (m == null) {
            i.f("proto");
            throw null;
        } else if (cVar == null) {
            i.f("nameResolver");
            throw null;
        } else if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (aVar != null) {
            p0.a.a.a.u0.b.d1.a.i a2 = i0.a(cls);
            if (m instanceof p0.a.a.a.u0.e.i) {
                list = ((p0.a.a.a.u0.e.i) m).n;
            } else if (m instanceof n) {
                list = ((n) m).n;
            } else {
                throw new IllegalStateException(("Unsupported message: " + m).toString());
            }
            p0.a.a.a.u0.k.b.j jVar = a2.a;
            w wVar = jVar.c;
            g.a aVar2 = g.c;
            g gVar = g.b;
            g gVar2 = g.b;
            i.b(list, "typeParameters");
            return (D) ((p0.a.a.a.u0.b.a) pVar.h(new v(new l(jVar, cVar, wVar, eVar, gVar2, aVar, null, null, list)), m));
        } else {
            i.f("metadataVersion");
            throw null;
        }
    }

    public static final i0 d(p0.a.a.a.u0.b.a aVar) {
        if (aVar == null) {
            i.f("$this$instanceReceiverParameter");
            throw null;
        } else if (aVar.I() == null) {
            return null;
        } else {
            k c = aVar.c();
            if (c != null) {
                return ((p0.a.a.a.u0.b.e) c).U0();
            }
            throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
    }

    public static final Class<?> e(ClassLoader classLoader, p0.a.a.a.u0.f.a aVar, int i) {
        String str;
        p0.a.a.a.u0.a.p.c cVar = p0.a.a.a.u0.a.p.c.m;
        p0.a.a.a.u0.f.c i2 = aVar.b().i();
        i.b(i2, "kotlinClassId.asSingleFqName().toUnsafe()");
        p0.a.a.a.u0.f.a l = cVar.l(i2);
        if (l != null) {
            aVar = l;
        }
        String b = aVar.h().b();
        i.b(b, "javaClassId.packageFqName.asString()");
        String b2 = aVar.i().b();
        i.b(b2, "javaClassId.relativeClassName.asString()");
        if (i.a(b, "kotlin")) {
            switch (b2.hashCode()) {
                case -901856463:
                    if (b2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (b2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (b2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (b2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (b2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (b2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (b2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (b2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (b2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(b);
        sb.append('.');
        sb.append(p0.d0.g.v(b2, '.', '$', false, 4));
        String sb2 = sb.toString();
        if (i > 0) {
            StringBuilder sb3 = new StringBuilder();
            int i3 = 1;
            if (i >= 0) {
                if (i != 0) {
                    if (i != 1) {
                        int length = "[".length();
                        if (length != 0) {
                            if (length != 1) {
                                StringBuilder sb4 = new StringBuilder("[".length() * i);
                                if (1 <= i) {
                                    while (true) {
                                        sb4.append((CharSequence) "[");
                                        if (i3 != i) {
                                            i3++;
                                        }
                                    }
                                }
                                str = sb4.toString();
                                i.b(str, "sb.toString()");
                            } else {
                                char charAt = "[".charAt(0);
                                char[] cArr = new char[i];
                                for (int i4 = 0; i4 < i; i4++) {
                                    cArr[i4] = charAt;
                                }
                                str = new String(cArr);
                            }
                        }
                    } else {
                        str = "[".toString();
                    }
                    sb3.append(str);
                    sb3.append('L');
                    sb3.append(sb2);
                    sb3.append(';');
                    sb2 = sb3.toString();
                }
                str = BuildConfig.FLAVOR;
                sb3.append(str);
                sb3.append('L');
                sb3.append(sb2);
                sb3.append(';');
                sb2 = sb3.toString();
            } else {
                throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
            }
        }
        return o0.k.a.a.c3(classLoader, sb2);
    }

    public static final Annotation f(c cVar) {
        p0.a.a.a.u0.b.e e = p0.a.a.a.u0.j.u.b.e(cVar);
        Class<?> g = e != null ? g(e) : null;
        if (!(g instanceof Class)) {
            g = null;
        }
        if (g == null) {
            return null;
        }
        Set<Map.Entry<d, p0.a.a.a.u0.j.s.g<?>>> entrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (T t : entrySet) {
            d dVar = (d) t.getKey();
            ClassLoader classLoader = g.getClassLoader();
            i.b(classLoader, "annotationClass.classLoader");
            Object h = h((p0.a.a.a.u0.j.s.g) t.getValue(), classLoader);
            p0.l lVar = h != null ? new p0.l(dVar.j(), h) : null;
            if (lVar != null) {
                arrayList.add(lVar);
            }
        }
        Map W = f.W(arrayList);
        Set<String> keySet = W.keySet();
        ArrayList arrayList2 = new ArrayList(o0.k.a.a.A(keySet, 10));
        for (String str : keySet) {
            arrayList2.add(g.getDeclaredMethod(str, new Class[0]));
        }
        return (Annotation) o0.k.a.a.O(g, W, arrayList2);
    }

    public static final Class<?> g(p0.a.a.a.u0.b.e eVar) {
        if (eVar != null) {
            m0 v = eVar.v();
            i.b(v, "source");
            if (v instanceof p0.a.a.a.u0.d.b.n) {
                p0.a.a.a.u0.d.b.l lVar = ((p0.a.a.a.u0.d.b.n) v).b;
                if (lVar != null) {
                    return ((p0.a.a.a.u0.b.d1.a.e) lVar).a;
                }
                throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            } else if (v instanceof j.a) {
                u uVar = ((j.a) v).b;
                if (uVar != null) {
                    return ((p0.a.a.a.u0.b.d1.b.q) uVar).a;
                }
                throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            } else {
                p0.a.a.a.u0.f.a g = p0.a.a.a.u0.j.u.b.g(eVar);
                if (g != null) {
                    return e(p0.a.a.a.u0.b.d1.b.b.e(eVar.getClass()), g, 0);
                }
                return null;
            }
        } else {
            i.f("$this$toJavaClass");
            throw null;
        }
    }

    public static final Object h(p0.a.a.a.u0.j.s.g<?> gVar, ClassLoader classLoader) {
        if (gVar instanceof p0.a.a.a.u0.j.s.a) {
            return f(((p0.a.a.a.u0.j.s.a) gVar).a);
        }
        if (gVar instanceof p0.a.a.a.u0.j.s.b) {
            T<p0.a.a.a.u0.j.s.g> t = ((p0.a.a.a.u0.j.s.b) gVar).a;
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(t, 10));
            for (p0.a.a.a.u0.j.s.g gVar2 : t) {
                arrayList.add(h(gVar2, classLoader));
            }
            Object[] array = arrayList.toArray(new Object[0]);
            if (array != null) {
                return array;
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        } else if (gVar instanceof p0.a.a.a.u0.j.s.k) {
            T t2 = ((p0.a.a.a.u0.j.s.k) gVar).a;
            B b = t2.g;
            Class<?> e = e(classLoader, t2.f, 0);
            if (e != null) {
                return Enum.valueOf(e, b.j());
            }
            return null;
        } else if (gVar instanceof p0.a.a.a.u0.j.s.s) {
            T t3 = ((p0.a.a.a.u0.j.s.s) gVar).a;
            if (t3 instanceof s.a.b) {
                p0.a.a.a.u0.j.s.f fVar = t3.a;
                return e(classLoader, fVar.a, fVar.b);
            } else if (t3 instanceof s.a.C0186a) {
                p0.a.a.a.u0.b.h d = t3.a.W0().d();
                if (!(d instanceof p0.a.a.a.u0.b.e)) {
                    d = null;
                }
                p0.a.a.a.u0.b.e eVar = (p0.a.a.a.u0.b.e) d;
                if (eVar != null) {
                    return g(eVar);
                }
                return null;
            } else {
                throw new p0.j();
            }
        } else if (!(gVar instanceof p0.a.a.a.u0.j.s.l) && !(gVar instanceof p0.a.a.a.u0.j.s.u)) {
            return gVar.b();
        } else {
            return null;
        }
    }
}
