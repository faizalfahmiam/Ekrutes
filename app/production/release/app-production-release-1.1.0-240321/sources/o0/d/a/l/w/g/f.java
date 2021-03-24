package o0.d.a.l.w.g;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import java.util.Objects;
import o0.d.a.b;
import o0.d.a.l.s;
import o0.d.a.l.u.w;
import o0.d.a.l.w.c.e;

public class f implements s<c> {
    public final s<Bitmap> b;

    public f(s<Bitmap> sVar) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.b = sVar;
    }

    @Override // o0.d.a.l.s
    public w<c> a(Context context, w<c> wVar, int i, int i2) {
        c cVar = wVar.get();
        e eVar = new e(cVar.b(), b.b(context).f);
        w<Bitmap> a = this.b.a(context, eVar, i, i2);
        if (!eVar.equals(a)) {
            eVar.d();
        }
        s<Bitmap> sVar = this.b;
        cVar.f.a.c(sVar, a.get());
        return wVar;
    }

    @Override // o0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // o0.d.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.b.equals(((f) obj).b);
        }
        return false;
    }

    @Override // o0.d.a.l.m
    public int hashCode() {
        return this.b.hashCode();
    }
}
