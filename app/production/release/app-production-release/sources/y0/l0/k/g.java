package y0.l0.k;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import n0.q;
import n0.z.c.f;
import n0.z.c.i;
import y0.a0;
import y0.b0;
import y0.l0.m.b;
import y0.l0.m.c;
import y0.l0.m.e;

public class g {
    public static volatile g a;
    public static final Logger b = Logger.getLogger(a0.class.getName());
    public static final a c;

    public static final class a {
        public a(f fVar) {
        }

        public final List<String> a(List<? extends b0> list) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                T next = it.next();
                if (next != b0.HTTP_1_0) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(m0.k.a.a.A(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((b0) it2.next()).f);
            }
            return arrayList2;
        }

        public final byte[] b(List<? extends b0> list) {
            z0.f fVar = new z0.f();
            Iterator it = ((ArrayList) a(list)).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                fVar.l0(str.length());
                fVar.q0(str);
            }
            return fVar.a0();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        if (r0 != null) goto L_0x010e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0078, code lost:
        if (r0 != null) goto L_0x010e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a0, code lost:
        if (java.lang.Integer.parseInt(r0) >= 9) goto L_0x0105;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0109  */
    static {
        /*
        // Method dump skipped, instructions count: 285
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l0.k.g.<clinit>():void");
    }

    public static /* synthetic */ void l(g gVar, String str, int i, Throwable th, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4;
        }
        int i3 = i2 & 4;
        gVar.k(str, i, null);
    }

    public void a(SSLSocket sSLSocket) {
        if (sSLSocket == null) {
            i.f("sslSocket");
            throw null;
        }
    }

    public c b(X509TrustManager x509TrustManager) {
        return new y0.l0.m.a(c(x509TrustManager));
    }

    public e c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        i.b(acceptedIssuers, "trustManager.acceptedIssuers");
        return new b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocketFactory sSLSocketFactory) {
        if (sSLSocketFactory == null) {
            i.f("socketFactory");
            throw null;
        }
    }

    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        if (list == null) {
            i.f("protocols");
            throw null;
        }
    }

    public void f(X509TrustManager x509TrustManager) {
    }

    public void g(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        if (socket == null) {
            i.f("socket");
            throw null;
        } else if (inetSocketAddress != null) {
            socket.connect(inetSocketAddress, i);
        } else {
            i.f("address");
            throw null;
        }
    }

    public String h(SSLSocket sSLSocket) {
        return null;
    }

    public Object i(String str) {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean j(String str) {
        if (str != null) {
            return true;
        }
        i.f("hostname");
        throw null;
    }

    public void k(String str, int i, Throwable th) {
        if (str != null) {
            b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
        } else {
            i.f("message");
            throw null;
        }
    }

    public void m(String str, Object obj) {
        if (str != null) {
            if (obj == null) {
                str = m0.b.a.a.a.h(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
            }
            k(str, 5, (Throwable) obj);
            return;
        }
        i.f("message");
        throw null;
    }

    public SSLContext n() {
        SSLContext instance = SSLContext.getInstance("TLS");
        i.b(instance, "SSLContext.getInstance(\"TLS\")");
        return instance;
    }

    public X509TrustManager o() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        instance.init((KeyStore) null);
        i.b(instance, "factory");
        TrustManager[] trustManagers = instance.getTrustManagers();
        if (trustManagers != null) {
            boolean z = true;
            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                z = false;
            }
            if (z) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager != null) {
                    return (X509TrustManager) trustManager;
                }
                throw new q("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            }
            StringBuilder s = m0.b.a.a.a.s("Unexpected default trust managers: ");
            String arrays = Arrays.toString(trustManagers);
            i.b(arrays, "java.util.Arrays.toString(this)");
            s.append(arrays);
            throw new IllegalStateException(s.toString().toString());
        }
        i.e();
        throw null;
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        i.b(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
