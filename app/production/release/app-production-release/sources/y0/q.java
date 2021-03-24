package y0;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import m0.k.a.a;
import n0.z.c.i;

public final class q implements r {
    @Override // y0.r
    public List<InetAddress> a(String str) {
        if (str != null) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                i.b(allByName, "InetAddress.getAllByName(hostname)");
                return a.Y2(allByName);
            } catch (NullPointerException e) {
                UnknownHostException unknownHostException = new UnknownHostException(m0.b.a.a.a.h("Broken system behaviour for dns lookup of ", str));
                unknownHostException.initCause(e);
                throw unknownHostException;
            }
        } else {
            i.f("hostname");
            throw null;
        }
    }
}
