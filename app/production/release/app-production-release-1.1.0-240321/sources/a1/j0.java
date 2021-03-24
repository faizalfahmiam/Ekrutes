package a1;

import java.net.InetSocketAddress;
import java.net.Proxy;
import o0.b.a.a.a;
import p0.z.c.i;

public final class j0 {
    public final a a;
    public final Proxy b;
    public final InetSocketAddress c;

    public j0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            i.f("address");
            throw null;
        } else if (inetSocketAddress != null) {
            this.a = aVar;
            this.b = proxy;
            this.c = inetSocketAddress;
        } else {
            i.f("socketAddress");
            throw null;
        }
    }

    public final boolean a() {
        return this.a.f != null && this.b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            return i.a(j0Var.a, this.a) && i.a(j0Var.b, this.b) && i.a(j0Var.c, this.c);
        }
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public String toString() {
        StringBuilder s = a.s("Route{");
        s.append(this.c);
        s.append('}');
        return s.toString();
    }
}
