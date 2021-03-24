package o0.h.a.b.f.b;

import android.os.Bundle;
import o0.b.a.a.a;

public final class a4 {
    public String a;
    public String b;
    public long c;
    public Bundle d;

    public a4(String str, String str2, Bundle bundle, long j) {
        this.a = str;
        this.b = str2;
        this.d = bundle;
        this.c = j;
    }

    public static a4 b(n nVar) {
        return new a4(nVar.f, nVar.h, nVar.g.h(), nVar.i);
    }

    public final n a() {
        return new n(this.a, new m(new Bundle(this.d)), this.b, this.c);
    }

    public final String toString() {
        String str = this.b;
        String str2 = this.a;
        String valueOf = String.valueOf(this.d);
        StringBuilder sb = new StringBuilder(valueOf.length() + a.b(str2, a.b(str, 21)));
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return a.l(sb, ",params=", valueOf);
    }
}
