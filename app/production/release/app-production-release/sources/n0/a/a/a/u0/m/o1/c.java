package n0.a.a.a.u0.m.o1;

import a1.a.c.g.b;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlinx.coroutines.CoroutineExceptionHandler;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.m.a1;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.d1;
import n0.a.a.a.u0.m.e0;
import n0.a.a.a.u0.m.f1;
import n0.a.a.a.u0.m.i1;
import n0.a.a.a.u0.m.j1;
import n0.a.a.a.u0.m.k0;
import n0.a.a.a.u0.m.p0;
import n0.a.a.a.u0.m.v0;
import n0.a.a.a.u0.m.y0;
import n0.c0.d;
import n0.c0.f;
import n0.c0.g;
import n0.c0.h;
import n0.c0.k;
import n0.c0.l;
import n0.c0.m;
import n0.c0.n;
import n0.c0.t;
import n0.j;
import n0.q;
import n0.z.b.a;
import n0.z.c.i;
import q0.a.c0;
import q0.a.o;
import q0.a.p;
import q0.a.r;
import q0.a.s;
import q0.a.u;
import s0.o.v;
import s0.o.w;
import s0.o.x;
import s0.o.y;
import y0.l0.e.c;
import z0.a0;
import z0.z;

public final class c {
    public static final <T> h<T> A(h<? extends h<? extends T>> hVar) {
        k kVar = k.g;
        if (!(hVar instanceof t)) {
            return new f(hVar, l.g, kVar);
        }
        t tVar = (t) hVar;
        return new f(tVar.a, tVar.b, kVar);
    }

    public static final String B(long j) {
        StringBuilder sb;
        long j2;
        long j3;
        long j4;
        if (j <= ((long) -999500000)) {
            sb = new StringBuilder();
            j2 = j - ((long) 500000000);
        } else {
            if (j <= ((long) -999500)) {
                sb = new StringBuilder();
                j3 = j - ((long) 500000);
            } else {
                if (j <= 0) {
                    sb = new StringBuilder();
                    j4 = j - ((long) 500);
                } else if (j < ((long) 999500)) {
                    sb = new StringBuilder();
                    j4 = j + ((long) 500);
                } else if (j < ((long) 999500000)) {
                    j3 = j + ((long) 500000);
                } else {
                    sb = new StringBuilder();
                    j2 = j + ((long) 500000000);
                }
                sb.append(j4 / ((long) 1000));
                sb.append(" µs");
                String format = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
                i.b(format, "java.lang.String.format(format, *args)");
                return format;
            }
            sb.append(j3 / ((long) 1000000));
            sb.append(" ms");
            String format2 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
            i.b(format2, "java.lang.String.format(format, *args)");
            return format2;
        }
        sb.append(j2 / ((long) 1000000000));
        sb.append(" s ");
        String format22 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
        i.b(format22, "java.lang.String.format(format, *args)");
        return format22;
    }

    public static final <T> h<T> C(T t, n0.z.b.l<? super T, ? extends T> lVar) {
        return t == null ? d.a : new g(new n(t), lVar);
    }

    public static final <T> h<T> D(a<? extends T> aVar) {
        return s(new g(aVar, new m(aVar)));
    }

    public static final n0.a.a.a.u0.a.g E(d0 d0Var) {
        if (d0Var != null) {
            n0.a.a.a.u0.a.g t = d0Var.W0().t();
            i.b(t, "constructor.builtIns");
            return t;
        }
        i.f("$this$builtIns");
        throw null;
    }

    public static final String F(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String G(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final d0 H(r0 r0Var) {
        T t;
        List<d0> upperBounds = r0Var.getUpperBounds();
        i.b(upperBounds, "upperBounds");
        upperBounds.isEmpty();
        List<d0> upperBounds2 = r0Var.getUpperBounds();
        i.b(upperBounds2, "upperBounds");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            t = null;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            n0.a.a.a.u0.b.h d = next.W0().d();
            if (d instanceof e) {
                t = d;
            }
            T t2 = t;
            boolean z = false;
            if (!(t2 == null || t2.o() == n0.a.a.a.u0.b.f.INTERFACE || t2.o() == n0.a.a.a.u0.b.f.ANNOTATION_CLASS)) {
                z = true;
                continue;
            }
            if (z) {
                t = next;
                break;
            }
        }
        T t3 = t;
        if (t3 != null) {
            return t3;
        }
        List<d0> upperBounds3 = r0Var.getUpperBounds();
        i.b(upperBounds3, "upperBounds");
        Object o = n0.v.f.o(upperBounds3);
        i.b(o, "upperBounds.first()");
        return (d0) o;
    }

    public static int I(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getWidth() == defaultDisplay.getHeight()) {
            return 3;
        }
        return defaultDisplay.getWidth() < defaultDisplay.getHeight() ? 1 : 2;
    }

