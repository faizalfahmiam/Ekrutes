package o0.a.a.c.b;

import o0.b.a.a.a;
import p0.z.c.i;

public final class o {
    public final int a;
    public final String b;
    public final String c;

    public o(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a == oVar.a && i.a(this.b, oVar.b) && i.a(this.c, oVar.c);
    }

    public int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return hashCode + i2;
    }

    public String toString() {
        StringBuilder s = a.s("OnboardingModel(imgSource=");
        s.append(this.a);
        s.append(", textTitle=");
        s.append(this.b);
        s.append(", textDes=");
        return a.l(s, this.c, ")");
    }
}
