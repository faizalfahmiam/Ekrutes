package y0.l0.k;

import android.os.Build;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import n0.a.a.a.u0.m.o1.c;
import n0.q;
import n0.z.c.f;
import n0.z.c.i;
import y0.b0;
import y0.l0.k.c;
import y0.l0.k.h.e;
import y0.l0.k.h.g;
import y0.l0.k.h.h;

public final class b extends g {
    public static final boolean f;
    public static final boolean g;
    public static final a h = new a(null);
    public final List<h> d;
    public final e e;

    public static final class a {
        public a(f fVar) {
        }
    }

    /* renamed from: y0.l0.k.b$b  reason: collision with other inner class name */
    public static final class C0262b implements y0.l0.m.e {
        public final X509TrustManager a;
        public final Method b;

        public C0262b(X509TrustManager x509TrustManager, Method method) {
            this.a = x509TrustManager;
            this.b = method;
        }

        @Override // y0.l0.m.e
        public X509Certificate a(X509Certificate x509Certificate) {
            try {
                Object invoke = this.b.invoke(this.a, x509Certificate);
                if (invoke != null) {
                    return ((TrustAnchor) invoke).getTrustedCert();
                }
                throw new q("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0262b)) {
                return false;
            }
            C0262b bVar = (C0262b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.a;
            int i = 0;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.b;
            if (method != null) {
                i = method.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("CustomTrustRootIndex(trustManager=");
            s.append(this.a);
            s.append(", findByIssuerAndSignatureMethod=");
            s.append(this.b);
            s.append(")");
            return s.toString();
        }
    }

    static {
        boolean z;
        boolean z2 = false;
        try {
            Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            z = true;
        } catch (ClassNotFoundException | UnsatisfiedLinkError unused) {
            z = false;
        }
        f = z;
        if (z) {
            z2 = true;
        }
        g = z2;
    }

    public b() {
        y0.l0.k.h.i iVar;
        Method method;
        Method method2;
        h[] hVarArr = new h[3];
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class<?> cls2 = Class.forName("com.android.org.conscrypt" + ".OpenSSLSocketFactoryImpl");
            Class<?> cls3 = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            i.b(cls3, "paramsClass");
            iVar = new y0.l0.k.h.i(cls, cls2, cls3);
        } catch (Exception e2) {
            c.d(5, "unable to load android socket classes", e2);
            iVar = null;
        }
        hVarArr[0] = iVar;
        c.a aVar = c.f;
        hVarArr[1] = c.e ? new y0.l0.k.h.f() : null;
        hVarArr[2] = new g("com.google.android.gms.org.conscrypt");
        List D = n0.v.f.D(hVarArr);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) D).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((h) next).c()) {
                arrayList.add(next);
            }
        }
        this.d = arrayList;
        try {
            Class<?> cls4 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls4.getMethod("get", new Class[0]);
            method = cls4.getMethod("open", String.class);
            method2 = cls4.getMethod("warnIfOpen", new Class[0]);
            method3 = method4;
        } catch (Exception unused) {
            method2 = null;
            method = null;
        }
        this.e = new e(method3, method, method2);
    }

    @Override // y0.l0.k.g
    public y0.l0.m.c b(X509TrustManager x509TrustManager) {
        y0.l0.k.h.c cVar;
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            Object newInstance = cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager);
            Method method = cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class);
            i.b(newInstance, "extensions");
            i.b(method, "checkServerTrusted");
            cVar = new y0.l0.k.h.c(x509TrustManager, newInstance, method);
        } catch (Exception unused) {
            cVar = null;
        }
        return cVar != null ? cVar : super.b(x509TrustManager);
    }

    @Override // y0.l0.k.g
    public y0.l0.m.e c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            i.b(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C0262b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // y0.l0.k.g
    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        T t = null;
        if (list != null) {
            Iterator<T> it = this.d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                if (next.b(sSLSocket)) {
                    t = next;
                    break;
                }
            }
            T t2 = t;
            if (t2 != null) {
                t2.d(sSLSocket, str, list);
                return;
            }
            return;
        }
        i.f("protocols");
        throw null;
    }

    @Override // y0.l0.k.g
    public void g(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        if (socket == null) {
            i.f("socket");
            throw null;
        } else if (inetSocketAddress != null) {
            try {
                socket.connect(inetSocketAddress, i);
            } catch (ClassCastException e2) {
                if (Build.VERSION.SDK_INT == 26) {
                    throw new IOException("Exception in connect", e2);
                }
                throw e2;
            }
        } else {
            i.f("address");
            throw null;
        }
    }

    @Override // y0.l0.k.g
    public String h(SSLSocket sSLSocket) {
        T t;
        Iterator<T> it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                t = null;
                break;
            }
            t = it.next();
            if (t.b(sSLSocket)) {
                break;
            }
        }
        T t2 = t;
        if (t2 != null) {
            return t2.a(sSLSocket);
        }
        return null;
    }

    @Override // y0.l0.k.g
    public Object i(String str) {
        e eVar = this.e;
        Method method = eVar.a;
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, new Object[0]);
            Method method2 = eVar.b;
            if (method2 != null) {
                method2.invoke(invoke, str);
                return invoke;
            }
            i.e();
            throw null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // y0.l0.k.g
    public boolean j(String str) {
        if (str != null) {
            try {
                Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
                Object invoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                i.b(cls, "networkPolicyClass");
                i.b(invoke, "networkSecurityPolicy");
                return p(str, cls, invoke);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                super.j(str);
                return true;
            } catch (IllegalAccessException e2) {
                throw new AssertionError("unable to determine cleartext support", e2);
            } catch (IllegalArgumentException e3) {
                throw new AssertionError("unable to determine cleartext support", e3);
            } catch (InvocationTargetException e4) {
                throw new AssertionError("unable to determine cleartext support", e4);
            }
        } else {
            i.f("hostname");
            throw null;
        }
    }

    @Override // y0.l0.k.g
    public void k(String str, int i, Throwable th) {
        if (str != null) {
            n0.a.a.a.u0.m.o1.c.d(i, str, th);
        } else {
            i.f("message");
            throw null;
        }
    }

    @Override // y0.l0.k.g
    public void m(String str, Object obj) {
        if (str != null) {
            e eVar = this.e;
            Objects.requireNonNull(eVar);
            boolean z = false;
            if (obj != null) {
                try {
                    Method method = eVar.c;
                    if (method != null) {
                        method.invoke(obj, new Object[0]);
                        z = true;
                    } else {
                        i.e();
                        throw null;
                    }
                } catch (Exception unused) {
                }
            }
            if (!z) {
                g.l(this, str, 5, null, 4, null);
                return;
            }
            return;
        }
        i.f("message");
        throw null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:7|8|(3:10|15|16)(2:11|12)) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0035, code lost:
        r3 = ((java.lang.Boolean) r8).booleanValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0041, code lost:
        throw new n0.q("null cannot be cast to non-null type kotlin.Boolean");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0042, code lost:
        super.j(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r8 = r8.getMethod("isCleartextTrafficPermitted", new java.lang.Class[0]).invoke(r9, new java.lang.Object[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        if (r8 != null) goto L_0x0035;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0027 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(java.lang.String r7, java.lang.Class<?> r8, java.lang.Object r9) {
        /*
            r6 = this;
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            java.lang.String r1 = "isCleartextTrafficPermitted"
            r2 = 0
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ NoSuchMethodException -> 0x0027 }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r2] = r5     // Catch:{ NoSuchMethodException -> 0x0027 }
            java.lang.reflect.Method r4 = r8.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x0027 }
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ NoSuchMethodException -> 0x0027 }
            r5[r2] = r7     // Catch:{ NoSuchMethodException -> 0x0027 }
            java.lang.Object r4 = r4.invoke(r9, r5)     // Catch:{ NoSuchMethodException -> 0x0027 }
            if (r4 == 0) goto L_0x0021
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ NoSuchMethodException -> 0x0027 }
            boolean r7 = r4.booleanValue()     // Catch:{ NoSuchMethodException -> 0x0027 }
            goto L_0x0046
        L_0x0021:
            n0.q r4 = new n0.q     // Catch:{ NoSuchMethodException -> 0x0027 }
            r4.<init>(r0)     // Catch:{ NoSuchMethodException -> 0x0027 }
            throw r4     // Catch:{ NoSuchMethodException -> 0x0027 }
        L_0x0027:
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x0042 }
            java.lang.reflect.Method r8 = r8.getMethod(r1, r4)     // Catch:{ NoSuchMethodException -> 0x0042 }
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch:{ NoSuchMethodException -> 0x0042 }
            java.lang.Object r8 = r8.invoke(r9, r1)     // Catch:{ NoSuchMethodException -> 0x0042 }
            if (r8 == 0) goto L_0x003c
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ NoSuchMethodException -> 0x0042 }
            boolean r3 = r8.booleanValue()     // Catch:{ NoSuchMethodException -> 0x0042 }
            goto L_0x0045
        L_0x003c:
            n0.q r8 = new n0.q     // Catch:{ NoSuchMethodException -> 0x0042 }
            r8.<init>(r0)     // Catch:{ NoSuchMethodException -> 0x0042 }
            throw r8     // Catch:{ NoSuchMethodException -> 0x0042 }
        L_0x0042:
            super.j(r7)
        L_0x0045:
            r7 = r3
        L_0x0046:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.k.b.p(java.lang.String, java.lang.Class, java.lang.Object):boolean");
    }
}