    public static final <T extends v> T J(y yVar, n0.a.c<T> cVar, a1.a.c.n.a aVar, a<a1.a.c.m.a> aVar2) {
        a1.a.c.a aVar3;
        String str;
        T t;
        if (yVar == null) {
            i.f("$this$getViewModel");
            throw null;
        } else if (cVar != null) {
            ComponentCallbacks componentCallbacks = (ComponentCallbacks) yVar;
            if (componentCallbacks instanceof a1.a.c.f) {
                aVar3 = ((a1.a.c.f) componentCallbacks).g();
            } else {
                b bVar = a1.a.c.g.c.a;
                if (bVar != null) {
                    aVar3 = bVar.get();
                } else {
                    throw new IllegalStateException("No Koin Context configured. Please use startKoin or koinApplication DSL. ".toString());
                }
            }
            if (aVar3 != null) {
                a1.a.c.p.a aVar4 = aVar3.a.c;
                if (aVar4 != null) {
                    x i = yVar.i();
                    i.b(i, "owner.viewModelStore");
                    a1.a.b.a.b bVar2 = new a1.a.b.a.b(cVar, null, null, null, i, null);
                    w wVar = new w(i, new a1.a.b.a.a(aVar4, bVar2));
                    Class<T> H0 = m0.k.a.a.H0(cVar);
                    a1.a.c.n.a aVar5 = bVar2.b;
                    if (aVar5 != null) {
                        t = (T) wVar.b(String.valueOf(aVar5), H0);
                        str = "get(qualifier.toString(), javaClass)";
                    } else {
                        t = (T) wVar.a(H0);
                        str = "get(javaClass)";
                    }
                    i.b(t, str);
                    return t;
                }
                throw new IllegalStateException("No root scoped initialized".toString());
            }
            i.f("$this$getViewModel");
            throw null;
        } else {
            i.f("clazz");
            throw null;
        }
    }

