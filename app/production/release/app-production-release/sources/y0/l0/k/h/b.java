package y0.l0.k.h;

import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import n0.d0.g;
import n0.q;
import n0.z.c.i;
import y0.b0;
import y0.l0.k.b;

public final class b implements h {
    public final SSLCertificateSocketFactory a;

    public b() {
        SocketFactory socketFactory = SSLCertificateSocketFactory.getDefault(10000);
        if (socketFactory != null) {
            this.a = (SSLCertificateSocketFactory) socketFactory;
            return;
        }
        throw new q("null cannot be cast to non-null type android.net.SSLCertificateSocketFactory");
    }

    @Override // y0.l0.k.h.h
    public String a(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol != null && !i.a(applicationProtocol, BuildConfig.FLAVOR)) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // y0.l0.k.h.h
    public boolean b(SSLSocket sSLSocket) {
        String name = sSLSocket.getClass().getName();
        i.b(name, "sslSocket.javaClass.name");
        return g.C(name, "com.android.org.conscrypt", false);
    }

    @Override // y0.l0.k.h.h
    public boolean c() {
        b.a aVar = y0.l0.k.b.h;
        return y0.l0.k.b.f && Build.VERSION.SDK_INT >= 29;
    }

    @Override // y0.l0.k.h.h
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        this.a.setUseSessionTickets(sSLSocket, true);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        i.b(sSLParameters, "sslParameters");
        Object[] array = ((ArrayList) y0.l0.k.g.c.a(list)).toArray(new String[0]);
        if (array != null) {
            sSLParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sSLParameters);
            return;
        }
        throw new q("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
