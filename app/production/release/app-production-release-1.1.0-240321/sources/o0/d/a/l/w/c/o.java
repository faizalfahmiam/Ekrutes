package o0.d.a.l.w.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;
import o0.d.a.b;
import o0.d.a.l.s;
import o0.d.a.l.u.c0.d;
import o0.d.a.l.u.w;

public class o implements s<Drawable> {
    public final s<Bitmap> b;
    public final boolean c;

    public o(s<Bitmap> sVar, boolean z) {
        this.b = sVar;
        this.c = z;
    }

    @Override // o0.d.a.l.s
    public w<Drawable> a(Context context, w<Drawable> wVar, int i, int i2) {
        d dVar = b.b(context).f;
        Drawable drawable = wVar.get();
        w<Bitmap> a = n.a(dVar, drawable, i, i2);
        if (a != null) {
            w<Bitmap> a2 = this.b.a(context, a, i, i2);
            if (!a2.equals(a)) {
                return u.e(context.getResources(), a2);
            }
            a2.d();
            return wVar;
        } else if (!this.c) {
            return wVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    @Override // o0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // o0.d.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.b.equals(((o) obj).b);
        }
        return false;
    }

    @Override // o0.d.a.l.m
    public int hashCode() {
        return this.b.hashCode();
    }
}
