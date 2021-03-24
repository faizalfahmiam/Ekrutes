package y0.l0.m;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import n0.q;
import n0.z.c.i;

public final class a extends c {
    public final e a;

    public a(e eVar) {
        if (eVar != null) {
            this.a = eVar;
        } else {
            i.f("trustRootIndex");
            throw null;
        }
    }

    @Override // y0.l0.m.c
    public List<Certificate> a(List<? extends Certificate> list, String str) {
        if (list == null) {
            i.f("chain");
            throw null;
        } else if (str != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list);
            ArrayList arrayList = new ArrayList();
            Object removeFirst = arrayDeque.removeFirst();
            i.b(removeFirst, "queue.removeFirst()");
            arrayList.add(removeFirst);
            boolean z = false;
            for (int i = 0; i < 9; i++) {
                Object obj = arrayList.get(arrayList.size() - 1);
                if (obj != null) {
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    X509Certificate a2 = this.a.a(x509Certificate);
                    if (a2 != null) {
                        if (arrayList.size() > 1 || (!i.a(x509Certificate, a2))) {
                            arrayList.add(a2);
                        }
                        if (b(a2, a2)) {
                            return arrayList;
                        }
                        z = true;
                    } else {
                        Iterator it = arrayDeque.iterator();
                        i.b(it, "queue.iterator()");
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (next != null) {
                                X509Certificate x509Certificate2 = (X509Certificate) next;
                                if (b(x509Certificate, x509Certificate2)) {
                                    it.remove();
                                    arrayList.add(x509Certificate2);
                                }
                            } else {
                                throw new q("null cannot be cast to non-null type java.security.cert.X509Certificate");
                            }
                        }
                        if (z) {
                            return arrayList;
                        }
                        throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                    }
                } else {
                    throw new q("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
            }
            throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
        } else {
            i.f("hostname");
            throw null;
        }
    }

    public final boolean b(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!i.a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a) && i.a(((a) obj).a, this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
