package y0.l0.k.h;

import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import n0.q;
import org.conscrypt.Conscrypt;
import y0.b0;
import y0.l0.k.c;
import y0.l0.k.g;

public final class f implements h {
    @Override // y0.l0.k.h.h
    public String a(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // y0.l0.k.h.h
    public boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // y0.l0.k.h.h
    public boolean c() {
        c.a aVar = c.f;
        return c.e;
    }

    @Override // y0.l0.k.h.h
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = ((ArrayList) g.c.a(list)).toArray(new String[0]);
            if (array != null) {
                Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
                return;
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }
}
