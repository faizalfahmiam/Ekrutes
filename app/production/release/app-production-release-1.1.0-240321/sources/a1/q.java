package a1;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import o0.k.a.a;
import p0.z.c.i;

public final class q implements r {
    @Override // a1.r
    public List<InetAddress> a(String str) {
        if (str != null) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                i.b(allByName, "InetAddress.getAllByName(hostname)");
                return a.Y2(allByName);
            } catch (NullPointerException e) {
                UnknownHostException unknownHostException = new UnknownHostException(o0.b.a.a.a.h("Broken system behaviour for dns lookup of ", str));
                unknownHostException.initCause(e);
                throw unknownHostException;
            }
        } else {
            i.f("hostname");
            throw null;
        }
    }
}
