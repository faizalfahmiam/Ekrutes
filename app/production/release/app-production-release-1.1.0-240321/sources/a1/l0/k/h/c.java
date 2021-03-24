package a1.l0.k.h;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p0.q;
import p0.z.c.i;

public final class c extends a1.l0.m.c {
    public final X509TrustManager a;
    public final Object b;
    public final Method c;

    public c(X509TrustManager x509TrustManager, Object obj, Method method) {
        this.a = x509TrustManager;
        this.b = obj;
        this.c = method;
    }

    @Override // a1.l0.m.c
    public List<Certificate> a(List<? extends Certificate> list, String str) {
        if (list == null) {
            i.f("chain");
            throw null;
        } else if (str != null) {
            try {
                Object[] array = list.toArray(new X509Certificate[0]);
                if (array != null) {
                    Object invoke = this.c.invoke(this.b, (X509Certificate[]) array, "RSA", str);
                    if (invoke != null) {
                        return (List) invoke;
                    }
                    throw new q("null cannot be cast to non-null type kotlin.collections.List<java.security.cert.Certificate>");
                }
                throw new q("null cannot be cast to non-null type kotlin.Array<T>");
            } catch (InvocationTargetException e) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
                sSLPeerUnverifiedException.initCause(e);
                throw sSLPeerUnverifiedException;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        } else {
            i.f("hostname");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).a == this.a;
    }

    public int hashCode() {
        return System.identityHashCode(this.a);
    }
}
