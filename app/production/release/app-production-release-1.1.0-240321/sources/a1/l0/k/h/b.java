package a1.l0.k.h;

import a1.b0;
import a1.l0.k.b;
import android.net.SSLCertificateSocketFactory;
import android.os.Build;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p0.d0.g;
import p0.q;
import p0.z.c.i;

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

    @Override // a1.l0.k.h.h
    public String a(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol != null && !i.a(applicationProtocol, BuildConfig.FLAVOR)) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // a1.l0.k.h.h
    public boolean b(SSLSocket sSLSocket) {
        String name = sSLSocket.getClass().getName();
        i.b(name, "sslSocket.javaClass.name");
        return g.C(name, "com.android.org.conscrypt", false);
    }

    @Override // a1.l0.k.h.h
    public boolean c() {
        b.a aVar = a1.l0.k.b.h;
        return a1.l0.k.b.f && Build.VERSION.SDK_INT >= 29;
    }

    @Override // a1.l0.k.h.h
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        this.a.setUseSessionTickets(sSLSocket, true);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        i.b(sSLParameters, "sslParameters");
        Object[] array = ((ArrayList) a1.l0.k.g.c.a(list)).toArray(new String[0]);
        if (array != null) {
            sSLParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sSLParameters);
            return;
        }
        throw new q("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
