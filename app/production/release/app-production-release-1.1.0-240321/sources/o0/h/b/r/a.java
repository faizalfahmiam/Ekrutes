package o0.h.b.r;

import java.util.Objects;
import javax.annotation.Nonnull;

public final class a extends e {
    public final String a;
    public final String b;

    public a(String str, String str2) {
        Objects.requireNonNull(str, "Null libraryName");
        this.a = str;
        Objects.requireNonNull(str2, "Null version");
        this.b = str2;
    }

    @Override // o0.h.b.r.e
    @Nonnull
    public String a() {
        return this.a;
    }

    @Override // o0.h.b.r.e
    @Nonnull
    public String b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a.equals(eVar.a()) && this.b.equals(eVar.b());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("LibraryVersion{libraryName=");
        s.append(this.a);
        s.append(", version=");
        return o0.b.a.a.a.l(s, this.b, "}");
    }
}
