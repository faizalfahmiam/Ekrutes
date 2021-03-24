package o0.d.a.l.w.c;

import android.graphics.Bitmap;
import java.security.MessageDigest;
import o0.d.a.l.m;
import o0.d.a.l.u.c0.d;

public class q extends f {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(m.a);

    @Override // o0.d.a.l.m
    public void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // o0.d.a.l.w.c.f
    public Bitmap c(d dVar, Bitmap bitmap, int i, int i2) {
        return z.b(dVar, bitmap, i, i2);
    }

    @Override // o0.d.a.l.m
    public boolean equals(Object obj) {
        return obj instanceof q;
    }

    @Override // o0.d.a.l.m
    public int hashCode() {
        return 1572326941;
    }
}
