package m0.h.a.a.j.q;

import android.content.Context;
import java.util.Objects;
import m0.h.a.a.j.u.a;

public final class c extends h {
    public final Context a;
    public final a b;
    public final a c;
    public final String d;

    public c(Context context, a aVar, a aVar2, String str) {
        Objects.requireNonNull(context, "Null applicationContext");
        this.a = context;
        Objects.requireNonNull(aVar, "Null wallClock");
        this.b = aVar;
        Objects.requireNonNull(aVar2, "Null monotonicClock");
        this.c = aVar2;
        Objects.requireNonNull(str, "Null backendName");
        this.d = str;
    }

    @Override // m0.h.a.a.j.q.h
    public Context a() {
        return this.a;
    }

    @Override // m0.h.a.a.j.q.h
    public String b() {
        return this.d;
    }

    @Override // m0.h.a.a.j.q.h
    public a c() {
        return this.c;
    }

    @Override // m0.h.a.a.j.q.h
    public a d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a.equals(hVar.a()) && this.b.equals(hVar.d()) && this.c.equals(hVar.c()) && this.d.equals(hVar.b());
    }

    public int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("CreationContext{applicationContext=");
        s.append(this.a);
        s.append(", wallClock=");
        s.append(this.b);
        s.append(", monotonicClock=");
        s.append(this.c);
        s.append(", backendName=");
        return m0.b.a.a.a.l(s, this.d, "}");
    }
}
