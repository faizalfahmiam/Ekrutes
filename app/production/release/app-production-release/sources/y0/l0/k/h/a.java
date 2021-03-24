package y0.l0.k.h;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import n0.q;
import n0.z.c.i;
import y0.l0.m.c;

public final class a extends c {
    public final X509TrustManager a;
    public final X509TrustManagerExtensions b;

    public a(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        if (x509TrustManagerExtensions != null) {
            this.a = x509TrustManager;
            this.b = x509TrustManagerExtensions;
            return;
        }
        i.f("x509TrustManagerExtensions");
        throw null;
    }

    @Override // y0.l0.m.c
    public List<Certificate> a(List<? extends Certificate> list, String str) {
        if (list == null) {
            i.f("chain");
            throw null;
        } else if (str != null) {
            Object[] array = list.toArray(new X509Certificate[0]);
            if (array != null) {
                try {
                    List<X509Certificate> checkServerTrusted = this.b.checkServerTrusted((X509Certificate[]) array, "RSA", str);
                    i.b(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
                    return checkServerTrusted;
                } catch (CertificateException e) {
                    SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
                    sSLPeerUnverifiedException.initCause(e);
                    throw sSLPeerUnverifiedException;
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlin.Array<T>");
            }
        } else {
            i.f("hostname");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).a == this.a;
    }

    public int hashCode() {
        return System.identityHashCode(this.a);
    }
}
