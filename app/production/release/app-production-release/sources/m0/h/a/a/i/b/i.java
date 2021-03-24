package m0.h.a.a.i.b;

import m0.b.a.a.a;
import m0.h.a.a.i.b.o;

public final class i extends o {
    public final o.b a;
    public final o.a b;

    public /* synthetic */ i(o.b bVar, o.a aVar) {
        this.a = bVar;
        this.b = aVar;
    }

    @Override // m0.h.a.a.i.b.o
    public o.a a() {
        return this.b;
    }

    @Override // m0.h.a.a.i.b.o
    public o.b b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o.b bVar = this.a;
        if (bVar != null ? bVar.equals(((i) obj).a) : ((i) obj).a == null) {
            o.a aVar = this.b;
            o.a aVar2 = ((i) obj).b;
            if (aVar == null) {
                if (aVar2 == null) {
                    return true;
                }
            } else if (aVar.equals(aVar2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        o.b bVar = this.a;
        int i = 0;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        o.a aVar = this.b;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        StringBuilder s = a.s("NetworkConnectionInfo{networkType=");
        s.append(this.a);
        s.append(", mobileSubtype=");
        s.append(this.b);
        s.append("}");
        return s.toString();
    }
}
