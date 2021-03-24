package m0.h.a.a.i.b;

import m0.b.a.a.a;
import m0.h.a.a.i.b.k;

public final class e extends k {
    public final k.a a;
    public final a b;

    public /* synthetic */ e(k.a aVar, a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    @Override // m0.h.a.a.i.b.k
    public a a() {
        return this.b;
    }

    @Override // m0.h.a.a.i.b.k
    public k.a b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k.a aVar = this.a;
        if (aVar != null ? aVar.equals(((e) obj).a) : ((e) obj).a == null) {
            a aVar2 = this.b;
            a aVar3 = ((e) obj).b;
            if (aVar2 == null) {
                if (aVar3 == null) {
                    return true;
                }
            } else if (aVar2.equals(aVar3)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        k.a aVar = this.a;
        int i = 0;
        int hashCode = ((aVar == null ? 0 : aVar.hashCode()) ^ 1000003) * 1000003;
        a aVar2 = this.b;
        if (aVar2 != null) {
            i = aVar2.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        StringBuilder s = a.s("ClientInfo{clientType=");
        s.append(this.a);
        s.append(", androidClientInfo=");
        s.append(this.b);
        s.append("}");
        return s.toString();
    }
}
