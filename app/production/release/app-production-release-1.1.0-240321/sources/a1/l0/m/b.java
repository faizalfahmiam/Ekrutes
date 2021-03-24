package a1.l0.m;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p0.z.c.i;

public final class b implements e {
    public final Map<X500Principal, Set<X509Certificate>> a;

    public b(X509Certificate... x509CertificateArr) {
        if (x509CertificateArr != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (X509Certificate x509Certificate : x509CertificateArr) {
                X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                i.b(subjectX500Principal, "caCert.subjectX500Principal");
                Object obj = linkedHashMap.get(subjectX500Principal);
                if (obj == null) {
                    obj = new LinkedHashSet();
                    linkedHashMap.put(subjectX500Principal, obj);
                }
                ((Set) obj).add(x509Certificate);
            }
            this.a = linkedHashMap;
            return;
        }
        i.f("caCerts");
        throw null;
    }

    @Override // a1.l0.m.e
    public X509Certificate a(X509Certificate x509Certificate) {
        boolean z;
        Set<X509Certificate> set = this.a.get(x509Certificate.getIssuerX500Principal());
        T t = null;
        if (set == null) {
            return null;
        }
        Iterator<T> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            try {
                x509Certificate.verify(next.getPublicKey());
                z = true;
                continue;
            } catch (Exception unused) {
                z = false;
                continue;
            }
            if (z) {
                t = next;
                break;
            }
        }
        return t;
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof b) && i.a(((b) obj).a, this.a));
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
