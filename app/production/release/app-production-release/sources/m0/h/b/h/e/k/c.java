package m0.h.b.h.e.k;

import java.util.Objects;
import m0.b.a.a.a;
import m0.h.b.h.e.m.v;

public final class c extends k0 {
    public final v a;
    public final String b;

    public c(v vVar, String str) {
        Objects.requireNonNull(vVar, "Null report");
        this.a = vVar;
        Objects.requireNonNull(str, "Null sessionId");
        this.b = str;
    }

    @Override // m0.h.b.h.e.k.k0
    public v a() {
        return this.a;
    }

    @Override // m0.h.b.h.e.k.k0
    public String b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.a.equals(k0Var.a()) && this.b.equals(k0Var.b());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        StringBuilder s = a.s("CrashlyticsReportWithSessionId{report=");
        s.append(this.a);
        s.append(", sessionId=");
        return a.l(s, this.b, "}");
    }
}