    public static final void K(n0.x.e eVar, Throwable th) {
        try {
            int i = CoroutineExceptionHandler.d;
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) eVar.get(CoroutineExceptionHandler.a.a);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.handleException(eVar, th);
            } else {
                p.a(eVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                m0.k.a.a.k(runtimeException, th);
                th = runtimeException;
            }
            p.a(eVar, th);
        }
    }

    public static <N> Boolean L(Collection<N> collection, n0.a.a.a.u0.o.c<N> cVar, n0.z.b.l<N, Boolean> lVar) {
        return (Boolean) x(collection, cVar, new n0.a.a.a.u0.o.a(lVar, new boolean[1]));
    }

    public static final String M(n0.a.c<?> cVar, a1.a.c.n.a aVar) {
        String str = null;
        if (cVar != null) {
            if (aVar != null) {
                str = aVar.getValue();
            }
            if (str == null) {
                return a1.a.d.a.a(cVar);
            }
            return a1.a.d.a.a(cVar) + "::" + aVar.getValue();
        }
        i.f("clazz");
        throw null;
    }

    public static /* synthetic */ q0.a.v N(c0 c0Var, boolean z, boolean z2, n0.z.b.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return c0Var.d(z, z2, lVar);
    }

    public static final boolean O(AssertionError assertionError) {
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? n0.d0.g.c(message, "getsockname failed", false, 2) : false;
    }

    public static final boolean P(int i) {
        return i == 1;
    }

    public static boolean Q(Camera camera) {
        List<String> supportedFlashModes;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.getFlashMode() != null && (supportedFlashModes = parameters.getSupportedFlashModes()) != null && !supportedFlashModes.isEmpty() && (supportedFlashModes.size() != 1 || !supportedFlashModes.get(0).equals("off"))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean R(z0.f fVar) {
        if (fVar != null) {
            try {
                z0.f fVar2 = new z0.f();
                fVar.W(fVar2, 0, n0.b0.d.a(fVar.g, 64));
                for (int i = 0; i < 16; i++) {
                    if (fVar2.x()) {
                        return true;
                    }
                    int g0 = fVar2.g0();
                    if (Character.isISOControl(g0) && !Character.isWhitespace(g0)) {
                        return false;
                    }
                }
                return true;
            } catch (EOFException unused) {
                return false;
            }
        } else {
            i.f("$this$isProbablyUtf8");
            throw null;
        }
    }

    public static final boolean S(Throwable th) {
        Class<?> cls = th.getClass();
        while (!i.a(cls.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            cls = cls.getSuperclass();
            if (cls == null) {
                return false;
            }
        }
        return true;
    }

    public static final boolean T(d0 d0Var, d0 d0Var2) {
        if (d0Var != null) {
            return n0.a.a.a.u0.m.l1.d.a.d(d0Var, d0Var2);
        }
        i.f("$this$isSubtypeOf");
        throw null;
    }

    public static final boolean U(d0 d0Var) {
        if (d0Var != null) {
            return f1.h(d0Var);
        }
        i.f("$this$isTypeParameter");
        throw null;
    }

    public static final boolean V(String str, int i, boolean z) {
        char charAt = str.charAt(i);
        return z ? 'A' <= charAt && 'Z' >= charAt : Character.isUpperCase(charAt);
    }

    public static final boolean W(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static final d0 X(d0 d0Var) {
        if (d0Var != null) {
            d0 j = f1.j(d0Var, true);
            i.b(j, "TypeUtils.makeNullable(this)");
            return j;
        }
        i.f("$this$makeNullable");
        throw null;
    }

    public static final double Y(a<n0.t> aVar) {
        n0.e0.b bVar = n0.e0.c.b.a;
        Objects.requireNonNull(bVar);
        long nanoTime = System.nanoTime();
        aVar.invoke();
        long nanoTime2 = System.nanoTime() - nanoTime;
        TimeUnit timeUnit = bVar.a;
        if (timeUnit != null) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            double u = u((double) nanoTime2, timeUnit, timeUnit2) - 0.0d;
            TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
            if (timeUnit3 != null) {
                return u(u, timeUnit2, timeUnit3);
            }
            i.f("unit");
            throw null;
        }
        i.f("unit");
        throw null;
    }

    public static a1.a.c.l.a Z(boolean z, boolean z2, n0.z.b.l lVar, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        a1.a.c.l.a aVar = new a1.a.c.l.a(z, z2);
        lVar.i(aVar);
        return aVar;
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final <K, V> HashMap<K, V> a0(int i) {
        return new HashMap<>(m(i));
    }

    public static final void b(y0.l0.e.a aVar, y0.l0.e.b bVar, String str) {
        c.b bVar2 = y0.l0.e.c.j;
        Logger logger = y0.l0.e.c.i;
        StringBuilder sb = new StringBuilder();
        sb.append(bVar.f);
        sb.append(' ');
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        i.b(format, "java.lang.String.format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(aVar.c);
        logger.fine(sb.toString());
    }

    public static final d0 b0(d0 d0Var, n0.a.a.a.u0.b.a1.h hVar) {
        if (d0Var == null) {
            i.f("$this$replaceAnnotations");
            throw null;
        } else if (hVar != null) {
            return (!d0Var.r().isEmpty() || !hVar.isEmpty()) ? d0Var.Z0().c1(hVar) : d0Var;
        } else {
            i.f("newAnnotations");
            throw null;
        }
    }

    public static final <T> void c(Collection<T> collection, T t) {
        if (collection == null) {
            i.f("$this$addIfNotNull");
            throw null;
        } else if (t != null) {
            collection.add(t);
        }
    }

    public static final d0 c0(d0 d0Var) {
        i1 i1Var;
        if (d0Var != null) {
            i1 Z0 = d0Var.Z0();
            if (Z0 instanceof n0.a.a.a.u0.m.x) {
                n0.a.a.a.u0.m.x xVar = (n0.a.a.a.u0.m.x) Z0;
                k0 k0Var = xVar.g;
                if (!k0Var.W0().f().isEmpty() && k0Var.W0().d() != null) {
                    List<r0> f = k0Var.W0().f();
                    i.b(f, "constructor.parameters");
                    ArrayList arrayList = new ArrayList(m0.k.a.a.A(f, 10));
                    Iterator<T> it = f.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new p0(it.next()));
                    }
                    k0Var = m0.k.a.a.x2(k0Var, arrayList, null, 2);
                }
                k0 k0Var2 = xVar.h;
                if (!k0Var2.W0().f().isEmpty() && k0Var2.W0().d() != null) {
                    List<r0> f2 = k0Var2.W0().f();
                    i.b(f2, "constructor.parameters");
                    ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(f2, 10));
                    Iterator<T> it2 = f2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new p0(it2.next()));
                    }
                    k0Var2 = m0.k.a.a.x2(k0Var2, arrayList2, null, 2);
                }
                i1Var = e0.b(k0Var, k0Var2);
            } else if (Z0 instanceof k0) {
                k0 k0Var3 = (k0) Z0;
                if (k0Var3.W0().f().isEmpty() || k0Var3.W0().d() == null) {
                    i1Var = k0Var3;
                } else {
                    List<r0> f3 = k0Var3.W0().f();
                    i.b(f3, "constructor.parameters");
                    ArrayList arrayList3 = new ArrayList(m0.k.a.a.A(f3, 10));
                    Iterator<T> it3 = f3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new p0(it3.next()));
                    }
                    i1Var = m0.k.a.a.x2(k0Var3, arrayList3, null, 2);
                }
            } else {
                throw new j();
            }
            return m0.k.a.a.r1(i1Var, Z0);
        }
        i.f("$this$replaceArgumentsWithStarProjections");
        throw null;
    }

    public static final void d(int i, String str, Throwable th) {
        int min;
        int i2 = 5;
        if (i != 5) {
            i2 = 3;
        }
        if (th != null) {
            StringBuilder v = m0.b.a.a.a.v(str, "\n");
            v.append(Log.getStackTraceString(th));
            str = v.toString();
        }
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int k = n0.d0.g.k(str, '\n', i3, false, 4);
            if (k == -1) {
                k = length;
            }
            while (true) {
                min = Math.min(k, i3 + 4000);
                String substring = str.substring(i3, min);
                i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                Log.println(i2, "OkHttp", substring);
                if (min >= k) {
                    break;
                }
                i3 = min;
            }
            i3 = min + 1;
        }
    }

    public static final d0 d0(d0 d0Var, List<n0.a.a.a.u0.m.p1.d> list) {
        a1 a1Var;
        a1 a1Var2;
        d0Var.V0().size();
        list.size();
        ArrayList arrayList = new ArrayList(m0.k.a.a.A(list, 10));
        for (T t : list) {
            j1 j1Var = j1.OUT_VARIANCE;
            j1 j1Var2 = j1.IN_VARIANCE;
            j1 j1Var3 = j1.INVARIANT;
            Objects.requireNonNull(t);
            n0.a.a.a.u0.m.l1.d.a.d(t.b, t.c);
            if (i.a(t.b, t.c)) {
                a1Var = new a1(t.b);
            } else {
                if (n0.a.a.a.u0.a.g.G(t.b) && t.a.l0() != j1Var2) {
                    if (j1Var == t.a.l0()) {
                        j1Var = j1Var3;
                    }
                    a1Var2 = new a1(j1Var, t.c);
                } else if (n0.a.a.a.u0.a.g.H(t.c)) {
                    if (j1Var2 == t.a.l0()) {
                        j1Var2 = j1Var3;
                    }
                    a1Var = new a1(j1Var2, t.b);
                } else {
                    if (j1Var == t.a.l0()) {
                        j1Var = j1Var3;
                    }
                    a1Var2 = new a1(j1Var, t.c);
                }
                a1Var = a1Var2;
            }
            arrayList.add(a1Var);
        }
        return m0.k.a.a.v2(d0Var, arrayList, d0Var.r());
    }

    public static final <T> void e(Appendable appendable, T t, n0.z.b.l<? super T, ? extends CharSequence> lVar) {
        T t2;
        if (lVar != null) {
            t = (T) lVar.i(t);
        } else {
            if (!(t != null ? t instanceof CharSequence : true)) {
                if (t instanceof Character) {
                    appendable.append(t.charValue());
                    return;
                }
                t2 = String.valueOf(t);
                appendable.append(t2);
            }
        }
        t2 = t;
        appendable.append(t2);
    }

    public static final <T> void e0(u<? super T> uVar, n0.x.c<? super T> cVar, int i) {
        Object i2 = uVar.i();
        Throwable th = null;
        q0.a.i iVar = (q0.a.i) (!(i2 instanceof q0.a.i) ? null : i2);
        Throwable th2 = iVar != null ? iVar.a : null;
        if (th2 != null) {
            if (r.b && (cVar instanceof n0.x.i.a.c)) {
                th2 = q0.a.a.k.a(th2, (n0.x.i.a.c) cVar);
            }
            th = th2;
        }
        if (th != null) {
            i2 = m0.k.a.a.V(th);
        }
        if (i == 0) {
            cVar.b(i2);
        } else if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException(m0.b.a.a.a.c("Invalid mode ", i).toString());
            } else if (cVar != null) {
                s sVar = (s) cVar;
                n0.x.e c = sVar.c();
                Object c2 = q0.a.a.a.c(c, sVar.j);
                try {
                    sVar.l.b(i2);
                } finally {
                    q0.a.a.a.a(c, c2);
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlinx.coroutines.DispatchedContinuation<T>");
            }
        } else if (cVar instanceof s) {
            s sVar2 = (s) cVar;
            Throwable a = n0.m.a(i2);
            if (a != null) {
                i2 = new q0.a.i(a, false, 2);
            }
            o oVar = sVar2.k;
            sVar2.c();
            Objects.requireNonNull(oVar);
            sVar2.h = i2;
            sVar2.g = 1;
            sVar2.k.j(sVar2.c(), sVar2);
        } else {
            cVar.b(i2);
        }
    }

    public static final z0.x f(File file) {
        return i0(new FileOutputStream(file, true));
    }

    public static final int f0(z0.w wVar, int i) {
        int i2;
        int[] iArr = wVar.l;
        int i3 = i + 1;
        int i4 = 0;
        int length = wVar.k.length;
        if (iArr != null) {
            int i5 = length - 1;
            while (true) {
                if (i4 <= i5) {
                    i2 = (i4 + i5) >>> 1;
                    int i6 = iArr[i2];
                    if (i6 >= i3) {
                        if (i6 <= i3) {
                            break;
                        }
                        i5 = i2 - 1;
                    } else {
                        i4 = i2 + 1;
                    }
                } else {
                    i2 = (-i4) - 1;
                    break;
                }
            }
            return i2 >= 0 ? i2 : ~i2;
        }
        i.f("$this$binarySearch");
        throw null;
    }

    public static final n0.a.a.a.u0.m.p1.a<d0> g(d0 d0Var) {
        Object obj;
        n0.a.a.a.u0.m.p1.d dVar;
        if (d0Var == null) {
            i.f("type");
            throw null;
        } else if (m0.k.a.a.C1(d0Var)) {
            n0.a.a.a.u0.m.p1.a<d0> g = g(m0.k.a.a.f2(d0Var));
            n0.a.a.a.u0.m.p1.a<d0> g2 = g(m0.k.a.a.j3(d0Var));
            return new n0.a.a.a.u0.m.p1.a<>(m0.k.a.a.r1(e0.b(m0.k.a.a.f2(g.a), m0.k.a.a.j3(g2.a)), d0Var), m0.k.a.a.r1(e0.b(m0.k.a.a.f2(g.b), m0.k.a.a.j3(g2.b)), d0Var));
        } else {
            v0 W0 = d0Var.W0();
            boolean z = true;
            if (m0.k.a.a.t1(d0Var)) {
                if (W0 != null) {
                    y0 c = ((n0.a.a.a.u0.j.r.a.b) W0).c();
                    d0 b = c.b();
                    i.b(b, "typeProjection.type");
                    d0 k = f1.k(b, d0Var.X0());
                    i.b(k, "TypeUtils.makeNullableIf…s, type.isMarkedNullable)");
                    int ordinal = c.c().ordinal();
                    if (ordinal == 1) {
                        k0 p = E(d0Var).p();
                        i.b(p, "type.builtIns.nullableAnyType");
                        return new n0.a.a.a.u0.m.p1.a<>(k, p);
                    } else if (ordinal == 2) {
                        k0 o = E(d0Var).o();
                        i.b(o, "type.builtIns.nothingType");
                        d0 k2 = f1.k(o, d0Var.X0());
                        i.b(k2, "TypeUtils.makeNullableIf…s, type.isMarkedNullable)");
                        return new n0.a.a.a.u0.m.p1.a<>(k2, k);
                    } else {
                        throw new AssertionError("Only nontrivial projections should have been captured, not: " + c);
                    }
                } else {
                    throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
                }
            } else if (d0Var.V0().isEmpty() || d0Var.V0().size() != W0.f().size()) {
                return new n0.a.a.a.u0.m.p1.a<>(d0Var, d0Var);
            } else {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<y0> V0 = d0Var.V0();
                List<r0> f = W0.f();
                i.b(f, "typeConstructor.parameters");
                Iterator it = ((ArrayList) n0.v.f.d0(V0, f)).iterator();
                while (it.hasNext()) {
                    n0.l lVar = (n0.l) it.next();
                    A a = lVar.f;
                    B b2 = lVar.g;
                    i.b(b2, "typeParameter");
                    j1 l0 = b2.l0();
                    d1 d1Var = d1.b;
                    if (l0 == null) {
                        d1.a(25);
                        throw null;
                    } else if (a != null) {
                        int ordinal2 = (a.d() ? j1.OUT_VARIANCE : d1.b(l0, a.c())).ordinal();
                        if (ordinal2 == 0) {
                            d0 b3 = a.b();
                            i.b(b3, "type");
                            d0 b4 = a.b();
                            i.b(b4, "type");
                            dVar = new n0.a.a.a.u0.m.p1.d(b2, b3, b4);
                        } else if (ordinal2 == 1) {
                            d0 b5 = a.b();
                            i.b(b5, "type");
                            k0 p2 = n0.a.a.a.u0.j.u.b.f(b2).p();
                            i.b(p2, "typeParameter.builtIns.nullableAnyType");
                            dVar = new n0.a.a.a.u0.m.p1.d(b2, b5, p2);
                        } else if (ordinal2 == 2) {
                            k0 o2 = n0.a.a.a.u0.j.u.b.f(b2).o();
                            i.b(o2, "typeParameter.builtIns.nothingType");
                            d0 b6 = a.b();
                            i.b(b6, "type");
                            dVar = new n0.a.a.a.u0.m.p1.d(b2, o2, b6);
                        } else {
                            throw new j();
                        }
                        if (a.d()) {
                            arrayList.add(dVar);
                            arrayList2.add(dVar);
                        } else {
                            n0.a.a.a.u0.m.p1.a<d0> g3 = g(dVar.b);
                            n0.a.a.a.u0.m.p1.a<d0> g4 = g(dVar.c);
                            n0.a.a.a.u0.m.p1.d dVar2 = new n0.a.a.a.u0.m.p1.d(dVar.a, g3.b, g4.a);
                            n0.a.a.a.u0.m.p1.d dVar3 = new n0.a.a.a.u0.m.p1.d(dVar.a, g3.a, g4.b);
                            arrayList.add(dVar2);
                            arrayList2.add(dVar3);
                        }
                    } else {
                        d1.a(26);
                        throw null;
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        n0.a.a.a.u0.m.p1.d dVar4 = (n0.a.a.a.u0.m.p1.d) it2.next();
                        Objects.requireNonNull(dVar4);
                        if (!n0.a.a.a.u0.m.l1.d.a.d(dVar4.b, dVar4.c)) {
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    obj = E(d0Var).o();
                    i.b(obj, "type.builtIns.nothingType");
                } else {
                    obj = d0(d0Var, arrayList);
                }
                return new n0.a.a.a.u0.m.p1.a<>(obj, d0(d0Var, arrayList2));
            }
        }
    }

    public static final <T> h<T> g0(T... tArr) {
        return tArr.length == 0 ? d.a : m0.k.a.a.q(tArr);
    }

    public static final boolean h(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        if (bArr != null) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (bArr[i4 + i] != bArr2[i4 + i2]) {
                    return false;
                }
            }
            return true;
        }
        i.f("a");
        throw null;
    }

    public static final void h0(a1.a.c.h.a<?> aVar) {
        a1.a.c.h.e eVar = aVar.h;
        Boolean bool = Boolean.TRUE;
        Map<String, Object> map = eVar.a;
        if (bool != null) {
            map.put("isViewModel", bool);
            return;
        }
        throw new q("null cannot be cast to non-null type kotlin.Any");
    }

    public static final y0 i(d0 d0Var) {
        if (d0Var != null) {
            return new a1(d0Var);
        }
        i.f("$this$asTypeProjection");
        throw null;
    }

    public static final z0.x i0(OutputStream outputStream) {
        return new z0.r(outputStream, new a0());
    }

    public static final byte[] j(String str) {
        byte[] bytes = str.getBytes(n0.d0.a.a);
        i.b(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final z0.x j0(Socket socket) {
        if (socket != null) {
            z0.y yVar = new z0.y(socket);
            OutputStream outputStream = socket.getOutputStream();
            i.b(outputStream, "getOutputStream()");
            return new z0.c(yVar, new z0.r(outputStream, yVar));
        }
        i.f("$this$sink");
        throw null;
    }

    public static final z0.h k(z0.x xVar) {
        if (xVar != null) {
            return new z0.s(xVar);
        }
        i.f("$this$buffer");
        throw null;
    }

    public static z0.x k0(File file, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        return i0(new FileOutputStream(file, z));
    }

    public static final z0.i l(z zVar) {
        if (zVar != null) {
            return new z0.t(zVar);
        }
        i.f("$this$buffer");
        throw null;
    }

    public static final z l0(InputStream inputStream) {
        if (inputStream != null) {
            return new z0.p(inputStream, new a0());
        }
        i.f("$this$source");
        throw null;
    }

    public static final int m(int i) {
        if (i < 3) {
            return 3;
        }
        return (i / 3) + i + 1;
    }

    public static final z m0(Socket socket) {
        if (socket != null) {
            z0.y yVar = new z0.y(socket);
            InputStream inputStream = socket.getInputStream();
            i.b(inputStream, "getInputStream()");
            return new z0.d(yVar, new z0.p(inputStream, yVar));
        }
        i.f("$this$source");
        throw null;
    }

    public static final String n(String str) {
        char charAt;
        if ((str.length() == 0) || 'a' > (charAt = str.charAt(0)) || 'z' < charAt) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        String substring = str.substring(1);
        i.b(substring, "(this as java.lang.String).substring(startIndex)");
        return String.valueOf(upperCase) + substring;
    }

    public static final String n0(String str) {
        int i = 0;
        int i2 = -1;
        if (n0.d0.g.c(str, ":", false, 2)) {
            InetAddress w = (!n0.d0.g.C(str, "[", false) || !n0.d0.g.d(str, "]", false, 2)) ? w(str, 0, str.length()) : w(str, 1, str.length() - 1);
            if (w == null) {
                return null;
            }
            byte[] address = w.getAddress();
            if (address.length == 16) {
                i.b(address, "address");
                int i3 = 0;
                int i4 = 0;
                while (i3 < address.length) {
                    int i5 = i3;
                    while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                        i5 += 2;
                    }
                    int i6 = i5 - i3;
                    if (i6 > i4 && i6 >= 4) {
                        i2 = i3;
                        i4 = i6;
                    }
                    i3 = i5 + 2;
                }
                z0.f fVar = new z0.f();
                while (i < address.length) {
                    if (i == i2) {
                        fVar.l0(58);
                        i += i4;
                        if (i == 16) {
                            fVar.l0(58);
                        }
                    } else {
                        if (i > 0) {
                            fVar.l0(58);
                        }
                        byte b = address[i];
                        byte[] bArr = y0.l0.c.a;
                        fVar.o((long) (((b & 255) << 8) | (address[i + 1] & 255)));
                        i += 2;
                    }
                }
                return fVar.f0();
            } else if (address.length == 4) {
                return w.getHostAddress();
            } else {
                throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
            }
        } else {
            try {
                String ascii = IDN.toASCII(str);
                i.b(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                i.b(locale, "Locale.US");
                String lowerCase = ascii.toLowerCase(locale);
                i.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    char charAt = lowerCase.charAt(i7);
                    if (charAt <= 31) {
                        break;
                    } else if (charAt >= 127) {
                        break;
                    } else if (n0.d0.g.k(" #%/:?@[\\]", charAt, 0, false, 6) != -1) {
                        break;
                    } else {
                        i7++;
                    }
                }
                i = 1;
                if (i != 0) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    public static final void o(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static final String o0(n0.x.c<?> cVar) {
        Object obj;
        if (cVar instanceof s) {
            return cVar.toString();
        }
        try {
            obj = cVar + '@' + G(cVar);
        } catch (Throwable th) {
            obj = m0.k.a.a.V(th);
        }
        if (n0.m.a(obj) != null) {
            obj = cVar.getClass().getName() + '@' + G(cVar);
        }
        return (String) obj;
    }

    public static final int p(int i) {
        if (2 <= i && 36 >= i) {
            return i;
        }
        StringBuilder t = m0.b.a.a.a.t("radix ", i, " was not in valid range ");
        t.append(new n0.b0.c(2, 36));
        throw new IllegalArgumentException(t.toString());
    }

    public static final String p0(byte b) {
        char[] cArr = z0.b0.b.a;
        return new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]});
    }

    public static final <T> List<T> q(ArrayList<T> arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            if (size == 0) {
                return n0.v.l.f;
            }
            if (size == 1) {
                return m0.k.a.a.c2(n0.v.f.o(arrayList));
            }
            arrayList.trimToSize();
            return arrayList;
        }
        i.f("$this$compact");
        throw null;
    }

    public static final String q0(String str, boolean z) {
        if (z) {
            StringBuilder sb = new StringBuilder(str.length());
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ('A' <= charAt && 'Z' >= charAt) {
                    charAt = Character.toLowerCase(charAt);
                }
                sb.append(charAt);
            }
            String sb2 = sb.toString();
            i.b(sb2, "builder.toString()");
            return sb2;
        }
        String lowerCase = str.toLowerCase();
        i.b(lowerCase, "(this as java.lang.String).toLowerCase()");
        return lowerCase;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends T> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Collection<T> r(Collection<? extends T> collection, Collection<? extends T> collection2) {
        if (collection2 == 0) {
            i.f("collection");
            throw null;
        } else if (collection2.isEmpty()) {
            return collection;
        } else {
            if (collection == 0) {
                return collection2;
            }
            if (collection instanceof LinkedHashSet) {
                ((LinkedHashSet) collection).addAll(collection2);
                return collection;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
            linkedHashSet.addAll(collection2);
            return linkedHashSet;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.c0.h<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> h<T> s(h<? extends T> hVar) {
        return hVar instanceof n0.c0.a ? hVar : new n0.c0.a(hVar);
    }

    public static final boolean t(d0 d0Var, n0.z.b.l<? super i1, Boolean> lVar) {
        if (d0Var != null) {
            return f1.c(d0Var, lVar);
        }
        i.f("$this$contains");
        throw null;
    }

    public static final double u(double d, TimeUnit timeUnit, TimeUnit timeUnit2) {
        if (timeUnit == null) {
            i.f("sourceUnit");
            throw null;
        } else if (timeUnit2 != null) {
            long convert = timeUnit2.convert(1, timeUnit);
            return convert > 0 ? d * ((double) convert) : d / ((double) timeUnit.convert(1, timeUnit2));
        } else {
            i.f("targetUnit");
            throw null;
        }
    }

    public static final y0 v(d0 d0Var, j1 j1Var, r0 r0Var) {
        j1 j1Var2 = null;
        if (d0Var != null) {
            if (r0Var != null) {
                j1Var2 = r0Var.l0();
            }
            if (j1Var2 == j1Var) {
                j1Var = j1.INVARIANT;
            }
            return new a1(j1Var, d0Var);
        }
        i.f("type");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0082, code lost:
        if ((r14 - r9) != 0) goto L_0x0085;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.net.InetAddress w(java.lang.String r16, int r17, int r18) {
        /*
        // Method dump skipped, instructions count: 238
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.m.o1.c.w(java.lang.String, int, int):java.net.InetAddress");
    }

    public static <N, R> R x(Collection<N> collection, n0.a.a.a.u0.o.c<N> cVar, n0.a.a.a.u0.o.d<N, R> dVar) {
        if (collection == null) {
            a(4);
            throw null;
        } else if (cVar != null) {
            n0.a.a.a.u0.o.f fVar = new n0.a.a.a.u0.o.f();
            for (N n : collection) {
                y(n, cVar, fVar, dVar);
            }
            return dVar.a();
        } else {
            a(5);
            throw null;
        }
    }

    public static <N> void y(N n, n0.a.a.a.u0.o.c<N> cVar, n0.a.a.a.u0.o.e<N> eVar, n0.a.a.a.u0.o.d<N, ?> dVar) {
        if (n == null) {
            a(22);
            throw null;
        } else if (cVar == null) {
            a(23);
            throw null;
        } else if (eVar == null) {
            a(24);
            throw null;
        } else if (dVar == null) {
            a(25);
            throw null;
        } else if (((n0.a.a.a.u0.o.f) eVar).a.add(n) && dVar.c(n)) {
            Iterator<? extends N> it = cVar.a(n).iterator();
            while (it.hasNext()) {
                y(it.next(), cVar, eVar, dVar);
            }
            dVar.b(n);
        }
    }

    public static final boolean z(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        return Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }
}
