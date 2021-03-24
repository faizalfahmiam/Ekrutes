package m0.k.a;

import android.annotation.TargetApi;
import android.graphics.RectF;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import n0.a.a.a.b0;
import n0.a.a.a.h0;
import n0.a.a.a.u0.b.a1.h;
import n0.a.a.a.u0.b.a1.k;
import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.b0;
import n0.a.a.a.u0.b.c;
import n0.a.a.a.u0.b.c1.j0;
import n0.a.a.a.u0.b.c1.n0;
import n0.a.a.a.u0.b.c1.o0;
import n0.a.a.a.u0.b.d1.b.a0;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.e0;
import n0.a.a.a.u0.b.f;
import n0.a.a.a.u0.b.f0;
import n0.a.a.a.u0.b.g0;
import n0.a.a.a.u0.b.h;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.j;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.m0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.s0;
import n0.a.a.a.u0.b.t0;
import n0.a.a.a.u0.b.u0;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.b.x0;
import n0.a.a.a.u0.b.z0;
import n0.a.a.a.u0.c.a.c;
import n0.a.a.a.u0.d.a.y;
import n0.a.a.a.u0.d.b.k;
import n0.a.a.a.u0.d.b.r;
import n0.a.a.a.u0.d.b.t;
import n0.a.a.a.u0.e.n;
import n0.a.a.a.u0.f.b;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.h.g;
import n0.a.a.a.u0.h.h;
import n0.a.a.a.u0.j.l;
import n0.a.a.a.u0.j.s.o;
import n0.a.a.a.u0.j.w.i;
import n0.a.a.a.u0.k.b.p;
import n0.a.a.a.u0.m.a1;
import n0.a.a.a.u0.m.b1;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.a.a.a.u0.m.f1;
import n0.a.a.a.u0.m.g1;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.q0;
import n0.a.a.a.u0.m.v;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.x;
import n0.a.a.a.u0.m.y0;
import n0.a.a.a.u0.m.z;
import n0.a.a.a.u0.o.g;
import n0.a.a.a.u0.o.m;
import n0.c0.q;
import n0.c0.s;
import n0.m;
import n0.z.c.i;
import n0.z.c.u;

public final class a {
    public static final <T> int A(Iterable<? extends T> iterable, int i) {
        if (iterable != null) {
            return iterable instanceof Collection ? ((Collection) iterable).size() : i;
        }
        i.f("$this$collectionSizeOrDefault");
        throw null;
    }

    public static float[] A0(RectF rectF) {
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        return new float[]{f, f2, f3, f2, f3, f4, f, f4};
    }

