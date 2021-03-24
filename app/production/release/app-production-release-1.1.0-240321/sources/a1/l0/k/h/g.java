package a1.l0.k.h;

import a1.b0;
import a1.l0.k.g;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p0.z.c.i;

public final class g implements h {
    public boolean a;
    public h b;

    public g(String str) {
    }

    @Override // a1.l0.k.h.h
    public String a(SSLSocket sSLSocket) {
        h e = e(sSLSocket);
        if (e != null) {
            return e.a(sSLSocket);
        }
        return null;
    }

    @Override // a1.l0.k.h.h
    public boolean b(SSLSocket sSLSocket) {
        String name = sSLSocket.getClass().getName();
        i.b(name, "sslSocket.javaClass.name");
        return p0.d0.g.C(name, "com.google.android.gms.org.conscrypt", false);
    }

    @Override // a1.l0.k.h.h
    public boolean c() {
        return true;
    }

    @Override // a1.l0.k.h.h
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        h e = e(sSLSocket);
        if (e != null) {
            e.d(sSLSocket, str, list);
        }
    }

    public final synchronized h e(SSLSocket sSLSocket) {
        if (!this.a) {
            try {
                Class<?> cls = sSLSocket.getClass();
                while (true) {
                    String name = cls.getName();
                    if (!(!i.a(name, "com.google.android.gms.org.conscrypt" + ".OpenSSLSocketImpl"))) {
                        break;
                    }
                    cls = cls.getSuperclass();
                    i.b(cls, "possibleClass.superclass");
                }
                this.b = new d(cls);
            } catch (Exception e) {
                g.a aVar = a1.l0.k.g.c;
                a1.l0.k.g gVar = a1.l0.k.g.a;
                gVar.k("Failed to initialize DeferredSocketAdapter " + "com.google.android.gms.org.conscrypt", 5, e);
            }
            this.a = true;
        }
        return this.b;
    }
}
