package o0.d.a.q;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import o0.d.a.l.m;
import o0.d.a.r.j;

public final class a implements m {
    public static final /* synthetic */ int d = 0;
    public final int b;
    public final m c;

    public a(int i, m mVar) {
        this.b = i;
        this.c = mVar;
    }

    @Override // o0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        this.c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // o0.d.a.l.m
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && this.c.equals(aVar.c);
    }

    @Override // o0.d.a.l.m
    public int hashCode() {
        return j.f(this.c, this.b);
    }
}
