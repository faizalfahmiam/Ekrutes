package a1;

import a1.l0.c;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.a.j;
import p0.g;
import p0.z.c.f;
import p0.z.c.i;
import p0.z.c.p;

public final class u {
    public static final /* synthetic */ j[] e = {p0.z.c.u.c(new p(p0.z.c.u.a(u.class), "peerCertificates", "peerCertificates()Ljava/util/List;"))};
    public static final a f = new a(null);
    public final g a;
    public final k0 b;
    public final i c;
    public final List<Certificate> d;

    public static final class a {

        /* renamed from: a1.u$a$a  reason: collision with other inner class name */
        public static final class C0011a extends p0.z.c.j implements p0.z.b.a<List<? extends Certificate>> {
            public final /* synthetic */ List g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0011a(List list) {
                super(0);
                this.g = list;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public List<? extends Certificate> invoke() {
                return this.g;
            }
        }

        public static final class b extends p0.z.c.j implements p0.z.b.a<List<? extends Certificate>> {
            public final /* synthetic */ List g;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(List list) {
                super(0);
                this.g = list;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // p0.z.b.a
            public List<? extends Certificate> invoke() {
                return this.g;
            }
        }

        public a(f fVar) {
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x005d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final a1.u a(javax.net.ssl.SSLSession r6) {
            /*
            // Method dump skipped, instructions count: 157
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.u.a.a(javax.net.ssl.SSLSession):a1.u");
        }

        public final u b(k0 k0Var, i iVar, List<? extends Certificate> list, List<? extends Certificate> list2) {
            return new u(k0Var, iVar, c.w(list2), new C0011a(c.w(list)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends java.security.cert.Certificate> */
    /* JADX WARN: Multi-variable type inference failed */
    public u(k0 k0Var, i iVar, List<? extends Certificate> list, p0.z.b.a<? extends List<? extends Certificate>> aVar) {
        if (k0Var == null) {
            i.f("tlsVersion");
            throw null;
        } else if (iVar == null) {
            i.f("cipherSuite");
            throw null;
        } else if (list != 0) {
            this.b = k0Var;
            this.c = iVar;
            this.d = list;
            this.a = o0.k.a.a.Y1(aVar);
        } else {
            i.f("localCertificates");
            throw null;
        }
    }

    public final String a(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        i.b(type, "type");
        return type;
    }

    public final List<Certificate> b() {
        g gVar = this.a;
        j jVar = e[0];
        return (List) gVar.getValue();
    }

    public boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            return uVar.b == this.b && i.a(uVar.c, this.c) && i.a(uVar.b(), b()) && i.a(uVar.d, this.d);
        }
    }

    public int hashCode() {
        int hashCode = this.c.hashCode();
        int hashCode2 = b().hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + ((this.b.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder v = o0.b.a.a.a.v("Handshake{", "tlsVersion=");
        v.append(this.b);
        v.append(' ');
        v.append("cipherSuite=");
        v.append(this.c);
        v.append(' ');
        v.append("peerCertificates=");
        List<Certificate> b2 = b();
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(b2, 10));
        Iterator<T> it = b2.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        v.append(arrayList);
        v.append(' ');
        v.append("localCertificates=");
        List<Certificate> list = this.d;
        ArrayList arrayList2 = new ArrayList(o0.k.a.a.A(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(a(it2.next()));
        }
        v.append(arrayList2);
        v.append('}');
        return v.toString();
    }
}