    public static final boolean A1(d0 d0Var) {
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            return (Z0 instanceof v) || ((Z0 instanceof x) && (((x) Z0).d1() instanceof v));
        }
        i.f("$this$isError");
        throw null;
    }

    public static final e A2(w wVar, b bVar, n0.a.a.a.u0.c.a.b bVar2) {
        h hVar;
        n0.a.a.a.u0.j.w.i u02;
        e eVar = null;
        if (wVar == null) {
            i.f("$this$resolveClassByFqName");
            throw null;
        } else if (bVar == null) {
            i.f("fqName");
            throw null;
        } else if (bVar.d()) {
            return null;
        } else {
            b e = bVar.e();
            i.b(e, "fqName.parent()");
            n0.a.a.a.u0.j.w.i y = wVar.n0(e).y();
            d f = bVar.f();
            i.b(f, "fqName.shortName()");
            h b = y.b(f, bVar2);
            if (!(b instanceof e)) {
                b = null;
            }
            e eVar2 = (e) b;
            if (eVar2 != null) {
                return eVar2;
            }
            b e2 = bVar.e();
            i.b(e2, "fqName.parent()");
            e A2 = A2(wVar, e2, bVar2);
            if (A2 == null || (u02 = A2.u0()) == null) {
                hVar = null;
            } else {
                d f2 = bVar.f();
                i.b(f2, "fqName.shortName()");
                hVar = u02.b(f2, bVar2);
            }
            if (hVar instanceof e) {
                eVar = hVar;
            }
            return eVar;
        }
    }

    public static final <T extends Comparable<?>> int B(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (r8 != null) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004c, code lost:
        if (r8 != null) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004f, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0054  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String B0(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) {
        /*
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch:{ IllegalArgumentException -> 0x0031, all -> 0x002f }
            r6 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ IllegalArgumentException -> 0x0031, all -> 0x002f }
            if (r8 == 0) goto L_0x0029
            boolean r9 = r8.moveToFirst()     // Catch:{ IllegalArgumentException -> 0x0027 }
            if (r9 == 0) goto L_0x0029
            int r9 = r8.getColumnIndexOrThrow(r0)     // Catch:{ IllegalArgumentException -> 0x0027 }
            java.lang.String r9 = r8.getString(r9)     // Catch:{ IllegalArgumentException -> 0x0027 }
            r8.close()
            return r9
        L_0x0027:
            r9 = move-exception
            goto L_0x0033
        L_0x0029:
            if (r8 == 0) goto L_0x004f
        L_0x002b:
            r8.close()
            goto L_0x004f
        L_0x002f:
            r9 = move-exception
            goto L_0x0052
        L_0x0031:
            r9 = move-exception
            r8 = r7
        L_0x0033:
            java.lang.String r10 = "FileUtils"
            java.util.Locale r11 = java.util.Locale.getDefault()     // Catch:{ all -> 0x0050 }
            java.lang.String r0 = "getDataColumn: _data - [%s]"
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x0050 }
            r2 = 0
            java.lang.String r9 = r9.getMessage()     // Catch:{ all -> 0x0050 }
            r1[r2] = r9     // Catch:{ all -> 0x0050 }
            java.lang.String r9 = java.lang.String.format(r11, r0, r1)     // Catch:{ all -> 0x0050 }
            android.util.Log.i(r10, r9)     // Catch:{ all -> 0x0050 }
            if (r8 == 0) goto L_0x004f
            goto L_0x002b
        L_0x004f:
            return r7
        L_0x0050:
            r9 = move-exception
            r7 = r8
        L_0x0052:
            if (r7 == 0) goto L_0x0057
            r7.close()
        L_0x0057:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.B0(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    public static final boolean B1(e eVar) {
        return eVar.m() == n0.a.a.a.u0.b.v.FINAL && eVar.o() != f.ENUM_CLASS;
    }

    public static <D extends n0.a.a.a.u0.b.b> Collection<D> B2(d dVar, Collection<D> collection, Collection<D> collection2, e eVar, p pVar, l lVar, boolean z) {
        if (dVar == null) {
            b(12);
            throw null;
        } else if (collection == null) {
            b(13);
            throw null;
        } else if (collection2 == null) {
            b(14);
            throw null;
        } else if (eVar == null) {
            b(15);
            throw null;
        } else if (pVar == null) {
            b(16);
            throw null;
        } else if (lVar != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            lVar.h(dVar, collection, collection2, eVar, new n0.a.a.a.u0.d.a.z.a(pVar, linkedHashSet, z));
            return linkedHashSet;
        } else {
            b(17);
            throw null;
        }
    }

    public static final n0.a.a.a.u0.b.a1.h C(n0.a.a.a.u0.b.a1.h hVar, n0.a.a.a.u0.b.a1.h hVar2) {
        if (hVar == null) {
            i.f("first");
            throw null;
        } else if (hVar2 == null) {
            i.f("second");
            throw null;
        } else if (hVar.isEmpty()) {
            return hVar2;
        } else {
            if (hVar2.isEmpty()) {
                return hVar;
            }
            return new k(hVar, hVar2);
        }
    }

    public static final d0 C0(d0 d0Var) {
        if (d0Var == null) {
            i.f("$this$getEnhancement");
            throw null;
        } else if (d0Var instanceof g1) {
            return ((g1) d0Var).b0();
        } else {
            return null;
        }
    }

    public static final boolean C1(d0 d0Var) {
        if (d0Var != null) {
            return d0Var.Z0() instanceof x;
        }
        i.f("$this$isFlexible");
        throw null;
    }

    public static <D extends n0.a.a.a.u0.b.b> Collection<D> C2(d dVar, Collection<D> collection, Collection<D> collection2, e eVar, p pVar, l lVar) {
        if (dVar == null) {
            b(0);
            throw null;
        } else if (collection == null) {
            b(1);
            throw null;
        } else if (collection2 == null) {
            b(2);
            throw null;
        } else if (eVar == null) {
            b(3);
            throw null;
        } else if (pVar == null) {
            b(4);
            throw null;
        } else if (lVar != null) {
            return B2(dVar, collection, collection2, eVar, pVar, lVar, false);
        } else {
            b(5);
            throw null;
        }
    }

    public static final List<r0> D(n0.a.a.a.u0.b.i iVar) {
        n0.a.a.a.u0.b.k kVar;
        v0 l;
        List<r0> list = null;
        if (iVar != null) {
            List<r0> z = iVar.z();
            i.b(z, "declaredTypeParameters");
            if (!(iVar.k0() || (iVar.c() instanceof n0.a.a.a.u0.b.a))) {
                return z;
            }
            n0.c0.h<n0.a.a.a.u0.b.k> l2 = n0.a.a.a.u0.j.u.b.l(iVar);
            s0 s0Var = s0.g;
            if (l2 != null) {
                List j = q.j(q.e(q.c(new s(l2, s0Var), t0.g), u0.g));
                Iterator<n0.a.a.a.u0.b.k> it = n0.a.a.a.u0.j.u.b.l(iVar).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        kVar = null;
                        break;
                    }
                    kVar = it.next();
                    if (kVar instanceof e) {
                        break;
                    }
                }
                e eVar = (e) kVar;
                if (!(eVar == null || (l = eVar.l()) == null)) {
                    list = l.f();
                }
                if (list == null) {
                    list = n0.v.l.f;
                }
                if (!j.isEmpty() || !list.isEmpty()) {
                    List<r0> I = n0.v.f.I(j, list);
                    ArrayList arrayList = new ArrayList(A(I, 10));
                    for (r0 r0Var : I) {
                        i.b(r0Var, "it");
                        arrayList.add(new c(r0Var, iVar, z.size()));
                    }
                    return n0.v.f.I(z, arrayList);
                }
                List<r0> z2 = iVar.z();
                i.b(z2, "declaredTypeParameters");
                return z2;
            }
            i.f("$this$takeWhile");
            throw null;
        }
        i.f("$this$computeConstructorTypeParameters");
        throw null;
    }

    public static final d0 D0(n0.a.a.a.u0.b.b bVar) {
        i0 S = bVar.S();
        i0 I = bVar.I();
        if (S != null) {
            return S.b();
        }
        if (I == null) {
            return null;
        }
        if (bVar instanceof j) {
            return I.b();
        }
        n0.a.a.a.u0.b.k c = bVar.c();
        if (!(c instanceof e)) {
            c = null;
        }
        e eVar = (e) c;
        if (eVar != null) {
            return eVar.p();
        }
        return null;
    }

    public static final boolean D1(n0.a.a.a.u0.b.a aVar) {
        if (aVar instanceof g0) {
            f0 y02 = ((g0) aVar).y0();
            i.b(y02, "correspondingProperty");
            if (S1(y02)) {
                return true;
            }
        }
        return false;
    }

    public static <D extends n0.a.a.a.u0.b.b> Collection<D> D2(d dVar, Collection<D> collection, Collection<D> collection2, e eVar, p pVar, l lVar) {
        if (collection == null) {
            b(7);
            throw null;
        } else if (eVar == null) {
            b(9);
            throw null;
        } else if (pVar == null) {
            b(10);
            throw null;
        } else if (lVar != null) {
            return B2(dVar, collection, collection2, eVar, pVar, lVar, true);
        } else {
            b(11);
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
        if (r3.r(r4) != false) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final n0.a.a.a.u0.m.n1.f E(n0.a.a.a.u0.m.e1 r3, n0.a.a.a.u0.m.n1.f r4, java.util.HashSet<n0.a.a.a.u0.m.n1.j> r5) {
        /*
            n0.a.a.a.u0.m.n1.j r0 = r3.o(r4)
            boolean r1 = r5.add(r0)
            r2 = 0
            if (r1 != 0) goto L_0x000c
            return r2
        L_0x000c:
            n0.a.a.a.u0.m.n1.k r1 = r3.t(r0)
            if (r1 == 0) goto L_0x0032
            n0.a.a.a.u0.m.n1.f r0 = r3.j(r1)
            n0.a.a.a.u0.m.n1.f r5 = E(r3, r0, r5)
            if (r5 == 0) goto L_0x0030
            boolean r0 = r3.s(r5)
            if (r0 != 0) goto L_0x002e
            boolean r4 = r3.r(r4)
            if (r4 != 0) goto L_0x0029
            goto L_0x002e
        L_0x0029:
            n0.a.a.a.u0.m.n1.f r4 = r3.A(r5)
            goto L_0x0061
        L_0x002e:
            r4 = r5
            goto L_0x0061
        L_0x0030:
            r4 = r2
            goto L_0x0061
        L_0x0032:
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto L_0x0061
            n0.a.a.a.u0.m.n1.f r0 = r3.i(r4)
            if (r0 == 0) goto L_0x0060
            n0.a.a.a.u0.m.n1.f r5 = E(r3, r0, r5)
            if (r5 == 0) goto L_0x0060
            boolean r0 = r3.s(r4)
            if (r0 != 0) goto L_0x004b
            goto L_0x002e
        L_0x004b:
            boolean r0 = r3.s(r5)
            if (r0 == 0) goto L_0x0052
            goto L_0x0061
        L_0x0052:
            boolean r0 = r5 instanceof n0.a.a.a.u0.m.n1.g
            if (r0 == 0) goto L_0x0029
            r0 = r5
            n0.a.a.a.u0.m.n1.g r0 = (n0.a.a.a.u0.m.n1.g) r0
            boolean r0 = r3.C(r0)
            if (r0 == 0) goto L_0x0029
            goto L_0x0061
        L_0x0060:
            return r2
        L_0x0061:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.E(n0.a.a.a.u0.m.e1, n0.a.a.a.u0.m.n1.f, java.util.HashSet):n0.a.a.a.u0.m.n1.f");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: n0.a.a.a.u0.h.h$f<M extends n0.a.a.a.u0.h.h$d<M>, T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends h.d<M>, T> T E0(h.d<M> dVar, h.f<M, T> fVar) {
        if (dVar == null) {
            i.f("$this$getExtensionOrNull");
            throw null;
        } else if (fVar == 0) {
            i.f("extension");
            throw null;
        } else if (dVar.m(fVar)) {
            return (T) dVar.l(fVar);
        } else {
            return null;
        }
    }

    public static final boolean E1(n0.a.a.a.u0.b.k kVar) {
        return (kVar instanceof e) && ((e) kVar).u();
    }

    public static final n0.a.a.a.u0.e.q E2(n0.a.a.a.u0.e.i iVar, n0.a.a.a.u0.e.z.e eVar) {
        if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (iVar.t()) {
            n0.a.a.a.u0.e.q qVar = iVar.l;
            i.b(qVar, "returnType");
            return qVar;
        } else {
            if ((iVar.h & 16) == 16) {
                return eVar.a(iVar.m);
            }
            throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0081, code lost:
        if ((r4 instanceof n0.a.a.a.u0.b.g0) == false) goto L_0x0089;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String F(n0.a.a.a.u0.b.s r4, boolean r5, boolean r6, int r7) {
        /*
        // Method dump skipped, instructions count: 188
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.F(n0.a.a.a.u0.b.s, boolean, boolean, int):java.lang.String");
    }

    public static final <M extends h.d<M>, T> T F0(h.d<M> dVar, h.f<M, List<T>> fVar, int i) {
        if (dVar != null) {
            dVar.q(fVar);
            g<h.e> gVar = dVar.f;
            h.e eVar = fVar.d;
            Objects.requireNonNull(gVar);
            if (eVar.i) {
                Object f = gVar.f(eVar);
                if (i >= (f == null ? 0 : ((List) f).size())) {
                    return null;
                }
                dVar.q(fVar);
                g<h.e> gVar2 = dVar.f;
                h.e eVar2 = fVar.d;
                Objects.requireNonNull(gVar2);
                if (eVar2.i) {
                    Object f2 = gVar2.f(eVar2);
                    if (f2 != null) {
                        return (T) fVar.a(((List) f2).get(i));
                    }
                    throw new IndexOutOfBoundsException();
                }
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        i.f("$this$getExtensionOrNull");
        throw null;
    }

    public static boolean F1(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            n0.a.a.a.u0.b.h d = ((v0) jVar).d();
            if (!(d instanceof e)) {
                d = null;
            }
            e eVar = (e) d;
            return eVar != null && eVar.u();
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static final n0.a.a.a.u0.e.q F2(n nVar, n0.a.a.a.u0.e.z.e eVar) {
        if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (nVar.t()) {
            n0.a.a.a.u0.e.q qVar = nVar.l;
            i.b(qVar, "returnType");
            return qVar;
        } else {
            if ((nVar.h & 16) == 16) {
                return eVar.a(nVar.m);
            }
            throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
        }
    }

    public static final String G(n0.a.a.a.u0.b.a aVar) {
        if (aVar != null) {
            r rVar = r.a;
            if (n0.a.a.a.u0.j.g.t(aVar)) {
                return null;
            }
            n0.a.a.a.u0.b.k c = aVar.c();
            if (!(c instanceof e)) {
                c = null;
            }
            e eVar = (e) c;
            if (eVar != null) {
                d d = eVar.d();
                i.b(d, "classDescriptor.name");
                if (d.g) {
                    return null;
                }
                n0.a.a.a.u0.b.a a = aVar.a();
                if (!(a instanceof l0)) {
                    a = null;
                }
                l0 l0Var = (l0) a;
                if (l0Var != null) {
                    return rVar.i(eVar, F(l0Var, false, false, 3));
                }
            }
            return null;
        }
        i.f("$this$computeJvmSignature");
        throw null;
    }

    public static b G0(n0.a.a.a.u0.b.a1.c cVar) {
        e e = n0.a.a.a.u0.j.u.b.e(cVar);
        if (e == null) {
            return null;
        }
        if (n0.a.a.a.u0.m.w.j(e)) {
            e = null;
        }
        if (e != null) {
            return n0.a.a.a.u0.j.u.b.d(e);
        }
        return null;
    }

    public static final boolean G1(d0 d0Var) {
        n0.a.a.a.u0.b.h d = d0Var.W0().d();
        if (d != null) {
            return E1(d);
        }
        return false;
    }

    public static final <T> T G2(Set<? extends T> set, T t, T t2, T t3, boolean z) {
        if (z) {
            T t4 = set.contains(t) ? t : set.contains(t2) ? t2 : null;
            if (!i.a(t4, t) || !i.a(t3, t2)) {
                return t3 != null ? t3 : t4;
            }
            return null;
        }
        if (t3 != null) {
            set = n0.v.f.b0(n0.v.f.L(set, t3));
        }
        return (T) n0.v.f.P(set);
    }

    /* JADX WARNING: Removed duplicated region for block: B:130:0x001d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0162 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0195  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final n0.a.a.a.u0.d.a.b0.e H(n0.a.a.a.u0.d.a.b0.h r17, n0.a.a.a.u0.b.a1.h r18) {
        /*
        // Method dump skipped, instructions count: 516
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.H(n0.a.a.a.u0.d.a.b0.h, n0.a.a.a.u0.b.a1.h):n0.a.a.a.u0.d.a.b0.e");
    }

    public static final <T> Class<T> H0(n0.a.c<T> cVar) {
        if (cVar != null) {
            Class<T> cls = (Class<T>) ((n0.z.c.c) cVar).c();
            if (cls != null) {
                return cls;
            }
            throw new n0.q("null cannot be cast to non-null type java.lang.Class<T>");
        }
        i.f("$this$java");
        throw null;
    }

    public static boolean H1(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            return jVar instanceof o;
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static final n0.a.a.a.u0.d.a.e0.g H2(Set<? extends n0.a.a.a.u0.d.a.e0.g> set, n0.a.a.a.u0.d.a.e0.g gVar, boolean z) {
        n0.a.a.a.u0.d.a.e0.g gVar2 = n0.a.a.a.u0.d.a.e0.g.FORCE_FLEXIBILITY;
        return gVar == gVar2 ? gVar2 : (n0.a.a.a.u0.d.a.e0.g) G2(set, n0.a.a.a.u0.d.a.e0.g.NOT_NULL, n0.a.a.a.u0.d.a.e0.g.NULLABLE, gVar, z);
    }

    public static final <T> boolean I(T[] tArr, T t) {
        if (tArr != null) {
            return q1(tArr, t) >= 0;
        }
        i.f("$this$contains");
        throw null;
    }

    public static final <T> Class<T> I0(n0.a.c<T> cVar) {
        if (cVar != null) {
            Class<T> cls = (Class<T>) ((n0.z.c.c) cVar).c();
            if (!cls.isPrimitive()) {
                return cls;
            }
            String name = cls.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    return name.equals("double") ? Double.class : cls;
                case 104431:
                    return name.equals("int") ? Integer.class : cls;
                case 3039496:
                    return name.equals("byte") ? Byte.class : cls;
                case 3052374:
                    return name.equals("char") ? Character.class : cls;
                case 3327612:
                    return name.equals("long") ? Long.class : cls;
                case 3625364:
                    return name.equals("void") ? Void.class : cls;
                case 64711720:
                    return name.equals("boolean") ? Boolean.class : cls;
                case 97526364:
                    return name.equals("float") ? Float.class : cls;
                case 109413500:
                    return name.equals("short") ? Short.class : cls;
                default:
                    return cls;
            }
        } else {
            i.f("$this$javaObjectType");
            throw null;
        }
    }

    public static final boolean I1(f0 f0Var) {
        if (f0Var != null) {
            return f0Var.q() == null;
        }
        i.f("$this$isJavaField");
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: java.util.Collection<? extends H> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> I2(Collection<? extends H> collection, n0.z.b.l<? super H, ? extends n0.a.a.a.u0.b.a> lVar) {
        Object obj;
        if (collection == 0) {
            i.f("$this$selectMostSpecificInEachOverridableGroup");
            throw null;
        } else if (collection.size() <= 1) {
            return collection;
        } else {
            LinkedList linkedList = new LinkedList(collection);
            m a = m.b.a();
            while (!linkedList.isEmpty()) {
                Object o = n0.v.f.o(linkedList);
                m a2 = m.b.a();
                Collection g = l.g(o, linkedList, lVar, new n0.a.a.a.u0.j.q(a2));
                i.b(g, "OverridingUtil.extractMe…nflictedHandles.add(it) }");
                ArrayList arrayList = (ArrayList) g;
                if (arrayList.size() != 1 || !a2.isEmpty()) {
                    obj = (Object) l.s(g, lVar);
                    i.b(obj, "OverridingUtil.selectMos…roup, descriptorByHandle)");
                    n0.a.a.a.u0.b.a aVar = (n0.a.a.a.u0.b.a) lVar.i(obj);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object obj2 = (Object) it.next();
                        i.b(obj2, "it");
                        if (!l.k(aVar, (n0.a.a.a.u0.b.a) lVar.i(obj2))) {
                            a2.add(obj2);
                        }
                    }
                    if (!a2.isEmpty()) {
                        a.addAll(a2);
                    }
                } else {
                    obj = (Object) n0.v.f.N(g);
                    i.b(obj, "overridableGroup.single()");
                }
                a.add(obj);
            }
            return a;
        }
    }

    public static final n0.a.a.a.u0.m.n1.n J(j1 j1Var) {
        int ordinal = j1Var.ordinal();
        if (ordinal == 0) {
            return n0.a.a.a.u0.m.n1.n.INV;
        }
        if (ordinal == 1) {
            return n0.a.a.a.u0.m.n1.n.IN;
        }
        if (ordinal == 2) {
            return n0.a.a.a.u0.m.n1.n.OUT;
        }
        throw new n0.j();
    }

    public static final <T> Class<T> J0(n0.a.c<T> cVar) {
        if (cVar != null) {
            Class<T> cls = (Class<T>) ((n0.z.c.c) cVar).c();
            if (cls.isPrimitive()) {
                return cls;
            }
            String name = cls.getName();
            switch (name.hashCode()) {
                case -2056817302:
                    if (name.equals("java.lang.Integer")) {
                        return Integer.TYPE;
                    }
                    return null;
                case -527879800:
                    if (name.equals("java.lang.Float")) {
                        return Float.TYPE;
                    }
                    return null;
                case -515992664:
                    if (name.equals("java.lang.Short")) {
                        return Short.TYPE;
                    }
                    return null;
                case 155276373:
                    if (name.equals("java.lang.Character")) {
                        return Character.TYPE;
                    }
                    return null;
                case 344809556:
                    if (name.equals("java.lang.Boolean")) {
                        return Boolean.TYPE;
                    }
                    return null;
                case 398507100:
                    if (name.equals("java.lang.Byte")) {
                        return Byte.TYPE;
                    }
                    return null;
                case 398795216:
                    if (name.equals("java.lang.Long")) {
                        return Long.TYPE;
                    }
                    return null;
                case 399092968:
                    if (name.equals("java.lang.Void")) {
                        return Void.TYPE;
                    }
                    return null;
                case 761287205:
                    if (name.equals("java.lang.Double")) {
                        return Double.TYPE;
                    }
                    return null;
                default:
                    return null;
            }
        } else {
            i.f("$this$javaPrimitiveType");
            throw null;
        }
    }

    public static boolean J1(n0.a.a.a.u0.m.l1.c cVar, n0.a.a.a.u0.m.n1.f fVar) {
        return (fVar instanceof n0.a.a.a.u0.m.n1.g) && cVar.f((n0.a.a.a.u0.m.n1.g) fVar);
    }

    public static final <T> Set<T> J2(T t) {
        Set<T> singleton = Collections.singleton(t);
        i.b(singleton, "java.util.Collections.singleton(element)");
        return singleton;
    }

    public static final void K(int i, int i2) {
        if (i > i2) {
            throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
        }
    }

    public static final n0.a.c<?> K0(n0.a.d dVar) {
        T t;
        n0.a.c<?> K0;
        boolean z;
        if (dVar instanceof n0.a.c) {
            return (n0.a.c) dVar;
        }
        if (dVar instanceof n0.a.l) {
            List<n0.a.k> upperBounds = ((n0.a.l) dVar).getUpperBounds();
            Iterator<T> it = upperBounds.iterator();
            while (true) {
                t = null;
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                T t2 = next;
                if (t2 != null) {
                    n0.a.a.a.u0.b.h d = t2.c.W0().d();
                    if (d instanceof e) {
                        t = d;
                    }
                    T t3 = t;
                    if (t3 == null || t3.o() == f.INTERFACE || t3.o() == f.ANNOTATION_CLASS) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (z) {
                        t = next;
                        break;
                    }
                } else {
                    throw new n0.q("null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
                }
            }
            T t4 = t;
            if (t4 == null) {
                t4 = (n0.a.k) n0.v.f.q(upperBounds);
            }
            if (t4 == null) {
                return u.a(Object.class);
            }
            n0.a.d a = t4.a();
            if (a != null && (K0 = K0(a)) != null) {
                return K0;
            }
            throw new h0("Cannot calculate JVM erasure for type: " + t4);
        }
        throw new h0("Cannot calculate JVM erasure for type: " + dVar);
    }

    public static boolean K1(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar instanceof k0) {
            return ((k0) gVar).X0();
        }
        throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
    }

    public static final char K2(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static final long L(InputStream inputStream, OutputStream outputStream, int i) {
        long j = 0;
        byte[] bArr = new byte[i];
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += (long) read;
        }
    }

    public static final String L0(n0.a.a.a.u0.b.b bVar) {
        if (bVar != null) {
            n0.a.a.a.u0.b.b R0 = n0.a.a.a.u0.a.g.B(bVar) ? R0(bVar) : null;
            if (R0 == null) {
                return null;
            }
            n0.a.a.a.u0.b.b m = n0.a.a.a.u0.j.u.b.m(R0);
            if (m instanceof f0) {
                return n0.a.a.a.u0.d.a.g.e.a(m);
            }
            if (!(m instanceof l0)) {
                return null;
            }
            n0.a.a.a.u0.d.a.d dVar = n0.a.a.a.u0.d.a.d.f;
            Map<String, d> map = n0.a.a.a.u0.d.a.d.c;
            String G = G((l0) m);
            d dVar2 = G != null ? map.get(G) : null;
            if (dVar2 != null) {
                return dVar2.j();
            }
            return null;
        }
        i.f("callableMemberDescriptor");
        throw null;
    }

    public static boolean L1(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.f fVar) {
        return lVar.l(lVar.o(fVar)) && !lVar.s(fVar);
    }

    public static final <T> T L2(T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return tArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static final List<w0> M(Collection<n0.a.a.a.u0.d.a.a0.k> collection, Collection<? extends w0> collection2, n0.a.a.a.u0.b.a aVar) {
        if (collection == null) {
            i.f("newValueParametersTypes");
            throw null;
        } else if (collection2 != null) {
            collection.size();
            collection2.size();
            List d0 = n0.v.f.d0(collection, collection2);
            ArrayList arrayList = new ArrayList(A(d0, 10));
            Iterator it = ((ArrayList) d0).iterator();
            while (it.hasNext()) {
                n0.l lVar = (n0.l) it.next();
                A a = lVar.f;
                B b = lVar.g;
                int s = b.s();
                n0.a.a.a.u0.b.a1.h r = b.r();
                d d = b.d();
                i.b(d, "oldParameter.name");
                d0 d0Var = a.a;
                boolean z = a.b;
                boolean D = b.D();
                boolean H0 = b.H0();
                d0 g = b.P() != null ? n0.a.a.a.u0.j.u.b.k(aVar).t().g(a.a) : null;
                m0 v = b.v();
                i.b(v, "oldParameter.source");
                arrayList.add(new o0(aVar, null, s, r, d, d0Var, z, D, H0, g, v));
            }
            return arrayList;
        } else {
            i.f("oldValueParameters");
            throw null;
        }
    }

    public static final <T> n0.a.c<T> M0(Class<T> cls) {
        if (cls != null) {
            return u.a(cls);
        }
        i.f("$this$kotlin");
        throw null;
    }

    public static boolean M1(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            return n0.a.a.a.u0.a.g.M((v0) jVar, n0.a.a.a.u0.a.g.k.b);
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static int M2(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.h hVar) {
        if (hVar instanceof n0.a.a.a.u0.m.n1.g) {
            return lVar.c((n0.a.a.a.u0.m.n1.f) hVar);
        }
        if (hVar instanceof n0.a.a.a.u0.m.n1.a) {
            return ((n0.a.a.a.u0.m.n1.a) hVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + hVar + ", " + u.a(hVar.getClass())).toString());
    }

    public static final n0.a.a.a.u0.d.a.b0.h N(n0.a.a.a.u0.d.a.b0.h hVar, n0.a.a.a.u0.b.a1.h hVar2) {
        if (hVar == null) {
            i.f("$this$copyWithNewDefaultTypeQualifiers");
            throw null;
        } else if (hVar2 != null) {
            return hVar2.isEmpty() ? hVar : new n0.a.a.a.u0.d.a.b0.h(hVar.c, hVar.d, X1(n0.h.NONE, new n0.a.a.a.u0.d.a.b0.b(hVar, hVar2)));
        } else {
            i.f("additionalAnnotations");
            throw null;
        }
    }

    public static final <T> int N0(T[] tArr) {
        if (tArr != null) {
            return tArr.length - 1;
        }
        i.f("$this$lastIndex");
        throw null;
    }

    public static boolean N1(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar instanceof d0) {
            return f1.g((d0) fVar);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
    }

    public static final <T extends Comparable<? super T>> void N2(List<T> list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static final <T> T O(Class<T> cls, Map<String, ? extends Object> map, List<Method> list) {
        if (cls == null) {
            i.f("annotationClass");
            throw null;
        } else if (map == null) {
            i.f("values");
            throw null;
        } else if (list != null) {
            n0.a.a.a.t0.b bVar = new n0.a.a.a.t0.b(cls, list, map);
            n0.g Y1 = Y1(new n0.a.a.a.t0.c(map));
            n0.g Y12 = Y1(new n0.a.a.a.t0.f(cls, map));
            T t = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new n0.a.a.a.t0.d(cls, Y12, null, Y1, null, bVar, map));
            if (t != null) {
                return t;
            }
            throw new n0.q("null cannot be cast to non-null type T");
        } else {
            i.f("methods");
            throw null;
        }
    }

    @TargetApi(17)
    public static int O0() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        int[] iArr = new int[2];
        EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        EGL14.eglChooseConfig(eglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0);
        if (iArr2[0] == 0) {
            return 0;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
        EGLContext eglCreateContext = EGL14.eglCreateContext(eglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGL14.eglMakeCurrent(eglGetDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext);
        int[] iArr3 = new int[1];
        GLES20.glGetIntegerv(3379, iArr3, 0);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(eglGetDisplay, eglCreatePbufferSurface);
        EGL14.eglDestroyContext(eglGetDisplay, eglCreateContext);
        EGL14.eglTerminate(eglGetDisplay);
        return iArr3[0];
    }

    public static boolean O1(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar instanceof d0) {
            return n0.a.a.a.u0.a.g.J((d0) gVar);
        }
        throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
    }

    public static final <T> void O2(List<T> list, Comparator<? super T> comparator) {
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }

    public static final y0 P(y0 y0Var, r0 r0Var) {
        if (r0Var == null || y0Var.c() == j1.INVARIANT) {
            return y0Var;
        }
        if (r0Var.l0() != y0Var.c()) {
            n0.a.a.a.u0.j.r.a.c cVar = new n0.a.a.a.u0.j.r.a.c(y0Var);
            Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
            return new a1(new n0.a.a.a.u0.j.r.a.a(y0Var, cVar, false, h.a.a));
        } else if (!y0Var.d()) {
            return new a1(y0Var.b());
        } else {
            n0.a.a.a.u0.l.j jVar = n0.a.a.a.u0.l.b.e;
            i.b(jVar, "LockBasedStorageManager.NO_LOCKS");
            return new a1(new n0.a.a.a.u0.m.g0(jVar, new n0.a.a.a.u0.j.r.a.d(y0Var)));
        }
    }

    public static final d P0(n0.a.a.a.u0.e.z.c cVar, int i) {
        if (cVar != null) {
            d m = d.m(cVar.a(i));
            i.b(m, "Name.guessByFirstCharacter(getString(index))");
            return m;
        }
        i.f("$this$getName");
        throw null;
    }

    public static boolean P1(n0.a.a.a.u0.m.n1.i iVar) {
        if (iVar instanceof y0) {
            return ((y0) iVar).d();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + u.a(iVar.getClass())).toString());
    }

    public static final <T> List<T> P2(T[] tArr, Comparator<? super T> comparator) {
        if (tArr != null) {
            if (!(tArr.length == 0)) {
                tArr = (T[]) Arrays.copyOf(tArr, tArr.length);
                i.b(tArr, "java.util.Arrays.copyOf(this, size)");
                n0.v.f.R(tArr, comparator);
            }
            return n0.v.f.c(tArr);
        }
        i.f("$this$sortedWith");
        throw null;
    }

    public static n0.a.a.a.u0.b.c1.g0 Q(f0 f0Var, n0.a.a.a.u0.b.a1.h hVar) {
        if (hVar != null) {
            return W(f0Var, hVar, true, false, false, f0Var.v());
        }
        c(14);
        throw null;
    }

    public static final Integer Q0(int[] iArr, int i) {
        if (i < 0 || i > iArr.length - 1) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    public static final boolean Q1(d0 d0Var) {
        n0.a.a.a.u0.b.h d = d0Var.W0().d();
        if (!(d instanceof r0)) {
            d = null;
        }
        r0 r0Var = (r0) d;
        if (r0Var != null) {
            return y2(n0.a.a.a.u0.m.o1.c.H(r0Var));
        }
        return false;
    }

    public static final d0 Q2(r0 r0Var) {
        if (r0Var != null) {
            n0.a.a.a.u0.b.k c = r0Var.c();
            if (c != null) {
                v0 l = ((n0.a.a.a.u0.b.i) c).l();
                i.b(l, "classDescriptor.typeConstructor");
                List<r0> f = l.f();
                i.b(f, "classDescriptor.typeConstructor.parameters");
                ArrayList arrayList = new ArrayList(A(f, 10));
                for (T t : f) {
                    i.b(t, "it");
                    arrayList.add(t.l());
                }
                d1 e = d1.e(new q0(arrayList));
                List<d0> upperBounds = r0Var.getUpperBounds();
                i.b(upperBounds, "this.upperBounds");
                d0 k = e.k((d0) n0.v.f.o(upperBounds), j1.OUT_VARIANCE);
                if (k != null) {
                    return k;
                }
                k0 l2 = n0.a.a.a.u0.j.u.b.f(r0Var).l();
                i.b(l2, "builtIns.defaultBound");
                return l2;
            }
            throw new n0.q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassifierDescriptorWithTypeParameters");
        }
        i.f("$this$starProjectionType");
        throw null;
    }

    public static n0.a.a.a.u0.b.c1.h0 R(f0 f0Var, n0.a.a.a.u0.b.a1.h hVar, n0.a.a.a.u0.b.a1.h hVar2) {
        if (hVar == null) {
            c(1);
            throw null;
        } else if (hVar2 != null) {
            m0 v = f0Var.v();
            if (v != null) {
                return a0(f0Var, hVar, hVar2, true, false, false, f0Var.h(), v);
            }
            c(6);
            throw null;
        } else {
            c(2);
            throw null;
        }
    }

    public static final <T extends n0.a.a.a.u0.b.b> T R0(T t) {
        n0.z.b.l lVar;
        if (t != null) {
            n0.a.a.a.u0.d.a.d dVar = n0.a.a.a.u0.d.a.d.f;
            if (!n0.a.a.a.u0.d.a.d.d.contains(t.d())) {
                n0.a.a.a.u0.d.a.g gVar = n0.a.a.a.u0.d.a.g.e;
                if (!n0.a.a.a.u0.d.a.g.d.contains(n0.a.a.a.u0.j.u.b.m(t).d())) {
                    return null;
                }
            }
            if ((t instanceof f0) || (t instanceof e0)) {
                lVar = n0.a.a.a.u0.d.a.w.g;
            } else if (!(t instanceof l0)) {
                return null;
            } else {
                lVar = n0.a.a.a.u0.d.a.x.g;
            }
            return (T) n0.a.a.a.u0.j.u.b.c(t, false, lVar, 1);
        }
        i.f("$this$getOverriddenBuiltinWithDifferentJvmName");
        throw null;
    }

    public static boolean R1(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            n0.a.a.a.u0.b.h d = ((v0) jVar).d();
            return d != null && n0.a.a.a.u0.a.g.N(d);
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static d1 R2(List<r0> list, b1 b1Var, n0.a.a.a.u0.b.k kVar, List<r0> list2) {
        if (b1Var == null) {
            d(1);
            throw null;
        } else if (kVar == null) {
            d(2);
            throw null;
        } else if (list2 != null) {
            d1 S2 = S2(list, b1Var, kVar, list2, null);
            if (S2 != null) {
                return S2;
            }
            throw new AssertionError("Substitution failed");
        } else {
            d(3);
            throw null;
        }
    }

    public static l0 S(e eVar) {
        if (eVar != null) {
            h.a aVar = n0.a.a.a.u0.b.a1.h.c;
            Objects.requireNonNull(aVar);
            n0.a.a.a.u0.b.a1.h hVar = h.a.a;
            j0 c12 = j0.c1(eVar, hVar, n0.a.a.a.u0.j.g.b, b.a.SYNTHESIZED, eVar.v());
            Objects.requireNonNull(aVar);
            j0 e1 = c12.V0(null, null, Collections.emptyList(), Collections.singletonList(new o0(c12, null, 0, hVar, d.n("value"), n0.a.a.a.u0.j.u.b.f(eVar).w(), false, false, false, null, eVar.v())), eVar.p(), n0.a.a.a.u0.b.v.FINAL, n0.a.a.a.u0.b.y0.e);
            if (e1 != null) {
                return e1;
            }
            c(25);
            throw null;
        }
        c(24);
        throw null;
    }

    public static final <T extends n0.a.a.a.u0.b.b> T S0(T t) {
        if (t != null) {
            T t2 = (T) R0(t);
            if (t2 != null) {
                return t2;
            }
            n0.a.a.a.u0.d.a.e eVar = n0.a.a.a.u0.d.a.e.g;
            d d = t.d();
            i.b(d, "name");
            if (!eVar.b(d)) {
                return null;
            }
            return (T) n0.a.a.a.u0.j.u.b.c(t, false, y.g, 1);
        }
        i.f("$this$getOverriddenSpecialBuiltin");
        throw null;
    }

    public static final boolean S1(x0 x0Var) {
        n0.a.a.a.u0.b.k c = x0Var.c();
        i.b(c, "this.containingDeclaration");
        if (!E1(c)) {
            return false;
        }
        w0 g3 = g3((e) c);
        return i.a(g3 != null ? g3.d() : null, x0Var.d());
    }

    public static d1 S2(List<r0> list, b1 b1Var, n0.a.a.a.u0.b.k kVar, List<r0> list2, boolean[] zArr) {
        if (list == null) {
            d(5);
            throw null;
        } else if (b1Var == null) {
            d(6);
            throw null;
        } else if (kVar == null) {
            d(7);
            throw null;
        } else if (list2 != null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            for (r0 r0Var : list) {
                n0 V0 = n0.V0(kVar, r0Var.r(), r0Var.W(), r0Var.l0(), r0Var.d(), i, m0.a, r0Var.K());
                hashMap.put(r0Var.l(), new a1(V0.p()));
                hashMap2.put(r0Var, V0);
                list2.add(V0);
                i++;
            }
            d1 f = d1.f(b1Var, new n0.a.a.a.u0.m.w0(hashMap, false));
            for (r0 r0Var2 : list) {
                n0 n0Var = (n0) hashMap2.get(r0Var2);
                for (d0 d0Var : r0Var2.getUpperBounds()) {
                    d0 k = f.k(d0Var, j1.IN_VARIANCE);
                    if (k == null) {
                        return null;
                    }
                    if (!(k == d0Var || zArr == null)) {
                        zArr[0] = true;
                    }
                    n0Var.P0(k);
                }
                n0Var.R0();
                n0Var.r = true;
            }
            return f;
        } else {
            d(8);
            throw null;
        }
    }

    public static l0 T(e eVar) {
        if (eVar != null) {
            Objects.requireNonNull(n0.a.a.a.u0.b.a1.h.c);
            j0 e1 = j0.c1(eVar, h.a.a, n0.a.a.a.u0.j.g.a, b.a.SYNTHESIZED, eVar.v()).V0(null, null, Collections.emptyList(), Collections.emptyList(), n0.a.a.a.u0.j.u.b.f(eVar).h(j1.INVARIANT, eVar.p()), n0.a.a.a.u0.b.v.FINAL, n0.a.a.a.u0.b.y0.e);
            if (e1 != null) {
                return e1;
            }
            c(23);
            throw null;
        }
        c(22);
        throw null;
    }

    public static final n0.a.a.a.u0.d.a.b0.n.n T0(e eVar) {
        e eVar2;
        n0.a.a.a.u0.d.a.b0.n.n nVar = null;
        if (eVar != null) {
            int i = n0.a.a.a.u0.j.u.b.a;
            Iterator<d0> it = eVar.p().W0().e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    eVar2 = null;
                    break;
                }
                d0 next = it.next();
                if (!n0.a.a.a.u0.a.g.z(next)) {
                    n0.a.a.a.u0.b.h d = next.W0().d();
                    if (n0.a.a.a.u0.j.g.o(d)) {
                        if (d != null) {
                            eVar2 = (e) d;
                        } else {
                            throw new n0.q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        }
                    }
                }
            }
            if (eVar2 == null) {
                return null;
            }
            n0.a.a.a.u0.j.w.i x02 = eVar2.x0();
            if (x02 instanceof n0.a.a.a.u0.d.a.b0.n.n) {
                nVar = x02;
            }
            n0.a.a.a.u0.d.a.b0.n.n nVar2 = nVar;
            return nVar2 != null ? nVar2 : T0(eVar2);
        }
        i.f("$this$getParentJavaStaticClassScope");
        throw null;
    }

    public static boolean T1(byte[] bArr, int i, int i2) {
        return n2(bArr, i, i2) == 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0032, code lost:
        if (r0.charAt(r3.length()) == '.') goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final n0.a.a.a.u0.f.b T2(n0.a.a.a.u0.f.b r5, n0.a.a.a.u0.f.b r6) {
        /*
        // Method dump skipped, instructions count: 110
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.T2(n0.a.a.a.u0.f.b, n0.a.a.a.u0.f.b):n0.a.a.a.u0.f.b");
    }

    public static i0 U(n0.a.a.a.u0.b.a aVar, d0 d0Var, n0.a.a.a.u0.b.a1.h hVar) {
        if (hVar == null) {
            c(30);
            throw null;
        } else if (d0Var == null) {
            return null;
        } else {
            return new n0.a.a.a.u0.b.c1.i0(aVar, new n0.a.a.a.u0.j.w.o.b(aVar, d0Var, null), hVar);
        }
    }

    public static n0.a.a.a.u0.a.i U0(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            n0.a.a.a.u0.b.h d = ((v0) jVar).d();
            if (d != null) {
                return n0.a.a.a.u0.a.g.s((e) d);
            }
            throw new n0.q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static final <T> Iterator<T> U1(T[] tArr) {
        if (tArr != null) {
            return new n0.z.c.a(tArr);
        }
        i.f("array");
        throw null;
    }

    public static void U2(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final Object V(Throwable th) {
        if (th != null) {
            return new m.a(th);
        }
        i.f("exception");
        throw null;
    }

    public static n0.a.a.a.u0.a.i V0(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            n0.a.a.a.u0.b.h d = ((v0) jVar).d();
            if (d != null) {
                return n0.a.a.a.u0.a.g.v((e) d);
            }
            throw new n0.q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static String V1(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, n0.z.b.l lVar, int i2) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = BuildConfig.FLAVOR;
        }
        if ((i2 & 4) != 0) {
            charSequence3 = BuildConfig.FLAVOR;
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        String str = (i2 & 16) != 0 ? "..." : null;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence2);
            int i3 = 0;
            for (Object obj : objArr) {
                i3++;
                if (i3 > 1) {
                    sb.append(charSequence);
                }
                if (i >= 0 && i3 > i) {
                    break;
                }
                n0.a.a.a.u0.m.o1.c.e(sb, obj, lVar);
            }
            if (i >= 0 && i3 > i) {
                sb.append((CharSequence) str);
            }
            sb.append(charSequence3);
            String sb2 = sb.toString();
            i.b(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
            return sb2;
        }
        i.f("truncated");
        throw null;
    }

    public static final <T, C extends Collection<? super T>> C V2(T[] tArr, C c) {
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }

    public static n0.a.a.a.u0.b.c1.g0 W(f0 f0Var, n0.a.a.a.u0.b.a1.h hVar, boolean z, boolean z2, boolean z3, m0 m0Var) {
        if (hVar == null) {
            c(18);
            throw null;
        } else if (m0Var != null) {
            return new n0.a.a.a.u0.b.c1.g0(f0Var, hVar, f0Var.m(), f0Var.h(), z, z2, z3, b.a.DECLARATION, null, m0Var);
        } else {
            c(19);
            throw null;
        }
    }

    public static n0.a.a.a.u0.m.n1.f W0(n0.a.a.a.u0.m.n1.k kVar) {
        if (kVar instanceof r0) {
            return n0.a.a.a.u0.m.o1.c.H((r0) kVar);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + u.a(kVar.getClass())).toString());
    }

    public static final <T> T W1(T[] tArr) {
        if (!(tArr.length == 0)) {
            return tArr[N0(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final Class<?> W2(n0.a.a.a.u0.b.k kVar) {
        if (kVar instanceof e) {
            e eVar = (e) kVar;
            if (eVar.u()) {
                Class<?> g = n0.a.a.a.r0.g(eVar);
                if (g != null) {
                    return g;
                }
                StringBuilder s = m0.b.a.a.a.s("Class object for the class ");
                s.append(eVar.d());
                s.append(" cannot be found (classId=");
                s.append(n0.a.a.a.u0.j.u.b.g((n0.a.a.a.u0.b.h) kVar));
                s.append(')');
                throw new h0(s.toString());
            }
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: n0.a.a.a.t0.h<? extends M extends java.lang.reflect.Member> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0064, code lost:
        if ((r0 != null && G1(r0)) != false) goto L_0x0066;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <M extends java.lang.reflect.Member> n0.a.a.a.t0.h<M> X(n0.a.a.a.t0.h<? extends M> r5, n0.a.a.a.u0.b.b r6, boolean r7) {
        /*
        // Method dump skipped, instructions count: 124
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.X(n0.a.a.a.t0.h, n0.a.a.a.u0.b.b, boolean):n0.a.a.a.t0.h");
    }

    public static n0.a.a.a.u0.m.n1.f X0(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar instanceof d0) {
            d0 d0Var = (d0) fVar;
            n0.a.a.a.u0.b.h d = d0Var.W0().d();
            if (!(d instanceof e)) {
                d = null;
            }
            e eVar = (e) d;
            w0 g3 = eVar != null ? g3(eVar) : null;
            if (g3 == null) {
                return null;
            }
            n0.a.a.a.u0.j.w.i y = d0Var.y();
            d d2 = g3.d();
            i.b(d2, "parameter.name");
            f0 f0Var = (f0) n0.v.f.P(y.d(d2, n0.a.a.a.u0.c.a.d.i));
            if (f0Var != null) {
                return f0Var.b();
            }
            return null;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
    }

    public static final <T> n0.g<T> X1(n0.h hVar, n0.z.b.a<? extends T> aVar) {
        int ordinal = hVar.ordinal();
        if (ordinal == 0) {
            return new n0.o(aVar, null, 2);
        }
        if (ordinal == 1) {
            return new n0.n(aVar);
        }
        if (ordinal == 2) {
            return new n0.u(aVar);
        }
        throw new n0.j();
    }

    public static final Class<?> X2(d0 d0Var) {
        if (d0Var != null) {
            return W2(d0Var.W0().d());
        }
        i.f("$this$toInlineClass");
        throw null;
    }

    public static final n0.a.a.a.u0.d.a.e0.d Y(n0.a.a.a.u0.d.a.e0.g gVar, n0.a.a.a.u0.d.a.e0.e eVar, boolean z, boolean z2) {
        return (!z2 || gVar != n0.a.a.a.u0.d.a.e0.g.NOT_NULL) ? new n0.a.a.a.u0.d.a.e0.d(gVar, eVar, false, z) : new n0.a.a.a.u0.d.a.e0.d(gVar, eVar, true, z);
    }

    public static n0.a.a.a.u0.m.n1.f Y0(n0.a.a.a.u0.m.n1.i iVar) {
        if (iVar instanceof y0) {
            return ((y0) iVar).b().Z0();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + u.a(iVar.getClass())).toString());
    }

    public static final <T> n0.g<T> Y1(n0.z.b.a<? extends T> aVar) {
        return new n0.o(aVar, null, 2);
    }

    public static final <T> List<T> Y2(T[] tArr) {
        if (tArr != null) {
            int length = tArr.length;
            if (length != 0) {
                return length != 1 ? Z2(tArr) : c2(tArr[0]);
            }
            return n0.v.l.f;
        }
        i.f("$this$toList");
        throw null;
    }

    public static final n0.a.a.a.u0.m.x0 Z(e eVar, e eVar2) {
        if (eVar2 != null) {
            eVar.z().size();
            eVar2.z().size();
            List<r0> z = eVar.z();
            i.b(z, "from.declaredTypeParameters");
            ArrayList arrayList = new ArrayList(A(z, 10));
            Iterator<T> it = z.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().l());
            }
            List<r0> z2 = eVar2.z();
            i.b(z2, "to.declaredTypeParameters");
            ArrayList arrayList2 = new ArrayList(A(z2, 10));
            for (T t : z2) {
                i.b(t, "it");
                k0 p = t.p();
                i.b(p, "it.defaultType");
                arrayList2.add(n0.a.a.a.u0.m.o1.c.i(p));
            }
            return new n0.a.a.a.u0.m.w0(n0.v.f.W(n0.v.f.d0(arrayList, arrayList2)), false);
        }
        i.f("to");
        throw null;
    }

    public static n0.a.a.a.u0.m.n1.k Z0(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            n0.a.a.a.u0.b.h d = ((v0) jVar).d();
            if (!(d instanceof r0)) {
                d = null;
            }
            return (r0) d;
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static <T> n0.a.a.a.k0<T> Z1(n0.z.b.a<T> aVar) {
        return new n0.a.a.a.k0<>(aVar);
    }

    public static final <T> List<T> Z2(T[] tArr) {
        if (tArr != null) {
            return new ArrayList(new n0.v.c(tArr, false));
        }
        i.f("$this$toMutableList");
        throw null;
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        objArr[0] = "initializer";
        objArr[1] = "kotlin/reflect/jvm/internal/ReflectProperties";
        if (i == 1 || i == 2) {
            objArr[2] = "lazySoft";
        } else {
            objArr[2] = "lazy";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static n0.a.a.a.u0.b.c1.h0 a0(f0 f0Var, n0.a.a.a.u0.b.a1.h hVar, n0.a.a.a.u0.b.a1.h hVar2, boolean z, boolean z2, boolean z3, z0 z0Var, m0 m0Var) {
        if (hVar == null) {
            c(8);
            throw null;
        } else if (hVar2 == null) {
            c(9);
            throw null;
        } else if (z0Var == null) {
            c(10);
            throw null;
        } else if (m0Var != null) {
            n0.a.a.a.u0.b.c1.h0 h0Var = new n0.a.a.a.u0.b.c1.h0(f0Var, hVar, f0Var.m(), z0Var, z, z2, z3, b.a.DECLARATION, null, m0Var);
            h0Var.V0(n0.a.a.a.u0.b.c1.h0.P0(h0Var, f0Var.b(), hVar2));
            return h0Var;
        } else {
            c(11);
            throw null;
        }
    }

    public static final Method a1(Class<?> cls, n0.a.a.a.u0.b.b bVar) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", new Class[0]);
            i.b(declaredMethod, "getDeclaredMethod(\"unbox…FOR_INLINE_CLASS_MEMBERS)");
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new h0("No unbox method found in inline class: " + cls + " (calling " + bVar + ')');
        }
    }

    public static <T> n0.a.a.a.j0<T> a2(T t, n0.z.b.a<T> aVar) {
        if (aVar != null) {
            return new n0.a.a.a.j0<>(t, aVar);
        }
        a(1);
        throw null;
    }

    public static final <T> Set<T> a3(T[] tArr) {
        if (tArr != null) {
            int length = tArr.length;
            if (length == 0) {
                return n0.v.n.f;
            }
            if (length == 1) {
                return J2(tArr[0]);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(h2(tArr.length));
            V2(tArr, linkedHashSet);
            return linkedHashSet;
        }
        i.f("$this$toSet");
        throw null;
    }

    public static /* synthetic */ void b(int i) {
        String str = i != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i != 18 ? 3 : 2)];
        switch (i) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
            case 21:
                objArr[0] = "member";
                break;
            case 22:
            case 23:
                objArr[0] = "method";
                break;
        }
        if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            case 21:
                objArr[2] = "isObjectMethodInInterface";
                break;
            case 22:
                objArr[2] = "isObjectMethod";
                break;
            case 23:
                objArr[2] = "isMethodWithOneObjectParameter";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 18) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static final String b0(v0 v0Var) {
        StringBuilder sb = new StringBuilder();
        n0.a.a.a.u0.m.l1.v vVar = new n0.a.a.a.u0.m.l1.v(sb);
        vVar.i("type: " + v0Var);
        vVar.i("hashCode: " + v0Var.hashCode());
        vVar.i("javaClass: " + v0Var.getClass().getCanonicalName());
        for (n0.a.a.a.u0.b.k d = v0Var.d(); d != null; d = d.c()) {
            StringBuilder s = m0.b.a.a.a.s("fqName: ");
            s.append(n0.a.a.a.u0.i.c.a.q(d));
            vVar.i(s.toString());
            vVar.i("javaClass: " + d.getClass().getCanonicalName());
        }
        String sb2 = sb.toString();
        i.b(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* JADX WARN: Incorrect args count in method signature: <T:Ljava/lang/Object;>(Ln0/a/a/a/u0/l/g<+TT;>;Ljava/lang/Object;Ln0/a/j<*>;)TT; */
    public static final Object b1(n0.a.a.a.u0.l.g gVar, n0.a.j jVar) {
        if (gVar == null) {
            i.f("$this$getValue");
            throw null;
        } else if (jVar != null) {
            return gVar.invoke();
        } else {
            i.f("p");
            throw null;
        }
    }

    public static <T> n0.a.a.a.j0<T> b2(n0.z.b.a<T> aVar) {
        return a2(null, aVar);
    }

    public static RectF b3(float[] fArr) {
        RectF rectF = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        for (int i = 1; i < fArr.length; i += 2) {
            float round = ((float) Math.round(fArr[i - 1] * 10.0f)) / 10.0f;
            float round2 = ((float) Math.round(fArr[i] * 10.0f)) / 10.0f;
            float f = rectF.left;
            if (round < f) {
                f = round;
            }
            rectF.left = f;
            float f2 = rectF.top;
            if (round2 < f2) {
                f2 = round2;
            }
            rectF.top = f2;
            float f3 = rectF.right;
            if (round <= f3) {
                round = f3;
            }
            rectF.right = round;
            float f4 = rectF.bottom;
            if (round2 <= f4) {
                round2 = f4;
            }
            rectF.bottom = round2;
        }
        rectF.sort();
        return rectF;
    }

    public static /* synthetic */ void c(int i) {
        String str = (i == 12 || i == 23 || i == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 12 || i == 23 || i == 25) ? 2 : 3)];
        switch (i) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 30:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
                objArr[0] = "enumClass";
                break;
            case 26:
            case 27:
            case 28:
                objArr[0] = "descriptor";
                break;
            case 29:
                objArr[0] = "owner";
                break;
        }
        if (i == 12) {
            objArr[1] = "createSetter";
        } else if (i == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 27:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 28:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 29:
            case 30:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 12 || i == 23 || i == 25) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    public static final boolean c0(n0.a.a.a.u0.b.b bVar) {
        if (bVar != null) {
            return R0(bVar) != null;
        }
        i.f("$this$doesOverrideBuiltinWithDifferentJvmName");
        throw null;
    }

    public static n0.a.a.a.u0.m.n1.n c1(n0.a.a.a.u0.m.n1.i iVar) {
        if (iVar instanceof y0) {
            j1 c = ((y0) iVar).c();
            i.b(c, "this.projectionKind");
            return J(c);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + u.a(iVar.getClass())).toString());
    }

    public static final <T> List<T> c2(T t) {
        List<T> singletonList = Collections.singletonList(t);
        i.b(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }

    public static final Class<?> c3(ClassLoader classLoader, String str) {
        if (classLoader == null) {
            i.f("$this$tryLoadClass");
            throw null;
        } else if (str != null) {
            try {
                return Class.forName(str, false, classLoader);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } else {
            i.f("fqName");
            throw null;
        }
    }

    public static /* synthetic */ void d(int i) {
        String str = i != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i != 4 ? 3 : 2)];
        switch (i) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String format = String.format(str, objArr);
        if (i != 4) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static float d0(float f, float f2, float f3, float f4) {
        float f5 = f / (f4 / 2.0f);
        float f6 = f3 / 2.0f;
        if (f5 < 1.0f) {
            return (f6 * f5 * f5 * f5) + f2;
        }
        float f7 = f5 - 2.0f;
        return (((f7 * f7 * f7) + 2.0f) * f6) + f2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0128 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<n0.a.a.a.u0.e.z.f> d1(n0.a.a.a.u0.k.b.g0.g r18) {
        /*
        // Method dump skipped, instructions count: 350
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.d1(n0.a.a.a.u0.k.b.g0.g):java.util.List");
    }

    public static n0.a.a.a.u0.m.n1.g d2(n0.a.a.a.u0.m.n1.e eVar) {
        if (eVar instanceof x) {
            return ((x) eVar).g;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + eVar + ", " + u.a(eVar.getClass())).toString());
    }

    public static final n0.a.a.a.u0.e.q d3(n0.a.a.a.u0.e.u uVar, n0.a.a.a.u0.e.z.e eVar) {
        if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (uVar.r()) {
            n0.a.a.a.u0.e.q qVar = uVar.k;
            i.b(qVar, "type");
            return qVar;
        } else {
            if ((uVar.h & 8) == 8) {
                return eVar.a(uVar.l);
            }
            throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
        }
    }

    public static final n0.a.a.a.u0.f.b e(n0.a.a.a.u0.f.b bVar, String str) {
        n0.a.a.a.u0.f.b c = bVar.c(d.n(str));
        i.b(c, "child(Name.identifier(name))");
        return c;
    }

    public static n0.a.a.a.u0.b.a1.c e0(n0.a.a.a.u0.b.a1.h hVar, n0.a.a.a.u0.f.b bVar) {
        Object obj;
        Iterator it = hVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (i.a(((n0.a.a.a.u0.b.a1.c) obj).f(), bVar)) {
                break;
            }
        }
        return (n0.a.a.a.u0.b.a1.c) obj;
    }

    public static z0 e1(a0 a0Var) {
        z0 z0Var;
        String str;
        int v = a0Var.v();
        if (Modifier.isPublic(v)) {
            z0Var = n0.a.a.a.u0.b.y0.e;
            str = "Visibilities.PUBLIC";
        } else if (Modifier.isPrivate(v)) {
            z0Var = n0.a.a.a.u0.b.y0.a;
            str = "Visibilities.PRIVATE";
        } else if (Modifier.isProtected(v)) {
            z0Var = Modifier.isStatic(v) ? n0.a.a.a.u0.d.a.r.b : n0.a.a.a.u0.d.a.r.c;
            str = "if (Modifier.isStatic(mo…ies.PROTECTED_AND_PACKAGE";
        } else {
            z0Var = n0.a.a.a.u0.d.a.r.a;
            str = "JavaVisibilities.PACKAGE_VISIBILITY";
        }
        i.b(z0Var, str);
        return z0Var;
    }

    public static n0.a.a.a.u0.m.n1.g e2(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.f fVar) {
        n0.a.a.a.u0.m.n1.g gVar;
        n0.a.a.a.u0.m.n1.e v = lVar.v(fVar);
        if ((v != null && (gVar = lVar.B(v)) != null) || (gVar = lVar.a(fVar)) != null) {
            return gVar;
        }
        i.e();
        throw null;
    }

    public static n0.a.a.a.u0.m.n1.j e3(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar instanceof k0) {
            return ((k0) gVar).W0();
        }
        throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
    }

    public static final n0.a.a.a.u0.f.b f(n0.a.a.a.u0.f.c cVar, String str) {
        n0.a.a.a.u0.f.b i = cVar.c(d.n(str)).i();
        i.b(i, "child(Name.identifier(name)).toSafe()");
        return i;
    }

    public static n0.a.a.a.u0.b.d1.b.c f0(n0.a.a.a.u0.b.d1.b.f fVar, n0.a.a.a.u0.f.b bVar) {
        Annotation[] declaredAnnotations;
        AnnotatedElement O = fVar.O();
        if (O == null || (declaredAnnotations = O.getDeclaredAnnotations()) == null) {
            return null;
        }
        return g0(declaredAnnotations, bVar);
    }

    public static boolean f1(n0.a.a.a.u0.b.a1.h hVar, n0.a.a.a.u0.f.b bVar) {
        return hVar.k(bVar) != null;
    }

    public static final k0 f2(d0 d0Var) {
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            if (Z0 instanceof x) {
                return ((x) Z0).g;
            }
            if (Z0 instanceof k0) {
                return (k0) Z0;
            }
            throw new n0.j();
        }
        i.f("$this$lowerIfFlexible");
        throw null;
    }

    public static n0.a.a.a.u0.m.n1.j f3(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.f fVar) {
        n0.a.a.a.u0.m.n1.g a = lVar.a(fVar);
        if (a == null) {
            a = lVar.n(fVar);
        }
        return lVar.d(a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:122:0x02e8  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0300  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final n0.a.a.a.t0.h g(n0.a.a.a.b0.a r8, boolean r9) {
        /*
        // Method dump skipped, instructions count: 991
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.g(n0.a.a.a.b0$a, boolean):n0.a.a.a.t0.h");
    }

    public static final n0.a.a.a.u0.b.d1.b.c g0(Annotation[] annotationArr, n0.a.a.a.u0.f.b bVar) {
        Annotation annotation;
        if (annotationArr != null) {
            int length = annotationArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    annotation = null;
                    break;
                }
                annotation = annotationArr[i];
                if (i.a(n0.a.a.a.u0.b.d1.b.b.b(H0(o0(annotation))).b(), bVar)) {
                    break;
                }
                i++;
            }
            if (annotation != null) {
                return new n0.a.a.a.u0.b.d1.b.c(annotation);
            }
            return null;
        }
        i.f("$this$findAnnotation");
        throw null;
    }

    public static boolean g1(n0.a.a.a.u0.m.n1.f fVar, n0.a.a.a.u0.f.b bVar) {
        if (fVar instanceof d0) {
            return ((d0) fVar).r().q(bVar);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
    }

    public static n0.a.a.a.u0.m.n1.f g2(n0.a.a.a.u0.m.l1.c cVar, n0.a.a.a.u0.m.n1.f fVar) {
        n0.a.a.a.u0.m.n1.g g;
        n0.a.a.a.u0.m.n1.g a = cVar.a(fVar);
        return (a == null || (g = cVar.g(a, true)) == null) ? fVar : g;
    }

    public static final w0 g3(e eVar) {
        n0.a.a.a.u0.b.d w02;
        List<w0> j;
        if (!eVar.u() || (w02 = eVar.w0()) == null || (j = w02.j()) == null) {
            return null;
        }
        return (w0) n0.v.f.Q(j);
    }

    public static final String h(Object obj) {
        StringBuilder s = m0.b.a.a.a.s("ClassicTypeCheckerContext couldn't handle ");
        s.append(u.a(obj.getClass()));
        s.append(' ');
        s.append(obj);
        return s.toString();
    }

    public static final e h0(w wVar, n0.a.a.a.u0.f.a aVar) {
        e eVar = null;
        if (wVar == null) {
            i.f("$this$findClassAcrossModuleDependencies");
            throw null;
        } else if (aVar != null) {
            n0.a.a.a.u0.b.h i0 = i0(wVar, aVar);
            if (i0 instanceof e) {
                eVar = i0;
            }
            return eVar;
        } else {
            i.f("classId");
            throw null;
        }
    }

    public static boolean h1(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.f fVar) {
        return lVar.f(lVar.n(fVar)) != lVar.f(lVar.e(fVar));
    }

    public static final int h2(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((((float) i) / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static n0.a.a.a.u0.m.n1.g h3(n0.a.a.a.u0.m.n1.e eVar) {
        if (eVar instanceof x) {
            return ((x) eVar).h;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + eVar + ", " + u.a(eVar.getClass())).toString());
    }

    public static final String i(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        i.b(parameterTypes, "parameterTypes");
        sb.append(V1(parameterTypes, BuildConfig.FLAVOR, "(", ")", 0, null, n0.a.a.a.q0.g, 24));
        Class<?> returnType = method.getReturnType();
        i.b(returnType, "returnType");
        sb.append(n0.a.a.a.u0.b.d1.b.b.c(returnType));
        return sb.toString();
    }

    public static final n0.a.a.a.u0.b.h i0(w wVar, n0.a.a.a.u0.f.a aVar) {
        n0.a.a.a.u0.c.a.d dVar = n0.a.a.a.u0.c.a.d.m;
        n0.a.a.a.u0.f.b h = aVar.h();
        i.b(h, "classId.packageFqName");
        b0 n02 = wVar.n0(h);
        List<d> g = aVar.i().a.g();
        if (g != null) {
            i.b(g, "classId.relativeClassName.pathSegments()");
            n0.a.a.a.u0.j.w.i y = n02.y();
            Object o = n0.v.f.o(g);
            i.b(o, "segments.first()");
            n0.a.a.a.u0.b.h b = y.b((d) o, dVar);
            if (b == null) {
                return null;
            }
            for (d dVar2 : g.subList(1, g.size())) {
                if (!(b instanceof e)) {
                    return null;
                }
                n0.a.a.a.u0.j.w.i u02 = ((e) b).u0();
                i.b(dVar2, "name");
                n0.a.a.a.u0.b.h b2 = u02.b(dVar2, dVar);
                if (!(b2 instanceof e)) {
                    b2 = null;
                }
                b = (e) b2;
                if (b == null) {
                    return null;
                }
            }
            return b;
        }
        n0.a.a.a.u0.f.b.a(11);
        throw null;
    }

    public static final boolean i1(e eVar, n0.a.a.a.u0.b.a aVar) {
        if (eVar == null) {
            i.f("$this$hasRealKotlinSuperClassWithOverrideOf");
            throw null;
        } else if (aVar != null) {
            n0.a.a.a.u0.b.k c = aVar.c();
            if (c != null) {
                k0 p = ((e) c).p();
                i.b(p, "(specialCallableDescript…ssDescriptor).defaultType");
                while (true) {
                    eVar = n0.a.a.a.u0.j.g.l(eVar);
                    boolean z = false;
                    if (eVar == null) {
                        return false;
                    }
                    if (!(eVar instanceof n0.a.a.a.u0.d.a.a0.d)) {
                        k0 p2 = eVar.p();
                        if (p2 != null) {
                            if (n0.a.a.a.u0.m.l1.r.d(p2, p, new n0.a.a.a.u0.m.l1.q()) != null) {
                                z = true;
                            }
                            if (z) {
                                return !n0.a.a.a.u0.a.g.B(eVar);
                            }
                        } else {
                            n0.a.a.a.u0.m.l1.r.a(0);
                            throw null;
                        }
                    }
                }
            } else {
                throw new n0.q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            }
        } else {
            i.f("specialCallableDescriptor");
            throw null;
        }
    }

    public static final <K, V> Map<K, V> i2(n0.l<? extends K, ? extends V> lVar) {
        if (lVar != null) {
            Map<K, V> singletonMap = Collections.singletonMap(lVar.f, lVar.g);
            i.b(singletonMap, "java.util.Collections.si…(pair.first, pair.second)");
            return singletonMap;
        }
        i.f("pair");
        throw null;
    }

    public static n0.a.a.a.u0.m.n1.g i3(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.f fVar) {
        n0.a.a.a.u0.m.n1.g gVar;
        n0.a.a.a.u0.m.n1.e v = lVar.v(fVar);
        if ((v != null && (gVar = lVar.k(v)) != null) || (gVar = lVar.a(fVar)) != null) {
            return gVar;
        }
        i.e();
        throw null;
    }

    public static final n0.a.a.a.u0.d.a.v j(String str, String str2, String str3, String str4) {
        d n = d.n(str2);
        i.b(n, "Name.identifier(name)");
        String str5 = str2 + '(' + str3 + ')' + str4;
        if (str == null) {
            i.f("internalName");
            throw null;
        } else if (str5 != null) {
            return new n0.a.a.a.u0.d.a.v(n, m0.b.a.a.a.L(str, '.', str5));
        } else {
            i.f("jvmDescriptor");
            throw null;
        }
    }

    public static final n0.a.a.a.u0.d.b.l j0(n0.a.a.a.u0.d.b.k kVar, n0.a.a.a.u0.f.a aVar) {
        if (kVar != null) {
            k.a c = kVar.c(aVar);
            if (c != null) {
                return c.a();
            }
            return null;
        }
        i.f("$this$findKotlinClass");
        throw null;
    }

    public static final boolean j1(n0.a.a.a.u0.e.i iVar) {
        if (iVar != null) {
            return iVar.r() || iVar.s();
        }
        i.f("$this$hasReceiver");
        throw null;
    }

    public static final n0.a.a.a.u0.d.b.h j2(d0 d0Var) {
        if (d0Var != null) {
            n0.a.a.a.u0.d.b.j jVar = n0.a.a.a.u0.d.b.j.a;
            n0.a.a.a.u0.d.b.u uVar = n0.a.a.a.u0.d.b.u.k;
            t tVar = t.a;
            int i = n0.a.a.a.u0.o.g.a;
            return (n0.a.a.a.u0.d.b.h) n0.a.a.a.u0.d.b.v.b(d0Var, jVar, uVar, tVar, g.b.g);
        }
        i.f("$this$mapToJvmType");
        throw null;
    }

    public static final k0 j3(d0 d0Var) {
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            if (Z0 instanceof x) {
                return ((x) Z0).h;
            }
            if (Z0 instanceof k0) {
                return (k0) Z0;
            }
            throw new n0.j();
        }
        i.f("$this$upperIfFlexible");
        throw null;
    }

    public static final void k(Throwable th, Throwable th2) {
        if (th == null) {
            i.f("$this$addSuppressed");
            throw null;
        } else if (th2 != null) {
            n0.y.b.a.a(th, th2);
        } else {
            i.f("exception");
            throw null;
        }
    }

    public static final e k0(w wVar, n0.a.a.a.u0.f.a aVar, n0.a.a.a.u0.b.x xVar) {
        if (wVar == null) {
            i.f("$this$findNonGenericClassAcrossDependencies");
            throw null;
        } else if (aVar == null) {
            i.f("classId");
            throw null;
        } else if (xVar != null) {
            e h0 = h0(wVar, aVar);
            return h0 != null ? h0 : xVar.a(aVar, q.j(q.g(n0.a.a.a.u0.m.o1.c.C(aVar, n0.a.a.a.u0.b.q.j), n0.a.a.a.u0.b.r.g)));
        } else {
            i.f("notFoundClasses");
            throw null;
        }
    }

    public static final boolean k1(n nVar) {
        if (nVar != null) {
            return nVar.r() || nVar.s();
        }
        i.f("$this$hasReceiver");
        throw null;
    }

    public static final int k2(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }

    public static n0.a.a.a.u0.m.n1.g k3(n0.a.a.a.u0.m.n1.g gVar, boolean z) {
        if (gVar instanceof k0) {
            return ((k0) gVar).a1(z);
        }
        throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
    }

    public static int l(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar instanceof d0) {
            return ((d0) fVar).V0().size();
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
    }

    public static final <T> T l0(T[] tArr) {
        if (!(tArr.length == 0)) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static boolean l1(n0.a.a.a.u0.m.n1.g gVar, n0.a.a.a.u0.m.n1.g gVar2) {
        if (!(gVar instanceof k0)) {
            throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
        } else if (gVar2 instanceof k0) {
            return ((k0) gVar).V0() == ((k0) gVar2).V0();
        } else {
            throw new IllegalArgumentException(m0.b.a.a.a.n(gVar2, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar2, ", ")).toString());
        }
    }

    public static void l2(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else {
            boolean z = true;
            if (!(th instanceof v0.a.k.b) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof v0.a.k.a)) {
                z = false;
            }
            if (!z) {
                th = new v0.a.k.d(th);
            }
        }
        th.printStackTrace();
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    public static final i1 l3(i1 i1Var, d0 d0Var) {
        if (i1Var == null) {
            i.f("$this$wrapEnhancement");
            throw null;
        } else if (d0Var == null) {
            return i1Var;
        } else {
            if (i1Var instanceof k0) {
                return new n0.a.a.a.u0.m.m0((k0) i1Var, d0Var);
            }
            if (i1Var instanceof x) {
                return new z((x) i1Var, d0Var);
            }
            throw new n0.j();
        }
    }

    public static n0.a.a.a.u0.m.n1.c m(n0.a.a.a.u0.m.n1.g gVar) {
        if (gVar instanceof k0) {
            if (!(gVar instanceof n0.a.a.a.u0.m.p)) {
                gVar = null;
            }
            return (n0.a.a.a.u0.m.p) gVar;
        }
        throw new IllegalArgumentException(m0.b.a.a.a.n(gVar, m0.b.a.a.a.y("ClassicTypeSystemContext couldn't handle: ", gVar, ", ")).toString());
    }

    public static final <T> T m0(T[] tArr) {
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static int m1(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static final n0.a.a.a.u0.e.q m2(n0.a.a.a.u0.e.q qVar, n0.a.a.a.u0.e.z.e eVar) {
        if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (qVar.u()) {
            return qVar.r;
        } else {
            if ((qVar.h & 512) == 512) {
                return eVar.a(qVar.s);
            }
            return null;
        }
    }

    public static b1 m3(b1 b1Var, boolean z, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        if (!(b1Var instanceof n0.a.a.a.u0.m.a0)) {
            return new n0.a.a.a.u0.j.r.a.e(b1Var, z, b1Var);
        }
        n0.a.a.a.u0.m.a0 a0Var = (n0.a.a.a.u0.m.a0) b1Var;
        r0[] r0VarArr = a0Var.b;
        y0[] y0VarArr = a0Var.c;
        if (y0VarArr == null) {
            i.f("$this$zip");
            throw null;
        } else if (r0VarArr != null) {
            int min = Math.min(y0VarArr.length, r0VarArr.length);
            ArrayList arrayList = new ArrayList(min);
            for (int i2 = 0; i2 < min; i2++) {
                arrayList.add(new n0.l(y0VarArr[i2], r0VarArr[i2]));
            }
            ArrayList arrayList2 = new ArrayList(A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                n0.l lVar = (n0.l) it.next();
                arrayList2.add(P(lVar.f, lVar.g));
            }
            Object[] array = arrayList2.toArray(new y0[0]);
            if (array != null) {
                return new n0.a.a.a.u0.m.a0(r0VarArr, (y0[]) array, z);
            }
            throw new n0.q("null cannot be cast to non-null type kotlin.Array<T>");
        } else {
            i.f("other");
            throw null;
        }
    }

    public static n0.a.a.a.u0.m.n1.d n(n0.a.a.a.u0.m.n1.e eVar) {
        if (eVar instanceof x) {
            if (!(eVar instanceof n0.a.a.a.u0.m.u)) {
                eVar = null;
            }
            return (n0.a.a.a.u0.m.u) eVar;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + eVar + ", " + u.a(eVar.getClass())).toString());
    }

    public static n0.a.a.a.u0.m.n1.i n0(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.h hVar, int i) {
        if (hVar instanceof n0.a.a.a.u0.m.n1.g) {
            return lVar.m((n0.a.a.a.u0.m.n1.f) hVar, i);
        }
        if (hVar instanceof n0.a.a.a.u0.m.n1.a) {
            Object obj = ((n0.a.a.a.u0.m.n1.a) hVar).get(i);
            i.b(obj, "get(index)");
            return (n0.a.a.a.u0.m.n1.i) obj;
        }
        throw new IllegalStateException(("unknown type argument list type: " + hVar + ", " + u.a(hVar.getClass())).toString());
    }

    public static int n1(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    public static int n2(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b < 0) {
                if (b >= -32) {
                    if (b < -16) {
                        if (i3 < i2 - 1) {
                            int i4 = i3 + 1;
                            byte b2 = bArr[i3];
                            if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                                i = i4 + 1;
                                if (bArr[i4] > -65) {
                                }
                            }
                        }
                    } else if (i3 < i2 - 2) {
                        int i5 = i3 + 1;
                        byte b3 = bArr[i3];
                        if (b3 <= -65) {
                            if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                                int i6 = i5 + 1;
                                if (bArr[i5] <= -65) {
                                    i3 = i6 + 1;
                                    if (bArr[i6] > -65) {
                                    }
                                }
                            }
                        }
                    }
                    return o1(bArr, i3, i2);
                } else if (i3 >= i2) {
                    return b;
                } else {
                    if (b >= -62) {
                        i = i3 + 1;
                        if (bArr[i3] > -65) {
                        }
                    }
                }
                return -1;
            }
            i = i3;
        }
        return 0;
    }

    public static final x o(d0 d0Var) {
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            if (Z0 != null) {
                return (x) Z0;
            }
            throw new n0.q("null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        }
        i.f("$this$asFlexibleType");
        throw null;
    }

    public static final <T extends Annotation> n0.a.c<? extends T> o0(T t) {
        if (t != null) {
            Class<? extends Annotation> annotationType = t.annotationType();
            i.b(annotationType, "(this as java.lang.annot…otation).annotationType()");
            n0.a.c<? extends T> M0 = M0(annotationType);
            if (M0 != null) {
                return M0;
            }
            throw new n0.q("null cannot be cast to non-null type kotlin.reflect.KClass<out T>");
        }
        i.f("$this$annotationClass");
        throw null;
    }

    public static int o1(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 != 0) {
            if (i3 == 1) {
                return m1(b, bArr[i]);
            }
            if (i3 == 2) {
                return n1(b, bArr[i], bArr[i + 1]);
            }
            throw new AssertionError();
        } else if (b > -12) {
            return -1;
        } else {
            return b;
        }
    }

    public static final d o2(d dVar, boolean z) {
        return p2(dVar, "set", false, z ? "is" : null, 4);
    }

    public static n0.a.a.a.u0.m.n1.e p(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar instanceof d0) {
            i1 Z0 = ((d0) fVar).Z0();
            if (!(Z0 instanceof x)) {
                Z0 = null;
            }
            return (x) Z0;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
    }

    public static w0 p0(d dVar, e eVar) {
        if (dVar == null) {
            b(19);
            throw null;
        } else if (eVar != null) {
            Collection<n0.a.a.a.u0.b.d> n = eVar.n();
            if (n.size() != 1) {
                return null;
            }
            for (w0 w0Var : n.iterator().next().j()) {
                if (w0Var.d().equals(dVar)) {
                    return w0Var;
                }
            }
            return null;
        } else {
            b(20);
            throw null;
        }
    }

    public static final int p1(int[] iArr, int i) {
        if (iArr != null) {
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i == iArr[i2]) {
                    return i2;
                }
            }
            return -1;
        }
        i.f("$this$indexOf");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0113, code lost:
        if (n0.a.a.a.u0.f.d.p(r6) == false) goto L_0x0115;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static n0.a.a.a.u0.f.d p2(n0.a.a.a.u0.f.d r6, java.lang.String r7, boolean r8, java.lang.String r9, int r10) {
        /*
        // Method dump skipped, instructions count: 284
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.p2(n0.a.a.a.u0.f.d, java.lang.String, boolean, java.lang.String, int):n0.a.a.a.u0.f.d");
    }

    public static final <T> n0.c0.h<T> q(T[] tArr) {
        return tArr.length == 0 ? n0.c0.d.a : new n0.v.g(tArr);
    }

    public static List<n0.a.a.a.u0.b.d1.b.c> q0(n0.a.a.a.u0.b.d1.b.f fVar) {
        Annotation[] declaredAnnotations;
        AnnotatedElement O = fVar.O();
        return (O == null || (declaredAnnotations = O.getDeclaredAnnotations()) == null) ? n0.v.l.f : r0(declaredAnnotations);
    }

    public static final <T> int q1(T[] tArr, T t) {
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (i.a(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final n0.a.a.a.u0.e.q q2(n0.a.a.a.u0.e.i iVar, n0.a.a.a.u0.e.z.e eVar) {
        if (eVar == null) {
            i.f("typeTable");
            throw null;
        } else if (iVar.r()) {
            return iVar.o;
        } else {
            if (iVar.s()) {
                return eVar.a(iVar.p);
            }
            return null;
        }
    }

    public static final k0 r(d0 d0Var) {
        k0 k0Var = null;
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            if (Z0 instanceof k0) {
                k0Var = Z0;
            }
            k0 k0Var2 = k0Var;
            if (k0Var2 != null) {
                return k0Var2;
            }
            throw new IllegalStateException(("This is should be simple type: " + d0Var).toString());
        }
        i.f("$this$asSimpleType");
        throw null;
    }

    public static final List<n0.a.a.a.u0.b.d1.b.c> r0(Annotation[] annotationArr) {
        if (annotationArr != null) {
            ArrayList arrayList = new ArrayList(annotationArr.length);
            for (Annotation annotation : annotationArr) {
                arrayList.add(new n0.a.a.a.u0.b.d1.b.c(annotation));
            }
            return arrayList;
        }
        i.f("$this$getAnnotations");
        throw null;
    }

    public static final i1 r1(i1 i1Var, d0 d0Var) {
        if (i1Var == null) {
            i.f("$this$inheritEnhancement");
            throw null;
        } else if (d0Var != null) {
            return l3(i1Var, C0(d0Var));
        } else {
            i.f("origin");
            throw null;
        }
    }

    public static final void r2(n0.a.a.a.u0.c.a.c cVar, n0.a.a.a.u0.c.a.b bVar, e eVar, d dVar) {
        n0.a.a.a.u0.c.a.a f;
        if (cVar == null) {
            i.f("$this$record");
            throw null;
        } else if (eVar == null) {
            i.f("scopeOwner");
            throw null;
        } else if (cVar != c.a.a && (f = bVar.f()) != null) {
            n0.a.a.a.u0.c.a.e b = cVar.b() ? f.b() : n0.a.a.a.u0.c.a.e.h;
            String a = f.a();
            String b2 = n0.a.a.a.u0.j.g.g(eVar).b();
            i.b(b2, "DescriptorUtils.getFqName(scopeOwner).asString()");
            n0.a.a.a.u0.c.a.f fVar = n0.a.a.a.u0.c.a.f.CLASSIFIER;
            String j = dVar.j();
            i.b(j, "name.asString()");
            cVar.a(a, b, b2, fVar, j);
        }
    }

    public static n0.a.a.a.u0.m.n1.g s(n0.a.a.a.u0.m.n1.f fVar) {
        if (fVar instanceof d0) {
            i1 Z0 = ((d0) fVar).Z0();
            if (!(Z0 instanceof k0)) {
                Z0 = null;
            }
            return (k0) Z0;
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
    }

    public static n0.a.a.a.u0.m.n1.i s0(n0.a.a.a.u0.m.n1.f fVar, int i) {
        if (fVar instanceof d0) {
            return ((d0) fVar).V0().get(i);
        }
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + fVar + ", " + u.a(fVar.getClass())).toString());
    }

    public static final <T> n0.x.c<T> s1(n0.x.c<? super T> cVar) {
        if (cVar != null) {
            n0.x.i.a.b bVar = (n0.x.i.a.b) (!(cVar instanceof n0.x.i.a.b) ? null : cVar);
            if (bVar == null || (cVar = (n0.x.c<T>) bVar.f) != null) {
                return (n0.x.c<T>) cVar;
            }
            i.e();
            throw null;
        }
        i.f("$this$intercepted");
        throw null;
    }

    public static final void s2(n0.a.a.a.u0.c.a.c cVar, n0.a.a.a.u0.c.a.b bVar, n0.a.a.a.u0.b.y yVar, d dVar) {
        n0.a.a.a.u0.c.a.a f;
        if (cVar == null) {
            i.f("$this$record");
            throw null;
        } else if (yVar != null) {
            String b = yVar.f().b();
            i.b(b, "scopeOwner.fqName.asString()");
            String j = dVar.j();
            i.b(j, "name.asString()");
            if (cVar != c.a.a && (f = bVar.f()) != null) {
                cVar.a(f.a(), cVar.b() ? f.b() : n0.a.a.a.u0.c.a.e.h, b, n0.a.a.a.u0.c.a.f.PACKAGE, j);
            }
        } else {
            i.f("scopeOwner");
            throw null;
        }
    }

    public static final n0.a.a.a.u0.b.d0 t(d0 d0Var, n0.a.a.a.u0.b.i iVar, int i) {
        n0.a.a.a.u0.b.i iVar2 = null;
        if (iVar == null || n0.a.a.a.u0.m.w.j(iVar)) {
            return null;
        }
        int size = iVar.z().size() + i;
        if (!iVar.k0()) {
            if (size != d0Var.V0().size()) {
                n0.a.a.a.u0.j.g.t(iVar);
            }
            return new n0.a.a.a.u0.b.d0(iVar, d0Var.V0().subList(i, d0Var.V0().size()), null);
        }
        List<y0> subList = d0Var.V0().subList(i, size);
        n0.a.a.a.u0.b.k c = iVar.c();
        if (c instanceof n0.a.a.a.u0.b.i) {
            iVar2 = c;
        }
        return new n0.a.a.a.u0.b.d0(iVar, subList, t(d0Var, iVar2, size));
    }

    public static n0.a.a.a.u0.m.n1.i t0(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.g gVar, int i) {
        int c = lVar.c(gVar);
        if (i >= 0 && c > i) {
            return lVar.m(gVar, i);
        }
        return null;
    }

    public static final boolean t1(d0 d0Var) {
        return d0Var.W0() instanceof n0.a.a.a.u0.j.r.a.b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        if (r0 != false) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String t2(n0.a.a.a.u0.f.d r7) {
        /*
        // Method dump skipped, instructions count: 122
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.k.a.a.t2(n0.a.a.a.u0.f.d):java.lang.String");
    }

    public static v0.a.g u(Callable<v0.a.g> callable) {
        try {
            v0.a.g call = callable.call();
            Objects.requireNonNull(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th) {
            throw v0.a.m.h.b.a(th);
        }
    }

    public static final int u0(n0.a.a.a.t0.h<?> hVar) {
        if (hVar != null) {
            return hVar.j().size();
        }
        i.f("$this$arity");
        throw null;
    }

    public static boolean u1(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            return ((v0) jVar).d() instanceof e;
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static final String u2(List<d> list) {
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            for (d dVar : list) {
                if (sb.length() > 0) {
                    sb.append(".");
                }
                sb.append(t2(dVar));
            }
            String sb2 = sb.toString();
            i.b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        i.f("pathSegments");
        throw null;
    }

    public static <M extends Member> void v(n0.a.a.a.t0.h<? extends M> hVar, Object[] objArr) {
        if (u0(hVar) != objArr.length) {
            StringBuilder s = m0.b.a.a.a.s("Callable expects ");
            s.append(u0(hVar));
            s.append(" arguments, but ");
            throw new IllegalArgumentException(m0.b.a.a.a.k(s, objArr.length, " were provided."));
        }
    }

    public static final Object v0(b0.a<?, ?> aVar) {
        if (aVar != null) {
            n0.a.a.a.b0<?> m = aVar.m();
            return z(m.l, m.f());
        }
        i.f("$this$boundReceiver");
        throw null;
    }

    public static boolean v1(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.f fVar) {
        n0.a.a.a.u0.m.n1.g a = lVar.a(fVar);
        return (a != null ? lVar.w(a) : null) != null;
    }

    public static final d0 v2(d0 d0Var, List<? extends y0> list, n0.a.a.a.u0.b.a1.h hVar) {
        if (d0Var == null) {
            i.f("$this$replace");
            throw null;
        } else if (list == null) {
            i.f("newArguments");
            throw null;
        } else if (hVar == null) {
            i.f("newAnnotations");
            throw null;
        } else if ((list.isEmpty() || list == d0Var.V0()) && hVar == d0Var.r()) {
            return d0Var;
        } else {
            i1 Z0 = d0Var.Z0();
            if (Z0 instanceof x) {
                x xVar = (x) Z0;
                return n0.a.a.a.u0.m.e0.b(w2(xVar.g, list, hVar), w2(xVar.h, list, hVar));
            } else if (Z0 instanceof k0) {
                return w2((k0) Z0, list, hVar);
            } else {
                throw new n0.j();
            }
        }
    }

    public static n0.a.a.a.u0.d.a.b0.h w(n0.a.a.a.u0.d.a.b0.h hVar, n0.a.a.a.u0.b.g gVar, n0.a.a.a.u0.d.a.d0.x xVar, int i, int i2) {
        n0.a.a.a.u0.d.a.b0.m mVar;
        if ((i2 & 2) != 0) {
            xVar = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        n0.g X1 = X1(n0.h.NONE, new n0.a.a.a.u0.d.a.b0.a(hVar, gVar));
        n0.a.a.a.u0.d.a.b0.c cVar = hVar.c;
        if (xVar != null) {
            mVar = new n0.a.a.a.u0.d.a.b0.i(hVar, gVar, xVar, i);
        } else {
            mVar = hVar.d;
        }
        return new n0.a.a.a.u0.d.a.b0.h(cVar, mVar, X1);
    }

    public static float[] w0(RectF rectF) {
        return new float[]{rectF.centerX(), rectF.centerY()};
    }

    public static final boolean w1(d0 d0Var) {
        if (d0Var != null) {
            return d0Var.Z0() instanceof n0.a.a.a.u0.m.u;
        }
        i.f("$this$isDynamic");
        throw null;
    }

    public static final k0 w2(k0 k0Var, List<? extends y0> list, n0.a.a.a.u0.b.a1.h hVar) {
        if (k0Var == null) {
            i.f("$this$replace");
            throw null;
        } else if (list == null) {
            i.f("newArguments");
            throw null;
        } else if (hVar == null) {
            i.f("newAnnotations");
            throw null;
        } else if (!list.isEmpty() || hVar != k0Var.r()) {
            return list.isEmpty() ? k0Var.e1(hVar) : n0.a.a.a.u0.m.e0.e(hVar, k0Var.W0(), list, k0Var.X0(), null);
        } else {
            return k0Var;
        }
    }

    public static final n0.a.a.a.u0.d.a.b0.h x(n0.a.a.a.u0.d.a.b0.h hVar, n0.a.a.a.u0.b.k kVar, n0.a.a.a.u0.d.a.d0.x xVar, int i) {
        if (hVar == null) {
            i.f("$this$childForMethod");
            throw null;
        } else if (kVar == null) {
            i.f("containingDeclaration");
            throw null;
        } else if (xVar != null) {
            return new n0.a.a.a.u0.d.a.b0.h(hVar.c, new n0.a.a.a.u0.d.a.b0.i(hVar, kVar, xVar, i), hVar.e);
        } else {
            i.f("typeParameterOwner");
            throw null;
        }
    }

    public static n0.a.a.a.u0.f.c x0(n0.a.a.a.u0.m.n1.j jVar) {
        if (jVar instanceof v0) {
            n0.a.a.a.u0.b.h d = ((v0) jVar).d();
            if (d != null) {
                return n0.a.a.a.u0.j.u.b.i((e) d);
            }
            throw new n0.q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        }
        throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
    }

    public static boolean x1(n0.a.a.a.u0.m.n1.l lVar, n0.a.a.a.u0.m.n1.f fVar) {
        n0.a.a.a.u0.m.n1.e v = lVar.v(fVar);
        return (v != null ? lVar.z(v) : null) != null;
    }

    public static /* synthetic */ k0 x2(k0 k0Var, List list, n0.a.a.a.u0.b.a1.h hVar, int i) {
        if ((i & 1) != 0) {
            list = k0Var.V0();
        }
        if ((i & 2) != 0) {
            hVar = k0Var.r();
        }
        return w2(k0Var, list, hVar);
    }

    public static final void y(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                k(th, th2);
            }
        }
    }

    public static final n0.a.a.a.u0.f.a y0(n0.a.a.a.u0.e.z.c cVar, int i) {
        if (cVar != null) {
            n0.a.a.a.u0.f.a f = n0.a.a.a.u0.f.a.f(cVar.c(i), cVar.b(i));
            i.b(f, "ClassId.fromString(getQu… isLocalClassName(index))");
            return f;
        }
        i.f("$this$getClassId");
        throw null;
    }

    public static boolean y1(n0.a.a.a.u0.b.s sVar) {
        return sVar.o() == b.a.SYNTHESIZED && n0.a.a.a.u0.j.g.q(sVar.c());
    }

    public static final boolean y2(d0 d0Var) {
        boolean z;
        n0.a.a.a.u0.b.h d = d0Var.W0().d();
        if (d != null) {
            if (E1(d) && !i.a(n0.a.a.a.u0.j.u.b.h((e) d), n0.a.a.a.u0.j.g.g)) {
                z = true;
                if (!z || Q1(d0Var)) {
                    return true;
                }
                return false;
            }
        }
        z = false;
        if (!z) {
        }
        return true;
    }

    public static final Object z(Object obj, n0.a.a.a.u0.b.b bVar) {
        d0 D0;
        Class<?> X2;
        if (bVar != null) {
            return (((bVar instanceof f0) && S1((x0) bVar)) || (D0 = D0(bVar)) == null || (X2 = X2(D0)) == null) ? obj : a1(X2, bVar).invoke(obj, new Object[0]);
        }
        i.f("descriptor");
        throw null;
    }

    public static /* synthetic */ Collection z0(n0.a.a.a.u0.j.w.k kVar, n0.a.a.a.u0.j.w.d dVar, n0.z.b.l lVar, int i, Object obj) {
        i.a.C0176a aVar;
        if ((i & 1) != 0) {
            dVar = n0.a.a.a.u0.j.w.d.n;
        }
        if ((i & 2) != 0) {
            Objects.requireNonNull(n0.a.a.a.u0.j.w.i.a);
            aVar = i.a.C0176a.g;
        } else {
            aVar = null;
        }
        return kVar.c(dVar, aVar);
    }

    public static boolean z1(n0.a.a.a.u0.m.n1.j jVar, n0.a.a.a.u0.m.n1.j jVar2) {
        if (!(jVar instanceof v0)) {
            throw new IllegalArgumentException(m0.b.a.a.a.o(jVar, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar, ", ")).toString());
        } else if (jVar2 instanceof v0) {
            return n0.z.c.i.a(jVar, jVar2);
        } else {
            throw new IllegalArgumentException(m0.b.a.a.a.o(jVar2, m0.b.a.a.a.z("ClassicTypeSystemContext couldn't handle: ", jVar2, ", ")).toString());
        }
    }

    public static final n0.a.a.a.u0.b.a1.h z2(n0.a.a.a.u0.d.a.b0.h hVar, n0.a.a.a.u0.d.a.d0.d dVar) {
        if (hVar == null) {
            n0.z.c.i.f("$this$resolveAnnotations");
            throw null;
        } else if (dVar != null) {
            return new n0.a.a.a.u0.d.a.b0.f(hVar, dVar);
        } else {
            n0.z.c.i.f("annotationsOwner");
            throw null;
        }
    }
}
