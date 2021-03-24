package y0;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import n0.z.c.i;

public abstract class s {
    public static final s a = new a();

    public static final class a extends s {
    }

    public interface b {
        s a(f fVar);
    }

    public void a(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        if (fVar == null) {
            i.f("call");
            throw null;
        } else if (inetSocketAddress == null) {
            i.f("inetSocketAddress");
            throw null;
        } else if (proxy == null) {
            i.f("proxy");
            throw null;
        }
    }

    public void b(f fVar, j jVar) {
        if (fVar == null) {
            i.f("call");
            throw null;
        } else if (jVar == null) {
            i.f("connection");
            throw null;
        }
    }

    public void c(f fVar, IOException iOException) {
        if (fVar == null) {
            i.f("call");
            throw null;
        }
    }

    public void d(f fVar, IOException iOException) {
        if (fVar == null) {
            i.f("call");
            throw null;
        }
    }
}
