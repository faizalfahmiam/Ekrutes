package a1;

import a1.l0.m.c;
import b1.j;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import p0.v.f;
import p0.z.c.i;

public final class h {
    public static final h c = new h(f.b0(new ArrayList()), null);
    public static final a d = new a(null);
    public final Set<b> a;
    public final c b;

    public static final class a {
        public a(p0.z.c.f fVar) {
        }

        public final String a(Certificate certificate) {
            StringBuilder s = o0.b.a.a.a.s("sha256/");
            s.append(b((X509Certificate) certificate).f());
            return s.toString();
        }

        public final j b(X509Certificate x509Certificate) {
            j.a aVar = j.j;
            PublicKey publicKey = x509Certificate.getPublicKey();
            i.b(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            i.b(encoded, "publicKey.encoded");
            return j.a.d(aVar, encoded, 0, 0, 3).j("SHA-256");
        }
    }

    public static final class b {
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            Objects.requireNonNull((b) obj);
            return i.a(null, null) && i.a(null, null) && i.a(null, null);
        }

        public int hashCode() {
            return 0;
        }

        public String toString() {
            new StringBuilder().append((String) null);
            throw null;
        }
    }

    public h(Set<b> set, c cVar) {
        if (set != null) {
            this.a = set;
            this.b = cVar;
            return;
        }
        i.f("pins");
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            return i.a(hVar.a, this.a) && i.a(hVar.b, this.b);
        }
    }

    public int hashCode() {
        int hashCode = (this.a.hashCode() + 1517) * 41;
        c cVar = this.b;
        return hashCode + (cVar != null ? cVar.hashCode() : 0);
    }
}
