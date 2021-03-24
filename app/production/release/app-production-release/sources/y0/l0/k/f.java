package y0.l0.k;

import com.karumi.dexter.BuildConfig;
import java.security.KeyStore;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import m0.k.a.a;
import n0.q;
import n0.z.c.i;
import org.openjsse.javax.net.ssl.SSLParameters;
import org.openjsse.net.ssl.OpenJSSE;
import y0.b0;

public final class f extends g {
    public static final boolean e;
    public static final f f = null;
    public final Provider d = new OpenJSSE();

    static {
        boolean z;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        e = z;
    }

    @Override // y0.l0.k.g
    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        if (list == null) {
            i.f("protocols");
            throw null;
        } else if (sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket) {
            org.openjsse.javax.net.ssl.SSLSocket sSLSocket2 = (org.openjsse.javax.net.ssl.SSLSocket) sSLSocket;
            SSLParameters sSLParameters = sSLSocket2.getSSLParameters();
            if (sSLParameters instanceof SSLParameters) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (true) {
                    boolean z = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    T next = it.next();
                    if (next != b0.HTTP_1_0) {
                        z = true;
                    }
                    if (z) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(a.A(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((b0) it2.next()).f);
                }
                SSLParameters sSLParameters2 = sSLParameters;
                Object[] array = arrayList2.toArray(new String[0]);
                if (array != null) {
                    sSLParameters2.setApplicationProtocols((String[]) array);
                    sSLSocket2.setSSLParameters(sSLParameters);
                    return;
                }
                throw new q("null cannot be cast to non-null type kotlin.Array<T>");
            }
        } else {
            super.e(sSLSocket, str, list);
        }
    }

    @Override // y0.l0.k.g
    public String h(SSLSocket sSLSocket) {
        if (sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket) {
            String applicationProtocol = ((org.openjsse.javax.net.ssl.SSLSocket) sSLSocket).getApplicationProtocol();
            if (applicationProtocol != null && !i.a(applicationProtocol, BuildConfig.FLAVOR)) {
                return applicationProtocol;
            }
        } else {
            super.h(sSLSocket);
        }
        return null;
    }

    @Override // y0.l0.k.g
    public SSLContext n() {
        SSLContext instance = SSLContext.getInstance("TLSv1.3", this.d);
        i.b(instance, "SSLContext.getInstance(\"TLSv1.3\", provider)");
        return instance;
    }

    @Override // y0.l0.k.g
    public X509TrustManager o() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.d);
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
}
