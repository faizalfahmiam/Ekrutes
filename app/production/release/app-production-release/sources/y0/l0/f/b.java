package y0.l0.f;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import m0.b.a.a.a;
import n0.z.c.i;
import y0.i;
import y0.l;
import y0.l0.c;

public final class b {
    public int a;
    public boolean b;
    public boolean c;
    public final List<l> d;

    public b(List<l> list) {
        if (list != null) {
            this.d = list;
        } else {
            i.f("connectionSpecs");
            throw null;
        }
    }

    public final l a(SSLSocket sSLSocket) {
        l lVar;
        boolean z;
        String[] strArr;
        String[] strArr2;
        int i = this.a;
        int size = this.d.size();
        while (true) {
            if (i >= size) {
                lVar = null;
                break;
            }
            lVar = this.d.get(i);
            if (lVar.b(sSLSocket)) {
                this.a = i + 1;
                break;
            }
            i++;
        }
        if (lVar == null) {
            StringBuilder s = a.s("Unable to find acceptable protocols. isFallback=");
            s.append(this.c);
            s.append(',');
            s.append(" modes=");
            s.append(this.d);
            s.append(',');
            s.append(" supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            if (enabledProtocols == null) {
                i.e();
                throw null;
            }
            String arrays = Arrays.toString(enabledProtocols);
            i.b(arrays, "java.util.Arrays.toString(this)");
            s.append(arrays);
            throw new UnknownServiceException(s.toString());
        }
        int i2 = this.a;
        int size2 = this.d.size();
        while (true) {
            if (i2 >= size2) {
                z = false;
                break;
            } else if (this.d.get(i2).b(sSLSocket)) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        this.b = z;
        boolean z2 = this.c;
        if (lVar.c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            i.b(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            String[] strArr3 = lVar.c;
            i.b bVar = y0.i.t;
            Comparator<String> comparator = y0.i.b;
            strArr = c.p(enabledCipherSuites, strArr3, y0.i.b);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (lVar.d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            n0.z.c.i.b(enabledProtocols2, "sslSocket.enabledProtocols");
            strArr2 = c.p(enabledProtocols2, lVar.d, n0.w.a.f);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        n0.z.c.i.b(supportedCipherSuites, "supportedCipherSuites");
        i.b bVar2 = y0.i.t;
        Comparator<String> comparator2 = y0.i.b;
        Comparator<String> comparator3 = y0.i.b;
        byte[] bArr = c.a;
        int length = supportedCipherSuites.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            if (((i.a) comparator3).compare(supportedCipherSuites[i3], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i3++;
        }
        if (z2 && i3 != -1) {
            n0.z.c.i.b(strArr, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i3];
            n0.z.c.i.b(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
            n0.z.c.i.b(copyOf, "java.util.Arrays.copyOf(this, newSize)");
            strArr = (String[]) copyOf;
            strArr[m0.k.a.a.N0(strArr)] = str;
        }
        l.a aVar = new l.a(lVar);
        n0.z.c.i.b(strArr, "cipherSuitesIntersection");
        aVar.b((String[]) Arrays.copyOf(strArr, strArr.length));
        n0.z.c.i.b(strArr2, "tlsVersionsIntersection");
        aVar.e((String[]) Arrays.copyOf(strArr2, strArr2.length));
        l a2 = aVar.a();
        if (a2.c() != null) {
            sSLSocket.setEnabledProtocols(a2.d);
        }
        if (a2.a() != null) {
            sSLSocket.setEnabledCipherSuites(a2.c);
        }
        return lVar;
    }
}
