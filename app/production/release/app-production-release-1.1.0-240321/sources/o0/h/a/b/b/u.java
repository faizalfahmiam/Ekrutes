package o0.h.a.b.b;

import java.util.concurrent.Callable;
import o0.h.a.b.b.p.a;
import o0.h.a.b.b.p.e;

public final /* synthetic */ class u implements Callable {
    public final boolean f;
    public final String g;
    public final v h;

    public u(boolean z, String str, v vVar) {
        this.f = z;
        this.g = str;
        this.h = vVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z = this.f;
        String str = this.g;
        v vVar = this.h;
        Object[] objArr = new Object[5];
        objArr[0] = !z && t.a(str, vVar, true, false).a ? "debug cert rejected" : "not whitelisted";
        objArr[1] = str;
        byte[] digest = a.a("SHA-1").digest(vVar.G());
        char[] cArr = new char[(digest.length << 1)];
        int i = 0;
        for (byte b : digest) {
            int i2 = b & 255;
            int i3 = i + 1;
            char[] cArr2 = e.b;
            cArr[i] = cArr2[i2 >>> 4];
            i = i3 + 1;
            cArr[i3] = cArr2[i2 & 15];
        }
        objArr[2] = new String(cArr);
        objArr[3] = Boolean.valueOf(z);
        objArr[4] = "12451009.false";
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", objArr);
    }
}
