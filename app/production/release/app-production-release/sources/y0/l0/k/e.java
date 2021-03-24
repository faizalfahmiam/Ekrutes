package y0.l0.k;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import m0.k.a.a;
import n0.q;
import n0.z.c.i;
import y0.b0;

public class e extends g {
    public static final boolean d;
    public static final e e = null;

    static {
        Integer integer = Integer.getInteger("java.specification.version");
        d = (integer != null ? integer.intValue() : 8) >= 9;
    }

    @Override // y0.l0.k.g
    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        if (list != null) {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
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
            i.b(sSLParameters, "sslParameters");
            Object[] array = arrayList2.toArray(new String[0]);
            if (array != null) {
                sSLParameters.setApplicationProtocols((String[]) array);
                sSLSocket.setSSLParameters(sSLParameters);
                return;
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        }
        i.f("protocols");
        throw null;
    }

    @Override // y0.l0.k.g
    public String h(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol != null && !i.a(applicationProtocol, BuildConfig.FLAVOR)) {
            return applicationProtocol;
        }
        return null;
    }
}
