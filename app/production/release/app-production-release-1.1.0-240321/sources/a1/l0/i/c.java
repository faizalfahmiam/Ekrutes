package a1.l0.i;

import b1.j;
import p0.z.c.i;

public final class c {
    public static final j d;
    public static final j e;
    public static final j f;
    public static final j g;
    public static final j h;
    public static final j i;
    public final int a;
    public final j b;
    public final j c;

    static {
        j.a aVar = j.j;
        d = aVar.c(":");
        e = aVar.c(":status");
        f = aVar.c(":method");
        g = aVar.c(":path");
        h = aVar.c(":scheme");
        i = aVar.c(":authority");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L_0x0019
            if (r3 == 0) goto L_0x0013
            b1.j$a r0 = b1.j.j
            b1.j r2 = r0.c(r2)
            b1.j r3 = r0.c(r3)
            r1.<init>(r2, r3)
            return
        L_0x0013:
            java.lang.String r2 = "value"
            p0.z.c.i.f(r2)
            throw r0
        L_0x0019:
            java.lang.String r2 = "name"
            p0.z.c.i.f(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.i.c.<init>(java.lang.String, java.lang.String):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.b, cVar.b) && i.a(this.c, cVar.c);
    }

    public int hashCode() {
        j jVar = this.b;
        int i2 = 0;
        int hashCode = (jVar != null ? jVar.hashCode() : 0) * 31;
        j jVar2 = this.c;
        if (jVar2 != null) {
            i2 = jVar2.hashCode();
        }
        return hashCode + i2;
    }

    public String toString() {
        return this.b.y() + ": " + this.c.y();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public c(j jVar, String str) {
        this(jVar, j.j.c(str));
        if (jVar == null) {
            i.f("name");
            throw null;
        } else if (str != null) {
        } else {
            i.f("value");
            throw null;
        }
    }

    public c(j jVar, j jVar2) {
        if (jVar == null) {
            i.f("name");
            throw null;
        } else if (jVar2 != null) {
            this.b = jVar;
            this.c = jVar2;
            this.a = jVar.m() + 32 + jVar2.m();
        } else {
            i.f("value");
            throw null;
        }
    }
}
